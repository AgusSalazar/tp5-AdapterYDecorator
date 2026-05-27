package ejercicio5;

import java.time.LocalDate;

public class MainConcurso {
    public static void main(String[] args) {
        Notificador notificador = new MailNotificador();

        String rutaRegistro = "inscripciones.txt";
        RegistroDeInscripcion registro = new ArchivoRegistroDeInscripcion(rutaRegistro);

        RegistroDeInscripcion regBD = new RegistroDeInscripcionBD();

        Participante p1 = new Participante("Joaquin", "46406657", "12345");

        IntConcurso C1 = new Concurso("Blues", LocalDate.of(2026, 3, 20), LocalDate.of(2026, 3, 31), registro, "11157");
        IntConcurso C1ConMail = new ConcursoConMail(C1, notificador);

        C1ConMail.inscribirParticipante(p1, LocalDate.of(2026, 3, 25));

    }
}


/* DEPENDENCIAS PARA LOS MAILS
<dependency>
            <groupId>com.sun.mail</groupId>
            <artifactId>javax.mail</artifactId>
            <version>1.6.2</version>
        </dependency>
        <dependency>
            <groupId>com.sun.activation</groupId>
            <artifactId>javax.activation</artifactId>
            <version>1.2.0</version>
        </dependency>
 */
