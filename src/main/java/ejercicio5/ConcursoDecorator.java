package ejercicio5;

public abstract class ConcursoDecorator implements IntConcurso {
    protected IntConcurso concurso;

    public ConcursoDecorator(IntConcurso concurso) {
        this.concurso = concurso;
    }

    @Override
    public int cantInscriptos() {
        return concurso.cantInscriptos();
    }

    @Override
    public boolean participanteRegistrado(Participante p) {
        return concurso.participanteRegistrado(p);
    }
}
