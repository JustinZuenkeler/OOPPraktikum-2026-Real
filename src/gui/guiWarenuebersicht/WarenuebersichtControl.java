package gui.guiWarenuebersicht;


import business.MoebelhausModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonZuenkeler;

public class WarenuebersichtControl implements ObserverVonZuenkeler{	
	private WarenuebersichtView
 		warenuebersichtView;
	private MoebelhausModel moebelModel;
	public WarenuebersichtControl(Stage primaryStage){
 		//this.moebelModel = new MoebelhausModel(); 		
		this.moebelModel = moebelModel.getInstance();
		this.warenuebersichtView 
		 	= new WarenuebersichtView(this, primaryStage,
			moebelModel);
		this.moebelModel.addObserverVonZuenkeler(this);

	}
	
	@Override
	public void updateVonZuenkeler() {
		warenuebersichtView.zeigeMoebelAn();
	}
}
