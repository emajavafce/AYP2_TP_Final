package excepciones.banco;

public class DenominacionIncorrectaEx extends BancoExcepciones {

    public DenominacionIncorrectaEx() {
        super("[ERROR] Denominación inválida.");
    }
}
