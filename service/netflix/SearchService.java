package service.netflix;

import java.util.ArrayList;
import java.util.Comparator;
import model.netflix.Content;

public class SearchService {

    public Content binarySearch(CatalogService catalog, String title) {

        ArrayList<Content> list = catalog.getCatalog();

        list.sort(Comparator.comparing(c -> c.title));

        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int cmp = list.get(mid).title.compareToIgnoreCase(title);

            if (cmp == 0)
                return list.get(mid);

            if (cmp < 0)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return null;
    }
}