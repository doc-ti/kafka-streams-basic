import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ToolsEuler {

	static ArrayList<Integer> primos1 = generaPrimosMenoresQue(1000000) ;


    public static ArrayList<Integer> generaNPrimos(int cantidad) {
        int limiteEstimado = cantidad*20; // suficiente para los primeros 20k primos
        ArrayList<Integer> primos = new ArrayList<Integer>() ; 
        boolean[] esPrimo = new boolean[limiteEstimado + 1];

        // Inicializar todos como verdaderos
        for (int i = 2; i <= limiteEstimado; i++) {
            esPrimo[i] = true;
        }

        // Tamiz de Eratóstenes
        for (int i = 2; i * i <= limiteEstimado; i++) {
            if (esPrimo[i]) {
                for (int j = i * i; j <= limiteEstimado; j += i) {
                    esPrimo[j] = false;
                }
            }
        }

        // Guardar los primeros 20000 primos en una lista
        ArrayList<Integer>  listaPrimos = new ArrayList<>();
        for (int i = 2; i <= limiteEstimado && listaPrimos.size() < cantidad; i++) {
            if (esPrimo[i]) {
                listaPrimos.add(i);
            }
        }

        return listaPrimos;
    }


	
	public static ArrayList<Integer> generaPrimosMenoresQue(int cantidad) {
        int limiteEstimado =cantidad; // suficiente para los primeros 20k primos
        ArrayList<Integer> primos = new ArrayList<Integer>() ; 
        boolean[] esPrimo = new boolean[limiteEstimado + 1];

        // Inicializar todos como verdaderos
        for (int i = 2; i <= limiteEstimado; i++) {
            esPrimo[i] = true;
        }

        // Tamiz de Eratóstenes
        for (int i = 2; i * i <= limiteEstimado; i++) {
            if (esPrimo[i]) {
                for (int j = i * i; j <= limiteEstimado; j += i) {
                    esPrimo[j] = false;
                }
            }
        }

        // Guardar los primeros 20000 primos en una lista
        ArrayList<Integer>  listaPrimos = new ArrayList<>();
        for (int i = 2; i <= limiteEstimado && listaPrimos.size() < cantidad; i++) {
            if (esPrimo[i]) {
                listaPrimos.add(i);
            }
        }

        return listaPrimos;
    }
		
	
	public static int cuentaDivisoresPropiosOld(int n) {

		int count = 1 ;
		for ( int aux = 1 ; aux < n/2 +1; aux ++) {
			if ( n%aux == 0 ) 
				count++ ;
		}
		
//		System.out.println(n + "->" + count);
		
		return count;
	}

	
	
	public static int sumaDivisoresPropios(int n) {

		int salida = 1 ;

		int resto = n ;
		int pos = 0 ;
		while ( resto > 1 ) {
			int numFactores = 0 ;
			int p = primos1.get(pos) ;
			long prodAux = p ;
			while ( resto%p == 0 ) {
				numFactores++ ;
				resto = resto / p ;
				prodAux *= p ;
			} 
			pos++ ;
//			System.out.println( p + " - " +  numFactores + " veces") ;
			
			salida *= (prodAux-1)/(p-1) ;
		}
		
		
		return salida - n ;
	}
	
    // Método genérico que devuelve todas las combinaciones de m elementos
    public static <T> List<List<T>> generarCombinaciones(List<T> lista, int m) {
        List<List<T>> resultado = new ArrayList<>();
        combinar(lista, m, 0, new ArrayList<>(), resultado);
        return resultado;
    }

    // Método recursivo auxiliar
    private static <T> void combinar(List<T> lista, int m, int inicio, List<T> actual, List<List<T>> resultado) {
        // Caso base: si ya tenemos m elementos, añadimos la combinación al resultado
        if (actual.size() == m) {
            resultado.add(new ArrayList<>(actual));
            return;
        }

        // Si quedan menos elementos que los que necesitamos, no seguimos
        if (inicio >= lista.size()) {
            return;
        }

        // Recorremos los elementos a partir de 'inicio'
        for (int i = inicio; i < lista.size(); i++) {
            actual.add(lista.get(i)); // elegimos el elemento actual
            combinar(lista, m, i + 1, actual, resultado); // combinamos el resto
            actual.remove(actual.size() - 1); // backtracking (quitamos el último)
        }
    }

    
	@SuppressWarnings("unused")
	private static int sumaDivisoresPropiosOld(int n) {

		int sum = 0 ;
		for ( int aux = 1 ; aux < n/2 +1; aux ++) {
			if ( n%aux == 0 ) 
				sum+=aux ;
		}
		
		return sum;
	}    
    
	
    public static <T> List<List<T>> generarPermutaciones(List<T> lista) {
        List<List<T>> resultado = new ArrayList<>();
        permutar(new ArrayList<>(lista), 0, resultado);
        return resultado;
    }

    // Método recursivo auxiliar (usa backtracking)
    private static <T> void permutar(List<T> lista, int indice, List<List<T>> resultado) {
        if (indice == lista.size() - 1) {
            resultado.add(new ArrayList<>(lista));
            return;
        }

        for (int i = indice; i < lista.size(); i++) {
            // Intercambia el elemento actual con el índice i
            swap(lista, indice, i);
            permutar(lista, indice + 1, resultado);
            // Deshace el intercambio (backtracking)
            swap(lista, indice, i);
        }
    }

    // Método auxiliar para intercambiar elementos
    private static <T> void swap(List<T> lista, int i, int j) {
        T temp = lista.get(i);
        lista.set(i, lista.get(j));
        lista.set(j, temp);
    }
	
    public static void imprimirMatriz(long[] fila) {
        for (long elemento : fila) {
            System.out.printf("%12d", elemento); // ajusta el ancho para alinear columnas
        }
        System.out.println();
    }   
    
    public static void imprimirMatriz(long[][] matriz) {
        for (long[] fila : matriz) {
            for (long elemento : fila) {
                System.out.printf("%12d", elemento); // ajusta el ancho para alinear columnas
            }
            System.out.println();
        }
    }    
    
    public static void main(String[] args) {
//        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        int m = 4;
//
//        List<List<Integer>> combinaciones = generarCombinaciones(numeros, m);
//
//        System.out.println("Combinaciones de " + m + " elementos:");
//        for (List<Integer> combo : combinaciones) {
//            System.out.println(combo);
//        }
//        
//        System.out.println( combinaciones.size() );

        List<Integer> elementos = Arrays.asList(1, 2, 3, 4);
        List<List<Integer>> permutaciones = generarPermutaciones(elementos);

        System.out.println("Permutaciones de " + elementos + ":");
        for (List<Integer> p : permutaciones) {
            System.out.println(p);
        }    	
    	
    }


	public static void resuelveSistema(long[][] coefsEcuaciones, long[] valores) {

		int dim = valores.length ;
		
		long myArray[][] = new long[dim][dim+1] ;
		
		for (int i = 0 ; i< dim ; i++) {
			for (int j = 0 ; j< dim ; j++) {
				myArray[i][j] = coefsEcuaciones[i][j];
			}
			myArray[i][dim] = valores[i] ;
		}
		
		
		imprimirMatriz(myArray);

		
		
	}	
	
}
