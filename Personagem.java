public class Personagem {
    private String nome;

    public Personagem(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public static void main(String[] args) {
        Personagem personagem = new Personagem(args[0]);

        if(args.length == 0){
            System.out.println("Você precisa informar o nome do personagem, bobo.");
            System.out.println("Criado por Gabriel Giovanini");
            System.exit(0);
        } else{
            System.out.println("O nome do personagem é naruto" + personagem.getNome());
            System.out.println("Criado por Gabriel Giovanini");
        }
    }
}

