package service;

import tools.jackson.databind.ObjectMapper;

public class ConvierteDatosJackson implements ConvierteDatos{

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        try{
            return mapper.readValue(json, clase);
        } catch (Exception e){
            throw new RuntimeException("Error al convertir JSON", e);
        }
    }



}
