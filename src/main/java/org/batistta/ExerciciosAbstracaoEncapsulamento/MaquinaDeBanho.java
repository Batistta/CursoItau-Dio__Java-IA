package org.batistta.ExerciciosAbstracaoEncapsulamento;

public class MaquinaDeBanho {
    private int qtdAgua;
    private int qtdShampoo;
    private String estadoMaquina;
    private boolean presencaAnimal;
    private String estadoLimpezaAnimal;

    public MaquinaDeBanho(){
        this.estadoMaquina = "limpa";
        this.presencaAnimal = false;
        this.qtdAgua = 0;
        this.qtdShampoo = 0;
        this.estadoLimpezaAnimal = "Sem animal";
    }

    public void banho(){
        if(!this.presencaAnimal){
            System.out.println("Não ha um animal na maquina");
            return;
        }
        if (this.estadoLimpezaAnimal.equals("limpo")){
            System.out.println("O animal ja esta limpo");
            return;
        }
        if(this.qtdAgua<10){
            System.out.println("Agua insuficiente para banho");
            return;
        }
        if (this.qtdShampoo<2){
            System.out.println("shampoo insuficiente para banho");
            return;
        }
        this.qtdAgua -= 10;
        this.qtdShampoo -=2;
        this.estadoLimpezaAnimal = "limpo";
        this.estadoMaquina = "suja";
    }

    public void abastecerAgua(){
        this.qtdAgua = Math.min(this.qtdAgua + 2, 30);
    }

    public void abastecerShampoo(){
        this.qtdShampoo  = Math.min(this.qtdShampoo + 2, 10);
    }

    public boolean verificarPresencaAnimal(){
        return this.presencaAnimal;
    }

    public void adicionarAnimal(){
        if(this.presencaAnimal || this.estadoMaquina.equals("suja")) return;
        this.presencaAnimal = true;
        this.estadoLimpezaAnimal = "sujo";
    }

    public void removerAnimal(){
        if(this.presencaAnimal && !this.estadoLimpezaAnimal.equals("sujo")) {
            this.presencaAnimal = false;
    this.estadoLimpezaAnimal = "Sem animal";
        }
    }

    public void limparMaquina(){
        if (this.estadoMaquina.equals("limpa")){
            System.out.println("Maquina ja limpa");
            return;
        }
        if (verificarPresencaAnimal()){
            System.out.println("ha um animal na maquina");
            return;
        }
        if (this.qtdShampoo<1){
            System.out.println("shampoo insuficiente para limpeza da maquina");
            return;
        }
        if (this.qtdAgua<3){
            System.out.println("Agua insuficiente para limpeza da maquina");
            return;
        }
        this.qtdAgua-=3;
        this.qtdShampoo-=1;
        this.estadoMaquina = "limpa";
    }

    public void consultarRecursos(){
        System.out.printf("Agua: %d\nShampoo: %d",this.qtdAgua,this.qtdShampoo);
    }

}
