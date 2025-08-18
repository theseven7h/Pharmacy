package com.thePharmacy.repositories;

import com.thePharmacy.data.models.Drug;
import com.thePharmacy.data.repositories.Drugs;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DrugsTest {
    Drugs drugs;

    @BeforeEach
    void setUp() {
        drugs = new Drugs();
    }
    @Test
    void test_addDrug_drugsCountIsOne() {
        Drug panadol = new Drug();
        drugs.save(panadol);
        assertEquals(1, drugs.count());
    }
    @Test
    void test_addDrug_sameDrugIsReturned() {
        Drug panadol = new Drug();
        Drug returnedDrug = drugs.save(panadol);
        assertEquals(returnedDrug, panadol);
    }
    @Test
    void test_addedDrug_canBeFoundById() {
        Drug panadol = new Drug();
        Drug drug1 = drugs.save(panadol);
        Drug foundDrug = drugs.findById(panadol.getId());
        assertEquals(foundDrug, drug1);
    }
    @Test
    void test_twoAddedDrugs_canBeFoundById() {
        Drug panadol = new Drug();
        Drug drug1 = drugs.save(panadol);
        assertEquals(1, drugs.count());

        Drug gestid = new Drug();
        Drug drug2  = drugs.save(gestid);
        assertEquals(2, drugs.count());

        assertEquals(drugs.findById(panadol.getId()), drug1);
        assertEquals(drugs.findById(gestid.getId()), drug2);
    }
    @Test
    void test_addSameDrugTwice_countIsOne() {
        Drug panadol = new Drug();
        Drug savedPanadol = drugs.save(panadol);

        assertEquals(1, drugs.count());

        drugs.save(savedPanadol);
        assertEquals(1, drugs.count());
    }

    @Test
    void test_addTwoDrugs_findDrugByName_returnsSameDrug() {
        Drug panadol = new Drug();
        drugs.save(panadol);
        panadol.setName("Panadol");

        Drug foundDrug = drugs.findByName("Panadol");
        assertEquals(foundDrug, panadol);
    }

    @Test
    void test_addTwoDrugs_deleteOneById_countIsOne() {
        Drug panadol = new Drug();
        drugs.save(panadol);

        Drug gestid = new Drug();
        drugs.save(gestid);
        assertEquals(2L, drugs.count());

        drugs.deleteById(panadol.getId());
        assertEquals(1L, drugs.count());
    }

    @Test
    void test_addTwoDrugs_deleteOneByEntity_countIsOne() {
        Drug panadol = new Drug();
        drugs.save(panadol);

        Drug gestid = new Drug();
        drugs.save(gestid);
        assertEquals(2L, drugs.count());

        drugs.delete(panadol);
        assertEquals(1L, drugs.count());
    }

    @Test
    void test_blah() {
        Drug panadol = new Drug();
        drugs.save(panadol);

        Drug gestid = new Drug();
        drugs.save(gestid);

        Drug ala = new Drug();
        drugs.save(ala);

        drugs.delete(panadol);
    }
}