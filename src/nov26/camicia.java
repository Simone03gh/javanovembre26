package nov26;

public class camicia {
	//variabili globali oppure campi
	public int camiciaID;
	public String descrizione = "-descrizione mancante-"; //variabile testuale tipo pertinente string
	//codici colore  R:RED G:GREEN B:BLUE W:WHITE U: unset (non specificato)
	public char codiceColore = 'U'; //variabile carattere sdingolo tipo pertinente char
	public double prezzo; //varuiabile numerica decimale 
	public int disponibili;//vaiabili numeriche intere tipo pertinente int
	
	//metodo stampa delle carateristiche della camicia
	
	public void mostra() {
		System.out.println("ID della camicia: " + camiciaID);
		System.out.println("Descrizione: " + descrizione);
		System.out.println("Codice colore: " + codiceColore);
		System.out.println("Prezzo unitario: " + prezzo + "euro");
		System.out.println("Pezzi disponibili: " + disponibili);
		
	}//fine del metodo
	
}//fine della classe
