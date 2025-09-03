package Banco;

public class ejerciciobanco {
		private String numeroCuenta;
		private String titular;
		private double saldo;
		
		public ejerciciobanco(String numeroCuenta, String titular, double saldo) {
	this.numeroCuenta = numeroCuenta;
	this.titular= titular;
	this.saldo = saldo;
	}
		
		public String getNumeroCuenta() {
	return numeroCuenta;
	}
	public String getTitular() {
	return titular;
	}
	
}


