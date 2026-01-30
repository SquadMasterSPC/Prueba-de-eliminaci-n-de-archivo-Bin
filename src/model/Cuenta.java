/**
 * 
 */
package model;

/**
 * @author Pedro
 *
 */
public class Cuenta {

	private String titularCuenta;
	private String numCuenta;
	private double interes;
	private double saldo;

	/**
	 * 
	 */
	public Cuenta() {
		this.setTitularCuenta("Sin asignar");
		this.numCuenta = "ES";
		this.interes = 0.0;
		this.saldo = 0.0;
	}

	/**
	 * @param titularCuenta
	 * @param numCuenta
	 * @param interes
	 * @param saldo
	 */
	public Cuenta(String titularCuenta, String numCuenta, double saldo, double interes) {
		super();
		this.titularCuenta = titularCuenta;
		this.numCuenta = numCuenta;
		this.saldo = saldo;
		this.interes = interes;
	}

	public Cuenta(double saldoInicial) {
		this.saldo = saldoInicial;
	}

	/**
	 * Ingresar cantidad en cuenta he incrementar el saldo
	 * 
	 * @param cantidad
	 */
	public void ingresar(double cantidad) {
		saldo += cantidad;
	}

	/**
	 * Reintegrar cantidad en cuenta y decrementar el saldo
	 * 
	 * @param cantidad
	 */
	public void reintegrar(double cantidad) {
		saldo -= cantidad;
	}

	/**
	 * @return the saldo
	 */
	public double getSaldo() {
		return saldo;
	}

	/**
	 * @param saldo the saldo to set
	 */
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	/**
	 * @return the numCuenta
	 */
	public String getNumCuenta() {
		return numCuenta;
	}

	/**
	 * @param numCuenta the numCuenta to set
	 */
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	/**
	 * @return the interes
	 */
	public double getInteres() {
		return interes;
	}

	/**
	 * @param interes the interes to set
	 */
	public void setInteres(double interes) {
		this.interes = interes;
	}

	/**
	 * @return the titularCuenta
	 */
	public String getTitularCuenta() {
		return titularCuenta;
	}

	/**
	 * @param titularCuenta the titularCuenta to set
	 */
	public void setTitularCuenta(String titularCuenta) {
		this.titularCuenta = titularCuenta;
	}
}
