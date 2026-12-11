# VALIDADORDEREGISTROS
Aplicación de consola Java para registrar y validar lecturas de sensores ambientales. Cada lectura es un objeto.

##TIPOS UTILIZADOS
- `int`: identificador entero positivo.
- `double`: temperatura y humedad con decimales.
- `boolean`: estado activo/inactivo.
- `char`: categoría de calidad A, B o C.
- `String`: fecha/hora y ubicación.
- `RegistroSensor`: clase compuesta que reúne los atributos de una lectura.

##FLUJO DEL PROGRAMA
1. Se crea un contenedor con capacidad para 100 registros.
2. Se muestra un menú.
3. El usuario elige registrar, mostrar, buscar, eliminar, calcular promedio o salir.
4. Al registrar, captura ID, fecha/hora, ubicación, temperatura, humedad, estado y calidad.
5. El constructor valida los datos.
6. El contenedor rechaza IDs duplicados y evita superar su capacidad.
7. Se pueden consultar y eliminar registros por ID y calcular el promedio de temperatura.
8. La aplicación termina al seleccionar 0.

##Descripción de los pasos
- `Main`: interacción por consola y captura de entradas.
- `RegistroSensor`: entidad compuesta y validación de atributos.
- `ValidadorRegistros`: arreglo y operaciones de administración.
- `Pruebas`: pruebas automatizadas sencillas sin dependencias externas.

##VALIDACIONES
| Campo | Tipo | Regla |
|---|---|---|
| ID | int | Mayor que cero y no repetido |
| Fecha/hora | String | Formato ISO local `yyyy-MM-ddTHH:mm:ss` |
| Ubicación | String | No vacía |
| Temperatura | double | Finita, de -50 a 80 °C |
| Humedad | double | Finita, de 0 a 100 % |
| Activo | boolean | Captura s/n |
| Calidad | char | A, B o C |

##PASOS DE EJECUCION
Requiere JDK 17 o superior. Desde esta carpeta:
```bash
javac *.java
java Main
```
Para ejecutar las pruebas:
```bash
javac *.java
java Pruebas

##RESULTADOS ESPERADOS
- Se muestra el menú de opciones.
- Los registros válidos se almacenan.
- Datos faltantes, fechas inválidas y valores fuera de rango son rechazados.
- Los IDs duplicados no se agregan.
- La búsqueda muestra el registro o informa que no existe.

##CASOS DE PRUEBA
1. Contenedor vacío.
2. Registro válido.
3. ID duplicado.
4. Búsqueda existente.
5. Búsqueda inexistente.
6. Cálculo de promedio.
7. Eliminación de registro.
8. Temperatura 120 °C.
9. Humedad 150 %.
10. Fecha con formato `10/12/2026`.
11. Ubicación vacía.
12. ID igual a cero.
13. Capacidad máxima: no permite agregar más de 100 registros.

###ESTRUCTURA
- `RegistroSensor.java`
- `ValidadorRegistros.java`
- `Main.java`
- `Pruebas.java`
- `README.md`

Tabla comparativa de memoria y rango
| Tipo | Tamaño/representación | Rango o valores |
|---|---|---|
| `int` | 32 bits | -2,147,483,648 a 2,147,483,647 |
| `double` | 64 bits IEEE 754 | Aproximadamente ±4.9×10^-324 a ±1.7976931348623157×10^308; incluye valores especiales |
| `boolean` | Tamaño de almacenamiento no especificado por el lenguaje | true / false |
| `char` | 16 bits, unidad de código UTF-16 | 0 a 65,535 |
| `String` | Objeto de tamaño variable | Secuencia de caracteres |
| `RegistroSensor` | Objeto compuesto; tamaño dependiente de JVM | Agrupa atributos primitivos y referencias |
