package Single_LinkedList;


//Implementing Single LinkedList
class Node {
	int data;
	Node next;
	public Node(int data) {
		this.data = data;
		next = null;
	}
}

class LinkedList {
	Node head;
	int size = 0;
	
//	1: Adding the node at Head
	void addAtHead(int data) {
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
		size++;
	}

//	2: Adding the node at Tail
	void addAtTail(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;
			size++;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
		size++;
	}
	
//	3: Delete at Head
	void deleteAtHead() {
		if (head == null) {
			System.out.println("LinkedList is Empty");
			return;
		}
		head = head.next;
		size--;
	}
	
//	4: Delete at Tail
	void deleteAtTail() {
		if (head == null) {
			System.out.println("LinkedList is Empty");
			return;
		}
		if (head.next == null) {
			head = null;
			size--;
			return;
		}
		Node temp = head;
		while(temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
		size--;
	}
	
//	5: Displaying the Node present in the LinkedList
	void printList() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}
	
//	6: Get the node value at perticular index
	int get(int index) {
		if (index < 0 || index >= size) {
			return -1;
		}
		Node temp = head;
		for(int i = 0; i <= index-1; i++) {
			temp = temp.next;
		}
		return temp.data;
	}
	
//	7: adding at index
	void addAtIndex(int index, int data) {
		if (index < 0 || index > size) {
			System.out.println("Index should be in between");
			return;
		}
		if (index == 0) {
			addAtHead(data);
			return;
		}
		Node newNode = new Node(data);
		Node temp = head;
		for(int i = 0; i < index-1; i++) {
			temp = temp.next;
		}
		newNode.next = temp.next;
		temp.next = newNode;
		size++;
	}
	
//	8: removing a node at perticular index
	void deleteAtIndex(int index) {
		if (index < 0 || index >= size) {
			System.out.println("Index should be in between");
			return;
		}
		if (index == 0) {
			deleteAtHead();
			return;
		}
		Node temp = head;
		for(int i = 0; i < index-1; i++) {
			temp = temp.next;
		}
		temp.next = temp.next.next;
		size--;
	}
	
//	9: Displaying the size of the LinkedList
	int getSize() {
		return size;
	}

}

public class Main {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.addAtTail(20);
		l.addAtHead(10);
		l.addAtTail(30);
		l.addAtTail(40);
		l.printList();
		System.out.println(l.getSize());
		l.addAtIndex(2, 100);
		l.printList();
		l.deleteAtIndex(2);
		l.printList();
		System.out.println(l.get(3));
	}
}
