package com.iver.vkinterview.model;

import com.iver.vkinterview.entity.DocumentEntity;
import lombok.Builder;
import lombok.Data;

@Data
public class Document {

    private long id;
    private double score;

    public DocumentEntity toEntity() {
        DocumentEntity documentEntity = new DocumentEntity();
        documentEntity.setId(id);
        return documentEntity;
    }
}
