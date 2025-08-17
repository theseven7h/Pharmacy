package com.thePharmacy.utils;

import com.thePharmacy.data.models.Drug;
import com.thePharmacy.dto.request.AddDrugRequest;
import com.thePharmacy.dto.response.AddDrugResponse;

public class Mapper {
//    public static Drug map(AddDrugRequest addDrugRequest) {
//        Drug drug = new Drug();
//        drug.setName(addDrugRequest.getName());
//        drug.setCategory(addDrugRequest.getCategory());
//        drug.setType(addDrugRequest.getType());
//        drug.setExpiry(addDrugRequest.getManufacturedOn());
//        drug.setManufacturedOn(addDrugRequest.getManufacturedOn());
//        drug.setQuantity(addDrugRequest.getQuantity());
//        return drug;
//    }

    public static AddDrugResponse map(Drug drug) {
        AddDrugResponse addDrugResponse = new AddDrugResponse();
        addDrugResponse.setDrugId(drug.getId());
        addDrugResponse.setDrugName(drug.getName());
        return addDrugResponse;
    }
     public static void map(AddDrugRequest drugRequest, Drug drug) {
        drug.setName(drugRequest.getName());
        drug.setCategory(drugRequest.getCategory());
        drug.setType(drugRequest.getType());
        drug.setExpiry(drugRequest.getManufacturedOn());
        drug.setManufacturedOn(drugRequest.getManufacturedOn());
        drug.setQuantity(drugRequest.getQuantity());

    }
}
