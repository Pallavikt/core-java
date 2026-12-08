package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.NetflixDto;

import java.util.Comparator;

public class NetflixIdComparator implements Comparator<NetflixDto> {
    @Override
    public int compare(NetflixDto o1, NetflixDto o2) {
        return o1.getId() - o2.getId();
    }
}
