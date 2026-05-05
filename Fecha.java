
/**
 * Write a description of class Fecha here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Fecha
{
    private int dia;
    private int mes;
    private int año;
    

    /**
     * Constructor for objects of class Fecha
     */
    public Fecha(int dia, int mes, int año )
    {
        // initialise instance variables
        if (año==1582){
        assert dia <= 30 && dia >= 15:"inserte una fecha valida";
        assert mes <= 12 && mes >= 10: "inserte una fecha valida";
        assert año <= 2026 && año >= 1582:"inserte una fecha valida";
        this.dia = dia;
        this.mes = mes;
        this.año = año;
        }
         else {
        assert mes <= 12 && mes > 0: "inserte una fecha valida";
        assert dia <= 30 && dia > 0:"inserte una fecha valida";
        assert año <= 2026 && año >= 1582:"inserte una fecha valida";
        
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }
        
    }
    


}
