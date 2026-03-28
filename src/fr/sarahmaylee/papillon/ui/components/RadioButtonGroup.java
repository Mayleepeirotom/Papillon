package fr.sarahmaylee.papillon.ui.components;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JPanel;
import javax.swing.JRadioButton;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.listeners.RadioButtonGroupListener;

/**
 * La classe <code>RadioButtonGroup</code> représente un groupe de boutons radio
 * permettant de sélectionner un élément parmi plusieurs (thèmes ou autres objets).
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ThemeRadioButton
 */
public class RadioButtonGroup extends JPanel {
    
    /**
     * Tableau contenant les objets associés aux boutons radio.
     */
    private Object[] objets;
    
    /**
     * Tableau contenant les boutons radio standards.
     */
    private JRadioButton[] boutons;
    
    /**
     * Tableau contenant les boutons radio de thèmes.
     */
    private ThemeRadioButton[] themeButtons;
    
    /**
     * Nombre d'éléments dans le groupe.
     */
    private int nombreElements;
    
    /**
     * Nombre de boutons de thèmes dans le groupe.
     */
    private int nombreThemeButtons;
    
    /**
     * Bouton radio actuellement sélectionné.
     */
    private JRadioButton boutonSelectionne;
    
    /**
     * Taille maximale du groupe (nombre maximum d'éléments).
     */
    private static final int TAILLE_MAX = 100;
    
    /**
     * Constructeur de RadioButtonGroup avec disposition horizontale par défaut.
     */
    public RadioButtonGroup() {
        this(false);
    }
    
