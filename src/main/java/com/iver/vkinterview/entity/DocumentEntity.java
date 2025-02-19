package com.iver.vkinterview.entity;

import com.iver.vkinterview.model.Document;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class DocumentEntity {
    @Id
    private Long id;

    public Document toModel(double score) {
        Document doc = new Document();
        doc.setId(id);
        doc.setScore(score);
        return doc;
    }
}
