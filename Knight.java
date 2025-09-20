public class Knight extends Character { //NOTE implementing LongRest is not required, this is because Character already all of this functionality.
	private String attitude;

	public Knight(LongRest rest) {
		super(rest);
		rest.stayAwake(this);
	}

	public String toString() {
		return "Knight in shining armor";
	}

	@Override
	public void observeEncounter(Encounter encounter) {
		update(encounter);
	}
	
	@Override
	public void display() {
		if(this.isAwake == true) {
			System.out.println(this.attitude);
		} else {
			System.out.println("Sleeping the night away.");
		}
	}

	public void update(Encounter encounter) {
		switch (encounter) {
			case Nothing:
				this.attitude = "Enjoying some quiet time polishing my sword.";
				break;
			case Squirrel:
				this.attitude = "I hope the squirrel doesn't encounter an owl.";
				break;
				case Goblin:
				this.attitude = "I bet I could scare the goblin away with a creepy noise.";
				
				break;
				case Dragon:
				this.attitude = "I don't like this dragon... I've been burnt before!";
				break;
				case Troll:
				this.attitude = "Now it's time to prove my mettle on this troll.";
				break;
			default:
				break;
		}
	}

	//NOTE not needed here, this is because character already has the functionality and also because each character is typed as a Character instaed of the individual when instantiated.

	// @Override
	// public void stayAwake(OnWatch watcher) {
	// 	this.longRest.stayAwake(watcher);
	// }

	// @Override
	// public void goToSleep(OnWatch watcher) {
	// 	this.longRest.goToSleep(watcher);
	// }

	// @Override
	// public void somethingHappened() {
		
	// }
}