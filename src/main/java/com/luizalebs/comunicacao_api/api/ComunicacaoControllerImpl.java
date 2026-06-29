package com.luizalebs.comunicacao_api.api;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comunicacao")
public class ComunicacaoControllerImpl implements ComunicacaoController {
    private final ComunicacaoService service;

    @Override
    @PostMapping("/agendar")
    public ResponseEntity<ComunicacaoOutDTO> agendar(@RequestBody @Valid ComunicacaoInDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.agendarComunicacao(dto));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<ComunicacaoOutDTO> buscarStatus(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarComunicacaoPorId(id));
    }

    @Override
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<ComunicacaoOutDTO> cancelarStatus(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelarComunicacao(id));
    }

    @Override
    @PatchMapping("/alterar")
    public ResponseEntity<ComunicacaoOutDTO> alterarStatus(
            @RequestParam Long id,
            @RequestParam StatusEnvioEnum status) {
        return ResponseEntity.ok(service.alterarStatusComunicacaoPorId(id, status));
    }

    @Override
    @GetMapping("/periodo")
    public ResponseEntity<List<ComunicacaoOutDTO>> buscarMensagemPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal) {
        return ResponseEntity.ok(service.buscarListaComunicacaoPorPeriodo(dataInicio, dataFinal));
    }
}
