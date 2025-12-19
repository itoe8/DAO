package dao;


/**
 * @author User
 * @version 1.0
 * @created 28-oct.-2025 19:50:39
 */
public interface IDAOComponent {

	/**
	 * 
	 * @param c
	 */
	public boolean actualitzar(Component c);

	/**
	 * 
	 * @param codiComponent
	 */
	public boolean eliminar(String codiComponent);

	/**
	 * 
	 * @param preuMin
	 * @param preuMax
	 */
	public List<Component> filtrarPerPreu(double preuMin, double preuMax);

	/**
	 * 
	 * @param codiUnitat
	 */
	public List<Component> filtrarPerUnitat(String codiUnitat);

	/**
	 * 
	 * @param c
	 */
	public boolean inserir(Component c);

	public List<Component> llistarTots();

	/**
	 * 
	 * @param codiComponent
	 */
	public Component obtenirPerCodi(String codiComponent);

}