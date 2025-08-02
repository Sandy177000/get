package com.example.getMeWebsite.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ContentDTO {
    
    private List<PartDTO> parts;
    private String role;

    public ContentDTO() {}

    public ContentDTO(String text) {
        this.parts = List.of(new PartDTO(text));
    }

    public List<PartDTO> getParts() {
        return parts;
    }

    public void setParts(List<PartDTO> parts) {
        this.parts = parts;
    }
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
