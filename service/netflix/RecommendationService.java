package service.netflix;

import java.util.PriorityQueue;
import model.netflix.Content;

public class RecommendationService {

    private PriorityQueue<Content> pq =
            new PriorityQueue<>((a,b)->Double.compare(b.rating,a.rating));

    public void load(CatalogService catalog) {

        pq.clear();
        pq.addAll(catalog.getCatalog());
    }

    public void recommend(int k) {

        PriorityQueue<Content> temp = new PriorityQueue<>(pq);

        System.out.println("\n===== TOP RECOMMENDATIONS =====");

        for(int i=0;i<k && !temp.isEmpty();i++){

            Content c = temp.poll();
            System.out.println(c.title+" ★ "+c.rating);
        }

        System.out.println("===============================\n");
    }
}