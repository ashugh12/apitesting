package com.example.demo.dto;

import java.util.List;

public class UpdateRequestDTO {
    private Long id;
    private List <UpdateFieldDTO> updates;

    public UpdateRequestDTO(){

    }

    public UpdateRequestDTO(Long id, List<UpdateFieldDTO> updates) {
        this.id = id;
        this.updates = updates;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public List<UpdateFieldDTO> getUpdates() {
        return updates;
    }

    public void setUpdates(List<UpdateFieldDTO> updates) {
        this.updates = updates;
    }
}
