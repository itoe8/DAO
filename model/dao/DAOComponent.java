package dao;


/**
 * @author User
 * @version 1.0
 * @created 28-oct.-2025 19:50:39
 */
public class DAOComponent implements IDAOComponent {

	public DAOComponent(){

	}

	public void finalize() throws Throwable {

	}
	/**
	 * 
	 * @param c
	 */
	public boolean actualitzar(Component c){
		return false;
	}

	/**
	 * 
	 * @param codiComponent
	 */
	public boolean eliminar(String codiComponent){
		return false;
	}

	/**
	 * 
	 * @param preuMin
	 * @param preuMax
	 */
	public List<Component> filtrarPerPreu(double preuMin, double preuMax){
		return null;
	}

	/**
	 * 
	 * @param codiUnitat
	 */
	public List<Component> filtrarPerUnitat(String codiUnitat){
		return null;
	}

	/**
	 * 
	 * @param c
	 */
	public boolean inserir(Component c){
		return false;
	}

	public List<Component> llistarTots(){
		return null;
	}

	/**
	 * 
	 * @param codiComponent
	 */
	public Component obtenirPerCodi(String codiComponent){
		return null;
	}
}//end DAOComponent