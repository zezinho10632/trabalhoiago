package com.fastcut.usecases.barbeirobarbearia;

import com.fastcut.dtos.mappers.BarbeiroBarbeariaMapper;
import com.fastcut.dtos.requests.CriarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeiroBarbeariaResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.entities.Usuario;
import com.fastcut.enums.TipoUsuario;
import com.fastcut.exceptions.BarbeariaInactiveException;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.BarbeariaService;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.services.UsuarioService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CriarBarbeiroBarbeariaUseCase {

    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final UsuarioService usuarioService;
    private final BarbeariaService barbeariaService;
    private final BarbeiroBarbeariaMapper barbeiroBarbeariaMapper;

    public CriarBarbeiroBarbeariaUseCase(BarbeiroBarbeariaService barbeiroBarbeariaService, UsuarioService usuarioService, 
                                        BarbeariaService barbeariaService, BarbeiroBarbeariaMapper barbeiroBarbeariaMapper) {
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.usuarioService = usuarioService;
        this.barbeariaService = barbeariaService;
        this.barbeiroBarbeariaMapper = barbeiroBarbeariaMapper;
    }

    @Transactional
    public BarbeiroBarbeariaResponse execute(CriarBarbeiroBarbeariaRequest request) {
        // Validar barbeiro
        Usuario barbeiro = validarBarbeiro(request.getBarbeiroId());

        // Validar barbearia
        Barbearia barbearia = validarBarbearia(request.getBarbeariaId());

        // Validar se já existe vinculação ativa
        validarVinculacaoDuplicada(request);

        // Converter DTO para entidade
        BarbeiroBarbearia barbeiroBarbearia = barbeiroBarbeariaMapper.toEntity(request, barbeiro, barbearia);

        // Salvar usando o service existente
        BarbeiroBarbearia vinculacaoSalva = barbeiroBarbeariaService.save(barbeiroBarbearia);

        // Converter entidade para response
        return barbeiroBarbeariaMapper.toResponse(vinculacaoSalva);
    }

    private Usuario validarBarbeiro(java.util.UUID barbeiroId) {
        Usuario barbeiro = usuarioService.findById(barbeiroId)
            .orElseThrow(() -> new UsuarioNotFoundException(barbeiroId));

        if (!barbeiro.getAtivo()) {
            throw new BusinessRuleException("Barbeiro está inativo e não pode ser vinculado a uma barbearia");
        }

        // Verificar se é realmente um barbeiro (assumindo que existe um campo tipoUsuario)
        if (!TipoUsuario.BARBEIRO.equals(barbeiro.getTipoUsuario())) {
            throw new BusinessRuleException("Usuário não é um barbeiro");
        }

        return barbeiro;
    }

    private Barbearia validarBarbearia(java.util.UUID barbeariaId) {
        Barbearia barbearia = barbeariaService.findById(barbeariaId)
            .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));

        if (!barbearia.getAtiva()) {
            throw new BarbeariaInactiveException(barbeariaId);
        }

        return barbearia;
    }

    private void validarVinculacaoDuplicada(CriarBarbeiroBarbeariaRequest request) {
        boolean exists = barbeiroBarbeariaService.existsByBarbeiroIdAndBarbeariaIdAndAtivo(
            request.getBarbeiroId(),
            request.getBarbeariaId(),
            true
        );

        if (exists) {
            throw new DuplicateResourceException(
                "Barbeiro já está vinculado a esta barbearia"
            );
        }
    }
}