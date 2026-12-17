package com.xworkz.collectionframework.list.arraylist;

import java.util.ArrayList;
import java.util.Collection;

public class CourseStreams {
    public static void main(String[] args) {
        Collection collection = new ArrayList();

        collection.add("Artificial Intelligence and Data Science(AIDS)");
        collection.add("Computer Science and Engineering(CSE)");
        collection.add("Electronics and Communication Engineering(ECE)");
        collection.add("Mechanical Engineering(ME)");
        collection.add("Information Science and Engineering(ISE)");
        collection.add("Electrical and Electronics Engineering(EEE)");
        collection.add("Civil Engineering(CV)");

        Collection collection1 = new ArrayList();
        collection1.add("M.Tech Computer Science and Engineering");
        collection1.add("M.Tech Electronics");
        collection1.add("MBA");

        Collection collection2 = new ArrayList();
        collection2.add("Diploma in Mechanical Engineering");
        collection2.add("Diploma in Civil Engineering");

        Collection collection3 = new ArrayList();
        collection3.add("Ph.D Computer Science and Engineering");
        collection3.add("Ph.D Electronics and Communication Engineering");
        collection3.add("Ph.D Electrical and Electronics Engineering");
        collection3.add("Ph.D Mechanical Engineering");
        collection3.add("Ph.D Chemistry");
        collection3.add("Ph.D Mathematics");

        System.out.println("BE Streams: " + collection);
        System.out.println("Post Graduate Streams: "+collection1);
        System.out.println("Diploma Streams: "+collection2);
        System.out.println("Research Streams: "+collection3);
    }
}
