package entities;

import java.time.LocalDateTime;

public class Reponse {

    private int idReponse;
    private int idQuiz;
    private String question;
    private String choix;
    private int valeur;
    private LocalDateTime dateReponse;

    // Champs optionnels (JOIN avec quiz)
    private String typeQuiz;
    private int scoreTotale;

    // ✅ Constructeur vide (OBLIGATOIRE pour JDBC)
    public Reponse() {
    }

    // ✅ Constructeur sans id (pour ADD)
    public Reponse(int idQuiz, String question, String choix, int valeur, LocalDateTime dateReponse) {
        this.idQuiz = idQuiz;
        this.question = question;
        this.choix = choix;
        this.valeur = valeur;
        this.dateReponse = dateReponse;
    }

    // ✅ Constructeur complet
    public Reponse(int idReponse, int idQuiz, String question, String choix,
                   int valeur, LocalDateTime dateReponse) {
        this.idReponse = idReponse;
        this.idQuiz = idQuiz;
        this.question = question;
        this.choix = choix;
        this.valeur = valeur;
        this.dateReponse = dateReponse;
    }

    // ================= GETTERS & SETTERS =================

    public int getIdReponse() {
        return idReponse;
    }

    public void setIdReponse(int idReponse) {
        this.idReponse = idReponse;
    }

    public int getIdQuiz() {
        return idQuiz;
    }

    public void setIdQuiz(int idQuiz) {
        this.idQuiz = idQuiz;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getChoix() {
        return choix;
    }

    public void setChoix(String choix) {
        this.choix = choix;
    }

    public int getValeur() {
        return valeur;
    }

    public void setValeur(int valeur) {
        this.valeur = valeur;
    }

    public LocalDateTime getDateReponse() {
        return dateReponse;
    }

    public void setDateReponse(LocalDateTime dateReponse) {
        this.dateReponse = dateReponse;
    }

    // ===== Champs issus de la jointure =====

    public String getTypeQuiz() {
        return typeQuiz;
    }

    public void setTypeQuiz(String typeQuiz) {
        this.typeQuiz = typeQuiz;
    }

    public int getScoreTotale() {
        return scoreTotale;
    }

    public void setScoreTotale(int scoreTotale) {
        this.scoreTotale = scoreTotale;
    }

    // ================== toString ==================

    @Override
    public String toString() {
        return "Reponse{" +
                "idReponse=" + idReponse +
                ", idQuiz=" + idQuiz +
                ", question='" + question + '\'' +
                ", choix='" + choix + '\'' +
                ", valeur=" + valeur +
                ", dateReponse=" + dateReponse +
                '}';
    }
}
