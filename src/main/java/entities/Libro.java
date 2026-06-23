package entities;
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "libros")
public class Libro {
@jakarta.persistence.Id
@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
@jakarta.persistence.Column(name = "id", nullable = false)
private java.lang.Long id;

@jakarta.persistence.Column(name = "titulo", nullable = false, length = 300)
private java.lang.String titulo;

@jakarta.persistence.Column(name = "autor", nullable = false, length = 200)
private java.lang.String autor;

@jakarta.persistence.Column(name = "isbn", nullable = false, length = 20)
private java.lang.String isbn;

@jakarta.persistence.Column(name = "anio_publicacion", nullable = false)
private java.lang.Integer anioPublicacion;

@jakarta.persistence.Column(name = "genero", nullable = false, length = 100)
private java.lang.String genero;

@org.hibernate.annotations.ColumnDefault("true")
@jakarta.persistence.Column(name = "disponible", nullable = false)
private java.lang.Boolean disponible;

public java.lang.Long getId() {
  return id;
}public void setId(java.lang.Long id) {
  this.id = id;
}

public java.lang.String getTitulo() {
  return titulo;
}public void setTitulo(java.lang.String titulo) {
  this.titulo = titulo;
}

public java.lang.String getAutor() {
  return autor;
}public void setAutor(java.lang.String autor) {
  this.autor = autor;
}

public java.lang.String getIsbn() {
  return isbn;
}public void setIsbn(java.lang.String isbn) {
  this.isbn = isbn;
}

public java.lang.Integer getAnioPublicacion() {
  return anioPublicacion;
}public void setAnioPublicacion(java.lang.Integer anioPublicacion) {
  this.anioPublicacion = anioPublicacion;
}

public java.lang.String getGenero() {
  return genero;
}public void setGenero(java.lang.String genero) {
  this.genero = genero;
}

public java.lang.Boolean getDisponible() {
  return disponible;
}public void setDisponible(java.lang.Boolean disponible) {
  this.disponible = disponible;
}

}