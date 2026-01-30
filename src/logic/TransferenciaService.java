/**
 * 
 */
package logic;

import model.Cuenta;

/**
 * @author Pedro
 *
 */
public class TransferenciaService {

	public String transferir(Cuenta cOrigen, Cuenta cDestino, double cantidad) {

		if (cantidad <= 0) {
			return "Error: la cantidad debe ser mayor que cero.";
		}

		if (cantidad > cOrigen.getSaldo()) {
			return "Error: saldo insuficiente.";
		}

		cOrigen.reintegrar(cantidad);
		cDestino.ingresar(cantidad);

		return ""; // transferencia exitosa
	}



}
