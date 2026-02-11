package services;

import entities.Reponse;
import utils.MyDatabase;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServiceReponse implements IService<Reponse> {

    Connection cnx;

    public ServiceReponse() {
        cnx = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void add(Reponse reponse) throws SQLException {
        String req = "INSERT INTO reponse (id_quiz, question, choix, valeur, date_reponse) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = cnx.prepareStatement(req, Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, reponse.getIdQuiz());
        pst.setString(2, reponse.getQuestion());
        pst.setString(3, reponse.getChoix());
        pst.setInt(4, reponse.getValeur());
        pst.setTimestamp(5, Timestamp.valueOf(reponse.getDateReponse()));

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();
        if (rs.next()) {
            reponse.setIdReponse(rs.getInt(1));
        }

        System.out.println("Réponse ajoutée pour quiz ID = " + reponse.getIdQuiz());
    }

    @Override
    public void update(Reponse reponse) throws SQLException {
        String req = "UPDATE reponse SET question=?, choix=?, valeur=?, date_reponse=? WHERE id_reponse=?";
        PreparedStatement pst = cnx.prepareStatement(req);

        pst.setString(1, reponse.getQuestion());
        pst.setString(2, reponse.getChoix());
        pst.setInt(3, reponse.getValeur());
        pst.setTimestamp(4, Timestamp.valueOf(reponse.getDateReponse()));
        pst.setInt(5, reponse.getIdReponse());

        pst.executeUpdate();
        System.out.println("Réponse modifiée ID = " + reponse.getIdReponse());
    }

    @Override
    public void delete(Reponse reponse) throws SQLException {
        String req = "DELETE FROM reponse WHERE id_reponse=?";
        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, reponse.getIdReponse());
        pst.executeUpdate();
        System.out.println("Réponse supprimée ID = " + reponse.getIdReponse());
    }

    @Override
    public List<Reponse> getAll() throws SQLException {
        List<Reponse> reponses = new ArrayList<>();
        String req = "SELECT * FROM reponse";
        Statement st = cnx.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            Reponse r = new Reponse();
            r.setIdReponse(rs.getInt("id_reponse"));
            r.setIdQuiz(rs.getInt("id_quiz"));
            r.setQuestion(rs.getString("question"));
            r.setChoix(rs.getString("choix"));
            r.setValeur(rs.getInt("valeur"));
            r.setDateReponse(rs.getTimestamp("date_reponse").toLocalDateTime());
            reponses.add(r);
        }

        return reponses;
    }

    // Récupérer toutes les réponses d'un utilisateur
    public List<Reponse> getReponsesParUtilisateur(int idUser) throws SQLException {
        List<Reponse> reponses = new ArrayList<>();
        String req = "SELECT r.*, q.type_quiz, q.score_totale " +
                "FROM reponse r " +
                "JOIN quiz q ON r.id_quiz = q.id_quiz " +
                "WHERE q.id_users=?";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, idUser);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Reponse r = new Reponse();
            r.setIdReponse(rs.getInt("id_reponse"));
            r.setIdQuiz(rs.getInt("id_quiz"));
            r.setQuestion(rs.getString("question"));
            r.setChoix(rs.getString("choix"));
            r.setValeur(rs.getInt("valeur"));
            r.setDateReponse(rs.getTimestamp("date_reponse").toLocalDateTime());
            reponses.add(r);
        }

        return reponses;
    }

    //récupérer toutes les réponses d'un quiz
    public List<Reponse> getReponsesParQuiz(int idQuiz) throws SQLException {
        List<Reponse> reponses = new ArrayList<>();
        String req = "SELECT * FROM reponse WHERE id_quiz = ?";
        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, idQuiz);
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            Reponse r = new Reponse();
            r.setIdReponse(rs.getInt("id_reponse"));
            r.setIdQuiz(rs.getInt("id_quiz"));
            r.setQuestion(rs.getString("question"));
            r.setChoix(rs.getString("choix"));
            r.setValeur(rs.getInt("valeur"));
            r.setDateReponse(rs.getTimestamp("date_reponse").toLocalDateTime());
            reponses.add(r);
        }
        return reponses;
    }


    public List<Reponse> getReponsesParUtilisateurEtQuiz(int idUser, int idQuiz) throws SQLException {
        List<Reponse> reponses = new ArrayList<>();
        String req = "SELECT r.* " +
                "FROM reponse r " +
                "JOIN quiz q ON r.id_quiz = q.id_quiz " +
                "WHERE q.id_users = ? AND r.id_quiz = ?";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, idUser);
        pst.setInt(2, idQuiz);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Reponse r = new Reponse();
            r.setIdReponse(rs.getInt("id_reponse"));
            r.setIdQuiz(rs.getInt("id_quiz"));
            r.setQuestion(rs.getString("question"));
            r.setChoix(rs.getString("choix"));
            r.setValeur(rs.getInt("valeur"));
            r.setDateReponse(rs.getTimestamp("date_reponse").toLocalDateTime());
            reponses.add(r);
        }

        return reponses;
    }


}
