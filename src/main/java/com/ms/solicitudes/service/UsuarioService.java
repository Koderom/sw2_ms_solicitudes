package com.ms.solicitudes.service;

import com.ms.solicitudes.models.entity.Usuario;
import com.ms.solicitudes.web.dto.UsuarioDto;
import org.springframework.graphql.client.GraphQlClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UsuarioService {
    private final GraphQlClient graphQlClient;

    public UsuarioService(GraphQlClient graphQlClient){
        this.graphQlClient = graphQlClient;
    }

    public Mono<UsuarioDto> getUsuarioPorPacienteId(String idPaciente) {

        // La query de GraphQL
        String query = """
            query GetUsuarioPorPacienteId($idPaciente: ID!) { 
                usuarioPorPacienteId(idPaciente: $idPaciente) { 
                    _id 
                    nombreUsuario 
                    tokenFcm 
                    activo 
                    rol { 
                        _id 
                        descripcion 
                    } 
                    idPaciente 
                } 
            }
            """;

        return graphQlClient.document(query)
                .variable("idPaciente", idPaciente)
                .retrieve("usuarioPorPacienteId")
                .toEntity(UsuarioDto.class);
    }
}
