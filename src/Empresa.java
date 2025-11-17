import java.util.ArrayList;
import java.util.List;

public class Empresa {
    List<Empleado> nomina;

    public void predefinir(){
        Empleado e1= new Empleado(1,"Juan", "Director", 2000, 100.5f, 250);
        Empleado e2= new Empleado(2,"Ana", "Gerente", 2800.50f, 10, 250.98f);
        Empleado e3= new Empleado(10,"Carlos", "Director", 2400, 0, 0);
        Empleado e4= new Empleado(18,"Julia", "Asesor", 1200, 500.1f, 98.32f);
        Empleado e5= new Empleado(7,"Pepe", "Tecnico", 1000.4f, 30.50f, 547.98f);
        nomina.add(e1);
        nomina.add(e2);
        nomina.add(e3);
        nomina.add(e4);
        nomina.add(e5);
    }

    public Empresa() {
        nomina= new ArrayList<Empleado>();
        predefinir();
    }

    public void agregar(Empleado empleado){
        nomina.add(empleado);
    }

    public void ordenar(){ //Algoritmo Burbuja
        Empleado aux;
        for(int i=0; i<nomina.size()-1; i++){

            for(int j=i+1; j<nomina.size(); j++){
                if(nomina.get(i).getCodigo()>nomina.get(j).getCodigo()){
                    aux= nomina.get(i);
                    nomina.set(i, nomina.get(j));
                    nomina.set(j, aux);
                }
            }
        }
    }

    public void ordenarSalario(){ //Algoritmo insercion
        Empleado aux;
        int j;
        for(int i=1; i<nomina.size(); i++){
            aux= nomina.get(i);
            j=i-1;

            while(j>=0 && aux.getSueldoBase()<nomina.get(j).getSueldoBase()){
                nomina.set(j+1, nomina.get(j));
                j--;
            }
            nomina.set(j+1, aux);
        }
    }

    public List<Empleado> getNomina() {
        return nomina;
    }

    public float suma(int index){
        if(nomina.size()==index){
            return 0;
        }else{
            if(nomina.get(index).getCodigo()%2==0){
                return 0+suma(index+1);
            }else{
                return nomina.get(index).getSueldoBase()+suma(index+1);
            }
        }

    }

}
