package question4.pileevent;
// Classe immutable
public class PushEvent implements PileEvent {
    private String texte;

    /**
     * @return the texte
     */
    public String getTexte() {
        return texte;
    }

    public PushEvent(String texte) {
	this.texte = texte;
    }
}
