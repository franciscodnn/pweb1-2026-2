package com.example.catalogo_projetos.projeto;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service // @Bean
public class ProjetoService {

    // "Banco" em memória (será substituído por um serviço/repositório nas próximas aulas)
  private final Map<Long, Projeto> projetos = new ConcurrentHashMap<>();
  private final AtomicLong sequencia = new AtomicLong();

  // Repositório JPA: persiste no banco (H2)
  private final ProjetoRepository projetoRepository;

  // Injeção de dependência pelo construtor (o Spring fornece o repositório)
  public ProjetoService(ProjetoRepository projetoRepository) {
    this.projetoRepository = projetoRepository;
    this.saveToDB(new Projeto(null, "Portfólio", "SPA com Angular e signals",
        List.of("Angular", "TypeScript"), "https://github.com/exemplo/portfolio", 1));
    this.saveToDB(new Projeto(null, "Catálogo API", "API REST com Spring Boot",
        List.of("Java", "Spring Boot"), "https://github.com/exemplo/catalogo", 2));
  }

  public List<Projeto> list(String tech, int limit) {
    return this.projetos.values().stream()
        .filter(p -> tech == null || p.getTechs().contains(tech))
        .limit(limit)
        .toList();
  }

  public Optional<Projeto> findById(Long id) {
    return Optional.ofNullable(this.projetos.get(id));
  }

  public Projeto save(Projeto newProject) {
    // Garante um INSERT: se o JSON trouxer um "id", o save() faria UPDATE
    // (sobrescrevendo um projeto existente). O id é gerado pelo banco.
    newProject.setId(null);
    return this.projetoRepository.save(newProject); // INSERT INTO projects ...
  }

  public Projeto update(Long id, Projeto dados) {
    if (!this.projetos.containsKey(id)) {
      return null; 
    }
    dados.setId(id);
    this.projetos.put(id, dados);
    return dados; // 200
  }

  public Projeto remove(Long id) {
    return projetos.remove(id);
  }

  private Projeto saveToDB(Projeto p) {
    p.setId(sequencia.incrementAndGet());
    this.projetos.put(p.getId(), p);
    return p;
  }
}
