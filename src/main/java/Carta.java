/**
 * Clase que representa una carta de un juego de cartas de coches
 */
public class Carta {

    // TODO 11: constantes
    private final static int MOTOR = 1;
    private final static int POTENCIA = 2;
    private final static int VELOCIDAD = 3;
    private final static int CONSUMO = 4;
    //region atributos
    // TODO 12: atributos
    private String nombre;
    private String pais;
    private int motor;
    private int potencia;
    private int velocidad;
    double consumo;

    //endregion

    /**
     * Constructor por defecto
     */
    public Carta() {
        // TODO 13: Carta 1
        this("","",0,0,0,0);
    }

    /**
     * Constructor con parámetros
     * @param nombre Nombre del modelo
     * @param pais País de fabricación
     * @param motor Centímetros cúbicos del motor
     * @param potencia Caballos de potencia
     * @param velocidad Velocidad máxima
     * @param consumo Consumo en litros a los 100 km
     */
    public Carta(String nombre, String pais, int motor, int potencia, int velocidad, double consumo) {
        this.nombre = nombre;
        this.pais = pais;
        this.motor = motor;
        this.potencia = potencia;
        this.velocidad = velocidad;
        this.consumo = consumo;
    }
    // region getters y setters
    // TODO 15: getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getMotor() {
        return motor;
    }

    public void setMotor(int motor) {
        this.motor = motor;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }


    //endregion

    /**
     * Compara la carta actual con otra carta
     * @param otra Carta con la que comparar
     * @param caracteristica Característica a comparar, valores de 1 a 4
     * @return true si la carta actual gana o empata a la otra, false en caso contrario
     */
    public boolean gana(Carta otra, int caracteristica) {
        // TODO 16: gana
        return switch (caracteristica) {
            case MOTOR -> this.motor >= otra.motor;
            case POTENCIA -> this.potencia >= otra.potencia;
            case VELOCIDAD -> this.velocidad >= otra.velocidad;
            case CONSUMO -> this.consumo <= otra.consumo;
            default -> false;
        };
    }

    /**
     * Pinta la carta por pantalla
     */
    public void pintar() {
        // TODO 17: pintar
        System.out.println("|----------------------|");
        System.out.printf("|%-22s|\n", nombre + " (" + pais + ")");
        System.out.println("|----------------------|");
        System.out.printf("|%-22s|\n","Motor: "+ motor + "cc");
        System.out.printf("|%-22s|\n","Potencia: "+ potencia + "CV");
        System.out.printf("|%-22s|\n","Velocidad: "+ velocidad + "km/h");
        System.out.printf("|%-22s|\n","Consumo: "+ consumo + " l");
        System.out.println("|----------------------|");
    }
}
