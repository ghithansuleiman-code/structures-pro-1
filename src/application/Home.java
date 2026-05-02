package application;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class Home {
	private BorderPane mainRight;
	
	public Home() {
		mainRight = new BorderPane();
		
		mainRight.setMinWidth(600);
		Label l = new Label("Home");
		l.setFont(new Font(0).font("new Roman", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 30));
		
		mainRight.setTop(l);;
		
	}

	public BorderPane getMainRight() {
		return mainRight;
	}
	
	
}
