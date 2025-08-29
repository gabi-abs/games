package com.senac.games.controller;

import com.senac.games.dto.request.PartipanteDTORequest;
import com.senac.games.dto.response.ParticipanteDTOResponse;
import com.senac.games.entity.Participante;
import com.senac.games.service.ParticipanteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/participante")
@Tag(name="Participante", description = "API para gerenciamento de participante")
public class ParticipanteController {

    private ParticipanteService participanteService;

    public ParticipanteController(ParticipanteService participanteService){
        this.participanteService = participanteService;
    }
    @GetMapping("/listar")
    @Operation(summary = "Listar participantes", description = "Endpoint para listar todos os participantes.")
    public ResponseEntity<List<Participante>> listarParticipantes(){

        return ResponseEntity.ok(participanteService.listarParticipantes());
    }

    @GetMapping("/ListarPorPaticipanteId/{participanteId}")
    @Operation(summary = "Listar participantes pelo id de participante", description = "Endpoint para participante pelo id de seu participante")
    public ResponseEntity<Participante> listarPorParticipanteId(@PathVariable("participanteId") Integer participanteId){
        Participante participante = participanteService.listarPorParticipanteId(participanteId);

        if (participante == null) {
          return   ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(participante);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo participante", description = "Endpoint para criar um novo registro de pasticpante")
    public ResponseEntity<ParticipanteDTOResponse> criarParticipante(@Valid @RequestBody PartipanteDTORequest participante){

        return ResponseEntity.status(HttpStatus.CREATED).body(participanteService.criarParticipante(participante));
    }

    @DeleteMapping("/deletar/{participanteId}")
    @Operation(summary = "Deletar participante", description = "Endpoint para remover um participante pelo seu ID")
    public ResponseEntity<Void> deletarParticipante(@PathVariable("participanteId") Integer participanteId) {
        boolean deletado = participanteService.deletarParticipante(participanteId);

        if (deletado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
