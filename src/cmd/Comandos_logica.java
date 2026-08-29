
package cmd;
import java.io.File;
import java.io.IOException;
public class Comandos_logica {
    
    private File raiz;
    private File actual;
    
    public Comandos_logica(){
        raiz=new File("ConsolaSimulada");
        if(!raiz.exists()){
            raiz.mkdir();
        }
        actual=raiz;
    }
    
    public String prompt(){
        return actual.getAbsolutePath();
    }
    private boolean nombreValido(String nombre) {
        if (nombre.isEmpty()){
            return false;
        }
        if (nombre.contains("..")){
            return false;
        }
        if (nombre.contains("/") || nombre.contains("\\")) {
            return false;
        }
        if (new File(nombre).isAbsolute()){
            return false;
        }
        return true;
    }
     
    private File devolverRuta(String nombre) {
        return new File(actual, nombre);
    }
    
    public String ejecutar(String txtIngresado){
        String texto=txtIngresado.trim();
        if(texto.isEmpty()){
            return "";
        }
        String comando;
        String resto;
        int espacio=texto.indexOf(' ');
        if(espacio==-1){
            comando=texto;
            resto="";
        }else{
            comando=texto.substring(0,espacio);
            resto=texto.substring(espacio+1).trim();
        }
        
        switch (comando){
            case "Mkdir":
                return Mkdir(resto);
            case"Mfile":
                return Mfile(resto);
            case "..":
                return subirPadre();
            case "Cd":
                return Cd(resto);
            default:
                return "'"+comando+"' no se reconoce como un comando interno o externo.";
        }
        
    }
    private String Mkdir(String nombre){
        if(!nombreValido(nombre)){
            return "Error: el nombre ingresado no es valido.";
        }
        File carpeta= devolverRuta(nombre);
        if(carpeta.exists()){
            return "Error: ya existe una carpeta con este nombre";
        }
        boolean fueCreada=carpeta.mkdir();
        return fueCreada?"Carpeta '"+nombre+"' creada correctamente."
                :"Error: no se pudo crear la carpeta '"+nombre+"'.";
    }
    
    private String Mfile(String nombre){
        if(!nombreValido(nombre)){
            return "Error: el nombre ingresado no es valido.";
            
        }
        File archivo=devolverRuta(nombre);
        if(archivo.exists()){
            return "Error: ya existe un archivo con este nombre";
        }
        try{
            boolean fueCreado=archivo.createNewFile();
            return fueCreado?"Archivo '"+nombre+"' creado correctamente."
                    :"Error: no se pudo crear el archivo '"+nombre+"'.";
        }catch(IOException e ){
            return "Error al crear el archivo: "+ e.getMessage();
        }
    }
    
    private String subirPadre(){
        if(actual.equals(raiz)){
            return "";
        }
        actual = actual.getParentFile();
        return "";
        
    }
    private String Cd(String nombre){
       if(nombre.equals("..")){
            return subirPadre();
        }
       if(!nombreValido(nombre)){
            return "Error: el nombre ingresado no es valido.";
            
        }
       File destino= devolverRuta(nombre);
       if (!destino.exists() || !destino.isDirectory()) {
            return "Error: la carpeta '" + nombre + "' no existe.";
        }
       actual=destino;
       return "";
    }
    
}
