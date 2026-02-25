# Currency Converter

A simple and efficient Java application for international currency conversion, utilizing the **ExchangeRate-API** to obtain the latest exchange rates.

## Features

*   **Currency Conversion:** Supports conversion between the following currencies:
    *   US Dollar (USD) to Brazilian Real (BRL)
    *   Brazilian Real (BRL) to US Dollar (USD)
    *   Euro (EUR) to Brazilian Real (BRL)
    *   Brazilian Real (BRL) to Euro (EUR)
    *   Argentine Peso (ARS) to Brazilian Real (BRL)
    *   Brazilian Real (BRL) to Argentine Peso (ARS)
*   **Up-to-date Exchange Rates:** Integration with the [ExchangeRate-API](https://www.exchangerate-api.com/) to ensure real-time exchange rates.
*   **Simple User Interface:** Interactive console-based menu for easy navigation and selection of conversion options.

## Technologies Used

*   **Java:** Main programming language.
*   **Maven:** Build automation and dependency management tool.
*   **Gson:** Java library for serializing/deserializing Java objects to/from JSON.
*   **ExchangeRate-API:** External API for obtaining exchange rates.

## How to Use

### Prerequisites

Ensure you have the Java Development Kit (JDK) and Apache Maven installed on your machine.

### Installation

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/eduuardo1st/ConversorDeMoedas.git
    cd ConversorDeMoedas
    ```

2.  **Build the project with Maven:**

    ```bash
    mvn clean install
    ```

### Execution

After installation, you can run the application from the command line:

```bash
java -jar target/ConversorDeMoedas-1.0-SNAPSHOT.jar
```

Alternatively, if you are using an IDE like IntelliJ IDEA or Eclipse, run the `Main.java` class.

## Project Structure

The project follows a simplified MVC (Model-View-Controller) structure:

```
ConversorDeMoedas/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── br/
                └── com/
                    └── eduuardo1st/
                        └── conversordemoedas/
                            ├── model/
                            │   └── Moeda.java
                            ├── service/
                            │   ├── ApiClient.java
                            │   └── Conversor.java
                            ├── view/
                            │   └── Menu.java
                            └── Main.java
```

*   `Main.java`: Application entry point, responsible for starting the menu.
*   `model/Moeda.java`: Defines the currency data structure, including the conversion rate.
*   `service/ApiClient.java`: Manages communication with the ExchangeRate-API to fetch exchange rates.
*   `service/Conversor.java`: Contains the business logic for performing conversions.
*   `view/Menu.java`: Responsible for user interaction, displaying the options menu and collecting input.

## API Used

This project uses the [ExchangeRate-API](https://www.exchangerate-api.com/) to obtain exchange rates. It is necessary to obtain an API key and configure it in `ApiClient.java` (currently, the API URL already contains an example key, but for production use, it is recommended to use your own key).

## Contribution

Contributions are welcome! Feel free to open issues or submit pull requests for improvements, bug fixes, or new features.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for more details.

---

**Developed by:** eduuardo1st

**Date:** February 2026
