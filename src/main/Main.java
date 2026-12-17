package main;

import gui.guiMoebelhaueser.MoebelhausAnwendungssystem;
import gui.guiMoebelhaueser.MoebelhausControl;
import gui.guiWarenuebersicht.WarenuebersichtControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new MoebelhausControl(primaryStage);
		
		Stage fensterWarenuebersicht = new Stage();
		
		new WarenuebersichtControl(fensterWarenuebersicht);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
//Control

/*
Teststuff für Praktikum 4

test Objekterzeugung und excemption
Objekterzeugt, parameter überprüfen mti boolean supplier, exception überprüfen und wie man die wirft/erzeugt


*/