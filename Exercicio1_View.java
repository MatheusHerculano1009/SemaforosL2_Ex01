package view;

import controller.Exercicio1_Controller;
import java.util.concurrent.Semaphore;

public class Exercicio1_View {

	public static void main(String[] args) {
		
		int permissao = 1;
		Semaphore semaforo = new Semaphore(permissao);
		Semaphore semaforo2 = new Semaphore(permissao);
				
		for (int cavaleiro = 1; cavaleiro <= 4; cavaleiro++) {
			Exercicio1_Controller t = new Exercicio1_Controller(cavaleiro, permissao, semaforo, semaforo2);
			t.start();
		}

	}

}
