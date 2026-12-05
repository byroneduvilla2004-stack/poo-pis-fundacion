/*
Asignatura: POO
Autor: Byron Villa
Problema: Como validar los datos de acceso de los usuarios de la fundacion (correo, celular ecuatoriano y maximo 3 intentos) usando metodos separados.
Como resolverlo:
Creo una clase ValidadorUsuario con metodos booleanos para revisar cada dato por separado, usando ciclos for y condiciones basicas de String, y llevo un contador de intentos fallidos para bloquear al tercer fallo.
*/

public class ValidadorUsuario {

    // datos base para probar el ingreso al sistema de la fundacion
    private String usuarioRegistrado = "admin_fundacion";
    private String claveRegistrada = "Quito2026";
    private int intentosFallidos = 0;
    private boolean bloqueado = false;

    // metodo para revisar que el nombre de usuario este bien escrito
    public boolean validarUsuario(String usuario) {
        if (usuario == null) {
            return false;
        }
        // le quito los espacios de los lados por si acaso
        String limpio = usuario.trim();

        // minimo 4 letras y que no tenga espacios en medio
        if (limpio.length() < 4 || limpio.contains(" ")) {
            return false;
        }
        return true;
    }

    // metodo para validar que la clave tenga minimo 6 caracteres y al menos un numero
    public boolean validarClave(String clave) {
        if (clave == null || clave.length() < 6) {
            return false;
        }

        boolean tieneNumero = false;
        // recorro letra por letra para ver si hay algun digito
        for (int i = 0; i < clave.length(); i++) {
            char letra = clave.charAt(i);
            if (Character.isDigit(letra)) {
                tieneNumero = true;
                break;
            }
        }
        return tieneNumero;
    }

    // (a) validacion de correo electronico usando metodos basicos de String
    public boolean validarCorreo(String correo) {
        if (correo == null) {
            return false;
        }
        String texto = correo.trim();

        // no debe tener espacios y tiene que tener arroba
        if (texto.isEmpty() || texto.contains(" ")) {
            return false;
        }

        int posArroba = texto.indexOf('@');
        int ultimaArroba = texto.lastIndexOf('@');

        // verifico que solo exista un @ y que no este al inicio ni al final
        if (posArroba <= 0 || posArroba != ultimaArroba) {
            return false;
        }

        // busco un punto despues del arroba para el dominio (ej: .com o .ec)
        int posPunto = texto.indexOf('.', posArroba);
        if (posPunto <= posArroba + 1 || posPunto == texto.length() - 1) {
            return false;
        }

        return true;
    }

    // (b) validacion de celular ecuatoriano: 10 digitos y que empiece con 09
    public boolean validarCelularEcuatoriano(String celular) {
        if (celular == null) {
            return false;
        }
        String numero = celular.trim();

        // primero veo que tenga 10 caracteres exactos
        if (numero.length() != 10) {
            return false;
        }

        // tiene que empezar con 09 si o si
        if (!numero.startsWith("09")) {
            return false;
        }

        // reviso que todos sean numeros y no se cuele ninguna letra
        for (int i = 0; i < numero.length(); i++) {
            if (!Character.isDigit(numero.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // (c) metodo obligatorio para controlar el ingreso con maximo 3 intentos
    public boolean intentarIngreso(String usuario, String clave) {
        // si ya se paso de los 3 intentos ya no le dejo entrar aunque ponga bien la clave
        if (bloqueado) {
            System.out.println("Acceso denegado: cuenta bloqueada por superar los 3 intentos.");
            return false;
        }

        // reviso que no mande datos nulos
        if (usuario == null || clave == null) {
            intentosFallidos++;
            verificarBloqueo();
            return false;
        }

        // comparo si coinciden usuario y contrasena
        if (usuario.equals(usuarioRegistrado) && clave.equals(claveRegistrada)) {
            intentosFallidos = 0; // reinicio el contador si entro bien
            System.out.println("Ingreso exitoso. Bienvenido al sistema de la fundacion, " + usuario + ".");
            return true;
        } else {
            intentosFallidos++;
            int restantes = 3 - intentosFallidos;
            System.out.println("Credenciales incorrectas. Intentos fallidos: " + intentosFallidos + " de 3.");

            if (restantes > 0) {
                System.out.println("Te quedan " + restantes + " intento(s).");
            }
            verificarBloqueo();
            return false;
        }
    }

    // metodo auxiliar para bloquear cuando llega a 3 fallos
    private void verificarBloqueo() {
        if (intentosFallidos >= 3) {
            bloqueado = true;
            System.out.println("ALERTA: Se alcanzo el limite de 3 intentos. Usuario bloqueado.");
        }
    }

    // getter simple para ver si esta bloqueado desde el Main
    public boolean isBloqueado() {
        return bloqueado;
    }
}