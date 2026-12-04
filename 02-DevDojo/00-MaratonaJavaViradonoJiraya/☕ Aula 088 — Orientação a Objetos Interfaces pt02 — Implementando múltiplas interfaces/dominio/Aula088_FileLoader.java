package dominio;

public class Aula088_FileLoader implements Aula088_DataLoader, Aula088_DataRemover {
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
