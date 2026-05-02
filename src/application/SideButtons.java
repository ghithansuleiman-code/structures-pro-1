package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class SideButtons {
	//define nodes
		private VBox mainLeft;
		private Button btFileChooser;
		private Button btSaveFile;
		private Button btAddMovie;
		private Button btDelete;
		private Button btSearch;
		private Button btStatistics;
		private Button btTable;
		private Button btHome;
		
		//constructors
		public SideButtons() {
			mainLeft = new VBox();
			mainLeft.setAlignment(Pos.CENTER);
			mainLeft.setSpacing(4);
			
			btFileChooser = new Button("File Chooser");
			btFileChooser.setMinSize(120, 25);
			
			btSaveFile = new Button("Save File");
			btSaveFile.setMinSize(120, 25);
			
			btAddMovie = new Button("Add Movie");
			btAddMovie.setMinSize(120, 25);
			
			btDelete = new Button("Delete");
			btDelete.setMinSize(120, 25);
			
			btSearch = new Button("Search");
			btSearch.setMinSize(120, 25);
			
			btStatistics = new Button("Statistics");
			btStatistics.setMinSize(120, 25);
			
			btTable = new Button("Table");
			btTable.setMinSize(120, 25);
			
			btHome = new Button("Home");
			btHome.setMinSize(120, 25);
			
			mainLeft.getChildren().addAll(btFileChooser, btSaveFile, btAddMovie, btDelete, btSearch, btStatistics, btTable, btHome);
			
		}

		//getters
		public VBox getMainLeft() {
			return mainLeft;
		}

		public Button getBtFileChooser() {
			return btFileChooser;
		}

		public Button getBtSaveFile() {
			return btSaveFile;
		}

		public Button getBtAddMoviet() {
			return btAddMovie;
		}

		public Button getBtDelete() {
			return btDelete;
		}

		public Button getBtSearch() {
			return btSearch;
		}

		public Button getBtStatistics() {
			return btStatistics;
		}

		public Button getBtTable() {
			return btTable;
		}

		public Button getBtHome() {
			return btHome;
		}

}
