package com.luizalebs.comunicacao_api.business.mapper;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComunicacaoMapper {
    ComunicacaoEntity toEntity(ComunicacaoInDTO comunicacaoInDTO);
    ComunicacaoOutDTO toDto(ComunicacaoEntity comunicacaoEntity);
}
