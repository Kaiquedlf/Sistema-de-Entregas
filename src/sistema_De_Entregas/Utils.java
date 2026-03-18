package sistema_De_Entregas;

import java.io.*;
import java.util.ArrayList;

public class Utils {

    public static void carregarEventos(ArrayList<Eventos> listaEventos) {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("src/sistema_De_Entregas/events.data")
            );

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(",");

                Eventos ev = new Eventos();
                ev.categoria = dados[0];
                ev.nome = dados[1];
                ev.endereco = dados[2];
                ev.data = dados[3];
                ev.descricao = dados[4];
                ev.usuario = dados[5];

                listaEventos.add(ev);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Arquivo ainda não existe ou está vazio.");
        }
    }
}