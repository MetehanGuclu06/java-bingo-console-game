package com.metehanguclu.bingo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws FileNotFoundException, InterruptedException {

		LinkedList oyuncuListesi1 = new LinkedList();

		Oyun oyun1 = new Oyun();

		Random random = new Random();

		Scanner girdi = new Scanner(new File("src/com/metehanguclu/bingo/Bilgiler.txt"));

		String tempKart = ""; // bu değişken içerisinde oyuna dahil olan kartlar tutulur

		while (girdi.hasNextLine()) {
			String temp = girdi.nextLine();

			if (temp.equals("Kişiler ve Seçtikleri Kart:") || temp.equals("Oyun Kartları:")) {
			} else if (!temp.startsWith("kart")) {
				// okunan oyuncular oyuncu listesine eklenir (kart isimleri ile birlikte not: şu
				// anda sadece kart isimleri ile birlikte ekleniyor daha sonra kartın içeriği
				// ilgili karta eklenecek)
				int spaceIndex = temp.indexOf(" ");
				String playerName = temp.substring(0, spaceIndex);
				String kartName = temp.substring(spaceIndex + 1);
				tempKart = tempKart + kartName;

				oyuncuListesi1.add(new Oyuncular(playerName, new Kartlar(kartName)));
			} else {
				// kartların okunduğu kısım
				int spaceIndex = temp.indexOf(" ");
				String kartName = temp.substring(0, spaceIndex);

				if (tempKart.contains(kartName)) {
					// eğer okunan kart herhangi bir oyuncuya ait ise (bu kontrol tempKart değişkeni
					// sayesinde yapılıyor) bu kart oyuncuya eklenir (içeriği ile birlikte)
					oyun1.kartaSahipOyuncuyaKartıEkle(temp, oyuncuListesi1);
				}
			}
		}

		girdi.close();
		System.out.println("Bilgiler.txt dosyası okundu.");

		// oyun başlangıcı

		while (oyun1.kontrol()) {
			int sayi = random.nextInt(1, 21);
			System.out.println("Çekilen sayı: " + sayi);

			oyun1.oyun(sayi, oyuncuListesi1);
			oyuncuListesi1.String();
			oyun1.kazananlar();

			Thread.sleep(500);
		}

	}

}
