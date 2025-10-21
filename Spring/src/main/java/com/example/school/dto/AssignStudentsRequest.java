package com.example.school.dto;

import java.util.List;

public class AssignStudentsRequest {
    private java.util.List<Long> studentIds;

    public List<Long> getStudentIds() { return studentIds; }
    public void setStudentIds(List<Long> studentIds) { this.studentIds = studentIds; }
}
