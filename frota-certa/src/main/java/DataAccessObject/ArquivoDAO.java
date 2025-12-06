package DataAccessObject;

import java.io.*;

public class ArquivoDAO {

    // Salva um objeto serializado no arquivo informado
    public static void salvarDados(Object dados, String nomeArquivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(dados);
            System.out.println("Dados salvos: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados.");
            e.printStackTrace();
        }
    }

    // Lê dados serializados do arquivo (retorna null se não existe ou erro)
    public static Object lerDados(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        // Se o arquivo não existir, não há dados para carregar
        if (!arquivo.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            System.out.println("Dados carregados: " + nomeArquivo);
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler arquivo.");
            e.printStackTrace();
            return null;
        }
    }
}
