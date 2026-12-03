CREATE TABLE historial_medico (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    animal_id       BIGINT       NOT NULL,
    fecha           DATE         NOT NULL,
    tipo            VARCHAR(20)  NOT NULL CHECK (tipo IN ('REVISION','VACUNA','TRATAMIENTO')),
    descripcion     VARCHAR(500) NOT NULL,
    veterinario     VARCHAR(150) NOT NULL,
    created_at      TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP,
    deleted_at      TIMESTAMP,
    deleted         BOOLEAN      NOT NULL DEFAULT false,
    created_by      BIGINT,
    updated_by      BIGINT,
    deleted_by      BIGINT,
    CONSTRAINT fk_historial_animal   FOREIGN KEY (animal_id)   REFERENCES animales(id),
    CONSTRAINT fk_historial_created  FOREIGN KEY (created_by)  REFERENCES usuarios(id),
    CONSTRAINT fk_historial_updated  FOREIGN KEY (updated_by)  REFERENCES usuarios(id),
    CONSTRAINT fk_historial_deleted  FOREIGN KEY (deleted_by)  REFERENCES usuarios(id)
);

CREATE INDEX idx_historial_animal_id ON historial_medico(animal_id);
CREATE INDEX idx_historial_deleted   ON historial_medico(deleted) WHERE deleted = false;
CREATE INDEX idx_historial_tipo_fecha ON historial_medico(tipo, fecha);
