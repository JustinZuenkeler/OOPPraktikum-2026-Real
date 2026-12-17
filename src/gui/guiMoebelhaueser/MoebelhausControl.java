package gui.guiMoebelhaueser;

//import java.io.BufferedReader;
//import java.io.FileReader;
import java.io.IOException;

import business.*;
import javafx.stage.Stage;
import ownUtil.ObserverVonZuenkeler;

public class MoebelhausControl implements ObserverVonZuenkeler{
	private MoebelhausModel moebelModel;
	private MoebelhausView moebelView;
		
	 
	public MoebelhausControl(Stage primaryStage){
		//this.moebelModel = new MoebelhausModel();
		this.moebelModel = moebelModel.getInstance();
		this.moebelView = new MoebelhausView(primaryStage, this, moebelModel);
		
		this.moebelModel.addObserverVonZuenkeler(this);
	}
	
	
		public void nehmeMoebelstueckAuf(){
	    	try{ 
	    		moebelModel.addMoebelstueck(new Moebelstueck(
	    			moebelView.txtName.getText(), 
	   	            moebelView.txtWohnraum.getText(),
	   	            moebelView.txtStil.getText(),
	   	            Float.parseFloat(moebelView.txtPreis.getText()),
	    		    moebelView.txtMaterialien.getText().split(";")));
	    		moebelView.zeigeInformationsfensterAn("Das Moebelstueck wurde aufgenommen!");
	       	}
	       	catch(Exception exc){
	       		moebelView.zeigeFehlermeldungsfensterAn(exc.getMessage());
	     	}
	    }
		
	void zeigeMoebelstueckAn(){
		String help = "";
		for (int i = 0; i<moebelModel.moebelstuecke.size();i++) {
			help = help + moebelModel.moebelstuecke.get(i).gibMoebelstueckZurueck(' ');
	    	if(moebelModel.moebelstuecke.get(i) != null){
	    		moebelView.txtAnzeige.setText(help);
	    	}
	    	else{
	    		moebelView.zeigeInformationsfensterAn("Bisher wurde keine Moebelstueck aufgenommen!");
	    	}
		}
    }
	public void schreibeMoebelstueckeInCsvDatei() {
		try {
			moebelModel.schreibeMoebelstueckeInCsvDatei();
			moebelView.zeigeInformationsfensterAn(
					"Die Moebelstuecke wurden gespeichert!");
		}
		catch(IOException exc){
			moebelView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			moebelView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}
	public void leseAusDatei(String typ){
    	try {
      		
      			moebelModel.leseAusDatei(typ);

		}
		catch(IOException exc){
			moebelView.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
		catch(Exception exc){
			moebelView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}


	@Override
	public void updateVonZuenkeler() {
		zeigeMoebelstueckAn();
		
	}
	
}
