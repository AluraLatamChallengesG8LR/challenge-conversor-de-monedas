# 💱 Conversor de Monedas - Challenge Alura

![Java](https://img.shields.io/badge/Java-17-orange)
![Status](https://img.shields.io/badge/Status-Completed-green)

Un conversor de monedas desarrollado en Java que consume la API de ExchangeRate-API para obtener tasas de cambio en tiempo real.

## 📋 Descripción

Este proyecto forma parte del **Challenge Back End - Java** de **Alura LATAM** en colaboración con **Oracle Next Education (ONE)**.

El conversor permite realizar conversiones entre diferentes monedas utilizando tasas de cambio actualizadas, proporcionando una interfaz de consola intuitiva y fácil de usar.

## ✨ Características

- 🌍 **Conversiones en tiempo real** usando ExchangeRate-API
- 💰 **Monedas principales** (USD, ARS, BRL, COP, EUR, etc.)
- 🔄 **Conversiones bidireccionales**
- ⚡ **Solicitudes HTTP asíncronas** con HttpClient
- 🎯 **Interfaz de consola interactiva**
- 🔍 **Validación de datos de entrada**

## 🛠️ Tecnologías Utilizadas

- **Java 17** - Lenguaje de programación
- **HttpClient** - Para solicitudes HTTP
- **Gson** - Para parsing de JSON
- **ExchangeRate-API** - API de tasas de cambio
- **Maven** - Gestión de dependencias

## 🚀 Instalación y Configuración

### Prerrequisitos

- Java 17 o superior
- Maven 3.6+
- Conexión a internet
- API Key de [ExchangeRate-API](https://www.exchangerate-api.com/)

### Pasos de instalación

1. **Clonar el repositorio**

```bash
git clone git@github.com:AluraLatamChallengesG8LR/challenge-conversor-de-monedas.git
cd challenge-conversor-de-monedas
```

2. **configurar API key**

```bash
# Editar ApiClient.java y reemplazar TU_API_KEY
nano src/main/java/com/alura/conversormoneda/ApiClient.java
```

3. **Compilar el proyecto**

```bash
# Con Maven
mvn clean compile
```

4. **Ejecutar la aplicación**

```bash
# Con Maven
mvn exec:java -Dexec.mainClass="com.alura.conversormoneda.ConversorApp"
```

## 💻 Uso

### Al ejecutar la aplicación, verás un menú interactivo:

```bash
=== Conversor de Monedas ===

--- Selecciona una opción ---
1. Dólar (USD) a Peso Argentino (ARS)
2. Peso Argentino (ARS) a Dólar (USD)
3. Dólar (USD) a Real Brasileño (BRL)
4. Real Brasileño (BRL) a Dólar (USD)
5. Dólar (USD) a Peso Colombiano (COP)
6. Peso Colombiano (COP) a Dólar (USD)
7. Conversión personalizada
8. Salir

```

### Ejemplo de conversión:

```bash
Opción: 1
Ingresa la cantidad en USD: 100
100.00 USD = 35000.00 ARS
Tasa de cambio: 1 USD = 350.0000 ARS
```

## 👨‍💻 Autor

### Luis Alfredo Rios Huanca

#### GitHub: RiosLuis10245

#### LinkedIn: https://www.linkedin.com/in/luis-ri0s/

#### Email: rioshuancaluisalfredo@gmail.com
