package com.example.catalogo_projetos.projeto;

import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Repositório da entidade Projeto.
 *
 * Basta declarar a interface: o Spring Data JPA gera a implementação em tempo
 * de execução e a registra como @Bean. JpaRepository<Projeto, Long> já oferece
 * save, findById, findAll, deleteById, count, existsById, entre outros.
 *   - Projeto: a entidade gerenciada
 *   - Long:    o tipo do campo @Id
 */
public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
