package activeRecord;

public class RealisateurAbsentException extends Exception {
    public RealisateurAbsentException(String message) {
        super(message);
    }
    public RealisateurAbsentException() {super("Realisateur absent");
    }
}
