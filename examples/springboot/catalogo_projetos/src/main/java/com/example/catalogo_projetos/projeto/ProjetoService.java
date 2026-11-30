package com.example.catalogo_projetos.projeto;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service // @Bean
public class ProjetoService {

  // Repositório JPA: persiste no banco (H2)
  private final ProjetoRepository projetoRepository;

  // Injeção de dependência pelo construtor (o Spring fornece o repositório)
  public ProjetoService(ProjetoRepository projetoRepository) {
    this.projetoRepository = projetoRepository;
  }

  public List<Projeto> list(String tech, int limit) {
    return this.projetoRepository.findAll().stream()
        .filter(p -> tech == null || p.getTechs().contains(tech))
        .limit(limit)
        .toList();
  }

  public Optional<Projeto> findById(Long id) {
    return this.projetoRepository.findById(id);
  }

  public Projeto save(Projeto newProject) {
    // Garante um INSERT: se o JSON trouxer um "id", o save() faria UPDATE
    // (sobrescrevendo um projeto existente). O id é gerado pelo banco.
    newProject.setId(null);
    return this.projetoRepository.save(newProject); // INSERT INTO projects ...
  }

  /* 
  public Projeto update(Long id, Projeto dados) {
    if (!this.projetos.containsKey(id)) {
      return null; 
    }
    dados.setId(id);
    this.projetos.put(id, dados);
    return dados; // 200
  }
  */

  public Projeto remove(Long id) {
    Projeto toRemove = this.projetoRepository.findById(id).orElse(null);
    this.projetoRepository.deleteById(id);
    return toRemove;
  }

}
