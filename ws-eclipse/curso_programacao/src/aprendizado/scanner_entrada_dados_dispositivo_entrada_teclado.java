package aprendizado;
import java.util.Scanner;

public class scanner_entrada_dados_dispositivo_entrada_teclado {

	public static void main(String[] args) {

		// Scanner: Para fazer entrada de dados, é preciso criar um o jeto do tipo "SCANNER", da seguinte forma:
		//
		//De forma objetiva e técnica, a linha Scanner sc = new Scanner(System.in); executa as seguintes ações em Java:
		//
		// 		Scanner sc:
		//		Declaração de Variável de Referência: Declara uma variável chamada sc.
		//		Tipo:
		//*O tipo dessa variável é Scanner, uma classe que pertence ao pacote java.util. Esta classe é projetada para analisar 
		//(do inglês parse) tipos primitivos e strings a partir de um fluxo de entrada.
		//
		//		= new Scanner(System.in):
		//*new Scanner(...): Esta é a instanciação de um objeto. O operador new aloca memória no Heap para um novo objeto do tipo Scanner. 
		//Em seguida, ele invoca o construtor da classe Scanner para inicializar este objeto.
		//*(...) - Construtor: O construtor é um método especial que cria o objeto. Neste caso, ele requer um argumento que especifica a fonte 
		//(source) dos dados a serem analisados.
		//*System.in: Este é o argumento passado para o construtor. System.in é um campo estático e final (static final) 
		//da classe java.lang.System. Ele é uma instância de java.io.InputStream e representa o fluxo de entrada padrão (standard input stream).
		//Por padrão, este fluxo está vinculado à entrada do teclado no console. Ele fornece dados como um fluxo de bytes brutos.
		//*= - Atribuição: O operador de atribuição pega a referência (o endereço de memória) do objeto Scanner recém-criado no Heap e
		//a armazena na variável de referência sc que reside na Stack.
		//
		//Resumo Técnico
		//A instrução completa cria um objeto Scanner que é "conectado" ao fluxo de entrada padrão do sistema (System.in). 
		//O papel do Scanner é atuar como um adaptador ou decorador (decorator), adicionando uma camada de abstração sobre o InputStream. 
		//Enquanto System.in lê dados como bytes brutos e de baixo nível, o objeto Scanner (sc) interpreta esses bytes e os 
		//converte em tipos de dados mais úteis e de alto nível, como int, double, String (uma linha inteira), etc., 
		//através de métodos como sc.nextInt(), sc.nextDouble() e sc.nextLine().
		//
		//Em suma, a linha instancia um parser de dados (Scanner) que lê sua entrada do teclado (System.in), 
		//permitindo que o programa receba e processe dados inseridos pelo usuário de forma estruturada.

		//PARA QUE A VARIÁVEL SCANNER ESTEJA FUNCIONAL, É PRECISO DECLARAR O "IMPORT JAVA.UTIL.SCANNER;" E AO FINAL DO USO, É PRECISO
		//COLOCAR SC.CLOSE(); => QUANDO NÃO É MAIS NECESSÁRIO USAR O OBJETO "SC".

		Scanner sc = new Scanner(System.in);

		String x;
		x = sc.next();
		
		System.out.println("Você digitou: " + x);

		sc.close();
	}

}
