package com.luizalebs.comunicacao_api.infraestructure.repositories;

import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface ComunicacaoRepository extends CrudRepository<ComunicacaoEntity, Long> {
    List<ComunicacaoEntity> findByDataHoraEnvioBetweenAndStatusEnvio(LocalDateTime dataInicio, LocalDateTime dataFinal, StatusEnvioEnum statusEnvio);
}
