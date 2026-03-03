public class AdherentIntrouvableException extends RuntimeException {
    public AdherentIntrouvableException(int id) {
        super("Aucun adhérent trouvé avec l'id : " + id);
    }
}
