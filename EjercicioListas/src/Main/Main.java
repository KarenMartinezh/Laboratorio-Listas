package Main;

import Domain.ListaDoble;
import Domain.ListaDobleCircular;
import Domain.ListaSimple;
import Domain.ListaSimpleCircular;

public class Main {
	
	public static void main (String [] args) {
		
		System.out.println("=== PRUEBA LISTA SIMPLE ===");
        ListaSimple<Integer> listaSimple = new ListaSimple<>();
        listaSimple.agregarFinal(3);
        listaSimple.agregarFinal(1);
        listaSimple.agregarFinal(4);
        listaSimple.agregarInicio(2);
        listaSimple.imprimirLista();
        listaSimple.ordenarLista();
        listaSimple.imprimirLista();
        listaSimple.invertirContenido();
        listaSimple.imprimirLista();

        System.out.println("\n=== PRUEBA LISTA SIMPLE CIRCULAR ===");
        ListaSimpleCircular<String> listaSC = new ListaSimpleCircular<>();
        listaSC.agregarFinal("C");
        listaSC.agregarFinal("A");
        listaSC.agregarFinal("B");
        listaSC.imprimirLista();
        listaSC.ordenarLista();
        listaSC.imprimirLista();
        listaSC.eliminar("A");
        listaSC.imprimirLista();

        System.out.println("\n=== PRUEBA LISTA DOBLE ===");
        ListaDoble<Integer> listaDoble = new ListaDoble<>();
        listaDoble.agregarFinal(5);
        listaDoble.agregarFinal(2);
        listaDoble.agregarFinal(9);
        listaDoble.agregarInicio(7);
        listaDoble.imprimirLista();
        listaDoble.ordenarLista();
        listaDoble.imprimirLista();
        listaDoble.eliminar(2);
        listaDoble.imprimirLista();

        System.out.println("\n=== PRUEBA LISTA DOBLE CIRCULAR ===");
        ListaDobleCircular<String> listaDC = new ListaDobleCircular<>();
        listaDC.agregarFinal("Z");
        listaDC.agregarFinal("X");
        listaDC.agregarFinal("Y");
        listaDC.agregarInicio("W");
        listaDC.imprimirLista();
        listaDC.ordenarLista();
        listaDC.imprimirLista();
        listaDC.eliminar("X");
        listaDC.imprimirLista();

        System.out.println("\n=== FIN DE LAS PRUEBAS ===");
	}

}
