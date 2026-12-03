-- Datos iniciales de historial médico para Simba (id=1) y Dumbo (id=2)
INSERT INTO historial_medico (animal_id, fecha, tipo, descripcion, veterinario, created_by, created_at)
SELECT a.id, '2026-10-01', 'REVISION',
       'Revisión general de ingreso. Animal en buen estado.',
       'Dr. Carlos Méndez', 1, NOW()
FROM animales a WHERE a.nombre = 'Simba';

INSERT INTO historial_medico (animal_id, fecha, tipo, descripcion, veterinario, created_by, created_at)
SELECT a.id, '2026-10-15', 'VACUNA',
       'Vacuna antirrábica aplicada. Dosis 2 ml.',
       'Dra. Laura Gómez', 1, NOW()
FROM animales a WHERE a.nombre = 'Simba';

INSERT INTO historial_medico (animal_id, fecha, tipo, descripcion, veterinario, created_by, created_at)
SELECT a.id, '2026-10-05', 'REVISION',
       'Control de peso y estado de piel. Sin anomalías.',
       'Dr. Carlos Méndez', 1, NOW()
FROM animales a WHERE a.nombre = 'Dumbo';

INSERT INTO historial_medico (animal_id, fecha, tipo, descripcion, veterinario, created_by, created_at)
SELECT a.id, '2026-11-01', 'TRATAMIENTO',
       'Tratamiento antibiótico por infección leve en trompa. Duración 7 días.',
       'Dra. Laura Gómez', 1, NOW()
FROM animales a WHERE a.nombre = 'Dumbo';
