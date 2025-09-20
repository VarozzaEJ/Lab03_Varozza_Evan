import java.util.ArrayList;

public class NightInTheWilderness implements LongRest {
	private ArrayList<OnWatch> observers;
	private Encounter encounter;

	public NightInTheWilderness() {
		this.encounter = Encounter.Nothing;
		this.observers = new ArrayList<OnWatch>();
	}

	public void setEncounter(Encounter encounter) {
		this.encounter = encounter;
		somethingHappened();
	}

	@Override
	public void stayAwake(OnWatch watcher) {
		if (watcher != null && !observers.contains(watcher)) {
			observers.add(watcher);
		}
	}

	@Override
	public void goToSleep(OnWatch watcher) {
		//NOTE this remove method simply matches the reference of the object to the objects in the list and if there is a matching reference it removes it from the arraylist.
		observers.remove(watcher);
	}

	@Override
	public void somethingHappened() {
		for (OnWatch observer : observers) {
			if (observer != null) {
				observer.observeEncounter(this.encounter);
			}
        }
	}

}