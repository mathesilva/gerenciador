package br.com.mfaias.gerenciador.controller;

import br.com.mfaias.gerenciador.dto.DadosRequestEmpresa;
import br.com.mfaias.gerenciador.dto.DadosResponseEmpresa;
import br.com.mfaias.gerenciador.entity.Empresa;
import br.com.mfaias.gerenciador.service.EmpresaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empresa")
public class EmpresaController {


    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @PostMapping
    ResponseEntity<Empresa> cadastrarEmpresa(@RequestBody DadosRequestEmpresa request){
        Empresa empresaCadastrada = empresaService.cadastrarEmpresa(request);
        return ResponseEntity.ok(empresaCadastrada);
    }

    @GetMapping
    ResponseEntity<List<Empresa>>buscarTodasEmpresas(){
        List<Empresa> listaEmpresas = empresaService.todasEmpresas();
        return ResponseEntity.ok(listaEmpresas);
    }

    @GetMapping("/{id}")
    ResponseEntity<Empresa>buscarEmpresaPorID(@PathVariable  Long id){
        Empresa empresaID = empresaService.buscarEmpresaPorID(id);
        return ResponseEntity.ok(empresaID);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deletarEmpresa(@PathVariable Long id){
        empresaService.deletarEmpresa(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    ResponseEntity<Empresa> atualizarDados(@RequestBody DadosRequestEmpresa requestDto, @PathVariable Long id){
        Empresa empresaAtualizada = empresaService.atualizarEmpresa(requestDto, id);
        return ResponseEntity.ok(empresaAtualizada);
    }


}
