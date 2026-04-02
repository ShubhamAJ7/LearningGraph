package first;

public class Main {

	public static void main(String[] args) {
		
		Player a = new Player("P1");
		Player b = new Player("P2");
		
		displayStats(a);
		displayStats(b);
	}
	
	public static void displayStats(Player p) {
		System.out.println("User Name : "+ p.getUserName());
		System.out.println("Level : "+ p.getLevel());
		System.out.println("Health : "+ p.getHealth());
	}
}
