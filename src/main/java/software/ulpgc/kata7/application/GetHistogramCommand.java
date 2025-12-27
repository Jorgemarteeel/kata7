package software.ulpgc.kata7.application;

import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.kata7.architecture.controller.Command;
import software.ulpgc.kata7.architecture.io.Store;
import software.ulpgc.kata7.architecture.model.Movie;
import software.ulpgc.kata7.architecture.viewmodel.Histogram;
import software.ulpgc.kata7.architecture.viewmodel.HistogramBuilder;

import java.util.HashMap;
import java.util.Map;

public class GetHistogramCommand implements Command {
    private final Context context;
    private final Store store;
    public GetHistogramCommand(@NotNull Context context, Store store) {
        this.context = context;
        this.store = store;
    }

    @Override
    public void execute() {
        String attribute = context.queryParam("attribute");
        Histogram histogram;
        if ("duration".equals(attribute)) {
            histogram = HistogramBuilder.with(store.movies())
                    .title("movies per duration")
                    .use(Movie::duration);
        } else{
            histogram = HistogramBuilder.with(store.movies())
                    .title("movies per year")
                    .use(Movie::year);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("title", histogram.title());
        Map<Integer, Integer> data = new HashMap<>();
        for (Integer key : histogram) data.put(key, histogram.count(key));
        response.put("data", data);
        context.json(response);
    }
}
