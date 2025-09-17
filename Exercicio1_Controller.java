//4 cavaleiros caminham por um corredor, simultaneamente, de 2 a 4 m por 50 ms. O corredor é
//escuro, tem 2 km e em 500 m, há uma única tocha. O cavaleiro que pegar a tocha, aumenta sua
//velocidade, somando mais 2 m por 50 ms ao valor que já fazia. Em 1,5 km, existe uma pedra
//brilhante. O cavaleiro que pegar a pedra, aumenta sua velocidade, somando mais 2 m por 50 ms
//ao valor que já fazia (O cavaleiro que já detém a tocha não poderá pegar a pedra). Ao final dos 2
//km, os cavaleiros se deparam com 4 portas e, um por vez pega uma porta aleatória (que não pode
//repetir) e entra nela. Apenas uma porta leva à saída. As outras 3 tem monstros que os devoram.

package controller;

import java.util.concurrent.Semaphore;

public class Exercicio1_Controller extends Thread {
	
	private Semaphore semaforo;
	private Semaphore semaforo2;
	private int cavaleiro;
	private int permissao;
	private static int portaPremiada = (int) (Math.random() * 4) + 1;
	private static boolean pegouTocha = false;
	private static boolean pegouPedra = false;
	private static int vetorPortas[] = {1, 2, 3, 4};
	private int boost = 0;

	public Exercicio1_Controller(int cavaleiro, int permissao, Semaphore semaforo, Semaphore semaforo2) {
		this.cavaleiro = cavaleiro;
		this.permissao = permissao;
		this.semaforo = semaforo;
		this.semaforo2 = semaforo2;
	}
	
	public void run() {
		Caminhar();	
	}
	
	public void Caminhar() {
		int caminhado = 0;
		while (caminhado < 2000) {
			caminhado += 2 + (int)(Math.random() * 3) + boost;
			if (caminhado >= 500 && boost == 0) {
				try {
					semaforo.acquire();
					PegarTocha();	
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					semaforo.release();
				}
			}
			if (caminhado >= 1500 && boost == 0) {
				try {
					semaforo2.acquire();
					PedraBrilhante();
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					semaforo2.release();
				}
			}
			try {
				sleep(50);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Cavaleiro " +cavaleiro+ " ja caminhou " +caminhado+ "m");
		}
		Portas();
		
		
	}
		
	public void PegarTocha() {
		if (!pegouTocha) {
			boost += 2;
			pegouTocha = true;
			System.out.println("Cavaleiro " +cavaleiro+ " pegou a TOCHA!");

		}
	}
	
	public void PedraBrilhante() {
		if (pegouPedra == false) {
			boost += 2;
			pegouPedra = true;
			System.out.println("Cavaleiro " +cavaleiro+ " pegou a PEDRA BRILHANTE!");
		}
	}
	
	public void Portas() {
		int portaEscolhida;
		do {
			portaEscolhida = (int) (Math.random() * 4) + 1;
		} while ((vetorPortas[portaEscolhida - 1]) == 0);
		if (portaEscolhida == portaPremiada) {
			System.out.println("Cavaleiro " +cavaleiro+ " saiu com VIDA!");
		}
		else {
			System.out.println("Cavaleiro " +cavaleiro+ " foi DEVORADO POR UM MONSTRO!");
			vetorPortas[portaEscolhida - 1] = 0;
		}
		
	}
	
	

}
