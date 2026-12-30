package Application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import entities.Produtos;

public class App {

	public static void main(String[] args) {
//		Fazer um programa para ler o caminho de um arquivo .csv
//		contendo os dados de itens vendidos. Cada item possui um
//		nome, preço unitário e quantidade, separados por vírgula. Você
//		deve gerar um novo arquivo chamado "summary.csv", localizado
//		em uma subpasta chamada "out" a partir da pasta original do
//		arquivo de origem, contendo apenas o nome e o valor total para
//		aquele item (preço unitário multiplicado pela quantidade),
//		conforme exemplo.
		
		// 1) Fazer um programa para ler o caminho de um arquivo .csv contendo os dados de itens vendidos.
		// 2) Vou pegar os produtos de cada linha
		// 3) Vou criar um novo arquivo chamado summary.csv no caminho C:\\ativ\\out\\summary.csv
		// 4) Adicionar nesse arquivo as informações de cada produto que é apenas o nome e o valor total
		
		Locale.setDefault(Locale.US);
		
		String path = "C:\\ativ\\arq.csv";
		File pathFile = new File(path);
		List<Produtos> listProdutos = new ArrayList<>();
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line = br.readLine();
			
			while(line != null) {
				String[] lineProdutos = line.split(",");
				Produtos produto = new Produtos(lineProdutos[0], Double.parseDouble(lineProdutos[1]), Integer.parseInt(lineProdutos[2]));
				listProdutos.add(produto);
				line = br.readLine();
			}
			
			System.out.println("Leitura do arquivo arq.csv realizada");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		boolean success = new File(pathFile.getParent() + "\\\\out").mkdir();
		System.out.println("Directory created successfully: " + success);

		String pathSummary = pathFile.getParent() + "\\out\\summary.csv";
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(pathSummary))) {
			for (Produtos produtos : listProdutos) {
				String line = produtos.getNome() + "," + String.format("%.2f", produtos.valorTotal());
				bw.write(line);
				bw.newLine();
			}
			
			System.out.println("Escrita do arquivo summary.csv realizada");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
