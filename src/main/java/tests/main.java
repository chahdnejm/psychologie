package tests;

import entities.Quiz;
import entities.Reponse;
import services.ServiceQuiz;
import services.ServiceReponse;
import utils.MyDatabase;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class main {

    public static void main(String[] args) {

        ServiceQuiz serviceQuiz = new ServiceQuiz();
        ServiceReponse serviceReponse = new ServiceReponse();
        MyDatabase Mydata=new MyDatabase();
        int idUser = 1;


        Quiz quiz1 = null, quiz2 = null, quiz3 = null, quiz4 = null;


        try {
            System.out.println("AJOUT DE 4 QUIZ POUR L'UTILISATEUR ID = " + idUser);

            quiz1 = new Quiz(idUser, "Psychologique", 0, "Débutant", "en_cours");
            quiz2 = new Quiz(idUser, "Psychologique", 0, "Débutant", "en_cours");
            quiz3 = new Quiz(idUser, "Psychologique", 0, "Débutant", "en_cours");
            quiz4 = new Quiz(idUser, "Psychologique", 0, "Débutant", "en_cours");

            serviceQuiz.add(quiz1);
            serviceQuiz.add(quiz2);
            serviceQuiz.add(quiz3);
            serviceQuiz.add(quiz4);

            System.out.println("✔ Quiz ajoutés :");
            System.out.println(quiz1);
            System.out.println(quiz2);
            System.out.println(quiz3);
            System.out.println(quiz4 + "\n");

        } catch (SQLException e) {
            System.out.println("Erreur ajout quiz : " + e.getMessage());
        }


        try {
            System.out.println(" AJOUT DE 2 RÉPONSES PAR QUIZ");

            Reponse r1 = new Reponse(quiz1.getIdQuiz(), "Question 1 ?", "Oui", 1, LocalDateTime.now());
            Reponse r2 = new Reponse(quiz1.getIdQuiz(), "Question 2 ?", "Parfois", 2, LocalDateTime.now());

            Reponse r3 = new Reponse(quiz2.getIdQuiz(), "Question 1 ?", "Oui", 1, LocalDateTime.now());
            Reponse r4 = new Reponse(quiz2.getIdQuiz(), "Question 2 ?", "Parfois", 2, LocalDateTime.now());

            Reponse r5 = new Reponse(quiz3.getIdQuiz(), "Question 1 ?", "Oui", 1, LocalDateTime.now());
            Reponse r6 = new Reponse(quiz3.getIdQuiz(), "Question 2 ?", "Parfois", 2, LocalDateTime.now());

            Reponse r7 = new Reponse(quiz4.getIdQuiz(), "Question 1 ?", "Oui", 1, LocalDateTime.now());
            Reponse r8 = new Reponse(quiz4.getIdQuiz(), "Question 2 ?", "Parfois", 2, LocalDateTime.now());

            serviceReponse.add(r1); serviceReponse.add(r2);
            serviceReponse.add(r3); serviceReponse.add(r4);
            serviceReponse.add(r5); serviceReponse.add(r6);
            serviceReponse.add(r7); serviceReponse.add(r8);

            System.out.println(" Réponses ajoutées pour tous les quiz\n");

        } catch (SQLException e) {
            System.out.println(" Erreur ajout réponses : " + e.getMessage());
        }


        try {
            System.out.println(" UPDATE DU QUIZ 2 ET D'UNE RÉPONSE DE QUIZ 3");

            // Mise à jour quiz 2
            quiz2.setScoreTotale(4);
            quiz2.setNiveau("Intermédiaire");
            quiz2.setEtat("terminé");
            serviceQuiz.update(quiz2);
            System.out.println("✔ Quiz 2 mis à jour : " + quiz2);

            // Mise à jour première réponse de quiz 3
            Reponse rToUpdate = serviceReponse.getReponsesParQuiz(quiz3.getIdQuiz()).get(0);
            rToUpdate.setChoix("Oui, très souvent");
            rToUpdate.setValeur(3);
            serviceReponse.update(rToUpdate);
            System.out.println(" Réponse de quiz 3 mise à jour : " + rToUpdate + "\n");

        } catch (SQLException e) {
            System.out.println(" Erreur update : " + e.getMessage());
        }


        try {
            System.out.println("SUPPRESSION D'UNE RÉPONSE DE QUIZ 3 ET DU QUIZ 4");

            Reponse rToDelete = serviceReponse.getReponsesParQuiz(quiz3.getIdQuiz()).get(1);
            serviceReponse.delete(rToDelete);
            System.out.println(" Réponse supprimée : " + rToDelete);

            // Supprimer quiz4
            serviceQuiz.delete(quiz4);
            System.out.println("Quiz 4 supprimé\n");

        } catch (SQLException e) {
            System.out.println(" Erreur suppression : " + e.getMessage());
        }


        try {
            System.out.println("ÉTAT FINAL DES QUIZ ET RÉPONSES DE L'UTILISATEUR ID = " + idUser);

            List<Quiz> allQuiz = serviceQuiz.getQuizParUtilisateur(idUser);
            for (Quiz q : allQuiz) {
                System.out.println("----- " + q + " -----");

                List<Reponse> reponsesQuiz = serviceReponse.getReponsesParUtilisateurEtQuiz(idUser, q.getIdQuiz());
                for (Reponse r : reponsesQuiz) {
                    System.out.println("   " + r);
                }
            }
            System.out.println();

        } catch (SQLException e) {
            System.out.println(" Erreur affichage final : " + e.getMessage());
        }
    }
}
