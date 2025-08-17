package com.thePharmacy.services;

import com.thePharmacy.data.models.Drug;
import com.thePharmacy.data.repositories.Drugs;
import com.thePharmacy.dto.request.AddDrugRequest;
import com.thePharmacy.dto.response.AddDrugResponse;

import static com.thePharmacy.utils.Mapper.map;

public class PharmacistService {
    private final Drugs drugs =  new Drugs();

//    PharmacistService(Drugs drugs) {
//        this.drugs = drugs;
//    }

    public AddDrugResponse addDrug(AddDrugRequest addDrugRequest) {
        Drug drug = new Drug();
        map(addDrugRequest, new Drug());
        drugs.save(drug);
        return map(drug);
    }
}