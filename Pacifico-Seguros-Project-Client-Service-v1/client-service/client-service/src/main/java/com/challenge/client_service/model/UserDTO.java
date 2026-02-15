package com.challenge.client_service.model;

/**
 * DTO inmutable que representa un usuario simple.
 *
 * Componentes:
 * - {@code id}: identificador numérico del usuario.
 * - {@code name}: nombre completo del usuario.
 * - {@code email}: correo electrónico.
 *
 * Se implementa como un {@code record} para garantizar inmutabilidad
 * y un equals/hashCode/ toString generados automáticamente.
 */
public record UserDTO(Long id, String name, String email) {}