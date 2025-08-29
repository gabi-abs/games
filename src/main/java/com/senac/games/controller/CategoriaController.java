package com.senac.games.controller;

import com.senac.games.dto.request.CategoriaDTORequest;
import com.senac.games.dto.request.PartipanteDTORequest;
import com.senac.games.dto.response.CategoriaDTOResponse;
import com.senac.games.dto.response.ParticipanteDTOResponse;
import com.senac.games.entity.Categoria;
import com.senac.games.entity.Participante;
import com.senac.games.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/categoria")
@Tag(name="Categoria", description = "API para gerenciamento de categoria")
public class CategoriaController {

    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService = categoriaService;
    }
    @GetMapping("/listar")
    @Operation(summary = "Listar categorias", description = "Endpoint para listar todos as categorias.")
    public ResponseEntity<List<Categoria>> listarCategorias() {

        return ResponseEntity.ok(categoriaService.listarCategorias());
    }

    @GetMapping("/ListarPorCategoriaId/{categoriaId}")
    @Operation(summary = "Listar categoria pelo id de categoria", description = "Endpoint para categoria pelo id de sua categoria")
    public ResponseEntity<Categoria> listarPorCategoriaId(@PathVariable("categoriaId") Integer categoriaId) {
        Categoria categoria = categoriaService.listarPorCategoriaId(categoriaId);

        if (categoria == null) {
            return   ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(categoria);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar uma nova categoria", description = "Endpoint para criar um novo registro de categoria")
    public ResponseEntity<CategoriaDTOResponse> criarCategoria(@Valid @RequestBody CategoriaDTORequest categoria){

        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.criarCategoria(categoria));
    }

    @DeleteMapping("/deletar/{categoriaId}")
    @Operation(summary = "Deletar categoria", description = "Endpoint para remover um categoria pelo seu ID")
    public ResponseEntity<Void> deletarCategoria(@PathVariable("categoriaId") Integer categoriaId) {
        boolean deletado = categoriaService.deletarCategoria(categoriaId);

        if (deletado) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

}
