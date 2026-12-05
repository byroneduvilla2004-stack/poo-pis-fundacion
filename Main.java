/*
Asignatura: POO
Autor: Byron Villa
Problema: Como comprobar que todos los metodos de validacion funcionen tanto con datos buenos como con errores y casos limite.
Como resolverlo:
Llamo a cada metodo desde el main pasandole ejemplos validos e invalidos de usuario, clave, correo, celular e intentos de ingreso para verificar las salidas en consola.
*/

public class Main {
    public static void main(String[] args) {

        ValidadorUsuario validador = new ValidadorUsuario();

        System.out.println("Usuario 'byron_uti' (valido): " + validador.validarUsuario("byron_uti"));
        System.out.println("Usuario 'ab' (invalido, muy corto): " + validador.validarUsuario("ab"));
        System.out.println("Clave 'Fundacion2026' (valida): " + validador.validarClave("Fundacion2026"));
        System.out.println("Clave 'sololetras' (invalida, sin numeros): " + validador.validarClave("sololetras"));

        System.out.println("Validación de correo electronico");
        System.out.println("Correo 'byron.villa@indoamerica.edu.ec' (valido): " + validador.validarCorreo("byron.villa@indoamerica.edu.ec"));
        System.out.println("Correo 'voluntario@gmail.com' (valido): " + validador.validarCorreo("voluntario@gmail.com"));
        System.out.println("Correo 'byrongmail.com' (invalido, sin arroba): " + validador.validarCorreo("byrongmail.com"));
        System.out.println("Correo 'byron@gmail' (invalido, sin punto de dominio): " + validador.validarCorreo("byron@gmail"));
        System.out.println("Correo 'byron villa@gmail.com' (invalido, con espacio): " + validador.validarCorreo("byron villa@gmail.com"));

        System.out.println("Prueba de celular");
        System.out.println("Celular '0987654321' (valido): " + validador.validarCelularEcuatoriano("0987654321"));
        System.out.println("Celular '0991234567' (valido): " + validador.validarCelularEcuatoriano("0991234567"));
        System.out.println("Celular '0887654321' (invalido, no empieza con 09): " + validador.validarCelularEcuatoriano("0887654321"));
        System.out.println("Celular '09876543' (invalido, menos de 10 digitos): " + validador.validarCelularEcuatoriano("09876543"));
        System.out.println("Celular '098765432a' (invalido, tiene letra): " + validador.validarCelularEcuatoriano("098765432a"));

        System.out.println("Prueba control de ingreso");
        // primer intento fallido
        validador.intentarIngreso("admin_fundacion", "claveMala1");
        // segundo intento fallido
        validador.intentarIngreso("usuario_malo", "Quito2026");
        // tercer intento fallido -> aca se debe bloquear
        validador.intentarIngreso("admin_fundacion", "otraMala3");
        // cuarto intento -> aunque ponga los datos correctos ya debe salir bloqueado
        System.out.println("Intentando entrar despues del bloqueo con datos correctos:");
        validador.intentarIngreso("admin_fundacion", "Quito2026");

        System.out.println("Prueba ingreso antes del límite");
        ValidadorUsuario validador2 = new ValidadorUsuario();
        validador2.intentarIngreso("admin_fundacion", "error1");
        validador2.intentarIngreso("admin_fundacion", "Quito2026");
    }
}