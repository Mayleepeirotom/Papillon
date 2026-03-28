-- Table des thèmes
CREATE TABLE IF NOT EXISTS theme (
    id INT AUTO_INCREMENT PRIMARY KEY,
    couleur_r INT NOT NULL CHECK (couleur_r >= 0 AND couleur_r <= 255),
    couleur_g INT NOT NULL CHECK (couleur_g >= 0 AND couleur_g <= 255),
    couleur_b INT NOT NULL CHECK (couleur_b >= 0 AND couleur_b <= 255),
    texte_r INT NOT NULL DEFAULT 0 CHECK (texte_r >= 0 AND texte_r <= 255),
    texte_g INT NOT NULL DEFAULT 0 CHECK (texte_g >= 0 AND texte_g <= 255),
    texte_b INT NOT NULL DEFAULT 0 CHECK (texte_b >= 0 AND texte_b <= 255)
);

-- Table des rappels
CREATE TABLE IF NOT EXISTS rappel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(200) NOT NULL,
    contenu TEXT,
    theme_id INT,
    rang INT NOT NULL DEFAULT 0,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_modification TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (theme_id) REFERENCES theme(id) ON DELETE SET NULL ON UPDATE CASCADE,
    INDEX idx_rang (rang),
    INDEX idx_theme (theme_id)
);

-- Table de configuration
CREATE TABLE IF NOT EXISTS configuration (
    cle VARCHAR(50) PRIMARY KEY,
    valeur VARCHAR(255) NOT NULL
);
