public class Filme {
    private int codigo;
    private String nome;
    private String genero;
    private int anoDeLancamento;
    private double nota;

    public Filme(int codigo, String nome, String genero, int anoDeLancamento, double nota) {
        this.codigo = codigo;
        this.nome = nome;
        this.genero = genero;
        this.anoDeLancamento = anoDeLancamento;
        this.nota = nota;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public double getNota() {
        return nota;
    }


    @Override
    public String toString() {
        return  " Codigo: " + codigo +
                "\n Nome: " + nome +
                "\n Ano de Lançamento: " + anoDeLancamento +
                "\n Genero: "+ genero +
                "\n Nota: " + nota;
    }
}
