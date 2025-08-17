package elieser.juego;
import java.util.*;


public class Empleado {
    private String nombre;
    private Date Contrato;
    private double Salario;
    private String seccion;
    private int id;
    private static int nextId =1;
     
    
    public Empleado(String nombre,String seccion,double Salario,int anio,int mes,int dia){
        this.nombre = nombre;
        this.Salario=Salario;
        this.seccion=seccion;
        
       GregorianCalendar calendario = new  GregorianCalendar(anio, mes,  dia);
       Contrato = calendario.getTime();
       
       id = nextId;
       nextId++;      
        
    }
    
    public String giveSeccion(){
        return seccion;
    }
    
    public int givemeNexID(){
        return nextId;
    }
    
    public String giveNombre(){
        return nombre;
    }
    public Date giveFechaContrato(){
        return Contrato;
    }
    public void incrementoSalario(double porcentaje){
        double incremento = (Salario*porcentaje/100)+Salario;
        Salario = incremento;
    }
    public double giveSalario(){
        return Salario;
    }
    
    public String giveAll(){
        return "El nombre es:"+nombre+" Seccion: "+seccion+" El ID: "+id+" Salario: "+Salario+ "fecha de contrato :"+Contrato;
    }
    
    
    
    ////INICIO CLASE MAIN/////////////
    
   public static void main(String[] args) {
       /*
      Empleado empleado1= new Empleado("paco",850,2010,10,10);
      Empleado empleado2 = new Empleado("Maria",851,2010,12,1);
      Empleado empleado3 = new Empleado("Luis",900,2018,8,15);
      
      empleado1.incrementoSalario(5);
      empleado2.incrementoSalario(5);
      empleado3.incrementoSalario(5);
      
       System.out.println("Nombre: "+empleado1.giveNombre()+"\nSalario:"+empleado1.giveSalario()+"\n Fecha de Alta:"+empleado1.giveFechaContrato());
       System.out.println("Nombre: "+empleado2.giveNombre()+"\nSalario:"+empleado2.giveSalario()+"\n Fecha de Alta:"+empleado2.giveFechaContrato());
       System.out.println("Nombre: "+empleado3.giveNombre()+"\nSalario:"+empleado3.giveSalario()+"\n Fecha de Alta:"+empleado3.giveFechaContrato());

       
       */
       
       Empleado []trabajadores = new Empleado[3];
       trabajadores[0]= new Empleado("paco","recursos humanos",850,2010,10,10);
       trabajadores[1]= new Empleado("Maria","secretaria",851,2010,12,1);
       trabajadores[2]= new Empleado("Luis","militante",900,2018,8,15);
       
        /*
       for(int i= 0; i<3; i++){
       trabajadores[i].incrementoSalario(5);
       }
       */
       // blucle for each
       
       for(Empleado e: trabajadores){
           e.incrementoSalario(5);
       }
       
       for(Empleado e: trabajadores){
           System.out.println(e.giveAll()); 
           //System.out.println("Nombre: "+e.giveNombre()+"\nSalario: "+e.giveSalario()+"\nFecha de Contrato: "+e.giveFechaContrato());
       }
   }
    
}