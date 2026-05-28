package com.example.studentapi.dto; //PATCH
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentPatchDTO {

    private String fullName;
    private String email;
    private Double gpa;
}
