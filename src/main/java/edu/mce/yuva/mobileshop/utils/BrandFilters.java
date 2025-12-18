package edu.mce.yuva.mobileshop.utils;

import edu.mce.yuva.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class BrandFilters implements Predicate<Mobile> {
    private String brand;
    public BrandFilters(String brand){
        this.brand = brand;

    }


    @Override
    public boolean test(Mobile mobile) {
        return !(mobile.getBrand().equals(this.brand));
    }
}
