
package cmd;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Comandos_logica {
    
    private File raiz;
    private File actual;
    private boolean Escribiendo=false;
    private FileWriter escritor=null;
    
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
        if(Escribiendo){
            return escritura(txtIngresado);
        }
        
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
            case "Cd":
                return Cd(resto);
            case "..":
                return subirPadre();
            case "Dir":
                return Dir();
            case "Date":
                return Date();
            case "Time":
                return Time();
            case "Wr":
                return Wr(resto);
              
            default:
                return "'"+comando+" ' no se reconoce este comando. Intente de nuevo";
        }
        
    }
    private String Mkdir(String nombre){
        if(!nombreValido(nombre)){
            return "Error: El nombre ingresado es Inválido";
        }
        File carpeta= devolverRuta(nombre);
        if(carpeta.exists()){
            return "Error: ya existe una carpeta con este nombre";
        }
        boolean fueCreada=carpeta.mkdir();
        return fueCreada?"carpeta '"+nombre+"'creada correctamente":"Error no se"
                + "pudo crear la carpeta'"+nombre;
    }
    
    private String Mfile(String nombre){
        if(!nombreValido(nombre)){
            return "Error: El nombre ingresado es Inválido";
            
        }
        File archivo=devolverRuta(nombre);
        if(archivo.exists()){
            return "Error: ya existe un archivo con este nombre";
        }
        try{
            boolean fueCreado=archivo.createNewFile();
            return fueCreado?"Archivo '"+nombre+"' creado correctamente."
                    :"Error: no se pudo crear el archivo '"+nombre;
        }catch(IOException e ){
            return "Error al crear el achivo: "+ e.getMessage();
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
       if(!nombreValido(nombre)){
            return "Error: El nombre ingresado es Inválido";
            
        }
       File destino= devolverRuta(nombre);
       if (!destino.exists() || !destino.isDirectory()) {
            return "Error: la carpeta '" + nombre + "' no existe.";
        }
       actual=destino;
       return "";
    }
    
    private String Dir(){
        File [] archivos=actual.listFiles();
        if(archivos==null||archivos.length==0){
            return "La carpeta está vacía ";
        }
        StringBuilder listaArchivos=new StringBuilder();
        for(File archivo: archivos){
            String tipo=archivo.isDirectory()?"<DIR>":"  ";
            listaArchivos.append(tipo).append("  ").append(archivo.getName())
                    .append("\n");
        }
        return listaArchivos.toString().trim();
    }
    
    private String Date(){
        LocalDate hoy=LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Fecha actual: "+hoy.format(formato);
    }
    
    private String Time(){
        LocalTime ahora= LocalTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
        return "Hora actual: " + ahora.format(formato);
    }
    
    private String Wr(String nombre){
        if(nombreValido(nombre)){
            return "Error: El nombre ingresado es inválido";
        }
        File archivo=devolverRuta(nombre);
        try{
            escritor=new FileWriter(archivo);
            Escribiendo=true;
            return "Escribiendo en ' "+nombre+" '. Escriba Exit para terminar";
        }catch (IOException e){
            return "Error al abrir el archivo. Intente de nuevo";
        }
        
    }
    private String escritura(String texto){
        if(texto.equals("EXIT")){
             try {
            escritor.close();
        } catch (IOException e) {
            return "Error al cerrar el archivo: " + e.getMessage();
        } finally {
            Escribiendo = false;
            escritor = null;
        }
        return "Se guardo correctamente el contenido escrito";
        }
        try {
            escritor.write(texto + "\n");
        } catch (IOException e) {
            return "Error al escribir la línea: " + e.getMessage();
        }
        return "";
            
    }
    
}
