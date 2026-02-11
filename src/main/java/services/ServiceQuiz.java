package services;

import entities.Quiz;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceQuiz implements IService<Quiz> {

    Connection cnx;

    public ServiceQuiz() {
        cnx = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void add(Quiz quiz) throws SQLException {
        String req = "INSERT INTO quiz (id_users, type_quiz, date_passage, score_totale, niveau, etat) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = cnx.prepareStatement(req, Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, quiz.getIdUsers());
        pst.setString(2, quiz.getTypeQuiz());
        pst.setTimestamp(3, Timestamp.valueOf(quiz.getDatePassage()));
        pst.setInt(4, quiz.getScoreTotale());
        pst.setString(5, quiz.getNiveau());
        pst.setString(6, quiz.getEtat());

        pst.executeUpdate();

        // Récupérer l'ID généré
        ResultSet rs = pst.getGeneratedKeys();
        if (rs.next()) {
            quiz.setIdQuiz(rs.getInt(1));
        }

        System.out.println("Quiz ajouté avec ID = " + quiz.getIdQuiz());
    }

    @Override
    public void update(Quiz quiz) throws SQLException {
        String req = "UPDATE quiz SET type_quiz=?, score_totale=?, niveau=?, etat=? WHERE id_quiz=?";
        PreparedStatement pst = cnx.prepareStatement(req);

        pst.setString(1, quiz.getTypeQuiz());
        pst.setInt(2, quiz.getScoreTotale());
        pst.setString(3, quiz.getNiveau());
        pst.setString(4, quiz.getEtat());
        pst.setInt(5, quiz.getIdQuiz());

        pst.executeUpdate();
        System.out.println("Quiz modifié ID = " + quiz.getIdQuiz());
    }

    @Override
    public void delete(Quiz quiz) throws SQLException {
        String req = "DELETE FROM quiz WHERE id_quiz=?";
        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, quiz.getIdQuiz());
        pst.executeUpdate();
        System.out.println("Quiz supprimé ID = " + quiz.getIdQuiz());
    }

    @Override
    public List<Quiz> getAll() throws SQLException {
        List<Quiz> quizzes = new ArrayList<>();
        String req = "SELECT q.*, u.nom, u.prenom FROM quiz q JOIN users u ON q.id_users = u.id_users";
        Statement st = cnx.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            Quiz quiz = new Quiz();
            quiz.setIdQuiz(rs.getInt("id_quiz"));
            quiz.setIdUsers(rs.getInt("id_users"));
            quiz.setTypeQuiz(rs.getString("type_quiz"));
            quiz.setDatePassage(rs.getTimestamp("date_passage").toLocalDateTime());
            quiz.setScoreTotale(rs.getInt("score_totale"));
            quiz.setNiveau(rs.getString("niveau"));
            quiz.setEtat(rs.getString("etat"));

            quizzes.add(quiz);
        }

        return quizzes;
    }
    // Récupérer tous les quiz d'un utilisateur
    public List<Quiz> getQuizParUtilisateur(int idUser) throws SQLException {
        List<Quiz> quizzes = new ArrayList<>();

        String req = "SELECT q.*, u.nom, u.prenom " +
                "FROM quiz q " +
                "JOIN users u ON q.id_users = u.id_users " +
                "WHERE q.id_users = ?";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, idUser);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Quiz quiz = new Quiz();
            quiz.setIdQuiz(rs.getInt("id_quiz"));
            quiz.setIdUsers(rs.getInt("id_users"));
            quiz.setTypeQuiz(rs.getString("type_quiz"));
            quiz.setDatePassage(rs.getTimestamp("date_passage").toLocalDateTime());
            quiz.setScoreTotale(rs.getInt("score_totale"));
            quiz.setNiveau(rs.getString("niveau"));
            quiz.setEtat(rs.getString("etat"));


            quizzes.add(quiz);
        }

        return quizzes;
    }

}
