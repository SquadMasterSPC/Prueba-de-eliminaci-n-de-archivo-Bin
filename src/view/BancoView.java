/**
 * 
 */
package view;

import logic.TransferenciaService;
import model.Cuenta;
import util.InputReader;

public class BancoView {

	private final TransferenciaService service;
	private final Cuenta cuenta1;
	private final Cuenta cuenta2;

	public BancoView(Cuenta c1, Cuenta c2) {
		this.cuenta1 = c1;
		this.cuenta2 = c2;
		this.service = new TransferenciaService();
	}

	public void iniciar() {
		int opcion;

		do {
			mostrarMenu();
			opcion = InputReader.readInt("Seleccione una opcion: ");

			switch (opcion) {
			case 1 -> mostrarSaldos();
			case 2 -> menuTransferencia();
			case 3 -> System.out.println("Saliendo del sistema...");
			default -> System.out.println("Opcion invalida.");
			}

		} while (opcion != 3);
	}

	private void mostrarMenu() {
		System.out.println("\n=== BANCO ===");
		System.out.println("1. Consultar saldos");
		System.out.println("2. Transferir dinero");
		System.out.println("3. Salir");
	}

	private void mostrarSaldos() {
		System.out.println("\n--- SALDOS ---");
		System.out.println("Cuenta 1: " + cuenta1.getSaldo());
		System.out.println("Cuenta 2: " + cuenta2.getSaldo());
	}

	private void menuTransferencia() {
		System.out.println("\n--- TRANSFERENCIA ---");

		int origenCuenta = InputReader.readInt("Cuenta de origen (1 o 2): ");
		int destinoCuenta = InputReader.readInt("Cuenta destino (1 o 2): ");

		if (origenCuenta == destinoCuenta) {
			System.out.println("Error: la cuenta de origen y destino no pueden ser la misma.");
			return;
		}

		double cantidad = InputReader.readDouble("Cantidad a transferir: ");

		Cuenta origen = (origenCuenta == 1) ? cuenta1 : cuenta2;
		Cuenta destino = (destinoCuenta == 1) ? cuenta1 : cuenta2;

		String resultado = service.transferir(origen, destino, cantidad);

		if (resultado.isEmpty()) {
			System.out.println("Transferencia realizada con éxito.");
			System.out.println("--- SALDOS FINALES ---");
			mostrarSaldos();
		} else {
			System.out.println(resultado); // muestra mensaje de error
		}
	}
}
