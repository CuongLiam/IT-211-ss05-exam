package com.example.studentapi.dto; //POST và PUT

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDTO {
    private String fullName;

    private String email;

    private Double gpa;

}
