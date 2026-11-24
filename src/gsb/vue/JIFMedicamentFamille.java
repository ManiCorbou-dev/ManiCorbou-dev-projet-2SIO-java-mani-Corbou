package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Fenetre affichant les medicaments d'une famille
 * choisie dans une liste deroulante.
 */
public class JIFMedicamentFamille extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> JCBfamille;   // la liste deroulante
    private DefaultTableModel modele;       // les donnees du tableau
    private JTable table;                   // le tableau affiche
    private JButton JBfermer;

    /**
     * Construit la fenetre et charge la liste des familles.
     */
    public JIFMedicamentFamille() {
        setTitle("Médicaments par famille");

        // ---------- 1. HAUT : libelle + liste deroulante ----------
        JPanel pHaut = new JPanel();
        pHaut.add(new JLabel("Famille"));

        JCBfamille = new JComboBox<String>();
        JCBfamille.addItem("-- Choisir une famille --");
        TreeMap<String, String> lesFamilles = MedicamentDao.retournerFamilles();
        for (Map.Entry<String, String> uneFamille : lesFamilles.entrySet()) {
            JCBfamille.addItem(uneFamille.getKey() + " - " + uneFamille.getValue());
        }
        JCBfamille.addActionListener(this);
        pHaut.add(JCBfamille);

        // ---------- 2. CENTRE : le tableau ----------
        String[] colonnes = {"Dépôt légal", "Nom commercial", "Composition", "Effets", "Contre indications"};
        modele = new DefaultTableModel(colonnes, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false; // aucune case modifiable
            }
        };
        table = new JTable(modele);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(450, 200));

        // ---------- 3. BAS : bouton FERMER ----------
        JPanel pBas = new JPanel();
        JBfermer = new JButton("FERMER");
        JBfermer.addActionListener(this);
        pBas.add(JBfermer);

        // ---------- 4. Placement dans la fenetre ----------
        getContentPane().add(pHaut, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(pBas, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        if (source == JCBfamille) {
            remplirTableau();
        } else if (source == JBfermer) {
            dispose();
        }
    }

    /**
     * Vide le tableau puis le remplit avec les medicaments
     * de la famille selectionnee.
     */
    private void remplirTableau() {
        modele.setRowCount(0); // on vide le tableau

        if (JCBfamille.getSelectedIndex() <= 0) {
            return; // "-- Choisir une famille --" : on laisse vide
        }

        String choix = (String) JCBfamille.getSelectedItem(); // ex : "AAA - Antalgiques"
        String codeFamille = choix.split(" - ")[0];            // -> "AAA"

        ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerMedicamentsParFamille(codeFamille);
        for (Medicament unMedicament : lesMedicaments) {
            modele.addRow(new Object[] {
                unMedicament.getDepotLegal(),
                unMedicament.getNomCommercial(),
                unMedicament.getComposition(),
                unMedicament.getEffets(),
                unMedicament.getContreIndication()
            });
        }
    }
}
