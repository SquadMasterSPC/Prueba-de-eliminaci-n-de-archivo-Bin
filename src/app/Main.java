/**
 * 
 */
package app;

/**
 * @author Pedro
 *
 */
import model.Cuenta;
import view.BancoView;

public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Cuenta c1 = new Cuenta("Pedro Serna", "ES20202020202020202020", 1500, 1.51);
		Cuenta c2 = new Cuenta("Pedro Serna", "ES20202020202020202021", 1005, 1.52);

		BancoView vista = new BancoView(c1, c2);
		vista.iniciar();
	}

}