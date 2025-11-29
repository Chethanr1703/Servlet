Create database jdbc;
create table Sports( sport_id INT PRIMARY KEY,
    sport_name VARCHAR(50) NOT NULL,
    category VARCHAR(50),
    origin_country VARCHAR(50),
    number_of_players INT,
    equipment_required VARCHAR(100),
    governing_body VARCHAR(100),
    olympic_sport BOOLEAN,
    year_established INT,
    popularity_rank INT);
    
--     Select * from sports where sport_id between  1 and 10;
    
    
    CREATE TABLE President (
    president_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    full_name VARCHAR(100),
    country VARCHAR(50) NOT NULL,
    date_of_birth DATE,
    place_of_birth VARCHAR(100),
    nationality VARCHAR(50),
    term_start DATE,
    term_end DATE,
    is_current BOOLEAN,
    political_party VARCHAR(100),
    achievements TEXT,
    education VARCHAR(150),
    contact_email VARCHAR(100),
    approval_rating DECIMAL(5,2)
);
