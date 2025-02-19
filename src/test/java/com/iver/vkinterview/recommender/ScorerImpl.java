package com.iver.vkinterview.recommender;

import com.iver.vkinterview.service.Scorer;
import org.springframework.stereotype.Service;

@Service
public class ScorerImpl implements Scorer {

    private double score = 0.2;

    @Override
    public double getScore(Object doc, Object o) {
        score += 1;
        return score;
    }
}
