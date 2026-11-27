package nov26;

public class Quotation {
    /* Questa classe la creo per avere un testo utilizzabile in maniera "public"
       cioe' altre classi potranno accedere alla variabile quote, in modo che sia
       indipendente dalla classe test e possa essere usata da piu' programmi */
    public String quote = "Sono arrivato!"; // e' una variabile globale

    public void display() { // display e' il metodo
        System.out.println(quote);
    }
}
