💱 Conversor de Monedas – Challenge ALURA LATAM

Aplicación Java para convertir montos entre diferentes monedas usando la API gratuita ExchangeRate-API.

El usuario selecciona la moneda de origen, la moneda destino y el monto, y recibe el resultado usando la tasa de cambio actual.

🌎 Monedas disponibles

• USD – Dólar estadounidense

• ARS – Peso argentino

• BRL – Real brasileño

• COP – Peso colombiano

• PYG – Guaraní paraguayo

• EUR – Euro

⚙️ Funcionalidades

• Conversión en tiempo real entre seis monedas.

• Validación de opciones inválidas.

• Prevención de selección de la misma moneda como origen y destino.

• Manejo de errores de la API y entradas inválidas.

• API key gestionada de forma segura mediante archivo .env.

🛠 Requisitos

• Java 17 o superior

• Biblioteca Gson 2.10.1 o superior

• Maven (para gestión de dependencias)

• Una API Key válida de ExchangeRate-API

▶️ Uso

• Ejecutar la aplicación.

• Elegir la moneda de origen.

• Elegir la moneda de destino.

• Ingresar el monto a convertir.

• Visualizar el resultado en consola.

• Para salir, seleccionar la opción SALIR en el menú.

🔐 Notas

-- La API key no se incluye en el repositorio; debe almacenarse en un archivo .env.

-- Si la clave falta o es inválida, la aplicación muestra un error indicando que no se encontró la API key.