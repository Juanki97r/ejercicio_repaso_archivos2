package ficheros;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

public class ConvertidorLocalDate extends AbstractBeanField<LocalDate, String> {
    // Ajusta el patrón al formato de tu CSV, ej: "2024-05-20" o "20/05/2024"
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    protected LocalDate convert(String value) throws CsvDataTypeMismatchException {
        if (value == null || value.isBlank()) return null;
        try {
            return LocalDate.parse(value.trim(), FORMATTER);
        } catch (Exception e) {
            throw new CsvDataTypeMismatchException(
                value, LocalDate.class, "Formato de fecha inválido: " + value
            );
        }
    }
}
