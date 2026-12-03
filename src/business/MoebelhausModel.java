package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsZuenkeler.*;
import ownUtil.ObservableVonZuenkeler;
import ownUtil.ObserverVonZuenkeler;
public class MoebelhausModel implements ObservableVonZuenkeler{

	private static MoebelhausModel moebelhausModel;

	public Moebelstueck moebelstueck;
	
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
			aus.write(moebelstueck.gibMoebelstueckZurueck(';'));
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

			moebelstueck = new Moebelstueck(zeile[0], 
	  				zeile[1], 
	  				zeile[2], 
	  				Float.parseFloat(zeile[3]), 
	  				zeile[4].split("_"));

			reader.schliesseDatei();
			
			notifyObserversVonZuenkeler();

				
		
		
		
	}

	public Moebelstueck getMoebelstueck() {
		// TODO Auto-generated method stub
		return this.moebelstueck;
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
}

