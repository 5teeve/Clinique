-- etablissement: id, nom, adresse
-- medicament: id, nom, posologie
-- consultation: id, idPatient, idDocteur, idEtablissement, date
-- ordonnance: id, idConsultation
-- ordonnanceFille: id, idOrdonnance, idMedicament, quantite

CREATE TABLE docteur (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255)
);

CREATE TABLE etablissement (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255),
    adresse VARCHAR(255)
);

CREATE TABLE medicament (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255),
    posologie VARCHAR(255)
);

CREATE TABLE consultation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    idPatient INT, 
    idDocteur INT, 
    idEtablissement INT,
    date DATETIME,
    
    FOREIGN KEY (idPatient) REFERENCES patient(id),
    FOREIGN KEY (idDocteur) REFERENCES docteur(id),
    FOREIGN KEY (idEtablissement) REFERENCES etablissement(id)
);

CREATE TABLE ordonnance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    idConsultation INT,

    FOREIGN KEY (idConsultation) REFERENCES consultation(id)
);

CREATE TABLE ordonnanceFille (
    id INT PRIMARY KEY AUTO_INCREMENT,
    idOrdonnance INT,
    idMedicament INT,
    quantite INT,

    FOREIGN KEY (idOrdonnance) REFERENCES ordonnance(id),
    FOREIGN KEY (idMedicament) REFERENCES medicament(id)
);

ALTER TABLE consultation
    ADD COLUMN temperature DECIMAL(4,1) NULL,
    ADD COLUMN poids DECIMAL(5,1) NULL,
    ADD COLUMN age INT NULL,
    ADD COLUMN bpm INT NULL,
    ADD COLUMN tensionHaute INT NULL,
    ADD COLUMN tensionBasse INT NULL;
