package com.mendes.agendadortarefas.infrastructure.business.Service;

import com.mendes.agendadortarefas.infrastructure.business.dto.TarefasDTO;
import com.mendes.agendadortarefas.infrastructure.business.mapper.TarefasConverter;
import com.mendes.agendadortarefas.infrastructure.entity.TarefasEntity;
import com.mendes.agendadortarefas.infrastructure.enums.StatusNotificacao;
import com.mendes.agendadortarefas.infrastructure.repository.TarefasRepository;
import com.mendes.agendadortarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TarefaService {
    private final TarefasRepository tarefasRepository;
    private final TarefasConverter tarefasConverter;
    private final JwtUtil jwtUtil;

    public TarefasDTO gravarTarefa(String token, TarefasDTO dto){
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        dto.setEmailUsuario(email);
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacao(StatusNotificacao.PENDENTE);
        TarefasEntity entity = tarefasConverter.paraTarefaEntity(dto);

        return  tarefasConverter.paraTarefaDto(tarefasRepository.save(entity));
    }


}
