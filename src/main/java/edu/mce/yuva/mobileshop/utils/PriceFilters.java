package edu.mce.yuva.mobileshop.utils;

import edu.mce.yuva.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class PriceFilters implements Predicate<Mobile> {
    private Double price;
    public PriceFilters(Double price){
        this.price = price;
    }
    public boolean test(Mobile mobile) {
        return mobile.getPrice() > price;

    }
}


