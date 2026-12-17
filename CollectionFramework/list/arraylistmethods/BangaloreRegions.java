package com.xworkz.collectionframework.list.arraylistmethods;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class BangaloreRegions {

    public static void main(String[] args) {

        List bangaloreUrban = new ArrayList();
        bangaloreUrban.add("Hebbal ");
        bangaloreUrban.add("Yelahanka ");
        bangaloreUrban.add("Jakkur");
        bangaloreUrban.add("Sanjay Nagar");
        bangaloreUrban.add("Sahakar Nagar");
        bangaloreUrban.add("Mathikere");
        System.out.println("Areas in Urban: "+bangaloreUrban);
        System.out.println("size of urban areas:"+bangaloreUrban.size());
        bangaloreUrban.remove("Mathikere");
        System.out.println("Size of urban region: "+bangaloreUrban.size());
        bangaloreUrban.add(2,"xx");
        System.out.println(bangaloreUrban);

        List bangaloreRural = new ArrayList();
        bangaloreRural.add("Bagalur");
        bangaloreRural.add("Bettahalasur");
        bangaloreRural.add("Ittagallpura");
        bangaloreRural.add("Huvinayakanahalli");
        bangaloreRural.add("Kakolu");
        bangaloreRural.add("Hesaraghatta");
        System.out.println("Areas in Rural: "+bangaloreRural);
        System.out.println("size of rurl areas:"+bangaloreRural.size());
        bangaloreRural.addAll(1,bangaloreUrban);
        System.out.println(bangaloreRural);

        Collection bangaloreNorthRegion = new ArrayList();
        bangaloreNorthRegion.add("Bagalur");
        bangaloreNorthRegion.add("Hanabe");
        bangaloreNorthRegion.add("Bhaktarahalli");
        bangaloreNorthRegion.add("Aralamallige");
        bangaloreNorthRegion.add("Sasalu");
        bangaloreNorthRegion.add("Tubagere");
        System.out.println("Areas in north: "+bangaloreNorthRegion);
        System.out.println("size of north areas:"+bangaloreNorthRegion.size());
        System.out.println("is removed:"+bangaloreNorthRegion.remove("Hanabe"));
        System.out.println("size of north areas:"+bangaloreNorthRegion.size());
        System.out.println("remove all of north areas:"+bangaloreNorthRegion.removeAll(bangaloreNorthRegion));
        System.out.println("Size of north areas:"+bangaloreNorthRegion.size());
        bangaloreNorthRegion.clear();
        System.out.println("north size:"+bangaloreNorthRegion.size());

        Collection bangaloreSouthRegion = new ArrayList();
        bangaloreSouthRegion.add("Jayanagar");
        bangaloreSouthRegion.add("Banashankari");
        bangaloreSouthRegion.add("HSR Layout");
        bangaloreSouthRegion.add("BTM Layout");
        bangaloreSouthRegion.add("Bommanahalli");
        bangaloreSouthRegion.add("Uttarahalli");
        System.out.println("Areas in south: "+bangaloreSouthRegion);
        System.out.println("size of south areas:"+bangaloreSouthRegion.size());
        System.out.println("hsr contains in south:"+bangaloreSouthRegion.contains("HSR Layout"));

        Collection bangaloreRegions = new ArrayList();
        System.out.println("Bnagalore Regions: "+bangaloreRegions);
        System.out.println(bangaloreRegions.addAll(bangaloreUrban));
        System.out.println(bangaloreRegions.addAll(bangaloreRural));
        System.out.println(bangaloreRegions.addAll(bangaloreNorthRegion));
        System.out.println(bangaloreRegions.addAll(bangaloreSouthRegion));
        System.out.println("Bnagalore Regions: "+bangaloreRegions);
        System.out.println(bangaloreRegions.size());
        System.out.println("contains all urban areas in bangalore region:"+bangaloreRegions.containsAll(bangaloreUrban));
    }
}

//retail all
//addall
//contains
// //containall
//size - int
//clear - void
//removeall
//https://docs.oracle.com/javase/8/docs/api/java/util/Collection.html