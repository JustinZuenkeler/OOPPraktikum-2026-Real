package ownUtil;

public interface ObservableVonZuenkeler {
	
	public void addObserverVonZuenkeler(ObserverVonZuenkeler obs);
	public void removeObserverVonZuenkeler(ObserverVonZuenkeler obs);
	public void notifyObserversVonZuenkeler();
}