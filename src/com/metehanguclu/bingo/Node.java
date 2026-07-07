package com.metehanguclu.bingo;

public class Node {
	Oyuncular oyuncu;
	Node next;
	
	public Node (Oyuncular oyuncu) {
		this.oyuncu = oyuncu;
		this.next = null;
	}
	
	public Node (Oyuncular oyuncu, Node next) {
		this.oyuncu = oyuncu;
		this.next = next;
	}

}
