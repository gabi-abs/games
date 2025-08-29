package com.senac.games.controller;

import com.senac.games.dto.request.JogoDTORequest;
import com.senac.games.dto.request.PartipanteDTORequest;
import com.senac.games.dto.response.JogoDTOResponse;
import com.senac.games.dto.response.ParticipanteDTOResponse;
import com.senac.games.entity.Jogo;
import com.senac.games.entity.Participante;
import com.senac.games.service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/jogo")
@Tag(name="Jogo", description = "API para gerenciamento de jogo")
public class JogoController {

    private JogoService jogoService;

    public JogoController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar jogos", description = "Endpoint para listar todos os jogos.")
    public ResponseEntity<List<Jogo>> listarJogos(){
        return ResponseEntity.ok(jogoService.listarJogos());
    }

    @GetMapping("/ListarPorJogoId/{jogoId}")
    @Operation(summary = "Listar jogo pelo id de jogo", description = "Endpoint para jogo pelo id de seu jogo")
    public ResponseEntity<Jogo> listarPorJogoId(@PathVariable("jogoId") Integer jogoId){
        Jogo jogo  = jogoService.listarPorJogoId(jogoId);

        if (jogo == null) {
            return   ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(jogo);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo jogo", description = "Endpoint para criar um novo registro de jogo")
    public ResponseEntity<JogoDTOResponse> criarJogo(@Valid @RequestBody JogoDTORequest jogo){

        return ResponseEntity.status(HttpStatus.CREATED).body(jogoService.criarJogo(jogo));
    }

    @DeleteMapping("/deletar/{jogoId}")
    @Operation(summary = "Deletar jogo", description = "Endpoint para remover um jogo pelo seu ID")
    public ResponseEntity<Void> deletarJogo(@PathVariable("jogoId") Integer jogoId) {
        boolean deletado = jogoService.deletarJogo(jogoId);

        if (deletado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
