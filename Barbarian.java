public class Barbarian extends Character { 
	private String attitude;

	public Barbarian(LongRest rest) {
		super(rest);
		rest.stayAwake(this);
	}

	public String toString() {
		return "Fur-clad Raging Barbarian";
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
				this.attitude = "Staring into the fire... feeling hungry";
				break;
			case Squirrel:
				this.attitude = "Squirrel would make a good snack.";
				break;
			case Goblin:
				this.attitude = "I could slice that goblin in two with one blow.";
				
				break;
			case Dragon:
				this.attitude = "Wonder how bad the dragon's fire hurts!";
				break;
			case Troll:
				this.attitude = "Bet I could dice up troll faster than it regenerates.";
				break;
			default:
				this.attitude = "Confused";
				break;
		}
	}
	
}