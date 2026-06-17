package ficheros;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

public class ConvertidorBooleano extends AbstractBeanField<Boolean, String> {

    @Override
    protected Boolean convert(String value) throws CsvDataTypeMismatchException {
        if (value == null || value.isBlank()) return false;
        return switch (value.trim().toLowerCase()) {
            case "true", "si", "sí", "yes", "1", "s", "y" -> true;
            case "false", "no", "0", "n"                   -> false;
            default -> throw new CsvDataTypeMismatchException(
                value, Boolean.class, "Valor booleano no reconocido: " + value
            );
        };
    }
}
