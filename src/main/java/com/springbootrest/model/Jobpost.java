package com.springbootrest.model;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class Jobpost {
    private Long id;
    private String title;
    private String jd;
    private String location;

}
