package treino_aula;


import java.util.Random;
import java.util.Scanner;


public class Treino_Aula {


    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
     int i = 0,nota,nota2,nota3,media,parar,num,num2,resp,soma,pares = 0,impares = 0;
     String sair,sim;
     
 /* Exercicio 1
     
    do {
        System.out.println("Hello World!");
        i++;
        
    }
    
    while (i < 11);
    
*/  
    
/* Exercicio 2
     
    for (i=1;i<=50;i++) {
    if (i % 2 == 0){
    System.out.println(i);
    }
}
*/

/* Exercicio 3

do {
System.out.println("Digite sua primeira nota");
nota = sc.nextInt();
System.out.println("Digite sua segunda nota");
nota2 = sc.nextInt();
System.out.println("Digite sua terceira nota");
nota3 = sc.nextInt();

media = (nota + nota2 + nota3) / 3;
        System.out.println("Sua media e: " + media);
        System.out.println("Deseja calcular outra nota? \n [Sim] \n [Nao]");
        Sim = sc.next();
        
}
while ("Sim".equals(Sim));
*/


/* Exercicio 4
parar = 0;
System.out.println("Quando quiser parar digite 1");

do {
    i++;
    System.out.println(i);    
    parar = sc.nextInt();
}

while (parar > 1);


*/ 

/* Exercicio 5 
        System.out.println("Digite um numero entre 12 e 20");
        num = sc.nextInt();
        
        do {
        if (num < 12 ^ num > 20){
            System.out.println("Entrada invalida \nDigite um numero entre 12 e 20");
            num = sc.nextInt();
        }
         }
        while (num < 12 ^ num > 20 );
        
        System.out.println("Voce digitou o numero " + num);

*/

/*
 //Exercicio 6
       Random numero = new Random();
       int randomNumero = numero.nextInt(10) + 0;
       System.out.println("Tentar acertar o numero aleatorio que estou pensando entre 0 e 10");
       num = sc.nextInt();
       
       do {
       if (num != randomNumero){
           System.out.println("Numero errado, tente outro numero");
           i++;
           num = sc.nextInt();
       }
       }
       while (num != randomNumero);
        System.out.println("Voce acertou em " + i + " tentativas");
                       
*/

/* Exercicio 3 (lista 2)

    for (i=1;i<=100;i++) {
    if (i % 2 == 0){
    System.out.println(i);
    }
}

*/ 


/* Exercicio 4 (lista 2)

        System.out.println("Digite um numero inteiro entre 0 e 10");
        num = sc.nextInt();
        if (num < 0 ^ num > 10) {
            System.out.println("Numero invalido");
        }else{
            for (i=1;i <=10;i++){
                soma = i * num;
                System.out.println(num + " * " + i + " = " + soma);
            }
        }

*/


/* Exercicio 5 (lista 2)
        System.out.println("Digite uma idade");
        nota = sc.nextInt();
        soma = nota;
        System.out.println("Deseja digitar outra idade? \n[Sim] \n[Nao]");
        sim = sc.next();
        do{
            
        
        if ("Sim".equals(sim)){
            i++;
            System.out.println("Digite a proxima idade");
            nota = sc.nextInt();
            soma = soma + nota;
            System.out.println("Deseja digitar outra idade? \n[Sim] \n[Nao]");
            sim = sc.next();
        }
               
        }while ("Sim".equals(sim));

            media = soma / (i + 1);
            System.out.println("A media das idades inseridas e: " +  media);

*/

/* Exercicio 6 (lista 2)
        System.out.println("Digite 10 numeros inteiros");
        
        do{
        num = sc.nextInt();   
        System.out.println("Proximo numero");
        i++;
        if (num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }while (i < 10);
        
        
        System.out.println("Desses 10 numeros " + pares + " sao pares e " + impares + " sao impares");

*/       

/* Exercicio 7 (lista 2)
        
        System.out.println("Calculadora de subtracoes");       
        System.out.println("Digite os 2 numeros que voce deseja substrair");
        
        for (i=1;i<=3;i++){
        num = sc.nextInt();
            System.out.println("Proximo numero");
        num2 = sc.nextInt();
        soma = num - num2;
        System.out.println("O resultado dessa substracao e: " + soma);
        if (i < 3){
            System.out.println("\nProxima substracao");
        }else{
            
        }
        }

*/
               
/* Exercicio 8 (lista 2)

for (i=1;i<101;i++){
        if (i % 3 == 0 && i % 5 == 0){
        System.out.print(" fizz buzz");
    }else{
    if (i % 3 == 0){
        System.out.print(" fizz");  
    }
    if (i % 5 == 0){
        System.out.print(" buzz");
    }
        }
    System.out.println(" " + i);
}
              
*/

    }
     }