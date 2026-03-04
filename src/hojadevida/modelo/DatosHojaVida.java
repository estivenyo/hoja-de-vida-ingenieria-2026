package hojadevida.modelo;

/**
 * Modelo de datos para la Hoja de Vida.
 */
public class DatosHojaVida {

    // ========== PERSONALIZA TUS DATOS AQUÍ ==========
    private String nombre = "George estiven campo ordoñez";
    private String titulo = "Estudiante de Estructura de Datos";
    private String ciudad = "Popayan, Cauca , Colombia";
    private String telefono = "+57 3224084940";
    private String email = "g.campo@unimayor.edu.co";
    private String github = "github.com/estivenyo";
    private String[] habilidadesTecnicas = {"Java", "Git y GitHub", "Programación", "base de datos ","android studios", "flutter", "c++"};
    private String[] habilidadesBlandas = {"Trabajo en equipo", "Comunicación", "Resolución de problemas","´paciencia"};
    private String idiomas = "Español - Nativo\n";
    private String perfil = "Me apasiona la tecnología y disfruto aprender nuevas herramientas y tendencias. No suelo hacer planes rígidos, prefiero dejar que las oportunidades fluyan y aprovechar lo que llega. Mi objetivo es seguir creciendo en este campo mientras exploro diferentes caminos que me inspiren";
    private String experiencia = "2024-2025\n[aprendiz] - [Na]\n[Popayan]";
    private String educacion = "2020-2025\n[ingeniera informatica] - [Colegio mayor del cauca]\n[Popayan]";
    private String[] areasInteres = {"Estructura de Datos", "Algoritmos", "Ingeniería de bases de datos"};
    private String proyectos = "• [hoja de vida] - [proyecto de educativo]";
    // =================================================

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }
    public String[] getHabilidadesTecnicas() { return habilidadesTecnicas; }
    public void setHabilidadesTecnicas(String[] h) { this.habilidadesTecnicas = h; }
    public String[] getHabilidadesBlandas() { return habilidadesBlandas; }
    public void setHabilidadesBlandas(String[] h) { this.habilidadesBlandas = h; }
    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String exp) { this.experiencia = exp; }
    public String getEducacion() { return educacion; }
    public void setEducacion(String ed) { this.educacion = ed; }
    public String[] getAreasInteres() { return areasInteres; }
    public void setAreasInteres(String[] a) { this.areasInteres = a; }
    public String getProyectos() { return proyectos; }
    public void setProyectos(String p) { this.proyectos = p; }

    public String getHabilidadesTecnicasFormateadas() {
        return "• " + String.join("\n• ", habilidadesTecnicas);
    }
    public String getHabilidadesBlandasFormateadas() {
        return "• " + String.join("\n• ", habilidadesBlandas);
    }
    public String getAreasInteresFormateadas() {
        return "• " + String.join("\n• ", areasInteres);
    }
}
