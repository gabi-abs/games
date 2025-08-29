package com.senac.games.controller;

import com.senac.games.dto.request.PatrocinadorDTORequest;
import com.senac.games.dto.response.PatrocinadorDTOResponse;
import com.senac.games.entity.Patrocinador;
import com.senac.games.service.PatrocinadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/patrocinador")
@Tag(name="Patrocinador", description = "API para gerenciamento de patrocinador")

public class PatrocinadorController {

    private PatrocinadorService patrocinadorService;

    public PatrocinadorController(PatrocinadorService patrocinadorService) {
        this.patrocinadorService = patrocinadorService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar patrocinadores", description = "Endpoint para listar todos os patrocinadores.")

    public ResponseEntity<List<Patrocinador>> listarPatrocinadores(){

        return ResponseEntity.ok(patrocinadorService.listarPatrocinadores());
    }

    @GetMapping("/ListarPorPatrocinadorId/{patrocinadorId}")
    @Operation(summary = "Listar patrocinadores pelo id de patrocinadores", description = "Endpoint para patrocinador pelo id de seu patrocinador")
    public ResponseEntity<Patrocinador> listarPorPatrocinadorId(@PathVariable("patrocinadorId") Integer patrocinadorId){
        Patrocinador patrocinador = patrocinadorService.listarPorPatrocinadorId(patrocinadorId);

        if (patrocinador == null) {
            return   ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(patrocinador);
        }
    }

    @PostMapping("/criar")
    @Operation(summary= "Criar no patrocinador", description = "Endpoint para criar um novo registro de patrocinador")
    public ResponseEntity<PatrocinadorDTOResponse> criarPatrocinador(@Valid @RequestBody PatrocinadorDTORequest patrocinador){

        return ResponseEntity.status(HttpStatus.CREATED).body(patrocinadorService.criarPatrocinador(patrocinador));
    }

    @DeleteMapping("/deletar/{patrocinadorId}")
    @Operation(summary = "Deletar patrocinador", description = "Endpoint para remover um patrocinador pelo seu ID")
    public ResponseEntity<Void> deletarPatrocinador(@PathVariable("patrocinadorId") Integer patrocinadorId) {
        boolean deletado = patrocinadorService.deletarPatrocinador(patrocinadorId);

        if (deletado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

}
