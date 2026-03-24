package com.studentquerymanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class QueryCreateRequest {

    @NotBlank
    @Size(min = 3, max = 50)
    private String studentName;

    @NotBlank
    @Size(min = 10, max = 500)
    private String question;

    @NotBlank
    private String category;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
