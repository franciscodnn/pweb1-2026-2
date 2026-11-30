package com.example.catalogo_projetos.projeto;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/** Converte List<String> <-> "Java, Spring Boot" (uma coluna VARCHAR). */
@Converter
public class TechsConverter implements AttributeConverter<List<String>, String> {

  private static final String SEPARADOR = ", ";

  @Override
  public String convertToDatabaseColumn(List<String> techs) {
    return techs == null ? null : String.join(SEPARADOR, techs);
  }

  @Override
  public List<String> convertToEntityAttribute(String coluna) {
    if (coluna == null || coluna.isBlank()) {
      return List.of();
    }
    return Arrays.stream(coluna.split(","))
        .map(String::trim)
        .toList();
  }
}
