public abstract class Character implements OnWatch, DisplayAttitude {

	protected LongRest longRest;
	protected OnWatch watcher;
	protected boolean isAwake;


	public Character(LongRest rest) {
		this.longRest = rest;
		this.watcher = this; // Set watcher to this instance
	}

	public void goToSleep() {
		isAwake = false;
		longRest.goToSleep(watcher);
	}

	public void stayAwakeForWatch() {
		isAwake = true;
		longRest.stayAwake(watcher);
	}
}