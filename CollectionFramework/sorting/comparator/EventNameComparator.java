package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.EventDto;

import java.util.Comparator;

public class EventNameComparator implements Comparator<EventDto> {
    @Override
    public int compare(EventDto o1, EventDto o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
