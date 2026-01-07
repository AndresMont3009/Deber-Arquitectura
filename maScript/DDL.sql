
DROP TABLE IF EXISTS Catalogo;
DROP TABLE IF EXISTS CatalogoTipo;

CREATE TABLE CatalogoTipo
(
    IdCatalogoTipo INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, 
    Nombre VARCHAR(10) NOT NULL UNIQUE,
    Descripcion VARCHAR(90) NOT NULL DEFAULT 'A',
    FechaCreacion DATETIME DEFAULT(datetime('now','localtime')),
    FechaModifica DATETIME ,
);
CREATE TABLE Catalogo
(
    IdCatalogo INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
    IdCatalogoTipo INTEGER NOT NULL REFERENCES CatalogoTipo(IdCatalogoTipo), 
    Nombre VARCHAR(10) NOT NULL UNIQUE,
    Descripcion VARCHAR(90) NOT NULL DEFAULT 'A',
    FechaCreacion DATETIME DEFAULT(datetime('now','localtime')),
    FechaModifica DATETIME ,
);

CREATE TABLE IABOT

CREATE TABLE IABot (
    IdIABot integer primary key autoincrement,
    Nombre TEXT NOT NULL UNIQUE,
    Observacion TEXT,
    FechaCrea datetime default current_timestamp
);

CREATE TABLE ExaBot (
    IdExaBot integer primary key autoincrement,
    IdIABot integer NOT NULL,
    Nombre TEXT NOT NULL,
    Serie TEXT NOT NULL,
    CONSTRAINT fk_IABot FOREIGN KEY (IdIABot) REFERENCES IABot(IdIABot)
);

CREATE TABLE PersonaTipo (
    IdPersonaTipo INTEGER primary key autoincrement,
    Descripcion TEXT NOT NULL UNIQUE,
    FechaCrea datetime default current_timestamp
);

CREATE TABLE Persona (
    IdPersona INTEGER primary key autoincrement,
    IdPersonaTipo INTEGER NOT NULL REFERENCES PersonaTipo(IdPersonaTipo),
    Cedula TEXT NOT NULL UNIQUE,
    Nombre TEXT NOT NULL,
    FechaCrea datetime default current_timestamp
);

INSERT INTO CatalogoTipo (Nombre) VALUES ('Masculino'),
                             ('Femenino'),
                             ('Hibrido');



--UPDATE CatalogoTipo SET Nombre = "CAMBIO" WHERE IdCatalogoTipo = 4

SELECT * FROM CatalogoTipo;

SELECT IdCatalogoTipo, Nombre
From CatalogoTipo
Where Estado = 'A' AND IdCatalogoTipo = 2;

SELECT count(*) 
FROM CatalogoTipo
WHERE Estado = 'A';

--SELECT datetime('now','localtime');