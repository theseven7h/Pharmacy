package com.thePharmacy.services;

import com.thePharmacy.data.models.Category;
import com.thePharmacy.data.models.Type;
import com.thePharmacy.data.repositories.Drugs;
import com.thePharmacy.dto.request.AddDrugRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PharmacistServiceTest {
    Drugs drugs;
    PharmacistService pharmacistService;

    @BeforeEach
    void setUp() {
        drugs = new Drugs();
        pharmacistService = new PharmacistService();
    }

    @Test
    void test_addDrug_drugsCountIsOne() {
        assertEquals(0L, drugs.count());
        AddDrugRequest panadolRequest = new AddDrugRequest();

        panadolRequest.setName("Panadol");
        panadolRequest.setCategory(Category.TABLET);
        panadolRequest.setType(Type.MULTIVITAMIN);
        panadolRequest.setManufacturedOn(LocalDate.of(2025, 7, 14));
        panadolRequest.setExpiry(panadolRequest.getManufacturedOn().plusMonths(8));
        panadolRequest.setQuantity(4);

        pharmacistService.addDrug(panadolRequest);
        assertEquals(1L, drugs.count());

    }
}