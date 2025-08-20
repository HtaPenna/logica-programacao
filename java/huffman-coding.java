import java.util.ArrayList;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		int n = 4;
		Integer[] points = {30, 40, 20, 50};
		getMinCost(points, n);
	}

	private static void getMinCost(Integer[] dataPoints, int n) {
		System.out.println("Vetor recebido: " + Arrays.toString(dataPoints));
		System.out.println("Número de elementos: " + n);
		System.out.println("Número de índices: " + "0 a " + (n-1));
		
		Arrays.sort(dataPoints); //ordenando o vetor
		ArrayList<Integer> points = new ArrayList<>(Arrays.asList(dataPoints)); //tranforma o array em lista
		int sum = 0; //resultado da soma de dois elementos.
		int cost = 0; //resultado da soma das somas.
		int size = points.size(); //inicia com o valor correspondente ao número de elementos da lista.
		while (size > 1) { //enquanto o número de elementos da lista for maior que 1, roda o bloco.
			for(int i = 0; i < 1; i++) {
				System.out.println("\nElementos:" + points);
				sum = points.get(i) + points.get(i + 1); //recebe a soma do 1º valor com o 2 valor. da lista. Ex.: 50 + 40 = 90.
				cost = cost + sum; //acumula o resultado das somas. Ex.: 50 + 90 = 140.
				System.out.println("Custo da soma entre " + points.get(i) +" e "+ points.get(i + 1)+": "+ sum);
				System.out.println("Custo total das somas: "+ cost);
				points.set((i), sum); //remove o 1º valor, substitundo pela soma dos valores.
				points.remove(i + 1); //remove o 2º valor, diminuindo o tamanho da lista.				
			}
			size = points.size();
		}
	}

}
