package eylüll;

import java.util.Scanner;

public class notortalaması2 {

	public static void main(String[] args) {
	int notlar[]= new int [7];
	int toplam=0;
	Scanner scan = new Scanner(System.in);
	System.out.println("Sırasıyla notlarınızı giriniz:");
	System.out.println("Matematik notunuz:");
	notlar[0]=scan.nextInt();
	System.out.println("Din kültürü notunuz:");
	notlar[1]=scan.nextInt();
	System.out.println("Türkçe notunuz:");
	notlar[2]=scan.nextInt();
	System.out.println("Fen notunuz:");
	notlar[3]=scan.nextInt();
	System.out.println("Beden eğitimi notunuz:");
	notlar[4]=scan.nextInt();
	System.out.println("Sosyal notunuz:");
	notlar[5]=scan.nextInt();
	System.out.println("İngilizce notunuz:");
	notlar[6]=scan.nextInt();
	
	for(int not : notlar) {
		toplam+=not;	
	}
	
	System.out.println("Ortalamanız ="+(toplam/7));
	
	}

}
