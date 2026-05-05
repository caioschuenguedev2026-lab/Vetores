package Vetores;

public class Exercício03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		    int[] v = {5, 9, 2, 15, 7, 3};
		     int maior = v[0];
		      for (int i = 0; i < 6; i++) {
		         if (v[i] > maior) {
		              maior = v[i];
		            }
		        }
		        System.out.println(maior);
		 }
}
