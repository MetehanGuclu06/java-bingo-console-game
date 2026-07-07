package com.metehanguclu.bingo;

public class LinkedList {
	Node front;

	public LinkedList() {
		this.front = null;
	}

	public LinkedList(Node front) {
		this.front = front;
	}

	public void add(Oyuncular oyuncu) {
		Node newPlayer = new Node(oyuncu);

		if (front == null) {
			this.front = newPlayer;
		} else {
			Node current = this.front;
			while (current.next != null) {
				current = current.next;
			}
			current.next = newPlayer;
		}
	}
	
	public void String() {
		Node current = this.front;
		while (current != null) {
			System.out.println(current.oyuncu);
			current = current.next;
		}
	}

}
