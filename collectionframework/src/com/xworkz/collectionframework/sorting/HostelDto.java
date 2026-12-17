package com.xworkz.collectionframework.sorting;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@ToString
@Getter
@AllArgsConstructor

public class HostelDto implements Comparable<HostelDto>{

    private int id;
    private String name;
    private String address;
    private int noOfStudents;

    @Override
    public int compareTo(HostelDto o) {
        return this.address.compareTo(o.address);
    }
}
