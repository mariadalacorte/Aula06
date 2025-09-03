package ClasseAbstratan;

public abstract class Veiculos {
	private String placa;
	private String modelo;
	private String cor;
	private int ano;

	public Veiculos (String placa, String modelo, String cor, int ano) {
		this.placa = placa;
		this.modelo = modelo;
		this.cor = cor;
		this.ano = ano;
	}

	// gerar getters e setters
	public abstract void acelerar();

	public abstract void frear();

	public abstract void virar();

	public abstract void ligar();
}

