package com.mycompany.megaexdearray;
import java.util.ArrayList;
import java.util.Collections;
public class MegaExDeArray {

    public static void main(String[] args) {
        
        ArrayList<String> nomes = new ArrayList<>();
        
        //Este metodo adiciona um novo item ao final da lista
        nomes.add("Gilmar");
        nomes.add("Freire");
        System.out.println(nomes);
        
        //Retorna um item na posição indicada
        System.out.printf("O primeiro item é %s \n", nomes.get(0));
        
        //Este metodo substitui o valor da variavel
        nomes.set(1, "Santos");
        System.out.printf("Meu nome na verdade é %s %s \n", nomes.get(0), nomes.get(1));
        
        //Este metodo remove um item da lista
        nomes.remove(0);
        System.out.printf("Lista atualizada %s \n",nomes);
        
        //Retorna quantos elementos tem na lista
        System.out.printf("O tamanho da lista é %s",nomes.size());
        
        //Este metodo limpa toda lista
        nomes.clear();
        System.out.printf("Sua lista atualizada é \n %s",nomes);
        
        //Verifica se contem o item na lista
        nomes.add("Santos");
        System.out.printf("Na minha lista existe 'Gilmar'? %s",nomes.contains("Santos"));
        
        //Este metodo verifica se a lista esta vazia ou não
        System.out.printf("A lista esta vazia? %s", nomes.isEmpty());
        
        //Organiza os elementos em ordem CRESCENTE (importe a classe)
        //import java.util.Collections;
        nomes.add("Carros");
        nomes.add("Pãozin");
        Collections.sort(nomes);
        System.out.printf("Lista em ordem crescente %s\n", nomes);
        
        //Usando forEach para mostrar a lista
        nomes.forEach(nome -> System.out.printf("Ola %s", nome));
        
        //Usando o for de maneira mais pratica
        int contador =1;
        for(String item : nomes) {
            System.out.printf("%d. %s\n", contador, item);
            contador++;
        }
        
             
        
        
    }
}
