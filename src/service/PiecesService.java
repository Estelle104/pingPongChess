package service;

import java.util.Vector;

import dao.PiecesDAO;
import model.Pieces;
import utils.Connexion;

public class PiecesService {
    
    public static void insert(Connexion c, Pieces p) throws Exception{
        PiecesDAO.insert(c, p);
    }

    public static Pieces getById(Connexion c, Pieces p) throws Exception{
        return PiecesDAO.getById(c, p.getId());
    }

    public static Vector<Pieces> getAllPieces(Connexion c) throws Exception{
        Vector<Pieces> all = PiecesDAO.getAll(c);
        return all;
    }

    public static void delete(Connexion c, Pieces p) throws Exception{
        PiecesDAO.delete(c, p.getId());
    }
    
}
