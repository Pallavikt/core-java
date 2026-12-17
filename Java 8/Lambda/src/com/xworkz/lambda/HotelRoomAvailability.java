package com.xworkz.lambda;

@FunctionalInterface
public interface HotelRoomAvailability {
    boolean checkRooms(int totalRooms, int bookedRooms);
}