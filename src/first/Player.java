package first;


public class Player {
	
	private String userName;
	private int level;
	private int health;
	
	public Player(String userName) {
		this.userName = userName;
		this.level = 1;
		this.health = 100;
	}
	public String getUserName() {
		return userName;
	}

	public int getLevel() {
		return level;
	}

	public int getHealth() {
		return health;
	}


	

}
