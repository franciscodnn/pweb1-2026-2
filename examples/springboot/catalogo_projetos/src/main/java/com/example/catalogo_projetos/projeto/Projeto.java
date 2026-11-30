package com.example.catalogo_projetos.projeto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Entidade JPA: cada instância corresponde a uma linha da tabela "projects".
 *
 * Por que não um record? O JPA exige um construtor sem argumentos e campos
 * que possam ser alterados depois de criado o objeto (ex.: o id gerado pelo
 * banco), e os records são imutáveis.
 *
 * Por que não @Data? Ele gera equals/hashCode com todos os campos, o que
 * causa problemas em entidades (o id muda ao salvar e os relacionamentos LAZY
 * acabam carregados). Para entidades, prefira @Getter/@Setter.
 */
@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor // exigido pelo JPA
@AllArgsConstructor
@ToString
public class Projeto {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incremento do banco
  @JsonView(Views.Resumo.class)
  private Long id;

  @Column(length = 50, nullable = false)
  @JsonView(Views.Resumo.class)
  private String title;

  @Column(length = 200)
  @JsonView(Views.Detalhe.class)
  private String description;

  // Guardada no banco como texto "Java, Spring Boot" (ver TechsConverter)
  @Convert(converter = TechsConverter.class)
  @Column(length = 200)
  @JsonView(Views.Resumo.class)
  private List<String> techs;

  @Column(length = 200) // coluna: repo_url
  @JsonView(Views.Detalhe.class)
  private String repoUrl;

  // coluna: years_experience
  @JsonView(Views.Detalhe.class)
  private int yearsExperience;
}
