Feature: Gestión integral de usuarios en Petstore para habilitar acceso y mantenimiento

  Scenario Outline: Usuario creado, consultado, actualizado, autenticado y eliminado exitosamente
    Given que la API de Petstore está configurada
    When creo un usuario con numero de identificación "<numero_identificacion>", nombre "<nombre>" y correo "<correo_electronico>"
    And consulto el usuario por su numero de identificación "<numero_identificacion>"
    And actualizo el usuario "<numero_identificacion>" a numero de identificación "<numero_identificacion_actualizado>", nombre "<nombre_actualizado>" y correo "<correo_electronico_actualizado>"
    And inicio sesión con el usuario "<numero_identificacion_actualizado>"
    And elimino el usuario "<numero_identificacion_actualizado>"
    Then el código de respuesta debe ser 200

    Examples:
      | numero_identificacion | nombre   | correo_electronico        | numero_identificacion_actualizado | nombre_actualizado | correo_electronico_actualizado   |
      | 1023456789            | Ana      | ana@example.com           | 1023456790                        | Ana Gómez          | ana.gomez@example.com            |
