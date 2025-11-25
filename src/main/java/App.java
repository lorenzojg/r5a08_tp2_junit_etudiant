//
// Utilisation nominale des classes td3.Buffer, Killring et td3.Editor
//
////////////////////////////////////////////////////////////////

import fr.einfolearning.tp2.metiers.EmacsKillRing;
import fr.einfolearning.tp2.metiers.TextBuffer;
import fr.einfolearning.tp2.metiers.TextEditor;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;

public class App {

    public static void main(String[] args) {
        // Exemple d'utilisation nominale de TextEditor
        TextEditor editor = new TextEditor("je suis un editeur de texte");

        System.out.println("Initial buffer: " + editor.getBuffer());

        try {
            // On sélectionne la partie "suis"
            editor.setCursor(3);
            editor.setMark(7);

            // Copier la section sélectionnée et la sauvegarder dans le kill-ring
            editor.killRingBackup();
            System.out.println("After killRingBackup: " + editor.getBuffer());

            // On sélectionne la sous-chaîne "edite"
            editor.setCursor(11);
            editor.setMark(18);

            // On coupe la sous-chaîne "edite"
            editor.killSection();
            System.out.println("After killSection: "+editor.getBuffer());

            // Coller (yank) l'élément courant du kill-ring à la position courante
            editor.setCursor(8);
            editor.yank();
            System.out.println("After yank: " + editor.getBuffer());

            // Remplacer le dernier yank par l'élément suivant du kill-ring (yank-pop)
            editor.yankPop();
            System.out.println("After yankPop: " + editor.getBuffer());

        } catch (EmacsKillRingOverflowException e) {
            System.err.println("KillRing overflow: " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Illegal operation: " + e.getMessage());
        }
    }
}
