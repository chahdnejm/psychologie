package tests;

import entities.Quiz;
import entities.Reponse;
import services.ServiceQuiz;
import services.ServiceReponse;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class main {

    public static void main(String[] args) {

        ServiceQuiz serviceQuiz = new ServiceQuiz();
        ServiceReponse serviceReponse = new ServiceReponse();

        Quiz quiz = null;
        int idUser = 1;

        System.out.println("====================================================");
        System.out.println("   APPLICATION DE TEST – GESTION DES QUIZ");
        System.out.println("====================================================\n");

        /* ===================== 1. AJOUT QUIZ ===================== */
        try {
            System.out.println("1️⃣ AJOUT D'UN QUIZ POUR L'UTILISATEUR ID = " + idUser);

            quiz = new Quiz(idUser, "Psychologique", 0, "Débutant", "en_cours");
            serviceQuiz.add(quiz);

            System.out.println("✔ Quiz ajouté : " + quiz + "\n");

        } catch (SQLException e) {
            System.out.println("❌ Erreur ajout quiz : " + e.getMessage());
            return;
        }

        /* ===================== 2. AJOUT RÉPONSES ===================== */
        try {
            System.out.println("2️⃣ AJOUT DES RÉPONSES AU QUIZ");

            Reponse r1 = new Reponse(quiz.getIdQuiz(), "Vous sentez-vous stressé ?", "Oui", 1, LocalDateTime.now());
            Reponse r2 = new Reponse(quiz.getIdQuiz(), "Avez-vous des troubles du sommeil ?", "Parfois", 2, LocalDateTime.now());
            Reponse r3 = new Reponse(quiz.getIdQuiz(), "Vous sentez-vous motivé ?", "Non", 1, LocalDateTime.now());

            serviceReponse.add(r1);
            serviceReponse.add(r2);
            serviceReponse.add(r3);

            System.out.println("✔ 3 réponses ajoutées\n");

        } catch (SQLException e) {
            System.out.println("❌ Erreur ajout réponses : " + e.getMessage());
        }

        /* ===================== 3. UPDATE QUIZ ===================== */
        try {
            System.out.println("3️⃣ MISE À JOUR DU QUIZ (CALCUL DU SCORE)");

            quiz.setScoreTotale(3);
            quiz.setNiveau("Intermédiaire");
            quiz.setEtat("terminé");

            serviceQuiz.update(quiz);

            System.out.println("✔ Quiz mis à jour : " + quiz + "\n");

        } catch (SQLException e) {
            System.out.println("❌ Erreur update quiz : " + e.getMessage());
        }

        /* ===================== 4. AFFICHAGE QUIZ DE L'UTILISATEUR ===================== */
        try {
            System.out.println("4️⃣ QUIZ PASSÉS PAR L'UTILISATEUR ID = " + idUser);

            List<Quiz> quizUser = serviceQuiz.getQuizParUtilisateur(idUser);
            for (Quiz q : quizUser) {
                System.out.println("------------------------------------");
                System.out.println(q);
            }
            System.out.println();

        } catch (SQLException e) {
            System.out.println("❌ Erreur affichage quiz utilisateur : " + e.getMessage());
        }

        /* ===================== 5. AFFICHAGE RÉPONSES (JOINTURE) ===================== */
        try {
            System.out.println("5️⃣ RÉPONSES DE L'UTILISATEUR ID = " + idUser + " (JOINTURE)");

            List<Reponse> reponsesUser = serviceReponse.getReponsesParUtilisateur(idUser);
            for (Reponse r : reponsesUser) {
                System.out.println("------------------------------------");
                System.out.println(r);
            }
            System.out.println();

        } catch (SQLException e) {
            System.out.println("❌ Erreur affichage réponses utilisateur : " + e.getMessage());
        }

        /* ===================== 6. UPDATE RÉPONSE ===================== */
        try {
            System.out.println("6️⃣ MISE À JOUR D'UNE RÉPONSE");

            Reponse rToUpdate = serviceReponse.getReponsesParUtilisateur(idUser).get(0);
            rToUpdate.setChoix("Oui, très souvent");
            rToUpdate.setValeur(2);

            serviceReponse.update(rToUpdate);
            System.out.println("✔ Réponse mise à jour : " + rToUpdate + "\n");

        } catch (SQLException e) {
            System.out.println("❌ Erreur update réponse : " + e.getMessage());
        }

        /* ===================== 7. SUPPRESSION ===================== */
        try {
            System.out.println("7️⃣ SUPPRESSION DES DONNÉES DE TEST");

            List<Reponse> reponses = serviceReponse.getReponsesParUtilisateur(idUser);
            for (Reponse r : reponses) {
                serviceReponse.delete(r);
            }
            serviceQuiz.delete(quiz);

            System.out.println("✔ Données supprimées (nettoyage final)\n");

        } catch (SQLException e) {
            System.out.println(" Erreur suppression : " + e.getMessage());
        }


    }
}
