ALTER TABLE topico ADD COLUMN activo BOOLEAN;
UPDATE topico SET activo = true;