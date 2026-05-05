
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
      if((año % 4 == 0) && (año%100!=0) && (año%400==0))
      {
      }else if (mes == 1 && mes == 3 && mes == 5 && mes == 7 && mes==8 && mes == 10 && mes==12)
      {
            assert dia <=31 && dia >= 0: "ingrese fecha valida";
      }
      else if (mes == 11 && mes == 4 && mes == 6 && mes == 9 )
      {
            assert dia <=30 && dia >= 0: "ingrese fecha valida";
      }
      else if (mes == 2)
      {
            assert dia <=29 && dia >= 0: "ingrese fecha valida";
      }
           }
      
    
        
    }
    



