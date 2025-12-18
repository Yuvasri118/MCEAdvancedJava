package edu.mce.yuva.mobileshop.services;

import edu.mce.yuva.mobileshop.models.Mobile;
import edu.mce.yuva.mobileshop.repositories.MobileRepositories;

import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepositories repo;
    private Scanner scan;

    public MobileService(){
        repo = new MobileRepositories();
        scan = new Scanner(System.in);
    }
    public void readMobiles(){
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n", "Id","Brand","Model","Year","Price");
        for(Mobile mobile:mobiles)
            System.out.println(mobile);

    }
    public void createMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Brand:");mobile.setBrand(scan.nextLine());
        System.out.println("Enter Mobile Model:");mobile.setModel(scan.nextLine());
        System.out.println("Enter Mobile Year Launched:");mobile.setYear_launched(scan.nextInt());scan.nextLine();
        System.out.println("Enter Mobile Price:");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");
    }
    public void updateMobile(){
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile id to update:");mobile.setId(scan.nextLong());scan.nextLine();
        System.out.println("Enter Mobile Brand:");mobile.setBrand(scan.nextLine());
        System.out.println("Enter Mobile Model:");mobile.setModel(scan.nextLine());
        System.out.println("Enter Mobile Year Launched:");mobile.setYear_launched(scan.nextInt());scan.nextLine();
        System.out.println("Enter Mobile Price:");mobile.setPrice(scan.nextDouble());scan.nextLine();
        repo.updateMobile(mobile);
        System.out.println("Mobile Updated Successfully");
    }

    public void deleteMobile(){
        Long id;
        System.out.println("Enter Mobile Id to Delete:");id = scan.nextLong(); scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile Deleted Successfully");
    }
    public void readMobile(){
        Long id;
        System.out.println("Enter Mobile Id:");id = scan.nextLong(); scan.nextLine();
        Mobile mobile = repo.readMobile(id);
        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n","Id","Brand","Model","Year","Price");
        System.out.println(mobile);
    }

}


