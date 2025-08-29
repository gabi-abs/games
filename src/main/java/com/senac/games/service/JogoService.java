package com.senac.games.service;

import com.senac.games.dto.request.JogoDTORequest;
import com.senac.games.dto.response.JogoDTOResponse;
import com.senac.games.entity.Jogo;
import com.senac.games.repository.JogoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    @Autowired
    private ModelMapper modelMapper;

    public JogoService(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    public List<Jogo> listarJogos(){
        return this.jogoRepository.findAll();
    }

    public Jogo listarPorJogoId(Integer jogoId){
        return this.jogoRepository.findById(jogoId).orElse(null);
    }

    public JogoDTOResponse criarJogo(JogoDTORequest jogoDTOrequest){

        Jogo jogo = this.modelMapper.map(jogoDTOrequest, Jogo.class);
        Jogo jogoSave = this.jogoRepository.save(jogo);
        JogoDTOResponse jogoDTOResponse = modelMapper.map(jogoSave, JogoDTOResponse.class);

        return jogoDTOResponse;
    }

    public boolean deletarJogo(Integer jogoId) {
        if (jogoRepository.existsById(jogoId)) {
            jogoRepository.deleteById(jogoId);
            return true;
        }
        return false;
    }


}
