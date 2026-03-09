package com.aluracursos.forohub.domain.topico;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        String autor,
        String curso
) {
}