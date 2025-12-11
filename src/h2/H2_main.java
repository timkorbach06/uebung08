package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SimpleList myList=new SimpleList();
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);
		System.out.println("Initiale Liste");
		myList.listeAusgeben();
		myList.insertAfter(45,4);
		System.out.println("\nNach Insert");
		myList.listeAusgeben();
		myList.delete(45);
		System.out.println("\nNach Delete");
		myList.listeAusgeben();
	}
}
