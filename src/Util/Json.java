package Util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Lector y escritor de JSON mínimo (sin librerías externas).
 * parse() devuelve Map, List, String, Double, Boolean o null.
 */
public final class Json {

    private Json() {
    }

    public static class JsonException extends IllegalArgumentException {

        public JsonException(String mensaje) {
            super(mensaje);
        }
    }

    // ================= LECTURA =================
    public static Object parse(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new JsonException("El cuerpo JSON está vacío.");
        }
        Lector l = new Lector(texto);
        l.espacios();
        Object v = l.valor();
        l.espacios();
        if (l.i != texto.length()) {
            throw new JsonException("Texto sobrante después del JSON (posición " + l.i + ").");
        }
        return v;
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> objeto(String texto) {
        Object o = parse(texto);
        if (!(o instanceof Map)) {
            throw new JsonException("Se esperaba un objeto JSON.");
        }
        return (Map<String, Object>) o;
    }

    public static String texto(Map<String, Object> m, String clave) {
        Object v = m.get(clave);
        if (v == null) {
            throw new IllegalArgumentException("Falta el campo '" + clave + "'.");
        }
        return v.toString();
    }

    public static int entero(Map<String, Object> m, String clave) {
        return (int) Math.round(decimal(m, clave));
    }

    public static double decimal(Map<String, Object> m, String clave) {
        Object v = m.get(clave);
        if (!(v instanceof Number)) {
            throw new IllegalArgumentException("El campo '" + clave + "' debe ser un número.");
        }
        return ((Number) v).doubleValue();
    }

    @SuppressWarnings("unchecked")
    public static List<Object> lista(Map<String, Object> m, String clave) {
        Object v = m.get(clave);
        if (!(v instanceof List)) {
            throw new IllegalArgumentException("El campo '" + clave + "' debe ser una lista.");
        }
        return (List<Object>) v;
    }

    private static final class Lector {

        final String s;
        int i = 0;

        Lector(String s) {
            this.s = s;
        }

        void espacios() {
            while (i < s.length() && Character.isWhitespace(s.charAt(i))) {
                i++;
            }
        }

        char actual() {
            if (i >= s.length()) {
                throw new JsonException("El JSON termina de forma inesperada.");
            }
            return s.charAt(i);
        }

        Object valor() {
            espacios();
            char c = actual();
            if (c == '{') {
                return objeto();
            }
            if (c == '[') {
                return arreglo();
            }
            if (c == '"') {
                return cadena();
            }
            if (s.startsWith("true", i)) {
                i += 4;
                return Boolean.TRUE;
            }
            if (s.startsWith("false", i)) {
                i += 5;
                return Boolean.FALSE;
            }
            if (s.startsWith("null", i)) {
                i += 4;
                return null;
            }
            return numero();
        }

        Map<String, Object> objeto() {
            Map<String, Object> m = new LinkedHashMap<>();
            i++; // {
            espacios();
            if (actual() == '}') {
                i++;
                return m;
            }
            while (true) {
                espacios();
                if (actual() != '"') {
                    throw new JsonException("Se esperaba un nombre de campo en la posición " + i + ".");
                }
                String clave = cadena();
                espacios();
                if (actual() != ':') {
                    throw new JsonException("Falta ':' en la posición " + i + ".");
                }
                i++;
                m.put(clave, valor());
                espacios();
                char c = actual();
                i++;
                if (c == '}') {
                    return m;
                }
                if (c != ',') {
                    throw new JsonException("Se esperaba ',' o '}' en la posición " + (i - 1) + ".");
                }
            }
        }

        List<Object> arreglo() {
            List<Object> l = new ArrayList<>();
            i++; // [
            espacios();
            if (actual() == ']') {
                i++;
                return l;
            }
            while (true) {
                l.add(valor());
                espacios();
                char c = actual();
                i++;
                if (c == ']') {
                    return l;
                }
                if (c != ',') {
                    throw new JsonException("Se esperaba ',' o ']' en la posición " + (i - 1) + ".");
                }
            }
        }

        String cadena() {
            StringBuilder sb = new StringBuilder();
            i++; // comilla inicial
            while (true) {
                char c = actual();
                i++;
                if (c == '"') {
                    return sb.toString();
                }
                if (c != '\\') {
                    sb.append(c);
                    continue;
                }
                char e = actual();
                i++;
                switch (e) {
                    case '"': sb.append('"'); break;
                    case '\\': sb.append('\\'); break;
                    case '/': sb.append('/'); break;
                    case 'b': sb.append('\b'); break;
                    case 'f': sb.append('\f'); break;
                    case 'n': sb.append('\n'); break;
                    case 'r': sb.append('\r'); break;
                    case 't': sb.append('\t'); break;
                    case 'u':
                        if (i + 4 > s.length()) {
                            throw new JsonException("Secuencia \\u incompleta.");
                        }
                        sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                        i += 4;
                        break;
                    default:
                        throw new JsonException("Secuencia de escape inválida: \\" + e);
                }
            }
        }

        Double numero() {
            int ini = i;
            while (i < s.length() && "+-0123456789.eE".indexOf(s.charAt(i)) >= 0) {
                i++;
            }
            if (ini == i) {
                throw new JsonException("Valor inesperado en la posición " + i + ".");
            }
            try {
                return Double.valueOf(s.substring(ini, i));
            } catch (NumberFormatException ex) {
                throw new JsonException("Número inválido: " + s.substring(ini, i));
            }
        }
    }

    // ================= ESCRITURA =================
    public static String stringify(Object o) {
        StringBuilder sb = new StringBuilder();
        escribir(sb, o);
        return sb.toString();
    }

    private static void escribir(StringBuilder sb, Object o) {
        if (o == null) {
            sb.append("null");
        } else if (o instanceof String) {
            cadena(sb, (String) o);
        } else if (o instanceof Boolean || o instanceof Integer || o instanceof Long
                || o instanceof Short || o instanceof Byte) {
            sb.append(o);
        } else if (o instanceof BigDecimal) {
            sb.append(((BigDecimal) o).toPlainString());
        } else if (o instanceof Number) {
            double d = ((Number) o).doubleValue();
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                sb.append("null");
            } else {
                sb.append(BigDecimal.valueOf(d).toPlainString());
            }
        } else if (o instanceof Map) {
            sb.append('{');
            boolean primero = true;
            for (Map.Entry<?, ?> e : ((Map<?, ?>) o).entrySet()) {
                if (!primero) {
                    sb.append(',');
                }
                primero = false;
                cadena(sb, String.valueOf(e.getKey()));
                sb.append(':');
                escribir(sb, e.getValue());
            }
            sb.append('}');
        } else if (o instanceof Iterable) {
            sb.append('[');
            boolean primero = true;
            for (Object x : (Iterable<?>) o) {
                if (!primero) {
                    sb.append(',');
                }
                primero = false;
                escribir(sb, x);
            }
            sb.append(']');
        } else if (o instanceof Object[]) {
            sb.append('[');
            Object[] a = (Object[]) o;
            for (int k = 0; k < a.length; k++) {
                if (k > 0) {
                    sb.append(',');
                }
                escribir(sb, a[k]);
            }
            sb.append(']');
        } else {
            cadena(sb, o.toString()); // fechas u otros: se envían como texto
        }
    }

    private static void cadena(StringBuilder sb, String s) {
        sb.append('"');
        for (int k = 0; k < s.length(); k++) {
            char c = s.charAt(k);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        sb.append('"');
    }
}
