package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.DoctorListDto;

import java.util.Comparator;

public class FeesComparator implements Comparator<DoctorListDto> {

    @Override
    public int compare(DoctorListDto o1, DoctorListDto o2) {
        return o2.fees-o1.getFees();
    }
}
