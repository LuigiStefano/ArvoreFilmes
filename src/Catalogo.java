public class Catalogo {
    private Filme filme;
    private Catalogo esquerda;
    private Catalogo direita;

    public Catalogo() {
        this.filme = null;
        this.esquerda = null;
        this.direita = null;
    }

    public Catalogo(Filme filme) {
        this.filme = filme;
        this.esquerda = null;
        this.direita = null;
    }

    public boolean estaVazio() {
        return this.filme == null;
    }

    public void inserirFilme(Filme novo) {
        if (estaVazio()) {
            this.filme = novo;
        } else {
            Catalogo catalogo = new Catalogo(novo);
            if (novo.getCodigo() < this.filme.getCodigo()) {
                if (this.esquerda == null) {
                    this.esquerda = catalogo;
                } else {
                    this.esquerda.inserirFilme(novo);
                }
            } else if (novo.getCodigo() > this.filme.getCodigo()) {
                if (this.direita == null) {
                    this.direita = catalogo;
                } else {
                    this.direita.inserirFilme(novo);
                }
            } else {
                System.out.println("Erro: Codigo já cadastrado");

            }
        }
    }

    public Filme buscarFilme(String nome) {
        if (estaVazio()) {
            return null;
        }
        if (this.filme.getNome().equalsIgnoreCase(nome)) {
            return this.filme;
        }
        if (this.esquerda != null) {
            Filme naEsquerda = this.esquerda.buscarFilme(nome);
            if (naEsquerda != null) {
                return naEsquerda;
            }
        }
        if (this.direita != null) {
            return this.direita.buscarFilme(nome);
        }
        return null;
    }

    public void exibirEmOrdem() {
        if (estaVazio()) {
            return;
        }
        if (this.esquerda != null) {
            this.esquerda.exibirEmOrdem();
        }
        System.out.println("\n=====================");
        System.out.println(this.filme);

        if (this.direita != null) {
            this.direita.exibirEmOrdem();
        }
    }

    public void exibirEmPreOrdem() {
        if (estaVazio()) {
            return;
        }
        System.out.println("\n=====================");
        System.out.println(this.filme);

        if (this.esquerda != null) {
            this.esquerda.exibirEmPreOrdem();
        }
        if (this.direita != null) {
            this.direita.exibirEmPreOrdem();
        }
    }

    public void exibirEmPosOrdem() {
        if (estaVazio()) {
            return;
        }

        if (this.esquerda != null) {
            this.esquerda.exibirEmPosOrdem();
        }
        if (this.direita != null) {
            this.direita.exibirEmPosOrdem();
        }

        System.out.println("\n=====================");
        System.out.println(this.filme);
    }

    public Filme maiorCodigo(){
        if (estaVazio()){
            return null;
        }
        if (this.direita == null){
            return this.filme;
        }
        return this.direita.maiorCodigo();
    }
    public Filme menorCodigo(){
        if (estaVazio()){
            return null;
        }
        if (this.esquerda == null){
            return this.filme;
        }
        return this.esquerda.menorCodigo();
    }
    public int quantidadeFilmes(){
        if (estaVazio()){
            return 0;
        }
        int qtdEsquerda = 0;
        int qtdDireita = 0;

        if (this.esquerda != null){
            qtdEsquerda = this.esquerda.quantidadeFilmes();
        }
        if (this.direita != null){
            qtdDireita = this.direita.quantidadeFilmes();
        }
        return 1 + qtdEsquerda + qtdDireita;
    }

    public int altura(){
        if (estaVazio()){
            return -1;
        }
        int alturaEsquerda = -1;
        int alturaDireita = -1;

        if (this.esquerda != null){
            alturaEsquerda = this.esquerda.altura();
        }
        if(this.direita != null) {
            alturaDireita = this.direita.altura();
        }

        if(alturaEsquerda > alturaDireita){
            return 1 + alturaEsquerda;
        } else {
            return 1 + alturaDireita;
        }
    }
    public void filmesAcimaDaNota(double nota){
        if (estaVazio()){
            return;
        }

        if (this.esquerda != null) {
            this.esquerda.filmesAcimaDaNota(nota);
        }
        if (this.filme.getNota() > nota) {
            System.out.println("\n=====================");
            System.out.println(this.filme);
        }

        if (this.direita != null) {
            this.direita.filmesAcimaDaNota(nota);
        }
    }

    public Catalogo removerFilme(int codigo) {
        if (estaVazio()) {
            return this;
        }
        if (codigo < this.filme.getCodigo()) {
            if (this.esquerda != null) {
                this.esquerda = this.esquerda.removerFilme(codigo);
            }
        } else if (codigo > this.filme.getCodigo()) {
            if (this.direita != null) {
                this.direita = this.direita.removerFilme(codigo);
            }

        } else {
            if (this.esquerda == null) {
                return this.direita;
            } else if (this.direita == null) {
                return this.esquerda;
            }


            Filme substituto = this.direita.menorFilme();
            this.filme = substituto;
            this.direita = this.direita.removerFilme(substituto.getCodigo());
        }
        return this;
    }
    private Filme menorFilme(){
        if (this.esquerda == null){
            return this.filme;
        }
        return this.esquerda.menorFilme();
    }
    }
