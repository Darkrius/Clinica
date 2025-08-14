DROP TABLE IF EXISTS pacientes;

CREATE TABLE pacientes (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(100) NOT NULL,
    documento VARCHAR(100) NOT NULL,
    calle VARCHAR(20),
    numero VARCHAR(20),
    complemento VARCHAR(100),
    barrio VARCHAR(100) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    codigo_postal VARCHAR(9) NOT NULL,
    estado VARCHAR(2) NOT NULL
);
