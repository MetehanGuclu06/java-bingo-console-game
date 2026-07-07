package com.metehanguclu.bingo;

public class Oyun {
	private boolean kontrol = false;
	private String kazananlar = "";

	
	
	
	public void kartaSahipOyuncuyaKartıEkle(String kart, LinkedList list) { 
		Node current = list.front;
		while (current != null) {
			int spaceIndex = kart.indexOf(" ");
			String kartName = kart.substring(0, spaceIndex);
			
			if (current.oyuncu.kart.kartName.equals(kartName)) {
				current.oyuncu.kartEkle(kart);
			}
			current = current.next;
		}
	}
	
	public void oyun(int sayi, LinkedList list) { 
		String str = String.valueOf(sayi);

		Node current = list.front;
		while (current != null) {
			current.oyuncu.kart.diziGuncelle(str);
			if (current.oyuncu.kart.sayi == current.oyuncu.kart.dizi.length) {
				this.kazananlar = this.kazananlar + " " + current.oyuncu.name;
				this.kontrol = true;
			}
			current = current.next;
		}
	}

	public boolean kontrol() { 
		if (this.kontrol == true) {
			return false;
		}
		return true;
	}

	public void kazananlar() { 
		if (this.kontrol) {
			System.out.println("Oyun bitti kazanan: " + this.kazananlar);
		}
	}
	
	
}
