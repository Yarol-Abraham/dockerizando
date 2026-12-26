package com.learning.docker;

import static org.assertj.core.api.Assertions.assertThat;

import com.learning.docker.controller.NotaController;
import com.learning.docker.entity.Nota;
import com.learning.docker.repository.NotaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class NotaIntegrationTest {

    @Autowired
    NotaController controller;

    @Autowired
    NotaRepository repo;

    @BeforeEach
    void limpiar() {
        repo.deleteAll();
    }

    @Test
    void creaYListaNotas() {
        Nota nota = new Nota();
        nota.setTexto("probando CI - V2");
        controller.crear(nota);

        assertThat(controller.listar())
                .extracting(Nota::getTexto)
                .containsExactly("probando CI - V2");
    }
}