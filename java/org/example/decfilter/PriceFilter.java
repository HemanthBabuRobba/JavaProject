package org.example.decfilter;

import org.example.filter.Filter;
import org.example.model.Show;
import java.util.List;
import java.util.stream.Collectors;

public class PriceFilter implements Filter {
    private final double maxPrice;

    public PriceFilter(double maxPrice) {
        this.maxPrice = maxPrice;
    }

    @Override
    public List<Show> apply(List<Show> shows) {
        return shows.stream()
                .filter(show -> show.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
}
