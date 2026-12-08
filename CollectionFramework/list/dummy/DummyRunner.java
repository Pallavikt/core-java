package com.xworkz.collectionframework.list.dummy;

import java.util.LinkedList;
import java.util.List;

public class DummyRunner {
    public static void main(String[] args) {

        List bangaloreArea = new LinkedList();
        bangaloreArea.add("jp nagar");
        bangaloreArea.add("mg road");
        bangaloreArea.add("rr nagar");
        bangaloreArea.add("hebbal");
        bangaloreArea.add("yelahanka");

        bangaloreArea.get(3);

        System.out.println(bangaloreArea);

    }
}
