package aprendizado;

import java.util.Locale;
import java.util.Scanner;

public class scannerEntradaDados_next_nextInt_nextDouble_nextLine_ {

	public static void main(String[] args) {
		
		//		De forma objetiva e técnica, os métodos next(), nextInt(), nextDouble(), nextLine(), etc., 
		//da classe java.util.Scanner são mecanismos para extrair e analisar (fazer o parsing) de dados de um fluxo de entrada 
		//(como System.in). O comportamento de cada um é definido pela forma como tratam os delimitadores.
		//
		//		Por padrão, o Scanner utiliza o espaço em branco (espaços, tabulações \t, quebras 
		//de linha \n) como delimitador para separar a entrada em "tokens".
		//
		//		Análise Técnica dos Métodos Principais
		//		1. sc.next()
		//		Objetivo: Ler e retornar o próximo token do fluxo de entrada como uma String.
		//
		//		Funcionamento Técnico:
		//
		//		Descarta quaisquer delimitadores iniciais (espaços em branco) que existam na posição atual do cursor.
		//
		//		Começa a ler os caracteres que não são delimitadores.
		//
		//		Para de ler assim que encontra o primeiro delimitador (espaço, tabulação ou quebra de linha).
		//
		//		Retorno: java.lang.String.
		//
		//		Posição do Cursor: O cursor de leitura é posicionado imediatamente após o token lido, mas antes do delimitador 
		//que o finalizou. O delimitador não é consumido da stream.
		//
		//		Exemplo:
		//		Se a entrada for    Java   100 e você chamar sc.next(), ele:
		//
		//		Ignora os espaços iniciais.
		//
		//		Lê "Java".
		//
		//		Para no espaço após "Java".
		//
		//		Retorna a string "Java". O cursor fica posicionado antes do espaço que separa "Java" de "100".
		//
		//		2. sc.nextInt(), sc.nextDouble(), sc.nextBoolean() etc.
		//		Objetivo: Ler o próximo token e tentar convertê-lo (fazer o parse) para o tipo primitivo correspondente.
		//
		//		Funcionamento Técnico:
		//
		//		Internamente, opera de forma muito similar ao sc.next() para localizar e extrair o token.
		//
		//		Após extrair o token como uma string (ex: "123"), ele tenta convertê-lo para o tipo de dado alvo (int, double, etc.).
		//
		//		Se a conversão falhar (ex: o token é "texto" e o método é nextInt()), uma exceção java.util.InputMismatchException 
		//é lançada em tempo de execução.
		//
		//		Retorno: O tipo primitivo correspondente (int, double, boolean, long, float, byte, short).
		//
		//		Posição do Cursor: Idêntica à do sc.next(). O cursor fica posicionado após o token lido, mas antes do delimitador 
		//(geralmente a quebra de linha \n deixada pelo Enter).
		//
		//		Exemplo:
		//		Se a entrada for 25 e o usuário pressionar Enter, o buffer de entrada contém 25\n.
		//
		//		sc.nextInt() lê e consome os caracteres "2" e "5".
		//
		//		Converte "25" para o valor inteiro 25.
		//
		//		Retorna o int 25.
		//
		//		O cursor fica posicionado após o '5', deixando o \n no buffer de entrada.
		//
		//		3. sc.nextLine()
		//		Objetivo: Ler e retornar toda a sequência de caracteres desde a posição atual do cursor até o final da linha.
		//
		//		Funcionamento Técnico:
		//
		//		Este método não utiliza os delimitadores de espaço em branco para parar a leitura.
		//
		//		Ele lê todos os caracteres, incluindo espaços, a partir da posição atual do cursor.
		//
		//		A leitura para exclusivamente ao encontrar uma quebra de linha (\n).
		//
		//		Retorno: java.lang.String.
		//
		//		Posição do Cursor: A quebra de linha (\n) é lida e consumida do fluxo, e o cursor é posicionado no início da 
		//linha seguinte. A string retornada não inclui a quebra de linha.
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int x;
		double y;
		
		x = sc.nextInt(); //formato para números inteiros
		y = sc.nextDouble(); //formato para número flutuante
		System.out.println("Foi digitado: " + x); //para números inteiro basta concatenar com +
		System.out.printf("Foi digitado: %.2f%n", y); //para trazer os dados concatenados, basta idnicar a variável ao final. 
		//Caso queira que o resultado seja com ponto, ou para digitar que seja com ponto, é preciso declarar o Locale.setDefault. 
		
		sc.close();
	}

}
