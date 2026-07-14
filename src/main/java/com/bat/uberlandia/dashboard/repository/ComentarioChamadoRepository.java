package com.bat.uberlandia.dashboard.repository;

import com.bat.uberlandia.dashboard.model.ComentarioChamado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioChamadoRepository extends JpaRepository<ComentarioChamado, Long> {

    List<ComentarioChamado> findByChamadoIdOrderByDataEnvioAsc(Long chamadoId);
}
