package Workshop3;

public class classCastExceptionDemo {

    public static void main(String[] args) {

        competitor c = new archeryCompetitor();

        try {

            esportsCompetitor e =
                    (esportsCompetitor) c;

            System.out.println(e.getGamePlayed());

        } catch (ClassCastException e) {

            System.out.println("Invalid downcasting!");

            System.out.println(
                "ArcheryCompetitor cannot be converted into EsportsCompetitor."
            );
        }
    }
}