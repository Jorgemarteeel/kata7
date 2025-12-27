package software.ulpgc.kata7.application;

import io.javalin.http.Context;
import software.ulpgc.kata7.architecture.controller.Command;
import software.ulpgc.kata7.architecture.io.Store;
import software.ulpgc.kata7.architecture.model.Movie;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GetMoviesCommand implements Command {
    private final Context context;
    private final Store store;
    public GetMoviesCommand(Context context, Store store) {
        this.context = context;
        this.store = store;
    }

    @Override
    public void execute() {
        int year = Integer.parseInt(context.pathParam("year"));
        String limitStr = context.queryParam("limit");
        int limit = limitStr == null ? 10 : Integer.parseInt(limitStr);

        Stream<Movie> movieStream = store.movies();
        List<Movie> movies = movieStream
                .filter(movie -> movie.year() == year)
                .limit(limit)
                .collect(Collectors.toList());
        context.json(movies);
    }
}
