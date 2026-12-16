package com.xworkz.collectionframework.sorting;

import lombok.*;

@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class NetflixDto implements Comparable<NetflixDto>{

    private int id;
    private String movieName;
    private double ratings;
    private String duration;

    @Override
    public int compareTo(NetflixDto o) {
        return this.movieName.compareTo(o.movieName);
    }
}

