package com.wadhwani.farmer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerDTO {

    private String phoneNumber;
    private String farmerName;
    private String stateName;
    private String districtName;
    private String villageName;
    private String language;
}
