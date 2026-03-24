# Sistema Boletos Avión

Sistema desarrollado en Java para la administración y emisión de boletos de avión, implementado como proyecto final de la materia **Programación II**.  
El programa utiliza el paradigma de **Programación Orientada a Objetos** que incluye herencia, polimorfismo, encapsulamiento, abstracción, serialización de objetos e interfaz gráfica.

## Descripción

Este proyecto consiste en el desarrollo de un sistema para una empresa de boletos de avión capaz de generar boletos con la información requerida, administrar pasajeros, vuelos, visas y equipaje, utilizando una interfaz gráfica que facilita el uso del programa.

El sistema fue desarrollado en Java utilizando el entorno de desarrollo **NetBeans**, aplicando los conceptos vistos durante el curso de Programación II.

El programa permite:

- Crear vuelos nacionales e internacionales
- Registrar pasajeros
- Generar boletos con número de folio único
- Controlar equipaje permitido
- Manejar diferentes tipos de visa
- Guardar y recuperar boletos desde archivo
- Manejar fechas correctamente
- Utilizar interfaz gráfica para el usuario

## Paradigma utilizado

El proyecto está basado en **Programación Orientada a Objetos**, utilizando:

- Clases
- Objetos
- Herencia
- Polimorfismo
- Encapsulamiento
- Abstracción
- Interfaces
- Sobrecarga de métodos
- Sobreescritura de métodos
- Serialización

## Modelado del sistema

### Tipos de vuelo

Se implementó una clase abstracta `Vuelo` que contiene los atributos comunes:

- Número de vuelo
- Aerolínea
- Destino

De esta clase heredan:

- VueloNacional
- VueloInternacional

### Tipos de visa

Se creó una clase abstracta `Visa` de la cual heredan:

- VisaTurista
- VisaAtencionMedica
- VisaTrabajo

Cada tipo de visa contiene su propia vigencia y características.

### Manejo de fechas

Se utilizó el tipo de dato:

```
LocalDate
```

para manejar fechas de manera segura, permitiendo controlar:

- Vigencia de visa
- Fechas de vuelo
- Fechas de emisión de boleto

### Número de folio único

Cada boleto tiene un número de folio único.

Para esto se implementó:

- Un contador persistente
- Guardado en archivo con extensión `.folio`
- Recuperación del valor al iniciar el programa
- Incremento automático en cada boleto

### Tipos de pasajero

Se implementaron diferentes tipos de pasajero con distinto límite de maletas:

| Tipo          | Maletas permitidas |
| ------------- | ------------------ |
| Primera Clase | 3                  |
| Ejecutiva     | 2                  |
| Turista       | 1                  |

El sistema impide exceder el número permitido.

### Manejo de equipaje

Se creó la clase:

```
Equipaje
```

Permite:

- Registrar peso de cada maleta
- Calcular equipaje extra
- Limitar a 20 kg extra máximo
- Calcular costo adicional

### Almacenamiento de boletos

Se utilizó la interfaz:

```
Serializable
```

Esto permite:

- Guardar objetos en archivo
- Recuperar datos al iniciar el programa
- Mantener persistencia

Los boletos se guardan como archivos binarios.

## Interfaz gráfica

El programa cuenta con una interfaz gráfica que permite:

- Registrar pasajeros
- Crear vuelos
- Generar boletos
- Guardar información
- Cargar información guardada

La interfaz fue desarrollada en Java utilizando componentes gráficos del IDE NetBeans.

## Tecnologías usadas

- Java
- NetBeans
- Programación Orientada a Objetos
- Swing / GUI
- Serializable
- LocalDate
- Manejo de archivos
- Clases abstractas
- Herencia
- Polimorfismo

## Cómo ejecutar

1. Abrir el proyecto en NetBeans
2. Compilar el proyecto
3. Ejecutar el programa
4. Usar la interfaz gráfica para generar boletos

Archivos generados:

```
*.vuelo
*.folio
*.ser
```

## Objetivo

El objetivo del proyecto es aplicar los conocimientos de:

- Programación Orientada a Objetos
- Herencia y Polimorfismo
- Interfaces
- Serialización
- Manejo de archivos
- Diseño de clases
- Interfaz gráfica en Java
