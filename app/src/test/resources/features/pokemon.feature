#language: es

Característica: Prueba de PokeAPI
  Como creador de paginas web quiero usar
  PokeAPI para obtener información
  relevante sobre algún pokemon

  Escenario: Buscar si un pokemon existe por nombre
    Cuando Busco el Pokemon "mareep"
    Entonces el codigo de respuesta deberia ser 200

  Escenario: Buscar un pokemon por nombre
    Cuando Busco el Pokemon "mareep"
    Entonces el nombre del pokemon deberia ser "mareep"

  Escenario: Buscar la id del pokemon
    Cuando Busco el Pokemon "mareep"
    Entonces la id del pokemon deberia ser mayor a cero

  Escenario: Verificar el tipo de pokemon
    Cuando Busco el Pokemon "mareep"
    Entonces el pokemon deberia ser de tipo electrico

  Escenario: Verificar que el pokemon si tenga caracteristicas
    Cuando Busco el Pokemon "mareep"
    Entonces el pokemon si deberia tener caracteristiccas