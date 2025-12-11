package h2;

public class SimpleList {
	Node head;
	SimpleList(){
		this.head=new Node(Integer.MIN_VALUE);
	}
	public Node getFirst() {
		if(head.next==null) {
			return null;
		}else {
			return head.next;
		}
	}
	public Node getLast() {
		if(head.next==null) {
			return null;
		}
		Node current=head;
		while(current.next!=null) {
			current=current.next;
		}
		return current;
	}
	public void append(int newValue) {
		Node neu=new Node(newValue);
		if(head.next==null) {
			neu.value=newValue;
			neu.next=null;
			head.next=neu;
		}else {
			Node last=getLast();
			last.next=neu;
		}
	}
	public Node findFirst(int value) {
		Node current=head;
		while(current.next!=null) {
			if(current.value==value) {
				return current;
			}
			current=current.next;
		}
		return null;
	}
	public boolean insertAfter(int preValue, int newValue) {
		if(findFirst(preValue)==null) {
			return false;
		}
		Node pre=findFirst(preValue);
		Node neu=new Node(newValue);
		neu.next=pre.next;
		pre.next=neu;
		return true;
	}
	public boolean delete(int value) {
		if(findFirst(value)==null) {
			return false;
		}
		if(value==Integer.MIN_VALUE) {
			return false;
		}
		Node current=head;
		while(current.next!=null) {
			if(current.next.value==value) {
				current.next=current.next.next;
				return true;
			}
			current=current.next;
		}
		return false;
	}
	public void listeAusgeben() {
		Node current=head.next;
		System.out.print("myList: ");
		while(current.next!=null) {
			System.out.print(current.value + " -> ");
			current=current.next;
		}
		System.out.print(current.value);
		System.out.print(" -> null");
	}
}