    /**
     * Constructeur de RadioButtonGroup avec choix de la disposition.
     *
     * @param vertical true pour une disposition verticale, false pour horizontale
     */
    public RadioButtonGroup(boolean vertical) {
        this.objets = new Object[TAILLE_MAX];
        this.boutons = new JRadioButton[TAILLE_MAX];
        this.themeButtons = new ThemeRadioButton[TAILLE_MAX];
        this.nombreElements = 0;
        this.nombreThemeButtons = 0;
        this.boutonSelectionne = null;
        
        if (vertical) {
            this.setLayout(new GridLayout(0, 1, 0, 5));
        } else {
            this.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 2));
        }
    }
    
    
    /**
     * Récupère le bouton radio à un index donné.
     *
     * @param index l'index du bouton recherché
     * @return le bouton radio à l'index donné, ou null si l'index est invalide
     */
    private JRadioButton getBoutonAtIndex(int index) {
        if (index < 0 || index >= this.nombreElements) {
            return null;
        }
        
        int indexBouton = 0;
        for (int i = 0; i < this.nombreElements; i++) {
            boolean trouve = false;
            for (int j = 0; j < this.nombreThemeButtons; j++) {
                if (this.themeButtons[j] != null && this.getComponent(i) == this.themeButtons[j]) {
                    if (indexBouton == index) {
                        return this.themeButtons[j].getRadioButton();
                    }
                    indexBouton++;
                    trouve = true;
                    break;
                }
            }
            if (!trouve && this.boutons[i] != null) {
                if (indexBouton == index) {
                    return this.boutons[i];
                }
                indexBouton++;
            }
        }
        return null;
    }
    
    
    /**
     * Récupère l'index d'un bouton radio dans le groupe.
     *
     * @param bouton le bouton radio recherché
     * @return l'index du bouton, ou -1 si le bouton n'est pas trouvé
     */
    private int getIndexOfBouton(JRadioButton bouton) {
        int indexBouton = 0;
        for (int i = 0; i < this.nombreElements; i++) {
            boolean trouve = false;
            for (int j = 0; j < this.nombreThemeButtons; j++) {
                if (this.themeButtons[j] != null && this.getComponent(i) == this.themeButtons[j]) {
                    if (this.themeButtons[j].getRadioButton() == bouton) {
                        return indexBouton;
                    }
                    indexBouton++;
                    trouve = true;
                    break;
                }
            }
            if (!trouve && this.boutons[i] != null) {
                if (this.boutons[i] == bouton) {
                    return indexBouton;
                }
                indexBouton++;
            }
        }
        return -1;
    }
    
    
    /**
     * Ajoute un élément au groupe avec un texte associé.
     *
     * @param texte le texte à afficher sur le bouton radio
     * @param objet l'objet associé au bouton radio
     */
    public void addItem(String texte, Object objet) {
        if (this.nombreElements >= TAILLE_MAX) {
            return;
        }
        
        JRadioButton bouton = new JRadioButton(texte);
        bouton.addActionListener(new RadioButtonGroupListener(this, bouton));
        this.objets[this.nombreElements] = objet;
        this.boutons[this.nombreElements] = bouton;
        this.nombreElements++;
        this.add(bouton);
        
        if (this.nombreElements == 1) {
            bouton.setSelected(true);
            this.boutonSelectionne = bouton;
        }
    }
    
    
    /**
     * Ajoute un thème au groupe avec un bouton radio personnalisé.
     *
     * @param theme le thème à ajouter
     */
    public void addTheme(Theme theme) {
        if (this.nombreElements >= TAILLE_MAX) {
            return;
        }
        
        ThemeRadioButton themeButton = new ThemeRadioButton(theme);
        JRadioButton bouton = themeButton.getRadioButton();
        bouton.addActionListener(new RadioButtonGroupListener(this, bouton));
        this.objets[this.nombreElements] = theme;
        this.themeButtons[this.nombreThemeButtons] = themeButton;
        this.nombreElements++;
        this.nombreThemeButtons++;
        this.add(themeButton);
        
        if (this.nombreElements == 1) {
            bouton.setSelected(true);
            this.boutonSelectionne = bouton;
        }
    }
    
    
    /**
     * Sélectionne l'élément à l'index donné.
     *
     * @param index l'index de l'élément à sélectionner
     */
    public void setSelectedIndex(int index) {
        if (index >= 0 && index < this.nombreElements) {
            for (int i = 0; i < this.nombreElements; i++) {
                JRadioButton bouton = this.getBoutonAtIndex(i);
                if (bouton != null) {
                    bouton.setSelected(false);
                }
            }

            JRadioButton bouton = this.getBoutonAtIndex(index);
            if (bouton != null) {
                bouton.setSelected(true);
                this.boutonSelectionne = bouton;
            }
        }
    }
    
    
    /**
     * Sélectionne l'élément correspondant à l'objet donné.
     *
     * @param objet l'objet à sélectionner
     */
    public void setSelectedItem(Object objet) {
        if (objet == null) {
            this.setSelectedIndex(0);
            return;
        }
        
        for (int i = 0; i < this.nombreElements; i++) {
            if (this.objets[i] == objet) {
                this.setSelectedIndex(i);
                return;
            }
            
            try {
                Theme themeObjet = (Theme) objet;
                Theme themeDansGroupe = (Theme) this.objets[i];
                if (themeDansGroupe != null && themeObjet.getId() == themeDansGroupe.getId() && themeObjet.getId() != -1) {
                    this.setSelectedIndex(i);
                    return;
                }
            } catch (ClassCastException exception) {
            }
        }
    }
    
    
    /**
     * Renvoie l'objet associé au bouton radio actuellement sélectionné.
     *
     * @return l'objet sélectionné, ou null si aucun bouton n'est sélectionné
     */
    public Object getSelectedItem() {
        if (this.boutonSelectionne == null) {
            return null;
        }
        int index = this.getIndexOfBouton(this.boutonSelectionne);
        if (index >= 0 && index < this.nombreElements) {
            return this.objets[index];
        }
        return null;
    }
    
    
    /**
     * Renvoie l'index du bouton radio actuellement sélectionné.
     *
     * @return l'index du bouton sélectionné, ou -1 si aucun bouton n'est sélectionné
     */
    public int getSelectedIndex() {
        if (this.boutonSelectionne == null) {
            return -1;
        }
        return this.getIndexOfBouton(this.boutonSelectionne);
    }
    
    
    /**
     * Sélectionne un bouton radio spécifique et désélectionne les autres.
     *
     * @param bouton le bouton radio à sélectionner
     */
    public void selectionnerBouton(JRadioButton bouton) {
        for (int i = 0; i < this.nombreElements; i++) {
            JRadioButton b = this.getBoutonAtIndex(i);
            if (b != null && b != bouton) {
                b.setSelected(false);
            }
        }
        bouton.setSelected(true);
        this.boutonSelectionne = bouton;
    }
}
