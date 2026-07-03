package empressa;

public class Dolar extends Moeda{
	
    public Dolar(double valor) {
		super(valor);
 	}
	
	public void info() {
		System.out.println("Valor: " + valor);
	}

	@Override
	double converter() {
		double total = valor * 5.36;
		return total;
 	}

	@Override
	public String toString() {
		return "Dolar: " + valor;
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}

	
	
}


	


