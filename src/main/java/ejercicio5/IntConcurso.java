package ejercicio5;

import java.time.LocalDate;

public interface IntConcurso {
    void inscribirParticipante(Participante p, LocalDate fechaInscripcion);
    int cantInscriptos();
    boolean participanteRegistrado(Participante p);
}
