package nov26;

public class QuotationTest {

    public static void main(String[] args) {
        Quotation myQuotation = new Quotation(); // istanzio l'oggetto
        myQuotation.quote = "So programmare in Java!"; // modifico la variabile public
        myQuotation.display(); // invoco il metodo dell'istanza
    }
}
