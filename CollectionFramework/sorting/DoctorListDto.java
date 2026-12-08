package com.xworkz.collectionframework.sorting;

import lombok.*;

import java.util.List;
@Setter
@Getter
@ToString
@EqualsAndHashCode
@AllArgsConstructor

public class DoctorListDto implements Comparable<DoctorListDto>{
    public int doctorId;
    public String doctorName;
    public String designation;
    public List<String> specialization;
    public String experience;
    public int fees;

    @Override
    public int compareTo(DoctorListDto o) {
        return this.doctorId - o.doctorId;
    }
}

// List.of --> immutable