public class Ranger extends Character { 
	private String attitude;

	public Ranger(LongRest rest) {
		super(rest);
		rest.stayAwake(this);
	}

	public String toString() {
		return "Quick Stealthy Ranger";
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
				this.attitude = "The stars are beautiful.";
				break;
			case Squirrel:
				this.attitude = "The simple life of a squirrel is marvelous.";
				break;
			case Goblin:
				this.attitude = "Goblins are such a distortion of nature.";
				
				break;
			case Dragon:
				this.attitude = "My arrows cannot penetrate the dragon scales";
				break;
			case Troll:
				this.attitude = "I hate trolls! Time to light up my arrows.";
				break;
			default:
				this.attitude = "Confused";
				break;
		}
	}
	
}