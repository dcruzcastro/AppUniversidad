
public class PersonNode {
	private int data;
	private PersonNode next;
	
	public PersonNode(int data) {
		this.data = data;
		this.next = null;
	}
	public int getData() {
		return this.data;
	}
	public void setData(int data) {
		this.data = data;
	}
	public PersonNode getNext() {
		return this.next;
	}
	public void setNext(PersonNode next) {
		this.next = next;
	}
}
