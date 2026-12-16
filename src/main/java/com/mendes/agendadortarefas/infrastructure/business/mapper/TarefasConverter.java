package com.mendes.agendadortarefas.infrastructure.business.mapper;

import com.mendes.agendadortarefas.infrastructure.business.dto.TarefasDTO;
import com.mendes.agendadortarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    TarefasEntity paraTarefaEntity(TarefasDTO dto);
    TarefasDTO paraTarefaDto(TarefasEntity entity);

}
