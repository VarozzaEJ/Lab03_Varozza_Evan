public class Wizard extends Character { 
	private String attitude;

	public Wizard(LongRest rest) {
		super(rest);
		rest.stayAwake(this);
	}

	public String toString() {
		return "Mysterious, Arcane Wizard";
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
				this.attitude = "Reading my spell book.";
				break;
			case Squirrel:
				this.attitude = "I could transform that squirrel into a raven.";
				break;
			case Goblin:
				this.attitude = "I hope that goblin doesn't see me.";
				
				break;
			case Dragon:
				this.attitude = "See ya, I'm outta here!”";
				break;
			case Troll:
				this.attitude = "Oh no, a troll! I wish I had prepared my fireball spell!";
				break;
			default:
				this.attitude = "Confused";
				break;
		}
	}
	
}