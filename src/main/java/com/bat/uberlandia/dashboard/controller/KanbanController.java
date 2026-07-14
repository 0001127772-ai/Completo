package com.bat.uberlandia.dashboard.controller;

import com.bat.uberlandia.dashboard.model.Chamado;
import com.bat.uberlandia.dashboard.model.Chamado.Status;
import com.bat.uberlandia.dashboard.repository.ChamadoRepository;
import com.bat.uberlandia.dashboard.service.ChamadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequiredArgsConstructor
public class KanbanController {

    private final ChamadoRepository chamadoRepository;
    private final ChamadoService chamadoService;

    @GetMapping("/kanban")
    public String kanban(Model model) {
        model.addAttribute("abertos", chamadoRepository.findByStatus(Status.ABERTO));
        model.addAttribute("emAndamento", chamadoRepository.findByStatus(Status.EM_ANDAMENTO));
        model.addAttribute("pausados", chamadoRepository.findByStatus(Status.PAUSADO));
        model.addAttribute("escalados", chamadoRepository.findByStatus(Status.ESCALADO));
        model.addAttribute("concluidos", chamadoRepository.findByStatus(Status.CONCLUIDO));
        return "kanban";
    }

    @PostMapping("/kanban/mover")
    @ResponseBody
    public ResponseEntity<?> mover(@RequestBody Map<String, String> payload) {
        try {
            Long id = Long.valueOf(payload.get("id"));
            Status novo = Status.valueOf(payload.get("status"));
            Chamado c = chamadoService.moverStatus(id, novo);
            return ResponseEntity.ok(Map.of(
                    "id", c.getId(),
                    "status", c.getStatus().name()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}
