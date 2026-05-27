package ejercicio5;

import java.time.LocalDate;

public class ConcursoConMail extends ConcursoDecorator {
    private Notificador mailNotificador;

    public ConcursoConMail(IntConcurso concurso, Notificador mailNotificador) {
        super(concurso);
        this.mailNotificador = mailNotificador;
    }

    @Override
    public void inscribirParticipante(Participante p, LocalDate fechaInscripcion) {
        concurso.inscribirParticipante(p, fechaInscripcion);
        mailNotificador.notificar(p.email());
    }
}