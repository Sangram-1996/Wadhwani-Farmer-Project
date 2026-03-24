package com.wadhwani.farmer.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "farmer")
public class Farmer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phoneNumber;
    private String farmerName;
    private String stateName;
    private String districtName;
    private String villageName;
    private String language;
    private String translatedPhoneNumber;
    private String translatedFarmerName;
    private String translatedStateName;
    private String translatedDistrictName;
    private String translatedVillageName;
}
