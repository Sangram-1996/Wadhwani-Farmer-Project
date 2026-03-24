package com.wadhwani.farmer.service;

import com.wadhwani.farmer.entity.Farmer;
import com.wadhwani.farmer.model.FarmerDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FarmerService {

    String processAndSaveFarmers(MultipartFile file) throws IOException;
    List<FarmerDTO> getFarmersByLanguage(String lang);
}
