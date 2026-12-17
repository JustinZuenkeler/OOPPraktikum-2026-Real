package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsZuenkeler.*;
import ownUtil.ObservableVonZuenkeler;
import ownUtil.ObserverVonZuenkeler;
public class MoebelhausModel implements ObservableVonZuenkeler{

	private static MoebelhausModel moebelhausModel;

	//public Moebelstueck moebelstueck;
	
	public ArrayList<Moebelstueck> moebelstuecke = new ArrayList<>();
	
	
	private MoebelhausModel() {
	}
	
	
	private Vector<ObserverVonZuenkeler> observers = new Vector<ObserverVonZuenkeler>();

	
	public static MoebelhausModel getInstance() {
		if(moebelhausModel == null) {
			moebelhausModel = new MoebelhausModel();
		}
		return moebelhausModel;
	}
	
	public void schreibeMoebelstueckeInCsvDatei() throws IOException {
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("MoebelstueckeAusgabe.csv", true));
			for (int i = 0; i<moebelstuecke.size();i++) {
				aus.write(moebelstuecke.get(i).gibMoebelstueckZurueck(';'));
			}
			aus.close();

	}
	
	public void leseAusDatei(String typ) throws IOException{

      			/*BufferedReader ein = new BufferedReader(new FileReader("Moebelstueck.csv"));
      			String[] zeile = ein.readLine().split(";");
      			moebelstueck = new Moebelstueck(zeile[0], 
      				zeile[1], 
      				zeile[2], 
      				Float.parseFloat(zeile[3]), 
      				zeile[4].split("_"));
      				ein.close();*/
		
			ReaderCreatorZuenkeler readerCreator = new ConcreteCreator();
			ReaderProductZuenkeler reader = readerCreator.factoryMethod(typ);
			String[] zeile = reader.leseAusDatei();

			addMoebelstueck(new Moebelstueck(zeile[0], 
	  				zeile[1], 
	  				zeile[2], 
	  				Float.parseFloat(zeile[3]), 
	  				zeile[4].split("_")));

			reader.schliesseDatei();
			
			notifyObserversVonZuenkeler();

				
		
		
		
	}

	public ArrayList<Moebelstueck> getMoebelstuecke() {
		// TODO Auto-generated method stub
		return this.moebelstuecke;
	}

	@Override
	public void addObserverVonZuenkeler(ObserverVonZuenkeler obs) {
		this.observers.addElement(obs);

	}

	@Override
	public void removeObserverVonZuenkeler(ObserverVonZuenkeler obs) {
		this.observers.removeElement(obs);
		
	}

	@Override
	public void notifyObserversVonZuenkeler() {
		for(ObserverVonZuenkeler observer : this.observers){
			observer.updateVonZuenkeler();
		}
	}
	
	public void addMoebelstueck(Moebelstueck moebelstueck) {
		this.moebelstuecke.add(moebelstueck);
	}
}


/*
 * Testfall BO-OR-345, Ford, Fokus, 60, 20261130_20261203, 20261204_20261212
 * 
 * 
 * 
 * 
 */

