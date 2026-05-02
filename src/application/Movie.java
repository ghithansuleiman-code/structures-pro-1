package application;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

public class Movie {
	
	//define variables
	private SimpleStringProperty movieID;
	private SimpleStringProperty title;
	private SimpleStringProperty director;
	private SimpleStringProperty genre;
	private SimpleStringProperty releaseYear;
	private SimpleDoubleProperty rating;
	
	
	// Constructors
	public Movie() {
		
	}


	public Movie(String movieID, String title, String director,
			String genre, String releaseYear, double rating) {
		
		this.setMovieID(new SimpleStringProperty(movieID));
		this.setTitle(new SimpleStringProperty(title));
		this.setDirector(new SimpleStringProperty(director));
		this.setGenre(new SimpleStringProperty(genre));
		this.setReleaseYear(new SimpleStringProperty(releaseYear));
		this.setRating(new SimpleDoubleProperty(rating));
	}

	
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.movieID+","+this.title+","+this.getDirector()+","+this.genre+","+this.releaseYear+","+this.rating;
	}
	
	//getters and sitters for data fields
	public String getMovieID() {
		return movieID.getValue();
	}
	
	
	public void setMovieID(SimpleStringProperty movieID) {
		this.movieID = movieID;
	}


	public String getTitle() {
		return title.getValue();
	}


	public void setTitle(SimpleStringProperty title) {
		this.title = title;
	}


	public String getDirector() {
		return director.getValue();
	}


	public void setDirector(SimpleStringProperty director) {
		this.director = director;
	}


	public String getGenre() {
		return genre.getValue();
	}


	public void setGenre(SimpleStringProperty genre) {
		this.genre = genre;
	}


	public String getReleaseYear() {
		return releaseYear.getValue();
	}


	public void setReleaseYear(SimpleStringProperty releaseYear) {
		this.releaseYear = releaseYear;
	}


	public double getRating() {
		return rating.getValue();
	}


	public void setRating(SimpleDoubleProperty rating) {
		this.rating = rating;
	}
	
	
	
	
	
	
}
