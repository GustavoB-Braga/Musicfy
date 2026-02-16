package br.com.mycompany.musics.model;

public enum TipoArtista {
    SOLO,
    DUPLA,
    BANDA;

 public static TipoArtista escolhendoTipo(String tipo){

     try{
         return TipoArtista.valueOf(tipo.toUpperCase());
     }catch (IllegalArgumentException e){
         throw new IllegalArgumentException("Tipo inválido! Use: solo, dupla ou banda");
     }
 }
}
