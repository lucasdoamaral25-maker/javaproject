package empressa;

public class Euro extends Moeda{

	public Euro(double valor) {
		super(valor);
 	}
	public void info() {
		System.out.println("Valor: " + valor);
	}

	@Override
	double converter() {
		double total = valor * 6.23;
		return total;
 	}
	@Override
	public String toString() {
		return "Euro: " + valor;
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
