package ClasseAbstratan;

public class ObjetoAnimal {

	public static void main(String[] args) {
		Lobo ObjetoLobo = new Lobo("Canis lupus", "Macho", "Cinza");
		System.out.println("---Lobo---");
		ObjetoLobo.dormir();
		ObjetoLobo.caminhar();
		ObjetoLobo.correr();
		ObjetoLobo.emitirSom();
		System.out.println("--------------------------");
		
	
	    Leao ObjetoLeao = new Leao("Panthera leo", "Macho", "Amarelo");
	    System.out.println("---Leao---");
	    ObjetoLeao.dormir();
	    ObjetoLeao.caminhar();
	    ObjetoLeao.correr();
	    ObjetoLeao.emitirSom();
	    System.out.println("--------------------------");
	    

        Tigre ObjetoTigre = new Tigre("Panthera tigris", "Fêmea", "Laranja-avermelhada com listras pretas");
        System.out.println("---Tigre---");
        ObjetoTigre.dormir();
        ObjetoTigre.caminhar();
        ObjetoTigre.correr();
        ObjetoTigre.emitirSom();
        System.out.println("--------------------------");
        
        Cachorro ObjetoCachorro = new Cachorro("Canis lupus familiaris", "Fêmea", "Laranja e branco");
        System.out.println("---Cachorro---");
        ObjetoCachorro.dormir();
        ObjetoCachorro.caminhar();
        ObjetoCachorro.correr();
        ObjetoCachorro.emitirSom();
        System.out.println("--------------------------");
        
        Gato ObjetoGato = new Gato("Felis catus", "Macho", "Preto");
        System.out.println("---Gato---");
        ObjetoGato.dormir();
        ObjetoGato.caminhar();
        ObjetoGato.correr();
        ObjetoGato.emitirSom();
        System.out.println("--------------------------");
	}
}

        
        
        

