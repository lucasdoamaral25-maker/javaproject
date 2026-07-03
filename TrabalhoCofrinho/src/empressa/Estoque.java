package empressa;

import java.util.ArrayList;

public class Estoque {
	
	
	ArrayList<Moeda> ListaMoeda = new ArrayList<Moeda>();

	
	public void adicionar(Moeda m) {
		ListaMoeda.add(m);
	}
	
	public void remover(Moeda m) {
		ListaMoeda.remove(m);
	}
	
	public void listar() {
	
		for(Moeda m : ListaMoeda) {
		System.out.println(m);
	}
		
}

	
}