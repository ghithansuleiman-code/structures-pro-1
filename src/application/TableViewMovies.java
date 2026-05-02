package application;

import java.util.ArrayList;
import java.util.Collections;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableViewMovies {
	private TableView<Movie> tableView = new TableView<>();
	
	public TableViewMovies() {
		
	}
	
	public TableViewMovies(MyList<Movie> movies) {
		ObservableList<Movie> data = FXCollections.observableArrayList();

	    for (int i = 0; i < movies.size(); i++) {
	        data.add(movies.get(i)); // get(i) يرجع Movie مباشرة
	    }

	    tableView.setItems(data);
	    
	    TableColumn movieIDColumn = new TableColumn("MovieID");
	    movieIDColumn.setMinWidth(100);
	    movieIDColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, String>("MovieID"));
	    
	    TableColumn titleColumn = new TableColumn("Title");
	    titleColumn.setMinWidth(100);
	    titleColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, String>("Title"));

	    TableColumn directorColumn = new TableColumn("Director");
	    directorColumn.setMinWidth(100);
	    directorColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, Integer>("Director"));

	    TableColumn genreColumn = new TableColumn("Genre");
	    genreColumn.setMinWidth(100);
	    genreColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, String>("Genre"));
	    
	    TableColumn releaseYearColumn = new TableColumn("ReleaseYear");
	    releaseYearColumn.setMinWidth(100);
	    releaseYearColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, String>("ReleaseYear"));
	    
	    TableColumn ratingColumn = new TableColumn("Rating");
	    ratingColumn.setMinWidth(100);
	    ratingColumn.setCellValueFactory(
	      new PropertyValueFactory<Movie, String>("Rating"));

	    tableView.getColumns().addAll(movieIDColumn, titleColumn, directorColumn, genreColumn, releaseYearColumn, ratingColumn);

	}

	public TableView<Movie> getTableView() {
		return tableView;
	}
	
	
    
}
