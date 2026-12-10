-- Donnees de demonstration pour database/003-migratiion.sql.
-- Executer apres database/002-seed.sql : mysql -uroot -p clinique < database/004-seed.sql
-- INSERT IGNORE permet de rejouer le seed sans creer de doublons.

USE clinique;

INSERT IGNORE INTO docteur (id, nom) VALUES
    (1, 'Dr. Andry Ravel'),
    (2, 'Dr. Lalao Randria'),
    (3, 'Dr. Hery Rakoto');

INSERT IGNORE INTO etablissement (id, nom, adresse) VALUES
    (1, 'Clinique du Centre', '12 avenue de l Independance, Antananarivo'),
    (2, 'Centre medical Anosy', '5 rue d Anosy, Antananarivo'),
    (3, 'Clinique Mahamasina', '8 boulevard de Mahamasina, Antananarivo');

INSERT IGNORE INTO medicament (id, nom, posologie) VALUES
    (1, 'Paracetamol 500 mg', '1-0-1'),
    (2, 'Amoxicilline 500 mg', '1-1-1'),
    (3, 'Ibuprofene 400 mg', '0-1-0'),
    (4, 'Cetirizine 10 mg', '1-1-1'),
    (5, 'Vitamine C 500 mg', '1-2-1');

INSERT IGNORE INTO consultation (id, idPatient, idDocteur, idEtablissement, date) VALUES
    (1, 1, 1, 1, '2025-01-15 09:30:00'),
    (2, 2, 2, 2, '2025-02-03 14:00:00'),
    (3, 3, 3, 1, '2025-02-18 10:15:00'),
    (4, 4, 1, 3, '2025-03-07 08:45:00'),
    (5, 1, 2, 2, '2025-03-21 11:00:00'),
    (6, 3, 1, 1, '2025-04-02 15:30:00');

INSERT IGNORE INTO ordonnance (id, idConsultation) VALUES
    (1, 1),
    (2, 2),
    (3, 3),
    (4, 4),
    (5, 5),
    (6, 6);

INSERT IGNORE INTO ordonnanceFille (id, idOrdonnance, idMedicament, quantite) VALUES
    (1, 1, 1, 12),
    (2, 1, 5, 10),
    (3, 2, 2, 21),
    (4, 2, 1, 12),
    (5, 3, 3, 9),
    (6, 4, 4, 5),
    (7, 4, 1, 8),
    (8, 5, 5, 10),
    (9, 6, 2, 21);