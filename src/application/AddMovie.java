package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AddMovie {
	//define variables
		private Button btAddMovie;
		
		private VBox addMovie;
		private HBox movieID;
		private TextField tfMovieID;
		private HBox title;
		private TextField tfTitle;
		private HBox director;
		private TextField tfDirector;
		private HBox genre;
		private TextField tfGenre;
		private HBox releaseYear;
		private TextField tfReleaseYear;
		private HBox rating;
		private TextField tfRating;
		
		//constructors
		public AddMovie() {
			addMovie = new VBox();
			addMovie.setAlignment(Pos.CENTER);
			addMovie.setStyle("-fx-background-color:White");
			addMovie.setSpacing(5);
			
			btAddMovie = new Button("AddMovie");
			
			movieID = new HBox();
			movieID.setAlignment(Pos.CENTER);
			tfMovieID = new TextField();
			movieID.getChildren().addAll(new Label("Enter movie ID"), tfMovieID);
			((Label)movieID.getChildren().get(0)).setMinWidth(130);
			
			title = new HBox();
			title.setAlignment(Pos.CENTER);
			tfTitle = new TextField();
			title.getChildren().addAll(new Label("Enter movie titel"), tfTitle);
			((Label)title.getChildren().get(0)).setMinWidth(130);
			
			director = new HBox();
			director.setAlignment(Pos.CENTER);
			tfDirector = new TextField();
			director.getChildren().addAll(new Label("Enter movie director"), tfDirector);
			((Label)director.getChildren().get(0)).setMinWidth(130);
			
			genre = new HBox();
			genre.setAlignment(Pos.CENTER);
			tfGenre = new TextField();
			genre.getChildren().addAll(new Label("Enter Genre"), tfGenre);
			((Label)genre.getChildren().get(0)).setMinWidth(130);
			
			releaseYear = new HBox();
			releaseYear.setAlignment(Pos.CENTER);
			tfReleaseYear = new TextField();
			releaseYear.getChildren().addAll(new Label("Enter release year"), tfReleaseYear);
			((Label)releaseYear.getChildren().get(0)).setMinWidth(130);
			
			
			rating = new HBox();
			rating.setAlignment(Pos.CENTER);
			tfRating = new TextField();
			rating.getChildren().addAll(new Label("Enter rating (1-5 stars)"), tfRating);
			((Label)rating.getChildren().get(0)).setMinWidth(130);
			
			addMovie.getChildren().addAll(movieID, title, director, genre, releaseYear, rating, btAddMovie);
			
			
		}
		
		public Button getBtAddMovie() {
			return btAddMovie;
		}
		
		public VBox getAddMovie() {
			return addMovie;
		}

		/**
		 * @return the tfEmployeeID
		 */
		public TextField getTfMovieID() {
			return tfMovieID;
		}

		/**
		 * @param tfEmployeeID the tfEmployeeID to set
		 */
		public void setTfMovieID(TextField tfMovieID) {
			this.tfMovieID = tfMovieID;
		}

		/**
		 * @return the tfName
		 */
		public TextField getTfTitel() {
			return tfTitle;
		}

		/**
		 * @param tfName the tfName to set
		 */
		public void setTfTitel(TextField tfTitel) {
			this.tfTitle = tfTitel;
		}

		/**
		 * @return the tfAge
		 */
		public TextField getTfGenre() {
			return tfGenre;
		}

		/**
		 * @param tfAge the tfAge to set
		 */
		public void setTfGenre(TextField tfGenre) {
			this.tfGenre = tfGenre;
		}

		/**
		 * @return the tfDepartment
		 */
		public TextField getTfReleaseYear() {
			return tfReleaseYear;
		}

		/**
		 * @param tfDepartment the tfDepartment to set
		 */
		public void setTfReleaseYear(TextField tfReleaseYear) {
			this.tfReleaseYear = tfReleaseYear;
		}

		/**
		 * @return the tfGender
		 */
		public TextField getTfRating() {
			return tfRating;
		}

		/**
		 * @param tfGender the tfGender to set
		 */
		public void setTfRating(TextField tfRating) {
			this.tfRating = tfRating;
		}

		public TextField getTfDirector() {
			return tfDirector;
		}

		public void setTfDirector(TextField tfDirector) {
			this.tfDirector = tfDirector;
		}

		public HBox getDirector() {
			return director;
		}

		public void setDirector(HBox director) {
			this.director = director;
		}
}
