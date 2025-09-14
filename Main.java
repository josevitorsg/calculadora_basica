import java.util.Scanner;




public class Main {
	public static void main(String[] args){

	int num1;
	int num2;
	int resultado;
	int escolha;
	boolean calculadora = true;


	Scanner entradaUsuario = new Scanner(System.in);
	System.out.println("------Calculadora------");
while(calculadora){
	System.out.println("Digite o que gostaria de fazer:\n 1 - Soma\n 2 - Subtração\n 3 - Multiplicação\n 4 - Divisão.\n 5 - Sair");
	escolha = entradaUsuario.nextInt();
	if(escolha == 5){
		calculadora = false;
	}else{



	System.out.print("Digite um número: ");
	num1 = entradaUsuario.nextInt();

	System.out.print("Digite o segundo número: ");
	num2 = entradaUsuario.nextInt();

	do{
		switch(escolha) {

		case 1:
			resultado = num1 + num2;
			System.out.println(resultado);
			continue;
		case 2: 
			resultado = num1 - num2;
			System.out.println(resultado);
			continue;
		case 3:
			resultado = num1 * num2;
			System.out.println(resultado);
			continue;
		case 4:
			resultado = num1 / num2;
			System.out.println(resultado);
			continue;

		default:
			String valor = "Digite um número valido.";
		}
	}while (escolha == 5);
}
}












	}
}