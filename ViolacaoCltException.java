package funcionario;

public class ViolacaoCltException extends IllegalArgumentException {
    private final int artigoClt;

    public ViolacaoCltException(String mensagem, int artigoClt) {
        super(mensagem);
        this.artigoClt = artigoClt;
    }

    public int getArtigoClt() {
        return artigoClt;
    }
}

