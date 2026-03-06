
package gerenciamentonotas;

import java.util.Scanner;
import java.util.ArrayList;

public class GerenciamentoNotassss {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        float nota;
        String nome;
        ArrayList<String> listaNomes = new ArrayList<>();
        ArrayList<Float> listaNotas = new ArrayList<>();
        float soma = 0;
        int opcao = 0;
        
        do { 
            System.out.println("==== Menu de Notas =====");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Ver relátorio e Média");
            System.out.println("3 - Sair");
            System.out.println("4 - Limpar dados");
            opcao = teclado.nextInt();
            teclado.nextLine();
            
            switch(opcao){
                case 1: 
        System.out.println("Qual nome do aluno?");
        nome = teclado.nextLine();
        listaNomes.add(nome);
        System.out.println("Qual a nota do aluno?");
        nota =teclado.nextFloat();
        listaNotas.add(nota);
        teclado.nextLine(); 
        if (nota >= 6) {
        System.out.println("Você passou de ano! " +nome+ ", Parabéns!  ");
        }
        else
        System.out.println("Você ficou de recuperação!" + nome+ ", Que pena!");
        
        System.out.println("-----------------------------------");
            break;
        
        
                case 2 : 
                    if (listaNomes.isEmpty()){
                        System.out.println("Não existem alunos cadastrados!");
                    }
                    else {
                    soma = 0;
        for (int i = 0; i < listaNomes.size(); i++){
           System.out.println(listaNomes.get(i) + " - Nota: " + listaNotas.get(i));
        soma += listaNotas.get(i);
        }
        float mediaTurma = soma / listaNomes.size();
        System.out.printf("a média da turma é de: %.2f%n", mediaTurma);
                    } break;
            
               case 3 : System.out.println("Encerrando o sistema...");
               break;
               
               case 4: listaNomes.clear();
             listaNotas.clear();
             System.out.println("Dados apagados com sucesso!");
             break;
           
               default:
        System.out.println("Opção inválida!");
        break;
               
        
            }
        }
                while (opcao != 3);
        }
}