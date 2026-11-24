package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Fenetre interne permettant d'ajouter un medicament.
 */
public class JIFMedicamentsAjout extends JIFMedicament implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JButton JBajouter;

    public JIFMedicamentsAjout() {
        super();                                  // construit labels + champs (JIFMedicament)
        JBajouter = new JButton("AJOUTER");
        JBajouter.addActionListener(this);
        pBoutons.add(JBajouter);                  // pBoutons vient de la classe mere
        setTitle("Ajout d'un médicament");
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource() == JBajouter) {
            ajouter();
        }
    }

    private void ajouter() {
        if (!saisieValide()) {
            return;
        }
        Medicament unMedicament = new Medicament(
                JTdepotLegal.getText().trim(),
                JTnomCommercial.getText().trim(),
                JTcomposition.getText().trim(),
                JTeffets.getText().trim(),
                JTcontreIndication.getText().trim(),
                0,                                 // prix echantillon (pas dans la maquette)
                JTcodeFamille.getText().trim(),
                JTlibelleFamille.getText().trim());

        if (MedicamentDao.creer(unMedicament) == 1) {
            JOptionPane.showMessageDialog(this, "Le médicament " + unMedicament.getDepotLegal() + " a bien été ajouté.");
            viderText();
            JTdepotLegal.requestFocus();
        } else {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout dans la base de données.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean saisieValide() {
        String depotLegal = JTdepotLegal.getText().trim();
        if (depotLegal.isEmpty()) {
            return erreur("Le dépôt légal est obligatoire.", JTdepotLegal);
        }
        if (MedicamentDao.rechercher(depotLegal) != null) {
            return erreur("Le dépôt légal " + depotLegal + " existe déjà.", JTdepotLegal);
        }
        if (JTnomCommercial.getText().trim().isEmpty()) {
            return erreur("Le nom commercial est obligatoire.", JTnomCommercial);
        }
        if (JTcodeFamille.getText().trim().isEmpty()) {
            return erreur("Le code famille est obligatoire.", JTcodeFamille);
        }
        return true;
    }

    private boolean erreur(String message, JTextField champ) {
        JOptionPane.showMessageDialog(this, message, "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
        champ.requestFocus();
        champ.selectAll();
        return false;
    }
}
