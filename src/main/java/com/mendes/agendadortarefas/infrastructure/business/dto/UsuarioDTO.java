package com.mendes.agendadortarefas.infrastructure.business.dto;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UsuarioDTO {

    private String email;
    private String senha;

}
