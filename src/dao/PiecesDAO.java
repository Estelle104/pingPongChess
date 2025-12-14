package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import model.Pieces;
import utils.Connexion;

public class PiecesDAO {

    public static void insert(Connexion c, Pieces p) throws Exception {
        String sql = "INSERT INTO pieces(typePiece, vie,  width, height, color) VALUES (?, ?, ?, ?,?)";
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = c.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getTypePiece());
            ps.setInt(2, p.getVie());
            ps.setDouble(3, p.getWidth());
            ps.setDouble(4, p.getHeight());
            ps.setString(5, p.getColor());
            ps.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }

    public static Pieces getById(Connexion c, int id) throws Exception {
        String sql = "SELECT * FROM pieces WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = c.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Pieces p = new Pieces();
                p.setId(rs.getInt("id"));
                p.setTypePiece(rs.getString("typePiece"));
                p.setVie(rs.getInt("vie"));
                p.setWidth(rs.getInt("width"));
                p.setHeight(rs.getDouble("height"));
                p.setColor(rs.getString("color"));
                return p;
            }
            return null;

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
    }

    public static Vector<Pieces> getAll(Connexion c) throws Exception {
        String sql = "SELECT * FROM pieces";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        Vector<Pieces> list = new Vector<>();

        try {
            con = c.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Pieces p = new Pieces();
                p.setId(rs.getInt("id"));
                p.setTypePiece(rs.getString("typePiece"));
                p.setVie(rs.getInt("vie"));
                p.setWidth(rs.getDouble("width"));
                p.setHeight(rs.getDouble("height"));
                p.setColor(rs.getString("color"));
                list.add(p);
            }

            return list;

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
    }

    public static void delete(Connexion c, int id) throws Exception {
        String sql = "DELETE FROM pieces WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = c.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (ps != null) ps.close();
        }
    }
}
