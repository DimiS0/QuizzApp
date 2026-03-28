abstract class Vraag {
    private String vraagNaam;
    private String juisteAntwoord;


    public Vraag(String VraagNaam, String juisteAntwoord) {
        this.vraagNaam = VraagNaam;
        this.juisteAntwoord = juisteAntwoord;
    }
    public String getJuisteAntwoord() {
        return juisteAntwoord;
    }

    public String getVraagNaam() {
        return vraagNaam;
    }



public abstract boolean checkAntwoord(String antwoord);
}
