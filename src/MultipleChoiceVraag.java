public class MultipleChoiceVraag extends Vraag {
    private String[] keuzes = new String[4];
    private QuizScore quizScore;

    public MultipleChoiceVraag(String vraagNaam, String juisteAntwoord,String[] keuzes) {
        super(vraagNaam, juisteAntwoord);
        this.keuzes = keuzes;
    }

    public String[] getKeuzes() {
        return keuzes;
    }

    @Override
    public boolean checkAntwoord(String antwoord) {
        if (antwoord.equalsIgnoreCase(getJuisteAntwoord())) {
            return true;
        } else {
            return false;
        }
    }
}





