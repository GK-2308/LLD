package DesignBookMyShow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DesignBookMyShow.Enums.City;

public class MovieController {
    Map<City, List<Movie>> cityVsMovies;
    List<Movie> allMovies;

    MovieController() {
        cityVsMovies = new HashMap<>();
        allMovies = new ArrayList<>();
    }

    void addMovie(Movie movie, City city) {
        allMovies.add(movie);
        List<Movie> movies = cityVsMovies.getOrDefault(city, new ArrayList<>());
        movies.add(movie);
        cityVsMovies.put(city, movies);
    }

    List<Movie> getMoviesByCity(City city) {
        return cityVsMovies.get(city);
    }

    // REMOVE movie from a particular city, make use of cityVsMovies map

    // UPDATE movie of a particular city, make use of cityVsMovies map

    // CRUD operation based on Movie ID, make use of allMovies list

}
