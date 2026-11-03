<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Avenida%20inteligente&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>avenida inteligente</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de tramos de una avenida desde la consola. El programa cuenta con un menú principal de seis opciones que permite <b>registrar, editar, listar, buscar y eliminar</b> información de los tramos, además de finalizar la ejecución. Cada tramo almacena datos como el nombre o número del tramo, su ubicación, el límite de velocidad, la cantidad de vehículos, el estado del tráfico, el estado del semáforo y el nivel de congestión, utilizando arreglos con una capacidad definida de <b>10 posiciones durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar tramo

<p align="justify">La opción <b>1) registrar tramo</b> permite agregar un nuevo tramo a la avenida inteligente. Para comenzar, el programa genera un identificador utilizando la expresión <b>total + 1</b>, que representa el número del siguiente registro. Después, solicita el <b>nombre o número del tramo, ubicación, límite de velocidad, cantidad de vehículos, estado del tráfico, estado del semáforo y nivel de congestión</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, muestra el mensaje <b>"Tramo registrado correctamente."</b> y aumenta la variable <b>total</b> en una unidad para actualizar la cantidad de registros almacenados.</p>

### ✏️ Editar tramo

<p align="justify">La opción <b>2) editar tramo</b> permite modificar la información de un tramo registrado. Primero, el programa comprueba si existen registros almacenados mediante la condición <b>total == 0</b>. Si no hay tramos registrados, muestra el mensaje <b>"No existen tramos registrados."</b>. En caso contrario, presenta una lista con el ID, nombre o número del tramo, ubicación, velocidad, cantidad de vehículos, estado del tráfico, estado del semáforo y nivel de congestión. Después, solicita el ID del tramo que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 && idBuscar &lt;= total</b>. Si la selección es válida, calcula su posición restando uno al identificador mediante <b>posicion = idBuscar - 1</b> y solicita los nuevos datos del tramo. La información anterior se reemplaza directamente en los siete arreglos. Finalmente, presenta el mensaje <b>"Tramo actualizado correctamente."</b>. Si el ID seleccionado no corresponde a un tramo registrado, muestra el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar tramos

<p align="justify">La opción <b>3) listar tramos</b> permite visualizar todos los tramos registrados actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen tramos registrados."</b>. Si hay tramos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de registros. Durante el recorrido, muestra el ID, nombre o número del tramo, ubicación, límite de velocidad, cantidad de vehículos, estado del tráfico, estado del semáforo y nivel de congestión de cada registro. Esta función facilita consultar la información almacenada sin necesidad de buscar cada tramo individualmente.</p>

### 🔎 Buscar tramo

<p align="justify">La opción <b>4) buscar tramo</b> permite localizar un registro mediante su identificador. Primero, el programa comprueba si existen tramos registrados. Si no hay información almacenada, muestra el mensaje <b>"No existen tramos registrados."</b>. En caso contrario, solicita el ID del tramo que se desea buscar y comprueba que esté dentro del rango permitido mediante la condición <b>idBusqueda &gt;= 1 && idBusqueda &lt;= total</b>. Si el identificador es válido, calcula la posición correspondiente utilizando <b>posicion = idBusqueda - 1</b> y muestra la información completa del tramo encontrado: nombre o número, ubicación, velocidad, cantidad de vehículos, estado del tráfico, estado del semáforo y nivel de congestión. Si el ID introducido no corresponde a ningún registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🗑️ Eliminar tramo

