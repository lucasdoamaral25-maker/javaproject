package empressa;

public class Real extends Moeda {

	public Real(double valor) {
		super(valor);
 	}
	public void info() {
		System.out.println("Valor: " + valor);
	}

	@Override
	double converter() {
		return valor;
	}
	@Override
	public String toString() {
		return "Real: " + valor;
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
