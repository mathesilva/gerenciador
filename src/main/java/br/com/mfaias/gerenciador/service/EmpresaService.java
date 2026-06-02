package br.com.mfaias.gerenciador.service;

import br.com.mfaias.gerenciador.dto.DadosRequestEmpresa;
import br.com.mfaias.gerenciador.entity.Empresa;
import br.com.mfaias.gerenciador.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }


    public Empresa cadastrarEmpresa(DadosRequestEmpresa request){
        Empresa empresa = new Empresa();
        empresa.setNome(request.nome());
        empresa.setDataAbertura(request.dataAbertura());

        return empresaRepository.save(empresa);
    }

    public List<Empresa> todasEmpresas(){
        List<Empresa> todasEmpresas = empresaRepository.findAll();
        return todasEmpresas;
    }

    public Empresa buscarEmpresaPorID(Long id){
        return empresaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("ID nao encontrado"));
    }

    public Empresa atualizarEmpresa(DadosRequestEmpresa dados, Long id){
        Empresa empresaExistente = empresaRepository.findById(id).orElseThrow(()-> new RuntimeException("ID nao encontrado"));
        empresaExistente.setNome(dados.nome());
        empresaExistente.setDataAbertura(dados.dataAbertura());
        return empresaRepository.save(empresaExistente);
    }


    public void deletarEmpresa(Long id){
        if (!empresaRepository.existsById(id)){
            throw new RuntimeException("ID nao encontrado");
        }
        empresaRepository.deleteById(id);
    }

}
