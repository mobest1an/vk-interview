package com.iver.vkinterview.recommender;

import com.iver.vkinterview.entity.DocumentEntity;
import com.iver.vkinterview.model.Document;
import com.iver.vkinterview.model.User;
import com.iver.vkinterview.repository.DocumentRepository;
import com.iver.vkinterview.service.RecommenderServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;

public class RecommenderServiceTests {

    private List<DocumentEntity> getDocuments() {
        DocumentEntity documentEntity1 = new DocumentEntity();
        documentEntity1.setId(123L);
        DocumentEntity documentEntity2 = new DocumentEntity();
        documentEntity2.setId(321L);
        DocumentEntity documentEntity3 = new DocumentEntity();
        documentEntity3.setId(3333L);

        return Arrays.asList(documentEntity1, documentEntity2, documentEntity3);
    }

    @Test
    public void testTop() {
        RecommenderServiceImpl recommenderService = new RecommenderServiceImpl(new ScorerImpl());

        DocumentRepository documentRepository = Mockito.mock(DocumentRepository.class);
        when(documentRepository.findAll()).then(invocation -> getDocuments());

        recommenderService.setDocumentRepository(documentRepository);
        var result = recommenderService.getTop(new User(), 10);

        var document1 = new Document();
        document1.setId(3333L);
        document1.setScore(3.2);

        var document2 = new Document();
        document2.setId(321L);
        document2.setScore(2.2);

        var document3 = new Document();
        document3.setId(123L);
        document3.setScore(1.2);

        List<Document> documents = Arrays.asList(document1, document2, document3);

        Assertions.assertIterableEquals(documents, result);
    }
}
