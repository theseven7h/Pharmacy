package com.thePharmacy.controllers;

import com.thePharmacy.dto.request.AddDrugRequest;
import com.thePharmacy.dto.response.AddDrugResponse;
import com.thePharmacy.services.PharmacistService;

public class PharmacistController {
    private final PharmacistService pharmacistService = new PharmacistService();

    public AddDrugResponse recordNewDrug(AddDrugRequest addDrugRequest) {
        return pharmacistService.addDrug(addDrugRequest);
    }
}
