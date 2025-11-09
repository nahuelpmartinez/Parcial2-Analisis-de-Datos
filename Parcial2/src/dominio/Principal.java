package dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner lector = new Scanner(System.in);
		
		Banco provincia = new Banco("Provincia");
		Banco nacion = new Banco("Nación");
		Banco hipotecario = new Banco("Hipotecario");
		
		List<Banco> listaBancos = new ArrayList();
		listaBancos.add(0, provincia);
		listaBancos.add(1, nacion);
		listaBancos.add(2, hipotecario);
		
		System.out.println("Ingrese el capital inicial:");
		double capital = lector.nextDouble();
		System.out.println("");
		
		for (Banco banco : listaBancos)
		{
			System.out.println("Ingrese los plazos fijos ofrecidos por el Banco " + banco.getNombre() + " en los ultimos 3 años");
			System.out.println("Año 2023: ");
			double ano2023 = lector.nextDouble();
			System.out.println("Año 2024: ");
			double ano2024 = lector.nextDouble();
			System.out.println("Año 2025: ");
			double ano2025 = lector.nextDouble();
			
			double promedio = ((ano2023 + ano2024 + ano2025) / 3) / 100;
			banco.setPromAnos(promedio);
		}
				
		double maxCapitalFinal = 0.0;
		String nombreBanco = "";
		double mejorTNA = 0.0;

		System.out.println("");
		System.out.println("Capital inicial: " + capital);
		System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
		for (Banco banco : listaBancos) {


		    double capitalFinalA = banco.punto3A(capital);
		    double capitalFinalB = banco.punto3B(capital);
		    double capitalFinalC = banco.punto3C(capital);
		    double capitalFinalDeEsteBanco = Math.max(capitalFinalA, Math.max(capitalFinalB, capitalFinalC));

		    if (capitalFinalDeEsteBanco > maxCapitalFinal) 
		    {
		        maxCapitalFinal = capitalFinalDeEsteBanco;
		        nombreBanco = banco.getNombre();
		        mejorTNA = banco.getPromAnos();
		    }

		    System.out.println("Banco " + banco.getNombre());
			System.out.println("-------------------");
			System.out.printf("TNA promedio ultimos 3 años: %.2f%%", (banco.getPromAnos() * 100));
			System.out.println("");
			System.out.printf("Inversión por un año completo con la tasa anual promedio: %.2f", banco.punto3A(capital));
			System.out.println("");
			System.out.printf("Inversión por trimestres, calculando el rendimiento y reinvirtiendo el capital ganado al finalizar cada trimestre: %.2f", banco.punto3B(capital));
			System.out.println("");
			System.out.printf("Inversión por meses, calculando el rendimiento y reinvirtiendo el capital ganado al finalizar cada mes: %.2f", banco.punto3C(capital));
			System.out.println("");
			
			System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
		}

		System.out.println("Evaluación de Conveniencia:");
		System.out.printf("El banco más conveniente para invertir es: %s\n", nombreBanco);
		System.out.printf("Con una TNA promedio de: %.2f%%\n", (mejorTNA * 100));
		System.out.printf("Y un máximo capital final (con capitalización mensual) de: %.2f\n", maxCapitalFinal);
		System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");

	}

}

