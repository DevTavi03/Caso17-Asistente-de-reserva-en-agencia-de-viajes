# Caso 17: Asistente de reserva en agencia de viajes

Aplicación de escritorio en Java que recomienda un destino turístico a una familia mediante un árbol de decisión binario. La interfaz está construida con Swing y el proyecto no utiliza bibliotecas externas en tiempo de ejecución.

## Requisitos

- JDK 24 o superior.
- Apache Maven 3.9 o superior.

## Ejecutar

Desde la carpeta raíz del proyecto:

```powershell
mvn clean package
java -cp target\classes agencia.Main
```

La aplicación abre una ventana Swing con tres preguntas. Al responderlas, muestra el destino recomendado y permite iniciar otra consulta con **Reiniciar consulta**.

## Cómo se toma la decisión

Cada respuesta selecciona una rama: la opción izquierda representa la primera alternativa y la derecha representa la segunda. Se hacen tres elecciones binarias, por lo que existen ocho posibles recorridos y ocho destinos finales.

```text
¿Prefieren Playa o Montaña?
├── Playa
│   ├── ¿Viajan con niños pequeños? Sí
│   │   ├── ¿Buscan todo incluido? Sí → Cancún
│   │   └── ¿Buscan todo incluido? No → San Diego
│   └── ¿Viajan con niños pequeños? No
│       ├── ¿Buscan todo incluido? Sí → Punta Cana
│       └── ¿Buscan todo incluido? No → Algarve
└── Montaña
    ├── ¿Viajan con niños pequeños? Sí
    │   ├── ¿Buscan todo incluido? Sí → Whistler
    │   └── ¿Buscan todo incluido? No → Interlaken
    └── ¿Viajan con niños pequeños? No
        ├── ¿Buscan todo incluido? Sí → Aspen
        └── ¿Buscan todo incluido? No → Patagonia
```

## Organización del código

```text
caso17/
├── docs/
│   └── Guion_Flujo_Proyecto.pdf
├── src/
│   ├── main/java/agencia/
│   │   ├── ArbolDecisionViajes.java
│   │   ├── AsistenteViajesGUI.java
│   │   ├── Main.java
│   │   └── NodoArbol.java
│   └── test/java/
├── .gitignore
├── pom.xml
└── README.md
```

### Responsabilidades

- **`NodoArbol`**: almacena el contenido de cada nodo, las opciones de decisión y sus hijos; identifica las hojas.
- **`ArbolDecisionViajes`**: construye el árbol, lleva el nodo actual, avanza por sus ramas y mantiene el historial de elecciones.
- **`AsistenteViajesGUI`**: presenta las preguntas, los botones dinámicos, la ruta y la recomendación final.
- **`Main`**: inicia la interfaz en el hilo de eventos de Swing.

## Material de exposición

El directorio [`docs`](docs/) contiene un guion en PDF que explica el flujo, las clases y una demostración sugerida.
<img width="734" height="626" alt="Captura de pantalla 2026-12-03 213135" src="https://github.com/user-attachments/assets/0c8ad190-29d4-4b8d-b70b-84db27658f56" />

<img width="734" height="627" alt="image" src="https://github.com/user-attachments/assets/c23d5944-6e23-4da7-9e0f-58817b983418" />


