package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class MainApp extends Application {
	// DEFINE VARIABLES
	private static int numberOfMovies = 0;
	private static MyList<Movie> movies = new MyList<Movie>();
	private static TableViewMovies table;
	// define the panes
	private Stage stage;
	private Scene scene;
	private HBox mainPane;
	private SideButtons sideButtons;
	private Home home;
	private AddMovie addMovie;
	private DeleteOrSearch deleteOrSearch;
	private Statistics statistics;

	// user interface
	@Override
	public void start(Stage primaryStage) {

		primaryStage.setScene(new Scene(new Pane(), 722, 300));
		stage = primaryStage;
		stage.show();
		home();

	}

	// Home
	public void home() {
		mainPane = new HBox();
		mainPane.setSpacing(5);
		sideButtons = new SideButtons();
		home = new Home();

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), home.getMainRight());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movies"); // Set the window title
		stage.setScene(scene); // Place the scene in the window
		stage.show(); // Display the window

		// events
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());
	}

	// file chooser
	public String fileChooser() {
		try {
			return new FileChooser().showOpenDialog(stage).getName();
		} catch (NullPointerException ne) {
			return null;
		}
	}

	// method to write and read in the select file
	public static void readFromFile(String nameFile) {
		try {
			File f = new File(nameFile);
			int n = 0;
			try (Scanner output = new Scanner(f)) {
				while (output.hasNext()) {

					String[] strings = output.nextLine().split(",");
					if (n != 0) {
						movies.add(numberOfMovies, new Movie(strings[0], strings[1], strings[2], strings[3], strings[4],
								Double.parseDouble(strings[5])));
						numberOfMovies++;
					}
					n++;
				}
			} catch (FileNotFoundException fe) {
				try (PrintWriter input = new PrintWriter(f)) {
					input.println();
				} catch (FileNotFoundException fee) {
					fee.printStackTrace();
				}
			} catch (IndexOutOfBoundsException ie) {
				ie.printStackTrace();
			}
		} catch (NullPointerException ne) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	public static void writwToFile(String nameFile) {
		try {
			File f = new File(nameFile);
			int size = movies.size();
			try (PrintWriter input = new PrintWriter(f)) {
				input.println("MovieID, Title, Director, Genre, Release Year, Rating");
				for (int i = 0; i < size; i++) {
					input.println(movies.get(i).getMovieID() + "," + movies.get(i).getTitle() + ","
							+ movies.get(i).getDirector() + "," + movies.get(i).getGenre() + ","
							+ movies.get(i).getReleaseYear() + "," + movies.get(i).getRating());
				}

			} catch (FileNotFoundException fee) {
				fee.printStackTrace();
			}
		} catch (NullPointerException ne) {
			System.out.println("اذا بتعيدها بط*خك");
		}

	}

	// method to show window to insert a new employee
	public void addMovie() {
		mainPane = new HBox();
		mainPane.setSpacing(5);

		sideButtons = new SideButtons();
		home = new Home();
		addMovie = new AddMovie();

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), addMovie.getAddMovie());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movies"); // Set the window title
		stage.setScene(scene); // Place the scene in the window
		stage.show(); // Display the window

		// events
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());

		addMovie.getBtAddMovie().setOnAction(e -> {
			
			for (int i=0 ;i < movies.size() ;i++) {
				if(addMovie.getTfMovieID().getText().equals( movies.get(i).getMovieID())) {
					
				}
			}
			if (addMovie.getTfMovieID().getText() == "" || addMovie.getTfTitel().getText() == ""
					|| addMovie.getTfDirector().getText() == "" || addMovie.getTfGenre().getText() == ""
					|| addMovie.getTfReleaseYear().getText() == "" || addMovie.getTfRating().getText() == "") {

			} else {
				try {
					movies.add(numberOfMovies,
							new Movie(addMovie.getTfMovieID().getText(), addMovie.getTfTitel().getText(),
									addMovie.getTfDirector().getText(), addMovie.getTfGenre().getText(),
									addMovie.getTfReleaseYear().getText(),
									Double.parseDouble(addMovie.getTfRating().getText())));
					numberOfMovies++;
					addMovie.getTfMovieID().setText("");
					addMovie.getTfTitel().setText("");
					addMovie.getTfDirector().setText("");
					addMovie.getTfGenre().setText("");
					addMovie.getTfReleaseYear().setText("");
					addMovie.getTfRating().setText("");
					System.out.println("Done");
				} catch (NumberFormatException ne) {
					System.out.println("exception formate");
				}
			}
		});
	}

	// table view
	public void tableView() {
		mainPane = new HBox();
		mainPane.setSpacing(5);

		sideButtons = new SideButtons();
		home = new Home();
		table = new TableViewMovies(movies);

		home.getMainRight().setCenter(table.getTableView());

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), home.getMainRight());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movies"); // Set the window title
		stage.setScene(scene); // Place the scene in the window
		stage.show(); // Display the window
		home.getMainRight().minWidthProperty().bind(stage.widthProperty().subtract(120));

		// events
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());

	}

	public void delete() {
		mainPane = new HBox();
		mainPane.setSpacing(5);

		sideButtons = new SideButtons();
		home = new Home();
		deleteOrSearch = new DeleteOrSearch();

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), deleteOrSearch.getDeleteOrSearch());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movies"); // Set the window title
		stage.setScene(scene); // Place the scene in the window
		stage.show(); // Display the window

		// events
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());

		((Label) deleteOrSearch.getDeleteOrSearch().getChildren().get(0)).setText("Delete");
		deleteOrSearch.getBtDeleteOrSearch().setText("Delete");
		deleteOrSearch.getBtDeleteOrSearch().setOnAction(e -> {
			String ID = deleteOrSearch.getTfEnterID().getText();
			deleteOrSearch.getTfEnterID().clear();

			boolean bool = false;
			int size = movies.size();
			for (int i = 0; i < size; i++) {
				if (movies.get(i).getMovieID().equals(ID)) {
					bool = true;
					movies.remove(i);
					deleteOrSearch.getLbShow().setText("Done");
					numberOfMovies--;
					break;
				}
			}
			if (!bool)
				deleteOrSearch.getLbShow().setText("filed");

		});

	}

	// method to shoe window to search an movie
	public void search() {
		mainPane = new HBox();
		mainPane.setSpacing(5);

		sideButtons = new SideButtons();
		home = new Home();
		deleteOrSearch = new DeleteOrSearch();

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), deleteOrSearch.getDeleteOrSearch());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movie"); // Set the window title
		stage.setScene(scene); // Place the scene in the window
		stage.show(); // Display the window

		// events
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());

		((Label) deleteOrSearch.getDeleteOrSearch().getChildren().get(0)).setText("Search");
		deleteOrSearch.getBtDeleteOrSearch().setText("Search");
		deleteOrSearch.getLbEnterID().setText("Enter Movie ID or Title");
		deleteOrSearch.getBtDeleteOrSearch().setOnAction(e -> {
			String IDORTitel = deleteOrSearch.getTfEnterID().getText();
			deleteOrSearch.getTfEnterID().clear();

			boolean bool = false;
			int size = movies.size();
			for (int i = 0; i < size; i++) {
				if (movies.get(i).getMovieID().equals(IDORTitel) || movies.get(i).getTitle().equals(IDORTitel)) {
					bool = true;
					deleteOrSearch.getLbShow().setText(movies.get(i).getTitle().toString());

					break;
				}
			}
			if (!bool)
				deleteOrSearch.getLbShow().setText("filed");

		});

	}

	// movie gropes
	public void statistics() {
		mainPane = new HBox();
		mainPane.setSpacing(5);

		sideButtons = new SideButtons();
		statistics = new Statistics();

		mainPane.getChildren().addAll(sideButtons.getMainLeft(), statistics.getDNOEGBAGD());

		scene = new Scene(mainPane, stage.getWidth() - 16, stage.getHeight() - 39);
		stage.setTitle("Movie");
		stage.setScene(scene);
		stage.show();

		// main buttons
		sideButtons.getBtHome().setOnAction(e -> home());
		sideButtons.getBtFileChooser().setOnAction(e -> readFromFile(fileChooser()));
		sideButtons.getBtSaveFile().setOnAction(e -> writwToFile(fileChooser()));
		sideButtons.getBtTable().setOnAction(e -> tableView());
		sideButtons.getBtAddMoviet().setOnAction(e -> addMovie());
		sideButtons.getBtDelete().setOnAction(e -> delete());
		sideButtons.getBtSearch().setOnAction(e -> search());
		sideButtons.getBtStatistics().setOnAction(e -> statistics());

		// Action button
		statistics.getBtDisplayNumbers().setOnAction(e -> {
			String sel = statistics.getCboSelect().getSelectionModel().getSelectedItem();
			if (sel == null) {
				statistics.getMain().setText("Please select a category first!");
				return;
			}

			sel = sel.toLowerCase().trim();
			StringBuilder result = new StringBuilder();

			if (movies == null || movies.size() == 0) {
				statistics.getMain().setText("No movies available!");
				return;
			}

			// Normal categories
			if (sel.equals("genre") || sel.equals("director") || sel.equals("year")) {

				MyList<String> keys = new MyList<>();

				for (int i = 0; i < movies.size(); i++) {
					Movie m = movies.get(i);
					String key = sel.equals("genre") ? m.getGenre()
							: sel.equals("director") ? m.getDirector() : m.getReleaseYear();

					if (key == null || key.isEmpty())
						key = "Unknown";

					// Add key if not found
					boolean exists = false;
					for (int j = 0; j < keys.size(); j++) {
						if (keys.get(j).equals(key)) {
							exists = true;
							break;
						}
					}
					if (!exists)
						keys.add(key);
				}

				// Print each group
				for (int i = 0; i < keys.size(); i++) {
					String key = keys.get(i);
					result.append(key).append(":\n");
					for (int j = 0; j < movies.size(); j++) {
						Movie m = movies.get(j);
						String k = sel.equals("genre") ? m.getGenre()
								: sel.equals("director") ? m.getDirector() : m.getReleaseYear();
						if (k == null || k.isEmpty())
							k = "Unknown";
						if (k.equals(key))
							result.append(" - ").append(m.getTitle()).append("\n");
					}
					result.append("\n");
				}
			}

			// Max/Min Year
			else if (sel.equals("max year") || sel.equals("min year")) {

				MyList<String> years = new MyList<>();
				MyList<Integer> counts = new MyList<>();

				for (int i = 0; i < movies.size(); i++) {
					String year = movies.get(i).getReleaseYear();
					if (year == null || year.isEmpty())
						year = "Unknown";

					boolean found = false;
					for (int j = 0; j < years.size(); j++) {
						if (years.get(j).equals(year)) {
							counts.set(j, counts.get(j) + 1);
							found = true;
							break;
						}
					}
					if (!found) {
						years.add(year);
						counts.add(1);
					}
				}

				int bestCount = sel.startsWith("max") ? Integer.MIN_VALUE : Integer.MAX_VALUE;
				String bestYear = null;

				for (int i = 0; i < years.size(); i++) {
					int count = counts.get(i);
					if (sel.startsWith("max") && count > bestCount) {
						bestCount = count;
						bestYear = years.get(i);
					} else if (sel.startsWith("min") && count < bestCount) {
						bestCount = count;
						bestYear = years.get(i);
					}
				}

				if (bestYear == null)
					result.append("No valid years found!");
				else {
					result.append((sel.startsWith("max") ? "Most movies in " : "Fewest movies in ")).append(bestYear)
							.append(" (").append(bestCount).append(" movies):\n");

					for (int i = 0; i < movies.size(); i++) {
						if (movies.get(i).getReleaseYear().equals(bestYear))
							result.append(" - ").append(movies.get(i).getTitle()).append("\n");
					}
				}
			}

			// Max/Min Director
			else if (sel.equals("max director") || sel.equals("min director")) {

				MyList<String> directors = new MyList<>();
				MyList<Integer> counts = new MyList<>();

				for (int i = 0; i < movies.size(); i++) {
					String dir = movies.get(i).getDirector();
					if (dir == null || dir.isEmpty())
						dir = "Unknown";

					boolean found = false;
					for (int j = 0; j < directors.size(); j++) {
						if (directors.get(j).equals(dir)) {
							counts.set(j, counts.get(j) + 1);
							found = true;
							break;
						}
					}
					if (!found) {
						directors.add(dir);
						counts.add(1);
					}
				}

				int bestCount = sel.startsWith("max") ? Integer.MIN_VALUE : Integer.MAX_VALUE;
				String bestDir = null;

				for (int i = 0; i < directors.size(); i++) {
					int count = counts.get(i);
					if (sel.startsWith("max") && count > bestCount) {
						bestCount = count;
						bestDir = directors.get(i);
					} else if (sel.startsWith("min") && count < bestCount) {
						bestCount = count;
						bestDir = directors.get(i);
					}
				}

				if (bestDir == null)
					result.append("No valid directors found!");
				else {
					result.append((sel.startsWith("max") ? "Most movies by " : "Fewest movies by ")).append(bestDir)
							.append(" (").append(bestCount).append(" movies):\n");

					for (int i = 0; i < movies.size(); i++) {
						if (movies.get(i).getDirector().equals(bestDir))
							result.append(" - ").append(movies.get(i).getTitle()).append("\n");
					}
				}
			}

			// Invalid Option
			else {
				statistics.getMain().setText("Unknown category: " + sel);
				return;
			}

			statistics.getMain().setText(result.toString());
		});
	}

	

	// launch the user interface
	public static void main(String[] args) {
		launch(args);
	}

}
