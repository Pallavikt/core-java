package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.DoctorListDto;

import java.util.Comparator;

public class DoctorNameComparator implements Comparator<DoctorListDto> {


    @Override
    public int compare(DoctorListDto o1, DoctorListDto o2) {
        return o1.getDoctorName().compareTo(o2.getDoctorName());
    }
}