<p align="justify">La opción <b>5) eliminar tramo</b> permite eliminar un tramo registrado mediante su identificador. Antes de comenzar, el programa comprueba si existen registros almacenados. Si no hay tramos registrados, muestra el mensaje <b>"No existen tramos registrados."</b>. Si existen registros, presenta una lista con la información de todos los tramos y solicita el ID que se desea eliminar. Después, verifica que el identificador esté dentro del rango válido mediante la condición <b>idEliminar &gt;= 1 && idEliminar &lt;= total</b>. Si el tramo existe, calcula su posición restando uno al identificador y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> que desplaza una posición hacia la izquierda los datos de los tramos posteriores en los siete arreglos: <b>tramos, ubicaciones, velocidades, vehiculos, traficos, semaforos y congestiones</b>. Posteriormente, disminuye la variable <b>total</b> en una unidad y muestra el mensaje <b>"Tramo eliminado correctamente."</b>. Si el identificador seleccionado no corresponde a un tramo registrado, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>6) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Avenida Inteligente."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras la variable <b>opcion</b> sea diferente de <b>6</b>. Cuando el usuario selecciona esta opción, el ciclo termina y se ejecuta la instrucción <b>entrada.close()</b>, que cierra el objeto Scanner utilizado para recibir los datos ingresados por el usuario.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de tramos registrados, generar identificadores, seleccionar los registros que se desean editar, buscar o eliminar y controlar las posiciones durante los recorridos de los arreglos. Cada variable cumple una función específica dentro de las operaciones de gestión de tramos.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Controla la cantidad actual de tramos registrados.

🆔 **Id:** Almacena el identificador generado al registrar un nuevo tramo.

🔎 **IdBuscar:** Almacena el identificador introducido para seleccionar un tramo que se desea editar.

🔍 **IdBusqueda:** Almacena el identificador utilizado para buscar un tramo.

🗑️ **IdEliminar:** Almacena el identificador del tramo que se desea eliminar.

📍 **Posicion:** Permite obtener la posición del registro dentro de los arreglos mediante la resta de uno al identificador.

🔄 **I:** Funciona como contador en los ciclos `for` utilizados para recorrer los arreglos y reorganizar los registros durante la eliminación.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan siete arreglos paralelos para almacenar la información correspondiente a cada tramo de la avenida. Cada arreglo tiene una capacidad definida de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos relacionados con un mismo registro. Por ejemplo, la información de un tramo almacenado en la posición <b>0</b> se encuentra distribuida entre <b>tramos[0], ubicaciones[0], velocidades[0], vehiculos[0], traficos[0], semaforos[0] y congestiones[0]</b>. Esta organización permite registrar, consultar, modificar, mostrar y eliminar los tramos de manera ordenada.</p>

🛣️ **Tramos[10]:** Almacena el nombre o número de los tramos registrados.

📍 **Ubicaciones[10]:** Almacena la ubicación correspondiente a cada tramo.

🚗 **Velocidades[10]:** Almacena los límites de velocidad en kilómetros por hora.

🚘 **Vehiculos[10]:** Almacena la cantidad de vehículos registrados en cada tramo.

🚦 **Traf​​icos[10]:** Almacena el estado del tráfico correspondiente a cada tramo.

🚥 **Semaforos[10]:** Almacena el estado del semáforo de cada tramo.

📊 **Congestiones[10]:** Almacena el nivel de congestión expresado en porcentaje mediante valores de tipo `double`.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b> y <b>else</b> para comprobar si existen tramos registrados antes de realizar las operaciones de edición, listado, búsqueda y eliminación. También permiten verificar que el identificador introducido por el usuario se encuentre dentro del rango válido, evitando acceder a posiciones que no corresponden a registros existentes. Estas condiciones permiten que el programa responda de manera diferente según la cantidad de información almacenada y el resultado de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar la información de los tramos registrados y reorganizar los datos durante el proceso de eliminación. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal para que el usuario pueda ejecutar diferentes operaciones y continuar utilizando el sistema hasta seleccionar la opción <b>6) salir</b>.</p>

### 🎯 Estructura switch-case

