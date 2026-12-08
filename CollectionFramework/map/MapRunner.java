package com.xworkz.collectionframework.map;

import com.xworkz.collectionframework.sorting.DoctorListDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public class MapRunner {
    public static void main(String[] args) {

     Map<Integer, String> map = new HashMap<>();
         map.put(1,"jiso");
         map.put(2,"rose");
         map.put(3,"lisa");
         map.put(4, "jennie");
        map.put(5, "aarav");
        map.put(6, "diya");
        map.put(7, "rohan");
        map.put(8, "ananya");
        map.put(9, "vikram");
        map.put(10, "priya");
        map.put(11, "kabir");
        map.put(12, "meera");
        map.put(13, "arjun");
        map.put(14, "kavya");
        map.put(15, "aditya");
        map.put(16, "sara");
        map.put(17, "rahul");
        map.put(18, "neha");
        map.put(19, "siddharth");
        map.put(20, "pooja");
        map.put(21, "karthik");
        map.put(22, "ishita");
        map.put(23, "varun");
        map.put(24, "riya");
        map.put(25, "nikhil");
        map.put(26, "tanya");
        map.put(27, "manish");
        map.put(28, "shruti");
        map.put(29, "deepak");
        map.put(30, "nisha");
        map.put(31, "amit");
        map.put(32, "swati");
        map.put(33, "rajesh");
        map.put(34, "anjali");
        map.put(35, "suresh");
        map.put(36, "divya");
        map.put(37, "ramesh");
        map.put(38, "kiran");
        map.put(39, "vivek");
        map.put(40, "sneha");
        map.put(41, "prakash");
        map.put(42, "pallavi");
        map.put(43, "sanjay");
        map.put(44, "preeti");
        map.put(45, "ajay");
        map.put(46, "rekha");
        map.put(47, "vijay");
        map.put(48, "sunita");
        map.put(49, "ashok");
        map.put(50, "geeta");

        Set<Map.Entry<Integer,String>> entries = map.entrySet();
        for (Map.Entry<Integer,String> entry: entries){
            System.out.println("Key:"+entry.getKey()+" , "+"Value:"+entry.getValue());
        }

        System.out.println();
        System.out.println("-----methods of map-----");

        System.out.println("size: "+map.size());
        System.out.println("entry set: "+map.entrySet());
        System.out.println("remove key = 40: "+map.remove(40));
        System.out.println("remove key=38, value=kiran: "+map.remove(38,"kiran"));
        System.out.println("contains key 51: "+map.containsKey(51));
        System.out.println("is empty: "+map.isEmpty());
        System.out.println("key set: "+map.keySet());
        System.out.println("values: "+map.values());
        System.out.println("contains value = ashok: "+map.containsValue("ashok"));
        map.putIfAbsent(51,"a");
        map.getOrDefault(1,"");
        map.replace(1,"jiso");
        

        System.out.println();
        System.out.println("Map: "+map);

        System.out.println();
        System.out.println("---get by key---");
        System.out.println(map.get(1));
        System.out.println(map.get(2));
        System.out.println(map.get(3));
        System.out.println(map.get(4));
        System.out.println(map.get(5));
        System.out.println(map.get(6));

        Map<Integer, DoctorListDto> map1 = new HashMap<>();
        System.out.println();
        System.out.println("Custom Type");
        System.out.println();

       map1.put(1,new DoctorListDto(1,"Dr Pallavi","Cardiologist",List.of("pshysio","pshyco"),"12",2000));
        map1.put(2, new DoctorListDto(2, "Dr Aarav", "Dermatologist", List.of("skin", "laser"), "8", 1500));
        map1.put(3, new DoctorListDto(3, "Dr Diya", "Neurologist", List.of("neuro", "brain"), "15", 2500));
        map1.put(4, new DoctorListDto(4, "Dr Rohan", "Orthopedic", List.of("bone", "physio"), "10", 1800));
        map1.put(5, new DoctorListDto(5, "Dr Ananya", "Pediatrician", List.of("child", "care"), "6", 1000));
        map1.put(6, new DoctorListDto(6, "Dr Vikram", "General Physician", List.of("fever", "general"), "20", 800));
        map1.put(7, new DoctorListDto(7, "Dr Priya", "Gynecologist", List.of("women", "health"), "14", 1600));
        map1.put(8, new DoctorListDto(8, "Dr Kabir", "ENT Specialist", List.of("ear", "throat"), "9", 1200));
        map1.put(9, new DoctorListDto(9, "Dr Meera", "Ophthalmologist", List.of("eye", "vision"), "11", 1300));
        map1.put(10, new DoctorListDto(10, "Dr Arjun", "Psychiatrist", List.of("mental", "therapy"), "16", 2200));
        map1.put(11, new DoctorListDto(11, "Dr Kavya", "Dentist", List.of("dental", "root"), "7", 900));
        map1.put(12, new DoctorListDto(12, "Dr Aditya", "Oncologist", List.of("cancer", "chemo"), "18", 3000));
        map1.put(13, new DoctorListDto(13, "Dr Sara", "Endocrinologist", List.of("diabetes", "thyroid"), "13", 1900));
        map1.put(14, new DoctorListDto(14, "Dr Rahul", "Urologist", List.of("kidney", "renal"), "12", 2100));
        map1.put(15, new DoctorListDto(15, "Dr Neha", "Gastroenterologist", List.of("stomach", "liver"), "10", 1700));
        map1.put(16, new DoctorListDto(16, "Dr Siddharth", "Pulmonologist", List.of("lungs", "asthma"), "14", 1850));
        map1.put(17, new DoctorListDto(17, "Dr Pooja", "Nephrologist", List.of("dialysis", "kidney"), "15", 2300));
        map1.put(18, new DoctorListDto(18, "Dr Karthik", "Cardiologist", List.of("heart", "ecg"), "22", 2800));
        map1.put(19, new DoctorListDto(19, "Dr Ishita", "Dermatologist", List.of("acne", "hair"), "5", 1100));
        map1.put(20, new DoctorListDto(20, "Dr Varun", "Orthopedic", List.of("sports", "joint"), "9", 1650));
        map1.put(21, new DoctorListDto(21, "Dr Riya", "Pediatrician", List.of("newborn", "vaccine"), "11", 1250));
        map1.put(22, new DoctorListDto(22, "Dr Nikhil", "Neurologist", List.of("spine", "nerve"), "17", 2600));
        map1.put(23, new DoctorListDto(23, "Dr Tanya", "Psychologist", List.of("counseling", "stress"), "8", 1400));
        map1.put(24, new DoctorListDto(24, "Dr Manish", "Surgeon", List.of("general", "laparoscopy"), "19", 2900));
        map1.put(25, new DoctorListDto(25, "Dr Shruti", "Radiologist", List.of("xray", "mri"), "12", 1500));
        map1.put(26, new DoctorListDto(26, "Dr Deepak", "Anesthesiologist", List.of("pain", "icu"), "14", 2000));
        map1.put(27, new DoctorListDto(27, "Dr Nisha", "Rheumatologist", List.of("arthritis", "autoimmune"), "10", 1750));
        map1.put(28, new DoctorListDto(28, "Dr Amit", "Hematologist", List.of("blood", "anemia"), "13", 2150));
        map1.put(29, new DoctorListDto(29, "Dr Swati", "Nutritionist", List.of("diet", "wellness"), "6", 950));
        map1.put(30, new DoctorListDto(30, "Dr Rajesh", "Physiotherapist", List.of("rehab", "mobility"), "9", 1150));

        System.out.println(map1);

        System.out.println(map1.get(1));
        System.out.println(map1.get(2));
        System.out.println(map1.get(3));
        System.out.println(map1.get(4));
        System.out.println(map1.get(5));
        System.out.println(map1.get(6));
        System.out.println(map1.get(7));
        System.out.println(map1.get(8));
        System.out.println(map1.get(9));
        System.out.println(map1.get(10));


    }
}
