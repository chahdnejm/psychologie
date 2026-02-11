package entities;

import java.time.LocalDateTime;

public class Quiz  {
    private int idQuiz;
    private int idUsers;
    private String typeQuiz;
    private LocalDateTime datePassage;
    private int scoreTotale;
    private String niveau;
    private String etat;


    public Quiz ()
    {}
    public Quiz(int idUsers, String typeQuiz, int scoreTotale, String niveau, String etat) {
        this.idUsers = idUsers;
        this.typeQuiz = typeQuiz;
        this.scoreTotale = scoreTotale;
        this.niveau = niveau;
        this.etat = etat;
        this.datePassage = LocalDateTime.now(); // date actuelle lors de l'ajout
    }

    // =========================
    // Constructeur pour UPDATE
    // =========================
    public Quiz(int idQuiz, int idUsers, String typeQuiz, LocalDateTime datePassage,
                int scoreTotale, String niveau, String etat) {
        this.idQuiz = idQuiz;
        this.idUsers = idUsers;
        this.typeQuiz = typeQuiz;
        this.datePassage = datePassage;
        this.scoreTotale = scoreTotale;
        this.niveau = niveau;
        this.etat = etat;
    }

    // Getters
    public int getIdQuiz() {
        return idQuiz;
    }

    public int getIdUsers() {
        return idUsers;
    }

    public String getTypeQuiz() {
        return typeQuiz;
    }

    public LocalDateTime getDatePassage() {
        return datePassage;
    }

    public int getScoreTotale() {
        return scoreTotale;
    }

    public String getNiveau() {
        return niveau;
    }

    public String getEtat() {
        return etat;
    }

    // Setters
    public void setIdQuiz(int idQuiz) {
        this.idQuiz = idQuiz;
    }

    public void setIdUsers(int idUsers) {
        this.idUsers = idUsers;
    }

    public void setTypeQuiz(String typeQuiz) {
        this.typeQuiz = typeQuiz;
    }

    public void setDatePassage(LocalDateTime datePassage) {
        this.datePassage = datePassage;
    }

    public void setScoreTotale(int scoreTotale) {
        this.scoreTotale = scoreTotale;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    @Override
    public String toString() {
        return "Quiz{" +
                "idQuiz=" + idQuiz +
                ", idUsers=" + idUsers +
                ", typeQuiz='" + typeQuiz + '\'' +
                ", datePassage=" + datePassage +
                ", scoreTotale=" + scoreTotale +
                ", niveau='" + niveau + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }
// getters & setters
}
