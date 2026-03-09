package com.wadhwani.farmer.controller;

import com.wadhwani.farmer.model.FarmerDTO;
import com.wadhwani.farmer.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;

@RestController
@RequestMapping("/api/farmers")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    @PostMapping("/upload")
    @ResponseStatus(HttpStatus.CREATED)
    public String uploadCSV(@RequestParam("file") MultipartFile file) throws Exception {
        return farmerService.processAndSaveFarmers(file);
    }

    @GetMapping("/{lang}")
    @ResponseStatus(HttpStatus.OK)
    public List<FarmerDTO> getFarmersByLanguage(@PathVariable String lang) {
        return farmerService.getFarmersByLanguage(lang);

    }
}
