package com.example.getMeWebsite.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatRequestDTO {

    private List<ContentDTO> contents;

    public ChatRequestDTO() {}

    public ChatRequestDTO(String topic) {
        this.contents = List.of(new ContentDTO(topic));
    }

    public List<ContentDTO> getContents() {
        return contents;
    }

    public void setContents(List<ContentDTO> contents) {
        this.contents = contents;
    }
}
