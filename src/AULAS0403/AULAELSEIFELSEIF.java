package AULAS0403;

import java.util.Scanner;

public class AULAELSEIFELSEIF {
	public static void main(String[] args) {
		double n1, n2, n3, n4, media;
		
		Scanner ler = new Scanner (System.in);
		
		System.out.println("Informe a primeira nota: ");
		n1 = ler.nextDouble();
		
		System.out.println("Informe a segunda nota");
		n2 = ler.nextDouble();
		
		System.out.println("Informe a terceira nota");
		n3 = ler.nextDouble();
		
		System.out.println("Informe o quarto número");
		n4 = ler.nextDouble();
		ler.close();
		
		media = ((n1+n2+n3+n4)/4);
		
		if (media >= 6) {
		System.out.println ("A média é: " + media + " Aprovado");
		 } else {
			 System.out.println("A média é: " +media + " Reprovado");
		 
		 }
	   }
	}
