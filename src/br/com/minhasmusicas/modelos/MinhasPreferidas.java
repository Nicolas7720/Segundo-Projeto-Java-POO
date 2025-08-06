package br.com.minhasmusicas.modelos;

public class MinhasPreferidas {
    public void incluir(Audio a){
        if (a.getClassificacao() >= 8){
            System.out.println(a.getTitulo() + " é considerado sucesso absoluto");
        } else {
            System.out.println("Exelente opção para ouvir em outro momento");
        }
    }
}
