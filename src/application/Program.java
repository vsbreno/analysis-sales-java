package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Sales;
import model.enums.Months;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner scan = new Scanner(System.in);
		String path = "D:\\test\\input.txt";
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			
			String line = br.readLine();
			
			List<Sales> list = new ArrayList<>();
			
			while(line != null) {
				String[] fields = line.split(",");
				list.add(new Sales(fields[0], Months.valueOf(fields[1]), Double.parseDouble(fields[2])));
				
				line = br.readLine();
			}
			
			Double totalValue = list.stream()
			.map(x -> x.getValor())
			.reduce(0.0, (x, y) -> x + y);
			System.out.println("Valor total das vendas: R$ " + String.format("%.2f", totalValue));
			
			
			System.out.print("Entre com o nome do Vendedor para mostrar a soma das vendas: ");
			String vendedor = scan.nextLine();
			
			Double somaTotalVendedor = list.stream()
					.filter(x -> x.getSeller().equals(vendedor))
					.map(x -> x.getValor())
					.reduce(0.0, (x, y) -> x + y);
			System.out.println("Soma de vendas do " + vendedor + ": R$ " + String.format("%.2f", somaTotalVendedor));
			
			String nameMostSaleSeller = list.stream()
					.max(Comparator.comparingDouble(x -> x.getValor()))
			        .map(x -> x.getSeller())
			        .orElse("Nenhum vendedor encontrado");
			System.out.println("Vendedor com maior valor em única venda: " + nameMostSaleSeller);
		}
		catch(IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		scan.close();
	}
}
