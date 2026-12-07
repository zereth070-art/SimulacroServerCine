DROP TABLE IF EXISTS pelicula;
DROP TABLE IF EXISTS director;

CREATE TABLE director (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE pelicula (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(8) NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    director_id INT NOT NULL,
    fecha_estreno DATE NOT NULL,
    entradas    INT NOT NULL ,
    CONSTRAINT uk_pelicula_codigo UNIQUE (codigo),
    CONSTRAINT fk_pelicula_director FOREIGN KEY (director_id) REFERENCES director(id)
);
