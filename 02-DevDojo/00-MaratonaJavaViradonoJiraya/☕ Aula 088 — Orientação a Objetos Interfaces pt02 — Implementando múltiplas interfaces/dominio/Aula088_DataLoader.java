package dominio;

public interface Aula088_DataLoader {
    public abstract void load();
    default void checkPermission(){
        System.out.println("Fazendo checagem de permissoes");
    }
}
