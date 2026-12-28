package dev.duda.agendador_horarios.controller;

import dev.duda.agendador_horarios.infrastrutcture.entity.Agendamento;
import dev.duda.agendador_horarios.services.AgendamentoServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class AgendamentoController {


    private final AgendamentoServices agendamentoServices;

    @PostMapping
    public ResponseEntity<Agendamento> salvarAgendamento(@RequestBody Agendamento agendamento) {
        return ResponseEntity.accepted().body(agendamentoServices.salvarAgendamento(agendamento));
    }


    @DeleteMapping
    public ResponseEntity<Void> deletarAgendamento(@RequestParam String cliente, @RequestParam LocalDateTime dataHoraAgendamento) {

        agendamentoServices.deletarAgedamento(dataHoraAgendamento, cliente);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<List<Agendamento>> buscarAgendamentoDia(@RequestParam LocalDate data){
        return ResponseEntity.ok().body(agendamentoServices.buscarAgendamentoDia(data));
    }



    @PutMapping
    public ResponseEntity<Agendamento> alterarAgendamentos(@RequestBody Agendamento agendamento, @RequestParam String cliente, @RequestParam LocalDateTime dataHoraAgendamento){
        return ResponseEntity.accepted().body(agendamentoServices.alterarAgendamento(agendamento, cliente, dataHoraAgendamento));
    }
}
