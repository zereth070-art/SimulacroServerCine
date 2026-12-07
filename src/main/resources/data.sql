INSERT INTO director (id, nombre) VALUES (1, 'Steven Spielberg');
INSERT INTO director (id, nombre) VALUES (2, 'Christopher Nolan');
INSERT INTO director (id, nombre) VALUES (3, 'Greta Gerwig');
INSERT INTO director (id, nombre) VALUES (4, 'Alfred Hitchcock');
INSERT INTO director (id, nombre) VALUES (5, 'Ridley Scott');
INSERT INTO director (id, nombre) VALUES (6, 'Sofia Coppola');
INSERT INTO director (id, nombre) VALUES (7, 'Pedro Almodóvar');
INSERT INTO director (id, nombre) VALUES (8, 'Isabel Coixet');

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('10000001', 'Tiburón', 1, '1975-06-20', 120);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('10000002', 'E.T. el extraterrestre', 1, '1982-06-11', 95);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('10000003', 'La lista de Schindler', 1, '1993-12-15', 40);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('10000004', 'Atrápame si puedes', 1, '2002-12-25', 25);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('20000001', 'Memento', 2, '2000-10-11', 30);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('20000002', 'El caballero oscuro', 2, '2008-07-18', 110);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('20000003', 'El origen', 2, '2010-07-16', 75);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('20000004', 'El caballero oscuro: La leyenda renace', 2, '2012-07-20', 75);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('30000001', 'Lady Bird', 3, '2017-11-03', 30);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('30000002', 'Mujercitas', 3, '2019-12-25', 18);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('30000003', 'Barbie', 3, '2023-07-21', 120);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('40000001', 'La ventana indiscreta', 4, '1954-09-01', 12);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('40000002', 'Vértigo', 4, '1958-05-09', 8);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('40000003', 'Psicosis', 4, '1960-09-08', 60);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('40000004', 'Los pájaros', 4, '1963-03-28', 0);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('50000001', 'Alien', 5, '1979-05-25', 30);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('50000002', 'Blade Runner', 5, '1982-06-25', 55);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('50000003', 'Gladiator', 5, '2000-05-05', 90);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('50000004', 'El último duelo', 5, '2021-10-15', 10);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('60000001', 'Las vírgenes suicidas', 6, '1999-05-19', 15);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('60000002', 'Lost in Translation', 6, '2003-09-12', 45);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('60000003', 'Priscilla', 6, '2023-10-27', 0);

INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('70000001', 'Mujeres al borde de un ataque de nervios', 7, '1988-03-25', 0);
INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas) VALUES ('70000002', 'Dolor y gloria', 7, '2019-03-22', 0);

ALTER TABLE director ALTER COLUMN id RESTART WITH 9;
