package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class DeleteOrSearch {
	//define variables
	private VBox deleteOrSearch;
	private Label lbEnterID;
	private TextField tfEnterID;
	private Button btDeleteOrSearch;
	private Label lbShow;
	
	//constructors
	public DeleteOrSearch() {
		this.setDeleteOrSearch(new VBox(4));
		this.setLbEnterID(new Label("Enter Movie ID"));
		this.setTfEnterID(new TextField());
		this.setLbShow(new Label(""));
		
		HBox m = new HBox(4);
		m.getChildren().addAll(lbEnterID, tfEnterID);
		
		Label l = new Label("");
		l.setFont(new Font(0).font("new Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 30));
		
		btDeleteOrSearch = new Button("");
		
		lbShow.setFont(new Font(0).font("new Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 18));
		
		deleteOrSearch.getChildren().addAll(l, m, lbShow, btDeleteOrSearch);
		deleteOrSearch.setAlignment(Pos.TOP_CENTER);
		
	}

	
	/**
	 * @return the delete
	 */
	public VBox getDeleteOrSearch() {
		return deleteOrSearch;
	}

	/**
	 * @param delete the delete to set
	 */
	public void setDeleteOrSearch(VBox delete) {
		this.deleteOrSearch = delete;
	}

	/**
	 * @return the lbEnterID
	 */
	public Label getLbEnterID() {
		return lbEnterID;
	}

	/**
	 * @param lbEnterID the lbEnterID to set
	 */
	public void setLbEnterID(Label lbEnterID) {
		this.lbEnterID = lbEnterID;
	}

	/**
	 * @return the tfEnterID
	 */
	public TextField getTfEnterID() {
		return tfEnterID;
	}

	/**
	 * @param tfEnterID the tfEnterID to set
	 */
	public void setTfEnterID(TextField tfEnterID) {
		this.tfEnterID = tfEnterID;
	}
	
	public Button getBtDeleteOrSearch() {
		return btDeleteOrSearch;
	}


	public void setBtDeleteOrSearch(Button btDelete) {
		this.btDeleteOrSearch = btDelete;
	}


	/**
	 * @return the lbShow
	 */
	public Label getLbShow() {
		return lbShow;
	}


	/**
	 * @param lbShow the lbShow to set
	 */
	public void setLbShow(Label lbShow) {
		this.lbShow = lbShow;
	}

	

}
