package Workshop3;

public class esportsDowncasting {

    public static void main(String[] args) {

      
        esportsCompetitor e = new esportsCompetitor();

      
        competitor c = e;

        
        if (c instanceof esportsCompetitor) {

            esportsCompetitor ec =
                (esportsCompetitor) c;

            System.out.println("Game Played: " +
                ec.getGamePlayed());
        }
    }
}