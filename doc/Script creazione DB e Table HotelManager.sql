CREATE DATABASE IF NOT EXISTS hotel_manager
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE hotel_manager;

CREATE TABLE camera (
    id_camera INT NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    prezzo_notte DECIMAL(8,2),
    numero_ospiti INT NOT NULL,
    stato VARCHAR(15) NOT NULL,

    CONSTRAINT pk_camera PRIMARY KEY (id_camera)
    
) ENGINE=InnoDB;

CREATE TABLE ospite (
    id_ospite INT AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    genere VARCHAR(10),
    codice_fiscale VARCHAR(16),
    data_nascita DATE NOT NULL,
    indirizzo VARCHAR(50),
	tipo_documento VARCHAR(30),
    numero_documento VARCHAR(30),
    stato VARCHAR(15),
    telefono VARCHAR(15),
    email VARCHAR(50),
    
    CONSTRAINT pk_ospite PRIMARY KEY (id_ospite),
    CONSTRAINT unique_ospite_identita UNIQUE (nome, cognome, telefono)
) ENGINE=InnoDB;

CREATE TABLE soggiorno (
	id_soggiorno INT AUTO_INCREMENT,
    data_prenotazione DATE NOT NULL,
    data_checkin DATE NOT NULL,
    data_checkout DATE NOT NULL,
    importo_totale DECIMAL(10,2),
    stato VARCHAR(30) NOT NULL,
    fk_titolare INT NOT NULL,
    fk_camera INT NOT NULL,
    

    CONSTRAINT pk_soggiorno PRIMARY KEY (id_soggiorno),
    FOREIGN KEY (fk_titolare) REFERENCES ospite(id_ospite) ON UPDATE CASCADE ON DELETE RESTRICT,
    FOREIGN KEY (fk_camera) REFERENCES camera(id_camera) ON UPDATE CASCADE ON DELETE RESTRICT

) ENGINE=InnoDB;

CREATE TABLE soggiorno_ospite (
    fk_soggiorno INT,
    fk_ospite INT,
    PRIMARY KEY (fk_soggiorno, fk_ospite),
    FOREIGN KEY (fk_soggiorno) REFERENCES soggiorno(id_soggiorno) ON DELETE CASCADE,
    FOREIGN KEY (fk_ospite) REFERENCES ospite(id_ospite)
);



