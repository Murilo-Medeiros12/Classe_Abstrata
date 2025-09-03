package Atividade_ClasseAbstrata;

		public class Principal {

		    public static void main(String[] args) {

		        Animal cachorro = new Cachorro("Rex", "Macho", "Vira-lata");
		        Animal lobo = new Lobo("Augusto", "Macho", "Cachorro do Mato");
		        Animal gato = new Gato("Mimi", "Fêmea", "Siamês");
		        Animal leao = new Leao("Roberto","Macho","Leao africano");

		        System.out.println(cachorro);
		        cachorro.emitirSom();

		        System.out.println("--------------------");

		        System.out.println(lobo);	
		        lobo.emitirSom();

		        System.out.println("--------------------");

		        System.out.println(gato);
		        gato.emitirSom();
		        
		        System.out.println("--------------------");

		        System.out.println(leao);
		        gato.emitirSom();
		    }			
		}
