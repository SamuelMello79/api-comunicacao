package com.luizalebs.comunicacao_api.business.service;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoMapper;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.BadRequestException;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.ConflictException;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.NotFoundException;
import com.luizalebs.comunicacao_api.infraestructure.repositories.ComunicacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class ComunicacaoService {

    private final ComunicacaoRepository repository;
    private final ComunicacaoMapper converter;

    public ComunicacaoOutDTO agendarComunicacao(ComunicacaoInDTO dto) {
        if (Objects.isNull(dto)) {
            throw new BadRequestException("Erro ao agendar. Comunicado nulo ou inválido!");
        }
        dto.setStatusEnvio(StatusEnvioEnum.PENDENTE);
        ComunicacaoEntity entity = converter.toEntity(dto);

        return converter.toDto(repository.save(entity));
    }

    public ComunicacaoOutDTO buscarComunicacaoPorId(Long id) {
        ComunicacaoEntity entity = repository.findById(id).orElseThrow(
                () -> new NotFoundException("Erro ao buscar. Comunicado com id: " + id  + " não foi encontrado"));
        return converter.toDto(entity);
    }

    public ComunicacaoOutDTO alterarStatusComunicacaoPorId(Long id, StatusEnvioEnum status) {
        ComunicacaoEntity entity = repository.findById(id).orElseThrow(
                () -> new NotFoundException("Erro ao buscar. Comunicado com id: " + id  + " não foi encontrado"));

        if (entity.getStatusEnvio() == StatusEnvioEnum.CANCELADO) {
            throw new ConflictException("Erro ao alterar. O comunicado com id: " + id + " já foi cancelado!");
        }

        entity.setStatusEnvio(status);
        return converter.toDto(repository.save(entity));
    }

    public ComunicacaoOutDTO cancelarComunicacao(Long id) {
        ComunicacaoEntity entity = repository.findById(id).orElseThrow(
                () -> new NotFoundException("Erro ao buscar. Comunicado com id: " + id  + " não foi encontrado"));
        if (entity.getStatusEnvio() == StatusEnvioEnum.CANCELADO) {
            throw new ConflictException("Erro ao cancelar. O comunicado com id: " + id + " já foi cancelado");
        }

        entity.setStatusEnvio(StatusEnvioEnum.CANCELADO);
        return (converter.toDto(repository.save(entity)));
    }

    public List<ComunicacaoOutDTO> buscarListaComunicacaoPorPeriodo(LocalDateTime dataInicio, LocalDateTime dataFinal) {
        return repository.findByDataHoraEnvioBetweenAndStatusEnvio(dataInicio, dataFinal, StatusEnvioEnum.PENDENTE)
                .stream()
                .map(converter::toDto)
                .toList();
    }
}
