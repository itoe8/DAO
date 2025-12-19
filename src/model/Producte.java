package model;


/**
 * @author User
 * @version 1.0
 * @created 27-oct.-2025 16:01:16
 */
public class Producte extends Item {

	public String codiProducte;
	public Item Item;

	public Producte(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	public String getcodiIntern(){
		return codiIntern;
	}

	public String getcodiProducte(){
		return codiProducte;
	}

	public String getDescripcio(){
		return Descripcio;
	}

	public Item getItem(){
		return Item;
	}

	public String getNom(){
		return Nom;
	}

	public int getStock(){
		return Stock;
	}

	public char getTipus(){
		return Tipus;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiIntern(String newVal){
		codiIntern = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiProducte(String newVal){
		codiProducte = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setDescripcio(String newVal){
		Descripcio = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setItem(Item newVal){
		Item = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setNom(String newVal){
		Nom = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setStock(int newVal){
		Stock = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setTipus(char newVal){
		Tipus = newVal;
	}
}//end Producte