package com.xworkz.collectionframework.list.product.streams;

import com.xworkz.collectionframework.sorting.comparator.*;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Runner {

    public static void main(String[] args) {

        List<DoctorListDto> doctorLists = new ArrayList();

        doctorLists.add(new DoctorListDto(1,"Dr Pallavi","Cardiologist",List.of("pshysio","pshyco"),"12",2000));
        doctorLists.add(new DoctorListDto(2,"dr Sahana","Principal Director & HOD Lap GI, GI Onco, Bariatric & MIS Surgery ",List.of("Bariatric Surgery","Oncology"),"25 years",1500));
        doctorLists.add(new DoctorListDto(3,"Dr. Ajay Agarwal","Chairman - Internal Medicine | Fortis Noida",List.of("Support Specialtie","Internal Medicine"),"25 years",1400));
        doctorLists.add(new DoctorListDto(4,"Dr. Ajay Kaul","Chairman Cardiac Science | Fortis Noida",List.of("Cardiac Sciences "),"38 Years",1600));
        doctorLists.add(new DoctorListDto(5,"Dr. Anand Kumar","Principal Director Cardiac Anaesthesia | FMRI Gurgaon",List.of("Cardiac Sciences","Adult CTVS (Cardiothoracic and Vascular Surgery)"),"21 Years",2500));
        doctorLists.add(new DoctorListDto(6,"Dr. Ankur BAHL","Principal Director Medical Oncology | FMRI Gurgaon",List.of("Oncology ","Medical Oncology"),"20 years",1800));
        doctorLists.add(new DoctorListDto(7,"Dr. JISHA KUTTAN PILLAI","Consultant Dermatology | Fortis Mulund",List.of("Dermatology "),"16 years",1300));
        doctorLists.add(new DoctorListDto(8,"Dr. Pallab Chatterjee","Consultant Paediatric Pulmonology | Fortis Anandapur",List.of("Paediatrics ","Paediatric Pulmonology"),"18 years",1200));
        doctorLists.add(new DoctorListDto(9,"Dr. Pallab Kumar Bose","Consultant Cardiology | Fortis Anandapur",List.of("Cardiac Sciences","Interventional Cardiology"),"10 years",800));
        doctorLists.add(new DoctorListDto(10,"Dr. Pallavi Gautam","Consultant Dental Science | Fortis Jalandhar",List.of("Dental Science "),"15 years",300));
        doctorLists.add(new DoctorListDto(11,"Dr. Nitin Jha","Director General Surgery | Fortis Noida",List.of("General Surgery "," General and Laparoscopic Surgery","Robotic Surgery"),"20 years",1400));
        doctorLists.add(new DoctorListDto(12,"Dr. Ravi Shekhar Jha","Director & Unit Head Pulmonology | Fortis Faridabad",List.of("Pulmonology "),"22 years",700));
        doctorLists.add(new DoctorListDto(13,"Dr. Nishi Nath Jha","Principal Consultant Internal Medicine | Fortis Shalimar Bagh",List.of("Internal Medicine "),"22 years",1000));
        doctorLists.add(new DoctorListDto(14,"Dr. Alka jha","Senior Consultant Endocrinology | Fortis C-Doc",List.of("Diabetology","Endocrinology "),"15 years",2000));
        doctorLists.add(new DoctorListDto(15,"Dr. Sarita Jha","Senior Consultant Obstetrics & Gynaecology | Fortis Faridabad",List.of("Obstetrics and Gynaecolog"),"8 years",800));

        System.out.println("Sorting based on id");
        System.out.println();
        Collections.sort(doctorLists);

        for (DoctorListDto doctorList : doctorLists){
            System.out.println(doctorList);
        }

        System.out.println();
        System.out.println("sorting based on name");
        System.out.println();

        Collections.sort(doctorLists,new DoctorNameComparator());

        for (DoctorListDto doctorListDto: doctorLists){
            System.out.println(doctorListDto);
        }
        System.out.println();
        System.out.println("Sorting based on designation...");
        System.out.println();

        Collections.sort(doctorLists,new DesignationComparator());
        for (DoctorListDto doctorListDto: doctorLists){
            System.out.println(doctorListDto);
        }

        System.out.println();
        System.out.println("Sorting based on experience...");
        System.out.println();

        Collections.sort(doctorLists,new ExperienceComparator());
        for (DoctorListDto doctorListDto: doctorLists){
            System.out.println(doctorListDto);
        }

        System.out.println();
        System.out.println("Sorting based on Fees...");
        System.out.println();

        Collections.sort(doctorLists,new FeesComparator());
        for (DoctorListDto doctorListDto: doctorLists){
            System.out.println(doctorListDto);
        }

        System.out.println();
        System.out.println("-----Netflix DTO----");

        List<NetflixDto> dtos = new ArrayList<>();

        dtos.add(new NetflixDto(1,"Om",4,"2 hours"));
        dtos.add(new NetflixDto(2,"Ramayana",4.5,"3 hours"));
        dtos.add(new NetflixDto(3,"Lambodhara 2.0",5,"2.5 hours"));

        System.out.println();
        System.out.println("Sorting based on Movie Name..");
        Collections.sort(dtos);
        for (NetflixDto dto : dtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on id..");

        Collections.sort(dtos,new NetflixIdComparator());
        for (NetflixDto dto : dtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on ratings..");

        Collections.sort(dtos,new NetflixRatingComparator());
        for (NetflixDto dto : dtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on duration..");

        Collections.sort(dtos, new NetflixDurationComparator());
        for (NetflixDto dto : dtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("-----Event DTO----");
        System.out.println();

        List<EventDto> events = new ArrayList<>();
        events.add(new EventDto(2, "Tech Summit", "Bengaluru"));
        events.add(new EventDto(1, "Music Fest", "Mysuru"));
        events.add(new EventDto(3, "Food Carnival", "Tumkur"));

        System.out.println("Sorting based on id..");
        Collections.sort(events);
        for (EventDto eventDto : events){
            System.out.println(eventDto);
        }

        System.out.println();
        System.out.println("Sorting based on Name..");
        Collections.sort(events, new EventNameComparator());
        for (EventDto eventDto : events){
            System.out.println(eventDto);
        }

        System.out.println();
        System.out.println("Sorting based on Location..");
        Collections.sort(events, new EventLocationComparator());
        for (EventDto eventDto : events){
            System.out.println(eventDto);
        }

        System.out.println();
        System.out.println("----Hostel Dto----");
        System.out.println();

        List<HostelDto> hostelDtos = new ArrayList<>();

        hostelDtos.add(new HostelDto(1,"bcwd","yashwanthpur",50));
        hostelDtos.add(new HostelDto(3,"cit","bhashyam",256));
        hostelDtos.add(new HostelDto(2,"tumkj","hebbal",20));

        System.out.println();
        System.out.println("Sorting based on address..");
        Collections.sort(hostelDtos);
        for (HostelDto dto : hostelDtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on id..");
        Collections.sort(hostelDtos,new HostelIdComparator());
        for (HostelDto dto : hostelDtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on name..");
        Collections.sort(hostelDtos, new HostelNameComparator());
        for (HostelDto dto : hostelDtos){
            System.out.println(dto);
        }

        System.out.println();
        System.out.println("Sorting based on number of students..");
        hostelDtos.sort(new HostelNumberOfStudentsComparator());
        for (HostelDto dto : hostelDtos){
            System.out.println(dto);
        }

        Stream doctorStream = doctorLists.stream();
        Function<DoctorListDto, String> function = (a) -> {
          return a.doctorName;
        };
       Stream<String> doctorNames = doctorStream.map(function);
       List list = doctorNames.collect(Collectors.toList());
        System.out.println("List of doctors: "+list);

        //OR//

        List<String> list1 = doctorLists.stream().map(doctorListDto -> doctorListDto.doctorName).collect(Collectors.toList());
        System.out.println("List of doctors are: "+list1);
    }
}
