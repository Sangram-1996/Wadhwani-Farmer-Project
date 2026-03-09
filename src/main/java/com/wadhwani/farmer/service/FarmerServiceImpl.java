package com.wadhwani.farmer.service;

import com.google.cloud.translate.*;
import com.wadhwani.farmer.entity.Farmer;
import com.wadhwani.farmer.exception.InvalidRequestException;
import com.wadhwani.farmer.model.FarmerDTO;
import com.wadhwani.farmer.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.util.*;

import static com.wadhwani.farmer.common.ErrorCodes.INVALID_LANGUAGE;

@Service
public class FarmerServiceImpl implements FarmerService{

    @Autowired
    private FarmerRepository repository;

    private final List<String> TARGET_LANGS = List.of("hi", "mr", "te", "pa");

    @Value("${google.translate.api.key}")
    private String googleApiKey;

    @Override
    public String processAndSaveFarmers(MultipartFile file) {
       try { // Initialize Google Translate
           Translate translate = TranslateOptions.newBuilder()
                   .setApiKey(googleApiKey)
                   .build()
                   .getService();

           BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
           String line;
           reader.readLine(); // Skip CSV Header

           while ((line = reader.readLine()) != null) {
               String[] data = line.split(",");
               if (data.length < 5) continue;

               String phoneNumber = data[0].trim();
               String farmerName = data[1].trim();
               String stateName = data[0].trim();
               String districtName = data[0].trim();
               String villageName = data[1].trim();

               // 1. Save English version
               repository.save(new Farmer(null, phoneNumber, farmerName, stateName, districtName, villageName, "en",
                       phoneNumber, farmerName, stateName, districtName, villageName));

               // 2. Localize to 4 target languages
               for (String lang : TARGET_LANGS) {
                   String tPhoneNumber = translate.translate(phoneNumber, Translate.TranslateOption.targetLanguage(lang)).getTranslatedText();
                   String tFarmerName = translate.translate(farmerName, Translate.TranslateOption.targetLanguage(lang)).getTranslatedText();
                   String tStateName = translate.translate(stateName, Translate.TranslateOption.targetLanguage(lang)).getTranslatedText();
                   String tDistrictName = translate.translate(districtName, Translate.TranslateOption.targetLanguage(lang)).getTranslatedText();
                   String tVillageName = translate.translate(villageName, Translate.TranslateOption.targetLanguage(lang)).getTranslatedText();


                   repository.save(new Farmer(null, phoneNumber, farmerName, stateName, districtName, villageName, lang,
                           tPhoneNumber, tFarmerName, tStateName, tDistrictName, tVillageName));
               }
           }
           return "File processed and translated successfully!";
       } catch (IOException e) {
           return "File processed failed";
       } catch (Exception e) {
           return"failed to convert the data in multi language";
       }
    }

    @Override
    public List<FarmerDTO> getFarmersByLanguage(String lang) {
        if (!TARGET_LANGS.contains(lang)) {
            throw new InvalidRequestException(INVALID_LANGUAGE, "requested language is invalid",lang);
        }
        List<Farmer> farmers = repository.findByLanguage(lang);
        return convertToDTO(farmers);
    }

    private List<FarmerDTO> convertToDTO(List<Farmer> farmers) {
        List<FarmerDTO> farmerDTOS = new ArrayList<>();
        farmers.forEach(farmerEntity -> {
            FarmerDTO farmerDTO = new FarmerDTO();
            farmerDTO.setPhoneNumber(farmerEntity.getPhoneNumber());
            farmerDTO.setStateName(farmerEntity.getStateName());
            farmerDTO.setFarmerName(farmerEntity.getFarmerName());
            farmerDTO.setLanguage(farmerEntity.getLanguage());
            farmerDTO.setVillageName(farmerEntity.getVillageName());
            farmerDTO.setDistrictName(farmerEntity.getDistrictName());
            farmerDTOS.add(farmerDTO);
        });
        return farmerDTOS;
    }
}
