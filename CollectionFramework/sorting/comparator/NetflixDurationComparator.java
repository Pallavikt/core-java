package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.NetflixDto;

import java.util.Comparator;

public class NetflixDurationComparator implements Comparator<NetflixDto> {
    @Override
    public int compare(NetflixDto o1, NetflixDto o2) {
        return o1.getDuration().compareTo(o2.getDuration());
    }
}
