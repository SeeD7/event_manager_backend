DELETE FROM em_event_category_join CASCADE;
DELETE FROM em_events CASCADE;
DELETE FROM em_event_category CASCADE;
DELETE FROM em_users CASCADE;

ALTER TABLE em_users ALTER COLUMN id RESTART WITH 1;
ALTER TABLE em_event_category ALTER COLUMN id RESTART WITH 1;
ALTER TABLE em_events ALTER COLUMN id RESTART WITH 1;

-- 1. USERS
INSERT INTO em_users (first_name, last_name, username, user_role, email, password)
VALUES ('Havard', 'Naddardson', 'Lulu', 'ADMIN', 'lulu.trutru@mail.com', '$2a$10$encodedPasswordForDoggo'),
       ('Leah', 'Glutenstein', 'Pumpkin', 'ADMIN', 'leatthecountess@mail.com', '$2a$10$encodedPasswordForDoggo'),
       ('Baphomette', 'De l''Acienda Del Matador', 'Bethy', 'ORGANIZER', 'bapho.bark@mail.com', '$2a$10$encodedPasswordForDoggo'),
       ('Sylvanas', 'Coursevent', 'DarkLady', 'ORGANIZER', 'sylvanas@undercity.com', '$2a$10$loktarogar'),
       ('Tonks', 'La Protectrice', 'MamaTonks', 'USER', 'tonks.magic@mail.com', '$2a$10$aurorpowah'),
       ('Tarot', 'Le Chat', 'ChaosKitty', 'USER', 'tarot.griffe@mail.com', '$2a$10$meowmeow'),
       ('October', 'Le Planificateur', 'Toebeans', 'ADMIN', 'october.agenda@mail.com', '$2a$10$perfectschedule');

-- 2. CATEGORIES (On force les IDs 1, 2, 3 pour la jointure et on corrige les dates)
INSERT INTO em_event_category (name, icon, created_date, last_updated_date, creator, last_updater)
VALUES
    ('Sport', 'sports_soccer', '2026-06-01 10:00:00', '2026-06-01 10:00:00', 1, 1),
    ('Musique & Concerts', 'music_note', '2026-06-01 10:00:00', '2026-06-01 10:00:00', 1, 2),
    ('Perso', '', '2026-06-01 10:00:00', '2026-06-01 10:00:00', 1, 2);

-- 3. EVENTS (On force les IDs de 1 à 5 et on nettoie les dates)
INSERT INTO em_events (name, description, state, all_day, start_date, end_date, creator, created_date, spots_available)
VALUES
    ('Lancement de l''Event-Manager', 'Grande réunion de lancement avec toute l''équipe au grand complet.', 'PUBLISHED', false, '2026-06-20 10:00:00', '2026-06-20 12:30:00', 1, '2026-06-19 10:00:00', 0),
    ('Entraînement de Parkour & Acrobaties', 'Session intensive de sauts et de Street Workout au parc.', 'PUBLISHED', false, '2026-06-21 18:00:00', '2026-06-21 20:00:00', 1, '2026-06-19 10:00:00', 1),
    ('Foire Médiévale et Reconstitution Viking', 'Journée complète d''immersion historique, combats et artisanat.', 'PUBLISHED', true, '2026-06-24 00:00:00', '2026-06-24 23:59:59', 2, '2026-06-19 10:00:00', 1),
    ('Concert Privé - Electric Callboy', 'Session d''écoute exclusive et balances avant le show.', 'DRAFT', false, '2026-06-26 19:30:00', '2026-06-26 23:00:00', 2, '2026-06-19 10:00:00', 1),
    ('Séance de papouilles & Câlin avec ma chérie', 'Session obligatoire de détente avec les minets, Baphomette, et un gros câlin pour recharger les batteries.', 'DELETED', false, '2026-06-18 18:30:00', '2026-06-18 23:00:00', 4, '2026-06-19 10:00:00', 0),
    ('Concert spectacle Elden Ring et Warcraft', 'De la musique épique !.', 'PUBLISHED', true, '2026-06-24 00:00:00', '2026-06-24 23:59:59', 2, '2026-06-19 10:00:00', 1),

    -- =========================================================================
    -- 2. CAS LIMITES : TEST POUR LE FILTRE "JOUR" (Cible test : 2026-06-20)
    -- =========================================================================
    ('Soirée veille de lancement', 'Un dernier verre avant le grand jour.', 'PUBLISHED', false, '2026-04-19 23:59:00', '2026-04-20 02:00:00', 1, '2026-06-19 10:00:00', 5),
    ('Petit déj d''équipe aux aurores', 'Croissants et café à minuit pile.', 'PUBLISHED', false, '2026-04-20 00:00:00', '2026-04-20 01:00:00', 1, '2026-06-19 10:00:00', 10),
    ('After-party Post-Lancement', 'La fête continue jusqu au petit matin.', 'PUBLISHED', false, '2026-04-21 00:00:00', '2026-04-21 05:00:00', 1, '2026-06-19 10:00:00', 20),

    -- =========================================================================
    -- 3. AUTRES MOIS DE L'ANNÉE 2026 (Pour tester le filtre "Mois" de Juin 2026)
    -- =========================================================================
    ('Nouvel An Dev & Lan Party', 'Start 2026 en codant avec des pizzas.', 'PUBLISHED', true, '2026-01-01 10:00:00', '2026-01-01 23:00:00', 2, '2025-12-20 10:00:00', 8),
    ('Hackathon du Printemps', 'Fin du hackathon de mai.', 'PUBLISHED', false, '2026-05-31 23:30:00', '2026-06-01 06:00:00', 3, '2026-05-01 10:00:00', 0),
    ('BBQ d''été de la communauté', 'Grillades et baignade au lac.', 'PUBLISHED', false, '2026-07-01 08:00:00', '2026-07-01 18:00:00', 1, '2026-06-01 10:00:00', 15),
    ('Réveillon de la Saint-Sylvestre', 'Dernier event de l année 2026 !', 'PUBLISHED', false, '2026-12-31 20:00:00', '2027-01-01 04:00:00', 1, '2026-12-01 10:00:00', 50),

    -- =========================================================================
    -- 4. AUTRE ANNÉE : 2025 (Pour tester le filtre "Année" sur 2026)
    -- =========================================================================
    ('Session Rétrospective 2025', 'Bilan complet de l année précédente.', 'PUBLISHED', false, '2025-11-15 14:00:00', '2025-11-15 17:00:00', 1, '2025-11-01 10:00:00', 5),

    -- =========================================================================
    -- 5. AUTRE
    -- =========================================================================
    ('Test remove', 'Test remove.', 'PUBLISHED', false, '2026-11-15 14:00:00', '2026-11-15 17:00:00', 1, '2026-11-01 10:00:00', 1);

-- 4. JOINTURES (Maintenant les IDs matchent à 100%)
INSERT INTO em_event_category_join (event_id, event_category_id)
VALUES (1, 2),
       (2, 1),
       (3, 1),
       (4, 3),
       (5, 2);