<p align="justify">El programa utiliza la estructura <b>switch-case</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la creación de arreglos en Java para establecer la capacidad de almacenamiento de los datos de cada tramo. Se definieron <b>siete arreglos de 10 posiciones</b>, cada uno con su respectivo tipo de dato. La cantidad de registros ocupados se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y la cantidad actual de tramos almacenados.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un tramo para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición del registro seleccionado y continúa mientras la variable <b>i</b> sea menor que <b>total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los siete arreglos. De esta manera, los registros posteriores ocupan las posiciones disponibles sin dejar espacios entre los tramos activos. Finalmente, la variable <b>total</b> disminuye en una unidad para actualizar la cantidad de registros almacenados.</p>

### 🔢 Conversión entre identificador y posición

<p align="justify">El programa utiliza los identificadores para que el usuario pueda seleccionar los tramos desde el menú. Como los arreglos comienzan en la posición <b>0</b>, mientras que los identificadores comienzan en <b>1</b>, se utiliza la expresión <b>id - 1</b> para obtener la posición correspondiente dentro de los arreglos. Este procedimiento se aplica durante las operaciones de edición, búsqueda y eliminación, permitiendo acceder directamente a los datos del tramo seleccionado.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>CRUD</b> se implementaron mediante las opciones del menú principal, permitiendo administrar la información de los tramos registrados. La operación <b>crear</b> corresponde a <b>registrar tramo</b>, donde se introducen los datos de un nuevo registro; <b>leer</b> se realiza mediante las opciones <b>listar tramos y buscar tramo</b>, que permiten consultar la información almacenada; <b>actualizar</b> corresponde a <b>editar tramo</b>, donde se modifican los datos de un registro existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar tramo</b>, que reorganiza los arreglos después de retirar un registro. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./avenida_inteligente.png" alt="diagrama de flujo de avenida inteligente" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen tramos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar y eliminar</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen tramos registrados, muestra el mensaje <b>"No existen tramos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema se encuentra vacío.</p>

### 🔢 Identificador de tramo

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar</b>. El programa comprueba que el identificador introducido por el usuario sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si el identificador se encuentra dentro de ese rango, obtiene la posición correspondiente mediante la expresión <b>id - 1</b> y continúa con la operación seleccionada. En caso contrario, muestra el mensaje <b>"ID no encontrada."</b>, evitando acceder a una posición que no corresponde a un tramo registrado.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch-case</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las seis opciones definidas en el menú principal. Esta condición permite informar al usuario cuando selecciona una opción que no está disponible.</p>

### ⚠️ Capacidad de los arreglos

<p align="justify">El programa define siete arreglos con una capacidad de <b>10 posiciones</b> para almacenar la información de los tramos. Sin embargo, el código actual no incorpora una condición que compruebe si se alcanzó la capacidad máxima antes de registrar un nuevo tramo. Por esta razón, si se intenta registrar más de 10 tramos, el programa puede generar una excepción <b>ArrayIndexOutOfBoundsException</b> al intentar acceder a una posición que no existe en los arreglos.</p>

### ⚠️ Datos ingresados por el usuario

<p align="justify">El programa utiliza los métodos <b>nextInt()</b> y <b>nextDouble()</b> para recibir los valores numéricos correspondientes al límite de velocidad, cantidad de vehículos y nivel de congestión. Sin embargo, no cuenta con validaciones adicionales para impedir valores negativos o comprobar que el nivel de congestión se encuentre entre <b>0 y 100</b>. Tampoco controla las excepciones que pueden producirse cuando se introduce un tipo de dato incompatible con el método utilizado para leerlo.</p>

### 🔄 Identificadores después de eliminar un tramo

<p align="justify">El programa utiliza la posición de cada registro para generar su identificador mediante <b>i + 1</b>. Cuando se elimina un tramo, los datos posteriores se desplazan una posición hacia la izquierda y la variable <b>total</b> disminuye en uno. Como consecuencia, los identificadores de los tramos posteriores cambian según su nueva posición dentro de los arreglos. Por lo tanto, los identificadores no son permanentes y dependen del orden actual de los registros.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de tramos de una avenida inteligente en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información utilizando arreglos paralelos en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20Java%20%7C%20avenida%20inteligente&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>