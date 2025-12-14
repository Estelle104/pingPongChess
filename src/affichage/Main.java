package affichage;

import javax.swing.SwingUtilities;
import model.Pieces;
import model.Players;
import service.PiecesService;
import utils.Connexion;
import java.util.Vector;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Connexion ouverte dans le thread Swing
            Connexion c = new Connexion();

            try {
                // Création des joueurs
                Players joueur1 = new Players("Joueur 1");
                Players joueur2 = new Players("Joueur 2");

                // Récupérer toutes les pièces depuis la base
                Vector<Pieces> allPiecesFromDB = PiecesService.getAllPieces(c);

                // Séparer par couleur
                Vector<Pieces> piecesJ1 = new Vector<>();
                Vector<Pieces> piecesJ2 = new Vector<>();

                for (Pieces p : allPiecesFromDB) {
                    if ("WHITE".equalsIgnoreCase(p.getColor())) {
                        piecesJ1.add(p);
                    } else {
                        piecesJ2.add(p);
                    }
                }

                // Assigner aux joueurs
                joueur1.setPieces(piecesJ1);
                joueur2.setPieces(piecesJ2);

                // Créer la fenêtre principale
                GameFrame gameFrame = new GameFrame();

                // Placer les pièces
                PlacementPieces.placerPieces(joueur1.getPieces(),
                        gameFrame.getMainPanel().getGridPanel(), true);

                PlacementPieces.placerPieces(joueur2.getPieces(),
                        gameFrame.getMainPanel().getGridPanel(), false);

                // Regrouper toutes les pièces pour affichage
                Vector<Pieces> allPieces = new Vector<>();
                allPieces.addAll(joueur1.getPieces());
                allPieces.addAll(joueur2.getPieces());

                gameFrame.getMainPanel().getPiecesPanel().setAllPieces(allPieces);
                gameFrame.repaint();

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                // On ferme la connexion ici, après utilisation
                c.closeConnection();
            }
        });
    }
}
