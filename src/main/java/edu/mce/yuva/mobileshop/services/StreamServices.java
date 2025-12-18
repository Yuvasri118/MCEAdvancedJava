package edu.mce.yuva.mobileshop.services;

import edu.mce.yuva.mobileshop.models.Mobile;
import edu.mce.yuva.mobileshop.repositories.MobileRepositories;
import edu.mce.yuva.mobileshop.utils.BrandFilters;
import edu.mce.yuva.mobileshop.utils.PriceFilters;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepositories repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepositories();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }
    public void showAllMobiles(){
        for(int index=0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));
    }
    public void filterMobileByBrand(){
        String brand;
        System.out.println("Enter Brand to Filter:");
        brand = scan.nextLine();
        mobiles.removeIf(new BrandFilters(brand));
    }
    public void filterMobileByPrice(){
        Double price;
        System.out.println("Enter Price to Filter:");
        price = scan.nextDouble();scan.nextLine();
        mobiles.removeIf(new PriceFilters(price));
    }
}
