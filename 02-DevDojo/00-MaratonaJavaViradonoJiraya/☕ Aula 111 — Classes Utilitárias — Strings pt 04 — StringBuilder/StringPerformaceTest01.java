public class StringPerformaceTest01 {
    public static void main(String[] args) {
        String nome = "Willian Saune";
        nome.concat("DevDojo");
        System.out.println(nome);
        StringBuilder sb = new StringBuilder("Willian Saune");
        sb.append("DevDojo").append(" Academy");
        sb.reverse();
        sb.reverse();
        sb.delete(0,3);
        System.out.println(sb);
    }
}
