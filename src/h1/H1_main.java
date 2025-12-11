package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bruch b1 = new Bruch(25,5);
		Bruch b2 = new Bruch(5,1);
		b1.shorten();
		System.out.println("Gekürzter Bruch: " + b1.zaehler + "/" + b1.nenner);
		System.out.println("Sind die Brüche identisch: " + b1.hasSameValueAs(b2));
	}
}
