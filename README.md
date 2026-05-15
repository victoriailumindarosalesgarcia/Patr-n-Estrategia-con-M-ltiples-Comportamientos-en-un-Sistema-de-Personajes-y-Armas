# Implementación del Patrón Estrategia con Múltiples Comportamientos

**Actividad:** Sistema de personajes y armas  
**Nombre:** Victoria Iluminda Rosales García  
**Materia:** Implementación de patrones de diseño / Programación orientada a objetos

## Descripción

Este proyecto implementa el patrón de diseño **Estrategia** para separar dos comportamientos variables dentro de un sistema de personajes:

1. El comportamiento de ataque, representado por la interfaz `WeaponBehavior`.
2. El comportamiento de movimiento, representado por la interfaz `MoveBehavior`.

De esta manera, cada personaje puede cambiar dinámicamente su arma y su forma de moverse en tiempo de ejecución, sin modificar la estructura interna de las clases concretas.

## Estructura

```text
src/
└── strategy/
    ├── Main.java
    ├── weapons/
    │   ├── WeaponBehavior.java
    │   ├── Sword.java
    │   ├── Bow.java
    │   └── Axe.java
    ├── movement/
    │   ├── MoveBehavior.java
    │   ├── Run.java
    │   ├── Walk.java
    │   └── Teleport.java
    └── characters/
        ├── Character.java
        ├── Warrior.java
        └── Archer.java
```

## Cómo ejecutar

Desde la carpeta principal del proyecto:

```bash
javac -d out src/strategy/Main.java src/strategy/weapons/*.java src/strategy/movement/*.java src/strategy/characters/*.java
java -cp out strategy.Main
```

## Patrón aplicado

El patrón Estrategia permite encapsular algoritmos o comportamientos intercambiables dentro de clases separadas. En este caso:

- Las armas son estrategias de ataque.
- Los movimientos son estrategias de movimiento.
- Los personajes usan composición para delegar su comportamiento a estas estrategias.

Esto permite cumplir con el principio de abierto/cerrado, ya que se pueden agregar nuevas armas o movimientos sin modificar las clases existentes.
