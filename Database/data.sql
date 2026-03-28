-- Insertion des thèmes par défaut
-- Format : couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b

-- Post-it Jaune classique (Texte noir, bordure jaune foncé)
INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b) 
VALUES (255, 240, 120, 0, 0, 0, 230, 215, 0);

-- Urgent (Rouge clair, Texte rouge foncé, Bordure rouge vif)
INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b) 
VALUES (255, 180, 180, 139, 0, 0, 255, 0, 0);

-- Travail (Bleu clair, Texte bleu foncé, Bordure bleu moyen)
INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b) 
VALUES (200, 230, 255, 0, 0, 139, 70, 130, 180);

-- Personnel (Vert menthe, Texte vert foncé, Bordure vert moyen)
INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b) 
VALUES (200, 255, 200, 0, 100, 0, 60, 179, 113);

-- Violet (Violet pastel, Texte violet foncé, Bordure violet moyen)
INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b, bordure_r, bordure_g, bordure_b) 
VALUES (230, 200, 255, 75, 0, 130, 138, 43, 226);

-- Insertion de quelques rappels de test
INSERT INTO rappel (titre, contenu, theme_id, rang) VALUES ('Réunion projet', 'Préparer la présentation pour demain 14h.\nNe pas oublier les diapositives sur le budget.', 3, 1);
INSERT INTO rappel (titre, contenu, theme_id, rang) VALUES ('Anniversaire Maman', 'Acheter un cadeau et une carte.\nIdée : un livre ou des fleurs.', 4, 2);
INSERT INTO rappel (titre, contenu, theme_id, rang) VALUES ('Payer loyer', 'Virement à effectuer avant le 5 du mois.', 2, 0);

-- Insertion de la configuration par défaut
INSERT INTO configuration (cle, valeur) VALUES ('font.name', 'Arial');
INSERT INTO configuration (cle, valeur) VALUES ('font.size', '12');
INSERT INTO configuration (cle, valeur) VALUES ('colorblind.mode', 'false');
INSERT INTO configuration (cle, valeur) VALUES ('accessibility.mode', 'PAR_DEFAUT');
