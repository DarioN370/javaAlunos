public class AlunoTeste {
    public static void main(String[] args) {
        
        //instanciando o objeto
        Aluno aluno1 = new Aluno();

        //declarando valores aos atributos
        aluno1.nome = "Dario Miranda";
        aluno1.curso = "Analise e Desenvolvimento de Sistemas";
        aluno1.idade = 22;

        //aqui eu estou chamando os metodos
        aluno1.assistirAula();
        aluno1.fazerProva();
        aluno1.calcularNota();
    }
}