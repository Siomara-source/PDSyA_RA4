package patronesadapter;

public class ServicioYape {

    public String pagarEnCentimos(long centimos) {
        System.out.println("   [Yape] Pago de " + centimos + " céntimos");
        return centimos > 0 ? "OK" : "ERROR";
    }
}
