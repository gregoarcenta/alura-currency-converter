# Conversor de Monedas

![Java](https://img.shields.io/badge/Java-11%2B-blue?logo=java)

Aplicación de consola para convertir monedas en tiempo real usando la API de ExchangeRate. Profesional y simple.

## Requisitos
- Java 11 o superior
- Conexión a Internet
- API Key válida de ExchangeRate API

## Configuración del API Key
1. Obtén tu clave en https://www.exchangerate-api.com/
2. Abre: `src/com/arcentales/currencyconverter/config/ApiConfig.java`
3. Reemplaza el valor de `API_KEY` por tu clave (por ejemplo: "TU_API_KEY_AQUI").

Nota: La URL base ya está configurada en `ApiConfig` y el servicio arma las rutas necesarias.

## Cómo ejecutar
- IDE (recomendado): ejecuta la clase principal `com.arcentales.currencyconverter.CurrencyConverter`.
- Terminal (opcional): compila y ejecuta como proyecto Java estándar.

## ¿Cómo se hizo?
- Java HttpClient para peticiones HTTP
- Gson para parseo JSON
- Capas principales:
  - `config/ApiConfig` (clave y URLs)
  - `services/ExchangeRateService` (consumo de API y manejo de respuestas)
  - `services/CurrencyConverterService` (lógica de conversión)
  - `utils/ConsoleMenu` e `InputValidator` (interfaz y validaciones)
  - `models/*` (modelos de datos)