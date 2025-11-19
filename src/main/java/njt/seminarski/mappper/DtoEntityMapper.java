/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper;

/**
 *
 * @author Korisnik
 */
public interface DtoEntityMapper<T,E> {
    T toDto(E e);
    E toEntity(T t);
    
}
