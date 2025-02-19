package com.iver.vkinterview.service;

import com.iver.vkinterview.entity.DocumentEntity;
import com.iver.vkinterview.model.Document;
import com.iver.vkinterview.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@Service
@RequiredArgsConstructor
public class RecommenderServiceImpl implements RecommenderService<Document, com.iver.vkinterview.model.User> {

    @Setter
    private DocumentRepository documentRepository;
    private final Scorer scorer;

    @Override
    public List<Document> getTop(com.iver.vkinterview.model.User user, int limit) {
        PriorityQueue<Document> queue = new PriorityQueue<>((o1, o2) -> {
            if (o1.getScore() == o2.getScore()) return 0;
            return o1.getScore() > o2.getScore() ? 1 : -1;
        });

        for (DocumentEntity documentEntity : documentRepository.findAll()) {
            if (queue.size() > limit) {
                queue.remove(queue.peek());
            }
            queue.add(documentEntity.toModel(scorer.getScore(documentEntity, user)));
        }

        List<Document> result = new ArrayList<>(queue.size());
        int max = queue.size();

        for (int i = 0; i < max; i++) {
            result.add(queue.poll());
        }

        result.sort((o1, o2) -> {
            if (o1.getScore() == o2.getScore()) return 0;
            return o1.getScore() > o2.getScore() ? -1 : 1;
        });

        return result;
    }

    @Override
    public void addDocument(Document document) {
        documentRepository.save(document.toEntity());
    }
}
