# Evaluador de Números

Programa CLI desarrollado en Java que analiza un número ingresado por el usuario y muestra múltiples evaluaciones sobre él.

---

## Integrantes y roles

| Nombre | Usuario GitHub | Rol | Rama |
|---|---|---|---|
| Adrian Felipe Orozco | aorozcor-coder | Integrador + Dev 1 | `feature/nombre-PositivoNegativoCero` |
| Stiven David Ruiz Palacio | ruizstiven | Dev 2 | `feature/par-impar` |
| Juan Sebastián Sudi Suárez Díaz | JuanSudiSuarez-Creator | Dev 3 | `feature/multiplo` |
| Daniel José Cárdenas Núñez | DanielCardenas-tech | Dev 4 | `feature/clasificar-rango` |

---

## Funcionalidades

| Funcionalidad | Método | Desarrollado por |
|---|---|---|
| Determinar si es positivo, negativo o cero | `evaluarPositivoNegativo()` | Adrian Felipe Orozco |
| Determinar si es par o impar | `parimpar()` | Stiven David Ruiz Palacio |
| Determinar si es múltiplo de otro número | `evaluarMultiplo()` | Juan Sebastián Suárez Díaz |
| Clasificar por rango | `evaluarRango()` | Daniel José Cárdenas Núñez |

---

## Estructura del proyecto

```
evaluador-numeros/
├── README.md
├── .gitignore
└── src/
    ├── Main.java               # Inicia la aplicación
    ├── EvaluadorNumeros.java   # Contiene toda la lógica
    └── EvaluadorCli.java       # Captura de datos e impresión de resultados
```

### Responsabilidad de cada clase

**`Main.java`**
Inicia la aplicación llamando a `EvaluadorCli.iniciar()`.

**`EvaluadorNumeros.java`**
Contiene todos los métodos de evaluación:
- `evaluarPositivoNegativo()`
- `parimpar()`
- `evaluarMultiplo()`
- `evaluarRango()`

**`EvaluadorCli.java`**
Captura el número ingresado por el usuario e imprime los resultados de cada método.

---

## Instrucciones de ejecución

### Requisitos
- Java JDK 11 o superior
- IntelliJ IDEA (recomendado)

### Pasos
1. Clonar el repositorio:
```bash
git clone https://github.com/aorozcor-coder/Evaluador-de-numeros.git
```
2. Abrir el proyecto en IntelliJ IDEA
3. Ejecutar la clase `Main.java`
4. Ingresar un número cuando el programa lo solicite
5. El programa mostrará todos los resultados sobre ese número

### Ejemplo de ejecución
```
Ingresa un numero: 4
El número es par
4 es positivo
Los primeros 10 múltiplo de 4 son:
4 x 1 = 4
4 x 2 = 8
4 x 3 = 12
4 x 4 = 16
4 x 5 = 20
4 x 6 = 24
4 x 7 = 28
4 x 8 = 32
4 x 9 = 36
4 x 10 = 40
El numero esta entre 0 y 10
```

---

## Flujo colaborativo

El proyecto siguió el siguiente flujo de trabajo Git/GitHub:

1. El integrador creó el repositorio público y agregó a los colaboradores
2. Se protegió la rama `master` exigiendo PR y mínimo 1 aprobación
3. Cada integrante trabajó en su propia rama (`feature/nombre-funcionalidad`)
4. Cada rama fue subida mediante `git push` y se creó un Pull Request hacia `master`
5. Un compañero revisó, comentó y aprobó cada PR
6. El dueño del PR realizó el merge hacia `master`
7. La rama remota fue eliminada después de cada merge
8. Todos los integrantes actualizaron su local con `git pull origin master`

### Historial de commits
```
* 9f95ca8 Merge pull request #4 feature/clasificar-rango
* 65772bd Merge pull request #3 feature/multiplo
* 83e0ef7 Merge pull request #2 feature/nombre-PositivoNegativoCero
* 3842b9b Merge pull request #1 feature/par-impar
* e1e14db Estructura base: Main, EvaluadorNumeros, EvaluadorCli
```

---

## Evidencias

- Colaboradores agregados al repositorio
- Rama master protegida con regla de aprobación obligatoria
- Ramas creadas por cada integrante
- Mínimo 4 Pull Requests con revisión y aprobación
- Merges hacia master
- Historial completo del repositorio con `git log --oneline --graph --decorate --all`
