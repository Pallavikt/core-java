package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.NetflixDto;

import java.util.Comparator;

public class NetflixRatingComparator implements Comparator<NetflixDto> {

    @Override
    public int compare(NetflixDto o1, NetflixDto o2) {
        return (int) (o1.getRatings() - o2.getRatings());
    }
}
