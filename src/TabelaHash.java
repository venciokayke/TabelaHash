import java.util.LinkedList;
import java.util.Random;

class TabelaHash {
        private LinkedList<Pessoa>[] tabela;
        private int tamanho;
        private int numColisoes;

        public TabelaHash(int tamanho) {
            this.tamanho = tamanho;
            this.tabela = new LinkedList[tamanho];
            for (int i = 0; i < tamanho; i++) {
                tabela[i] = new LinkedList<>();
            }
            this.numColisoes = 0;
        }


    private int funcaoHash(String cpf) {
            return Math.abs(cpf.hashCode()) % tamanho;
        }

        public void inserir(Pessoa pessoa) {
            int indice = funcaoHash(pessoa.cpf);
            if (!tabela[indice].isEmpty()) {
                numColisoes++;
            }
            for (Pessoa p : tabela[indice]) {
                if (p.cpf.equals(pessoa.cpf)) {
                    System.out.println("Erro: CPF ja cadastrado!");
                    return;
                }
            }
            tabela[indice].add(pessoa);
        }

        public Pessoa buscar(String cpf) {
            int indice = funcaoHash(cpf);
            for (Pessoa p : tabela[indice]) {
                if (p.cpf.equals(cpf)) {
                    return p;
                }
            }
            return null;
        }

         public boolean excluir(String cpf) {
             int indice = funcaoHash(cpf);
             for (Pessoa p : tabela[indice]){
                 if (p.cpf.equals(cpf)) {
                     tabela[indice].remove(p);
                     return true;
                 }
             }
         return false;
        }

        public void imprimirTabela() {
            int[] colisaoPorIndice = new int[tamanho];

            System.out.println("\n--- Tabela Hash ---");

            for (int i = 0; i < tamanho; i++) {
                 System.out.print("Indice " + i + ": ");
                 if (tabela[i].isEmpty()) {
                     System.out.println("Vazio");
                     colisaoPorIndice[i] = 0;
            } else {
                     for (Pessoa p : tabela[i]) {
                         System.out.print(" -> " + p);
                     }
                     System.out.println();

                     colisaoPorIndice[i] = tabela[i].size() - 1;
                 }
                System.out.println("--No índice " + i + ", foram inseridas: " + tabela[i].size() + " pessoas.--");



            }

            System.out.println();

            System.out.println("--- Colisões por índice ---");
            for (int i = 0; i < tamanho; i++) {
                System.out.println("Índice " + i + ": " + colisaoPorIndice[i]);
            }
            System.out.println("---------------------");

            System.out.print("\nNúmero total de colisões registradas: " + numColisoes);


        }

        public void inserirPessoasAutomaticamente(){

            String[] nomes = {"Kayke", "Maria", "Pedro", "Ana", "Lucas", "Beatriz", "Gabriel", "Julia", "Rafael", "Larissa",
                    "Felipe", "Luiza", "Gustavo", "Mariana", "Bruno", "Fernanda", "Thiago", "Amanda", "Diego", "Sofia",
                    "Vitor", "Andrielly", "Leonardo", "Carolina", "Matheus", "Letícia", "Henrique", "Bianca", "Caio",
                    "Natália", "Eduardo", "Rafaela", "Samuel", "Yasmin", "André", "Lorena", "Vinícius", "Alícia",
                    "Murilo", "Cecília", "Davi", "Emanuelly", "Enzo", "Heloísa", "Lorenzo", "Manuela", "Pietro",
                    "Vitória", "Arthur", "Esther", "Cauã"
            };

            Random rand = new Random();

            for (int i = 0; i < 30; i++) {
                String cpf = "";
                for (int j = 0; j < 11; j++) {
                    cpf += rand.nextInt(10);
                };
                String nome = nomes[rand.nextInt(nomes.length)];
                int idade = rand.nextInt(18, 100);
                inserir(new Pessoa(cpf, nome, idade));
            }
            System.out.println("30 pessoas inseridas automaticamente.");

        }
    }
//CPF: 98765432101 | Nome: Rodrigo | Idade: 26 -> CPF: 78945354687 | Nome: Eliel | Idade: 26