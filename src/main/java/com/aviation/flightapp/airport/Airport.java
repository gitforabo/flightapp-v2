package com.aviation.flightapp.airport;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Airport {
    private Long id;
    private String code; 
    private String name; 
    private String city; 
}
