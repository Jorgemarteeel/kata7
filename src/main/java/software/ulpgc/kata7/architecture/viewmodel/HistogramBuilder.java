package software.ulpgc.kata7.architecture.viewmodel;

import software.ulpgc.kata7.architecture.model.Movie;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class HistogramBuilder {
    private final Map<String, String> labels;
    private final Stream<Movie> movies;

    private HistogramBuilder(Stream<Movie> movies) {
        this.labels = new HashMap<>();
        this.movies = movies.filter(m -> m.year() >= 1900).filter(m -> m.year() <= 2000);
    }

    public static HistogramBuilder with(Stream<Movie> movies) {
        if (movies == null) {throw new IllegalArgumentException("movies cannot be null");}
        return new HistogramBuilder(movies);
    }

    public HistogramBuilder title(String label) {
        this.labels.put("title", label);
        return this;
    }

    public HistogramBuilder x(String label) {
        this.labels.put("x", label);
        return this;
    }

    public HistogramBuilder y(String label) {
        this.labels.put("y", label);
        return this;
    }

    public HistogramBuilder legend(String label) {
        this.labels.put("legend", label);
        return this;
    }

    public Histogram use(Function<Movie, Integer> binarize) {
        Histogram histogram = new Histogram(labels);
        movies.map(binarize).forEach(histogram::add);
        return histogram;
    }
}
