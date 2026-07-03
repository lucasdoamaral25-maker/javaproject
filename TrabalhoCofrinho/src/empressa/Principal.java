package empressa;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int opcao;
		
		Estoque estoque = new Estoque();

		System.out.println(" ___________________________________________");
		System.out.println("|___________________COFRINHO________________|");
		System.out.println("|_1 -__________Adicionar moeda______________|");
		System.out.println("|_2 -___________Remover moeda_______________|");
		System.out.println("|_3 - __________Listar moedas_______________|");
		System.out.println("|_4 -___Calcular total convertido para real_|");
		System.out.println("|_0 -______________encerrar_________________|");
		System.out.println();
		opcao=teclado.nextInt();
		
		int tipoMoeda;
		double valor1;
		Moeda moe;
		while(opcao!=0) {
			double valor;
			switch(opcao) {
			case 1:
				
				tipoMoeda = 0;
				while(tipoMoeda>3 || tipoMoeda<=0 ) {		
					System.out.println(" _________");
					System.out.println("|_1 Dolar_|");
					System.out.println("|_2 Euro__|");
					System.out.println("|_3 Real__|");
				tipoMoeda = teclado.nextInt();
				
				}
				System.out.println();
				System.out.println("quanto deseja depositar?");
		
				valor1 = teclado.nextDouble();
				 try {
				  if (valor1 < 0)
				   throw new Exception("Valor invalido"); //caso seja um valor negativo, chamar exception
				 }
				 catch(Exception e) {
					 System.out.println("Valor invalido, digite outro valor");
					  break;
				 }
				moe = null;
				if (tipoMoeda==1) {
				 moe = new Dolar(valor1); 
				}
				if (tipoMoeda==2) {
					 moe = new Euro(valor1); 
					}
				if (tipoMoeda==3) {
					 moe = new Real(valor1); 
					}

				estoque.adicionar(moe);
				break;
			case 2:
				tipoMoeda = 0;
				while(tipoMoeda>3 || tipoMoeda<=0 ) {
				System.out.println(" __________");
				System.out.println("|_1 Dolar_|");
				System.out.println("|_2 Euro__|");
				System.out.println("|_3 Real__|");
				tipoMoeda = teclado.nextInt();
				
				}
 				System.out.println("quanto deseja remover?");
				valor1 = teclado.nextDouble();
				
				 try {
				  if (valor1 < 0)
				   throw new Exception("Valor invalido");
				 }
				 catch(Exception e) {
					System.out.println("Valor invalido, retornando ao menu...");
					 break;
				 }
				
				moe = null;
				if (tipoMoeda==1) {
				 moe = new Dolar(valor1); 
				}
				if (tipoMoeda==2) {
					 moe = new Euro(valor1); 
					}
				if (tipoMoeda==3) {
					 moe = new Real(valor1); 
					}
				estoque.remover(moe);
				break;
			case 3:
				estoque.listar();
				break;
			case 4:
				double total = 0;
				
				for (Moeda m : estoque.ListaMoeda) {
					total += m.converter();
					
				}
				System.out.println("total convertido = " + total);
				
				break;
			default:
				System.out.println("Opcao inavlida");
			}
		 
			System.out.println(" ___________________________________________");
			System.out.println("|___________________COFRINHO________________|");
			System.out.println("|_1 -__________Adicionar moeda______________|");
			System.out.println("|_2 -___________Remover moeda_______________|");
			System.out.println("|_3 - __________Listar moedas_______________|");
			System.out.println("|_4 -___Calcular total convertido para real_|");
			System.out.println("|_0 -______________encerrar_________________|");
			System.out.println();
			opcao=teclado.nextInt();
			 
			 
		}
		 
 
	}

}
