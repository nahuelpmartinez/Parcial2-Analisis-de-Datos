package dominio;

public class Banco {
	
	private String nombre;
	private double promAnos;
	private double inverAno;
	private double inverTrimestre;
	private double inverMes;
	
	public Banco()
	{
		this.nombre = "";
		this.promAnos = 0;
		this.inverAno = 0;
		this.inverTrimestre = 0;
		this.inverMes = 0;
	}
	
	public Banco(String nombre)
	{
		this.nombre = nombre;
		this.promAnos = 0;
		this.inverAno = 0;
		this.inverTrimestre = 0;
		this.inverMes = 0;
	}
	
	public Banco(String nombre, double promAnos)
	{
		this.nombre = nombre;
		this.promAnos = promAnos;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPromAnos() {
		return promAnos;
	}

	public void setPromAnos(double promAnos) {
		this.promAnos = promAnos;
	}

	public double getInverAno() {
		return inverAno;
	}

	public void setInverAno(double inverAno) {
		this.inverAno = inverAno;
	}

	public double getInverTrimestre() {
		return inverTrimestre;
	}

	public void setInverTrimestre(double inverTrimestre) {
		this.inverTrimestre = inverTrimestre;
	}

	public double getInverMes() {
		return inverMes;
	}

	public void setInverMes(double inverMes) {
		this.inverMes = inverMes;
	}
	
	
	public double punto3A(double capital)
	{
		double resultado;
		
		resultado = capital * promAnos;
		
		return resultado;
	}
	
	public double punto3B(double capital)
	{
		double resultado;
		int frecuenciaCapitalizacion = 4;
        double tasaTrimestral = promAnos / frecuenciaCapitalizacion;
        double numeroDePeriodos = frecuenciaCapitalizacion * 1;
        double capitalFinal = capital * Math.pow((1 + tasaTrimestral), numeroDePeriodos);
    
        resultado = capitalFinal - capital;
		
		return resultado;
	}
	
	public double punto3C(double capital)
	{
		double resultado;
		int frecuenciaCapitalizacion = 12;
        double tasaMensual = promAnos / frecuenciaCapitalizacion;
        double numeroDePeriodos = frecuenciaCapitalizacion * 1;
        double capitalFinal = capital * Math.pow((1 + tasaMensual), numeroDePeriodos);
    
        resultado = capitalFinal - capital;
		
		return resultado;
	}
	

}
