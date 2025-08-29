package com.senac.games.controller;

import com.senac.games.dto.request.PartipanteDTORequest;
import com.senac.games.dto.request.PremioDTORequest;
import com.senac.games.dto.response.ParticipanteDTOResponse;
import com.senac.games.dto.response.PremioDTOResponse;
import com.senac.games.entity.Participante;
import com.senac.games.entity.Premio;
import com.senac.games.service.PremioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/premio")
@Tag(name="Premio", description = "API para gerenciamento de premio")

public class PremioController {

    private PremioService premioService;

    public PremioController(PremioService premioService){

        this.premioService = premioService;
    }
    @GetMapping("/listar")
    @Operation(summary = "Listar premios", description = "Endpoint para listar todos os premios.")

    public ResponseEntity<List<Premio>> listarPremio(){

        return ResponseEntity.ok(premioService.listarPremio());
   }

    @GetMapping("/ListarPorPremioId/{premioId}")
    @Operation(summary = "Listar premios pelo id de premio", description = "Endpoint para premio pelo id de seu premio")
    public ResponseEntity<Premio> listarPorParemioId(@PathVariable("premioId") Integer premioId){
        Premio premio = premioService.listarPorPremioId(premioId);

        if (premio == null) {
            return   ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(premio);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo premio", description = "Endpoint para criar um novo registro de premio")
    public ResponseEntity<PremioDTOResponse> criarPremio(@Valid @RequestBody PremioDTORequest premio){

        return ResponseEntity.status(HttpStatus.CREATED).body(premioService.criarPremio(premio));
    }

    @DeleteMapping("/deletar/{premioId}")
    @Operation(summary = "Deletar premio", description = "Endpoint para remover um premio pelo seu ID")
    public ResponseEntity<Void> deletarPremio(@PathVariable("premioId") Integer premioId) {
        boolean deletado = premioService.deletarPremio(premioId);

        if (deletado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

}
