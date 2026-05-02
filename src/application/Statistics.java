package application;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Statistics {
	private VBox DNOEGBAGD;
	private ComboBox<String> cboSelect;
	private ObservableList<String> groubs;
	private ObservableList<String> releaseYear;
	private Label main;
	private Button btDisplayNumbers;
	
	public Statistics() {
		DNOEGBAGD = new VBox(4);
		DNOEGBAGD.setAlignment(Pos.CENTER);
		
		groubs = FXCollections.observableArrayList("genre", "director", "year", "max year","min year", "max director", "min director");
		setReleaseYear(FXCollections.observableArrayList());
		cboSelect = new ComboBox<String>();
		cboSelect.getItems().addAll(groubs);
		
		main = new Label("");
		main.setStyle("-fx-background-color:White;-fx-text-fill:Black;");

		
		btDisplayNumbers = new Button("Display numbers of movies grouped");
		
		DNOEGBAGD.getChildren().addAll(cboSelect, main, btDisplayNumbers);
	}

	/**
	 * @return the dNOEGBAGD
	 */
	public VBox getDNOEGBAGD() {
		return DNOEGBAGD;
	}

	/**
	 * @param dNOEGBAGD the dNOEGBAGD to set
	 */
	public void setDNOEGBAGD(VBox dNOEGBAGD) {
		DNOEGBAGD = dNOEGBAGD;
	}

	public ComboBox<String> getCboSelect() {
		return cboSelect;
	}

	public Label getMain() {
		return main;
	}

	/**
	 * @return the btDisplayNumbers
	 */
	public Button getBtDisplayNumbers() {
		return btDisplayNumbers;
	}

	/**
	 * @param btDisplayNumbers the btDisplayNumbers to set
	 */
	public void setBtDisplayNumbers(Button btDisplayNumbers) {
		this.btDisplayNumbers = btDisplayNumbers;
	}

	/**
	 * @return the departments
	 */
	public ObservableList<String> getReleaseYear() {
		return releaseYear;
	}

	/**
	 * @param departments the departments to set
	 */
	public void setReleaseYear(ObservableList<String> rating) {
		this.releaseYear = rating;
	}
	
}
