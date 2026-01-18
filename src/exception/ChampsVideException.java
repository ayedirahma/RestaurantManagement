package exception;

public class ChampsVideException extends Exception {

	private static final long serialVersionUID = 1L;

    private String champ;

    public ChampsVideException(String message) {
        super(message);
    }

    public ChampsVideException(String message, String champ) {
        super(message);
        this.champ = champ;
    }

    public String getChamp() {
        return champ;
    }
}

