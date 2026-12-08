package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.HostelDto;

import java.util.Comparator;

public class HostelIdComparator implements Comparator<HostelDto> {
    @Override
    public int compare(HostelDto o1, HostelDto o2) {
        return o1.getId() - o2.getId();
    }
}
