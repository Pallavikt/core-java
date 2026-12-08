package com.xworkz.collectionframework.sorting.comparator;

import com.xworkz.collectionframework.sorting.EventDto;

import java.util.Comparator;

public class EventLocationComparator implements Comparator<EventDto> {
    @Override
    public int compare(EventDto o1, EventDto o2) {
        return o1.getLocation().compareTo(o2.getLocation());
    }
}
