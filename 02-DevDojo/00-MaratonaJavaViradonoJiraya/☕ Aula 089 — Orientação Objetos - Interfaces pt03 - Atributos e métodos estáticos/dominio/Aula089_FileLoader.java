package dominio;

public class Aula089_FileLoader implements Aula089_DataLoader, Aula089_DataRemover {
    @Override
    public void load() {
        System.out.println("Carregando dados de um arquivo.");
    }

    @Override
    public void remove() {
        System.out.println("Removendo dados de um arquivo.");
    }
    @Override
    public void checkPermission() {
        System.out.println("Checando permissoes no arquivo");
    }
}
