package com.xworkz.collectionframework.sorting;

import lombok.*;

import java.util.Date;
@Getter
@ToString
@AllArgsConstructor
@Setter
@NoArgsConstructor

public class EventDto implements Comparable<EventDto>{

    private int id;
    private String name;
    private String location;

    @Override
    public int compareTo(EventDto o) {
        return this.id - o.id;
    }
}
