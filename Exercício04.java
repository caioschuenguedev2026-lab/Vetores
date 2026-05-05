package Vetores;

public class Exercício04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        int[] v = {4, 7, 10, 3, 8, 5, 2, 9};

		        int contador = 0;

		        for (int i = 0; i < v.length; i++) {
		            if (v[i] % 2 == 0) {
		                contador++;
		            }
		        }

		        System.out.println("Quantidade de números pares: " + contador);
		    }
	}
