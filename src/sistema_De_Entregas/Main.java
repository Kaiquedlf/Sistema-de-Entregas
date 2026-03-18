package sistema_De_Entregas;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;

public class Main {
    static void main(String[] args) {

    Usuario user = new Usuario();
    Eventos evento = new Eventos();
    Scanner input = new Scanner(System.in);


    // Cadasstro usuario
    System.out.println("************** Cadastro de usuario ************** ");
    System.out.println("Digite o seu nome: ");
    user.nome = input.nextLine();
    System.out.println("Digite sua idade: ");
    user.idade = input.nextInt();
    input.nextLine();
    System.out.println("Digite sua cidade: ");
    user.cidade = input.nextLine();


    // Parar o programa quando o valor for 4
        int pararprograma = 0;

        ArrayList<Eventos> listaEventos = new ArrayList<>();

    while (pararprograma < 4) {

        // ******************* MENU **********************
        System.out.println("************** Menu ************** ");
        System.out.println(" ");
        System.out.println("Escolha uma opção: ");
        System.out.println("1 - Criar um evento ");
        System.out.println("2 - Mostrar eventos");
        System.out.println("3 - Confirmar presença");
        System.out.println("4 - Eventos confirmados");
        System.out.println("5 - Cancelar presença ");
        System.out.println("6 - Encerrar o programa ");
        int navegadorMenu = input.nextInt();


        Utils.carregarEventos(listaEventos);

        switch (navegadorMenu){
            // ***********  1 - Criação evento **************

            case 1:
                System.out.println("Defina a categoria do seu evento : ");
                System.out.println("1 - Festa");
                System.out.println("2 - Evento Esportivo");
                System.out.println("3 - Show");
                System.out.println("4 - E-sports");
                System.out.println("5 - voltar");

                int tipoevento = input.nextInt();


                // *********************** FESTA ***************************
                if (tipoevento == 1){
                    System.out.println("Criando uma evento do tipo: Festa");
                    System.out.println(" ");
                    evento.categoria = "Festa";
                    input.nextLine();
                    System.out.println("Digite um nome para o evento: ");
                    evento.nome = input.nextLine();
                    System.out.println("Digite um endereco para o evento: ");
                    evento.endereco = input.nextLine();
                    System.out.println("Digite uma data para o evento (ANO-MÊS-DIA) : ");
                    evento.data = input.nextLine();
                    System.out.println("Descricao do evento: ");
                    evento.descricao = input.nextLine();

                    try {
                        FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data", true);

                        writer.write(
                                evento.categoria + "," +
                                        evento.nome + "," +
                                        evento.endereco + "," +
                                        evento.data + "," +
                                        evento.descricao + "," +
                                        evento.usuario + "\n"
                        );
                        writer.close();
                        System.out.println("Evento salvo");

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;


                    // *********************** EVENTO ESPORTIVO  ***************************
                } else if (tipoevento == 2) {
                    System.out.println("Criando uma evento do tipo: Evento Esportivo");
                    System.out.println(" ");
                    evento.categoria = "Evento Esportivo";
                    input.nextLine();
                    System.out.println("Digite um nome para o evento: ");
                    evento.nome = input.nextLine();
                    System.out.println("Digite um endereco para o evento: ");
                    evento.endereco = input.nextLine();
                    System.out.println("Digite uma data para o evento (ANO-MÊS-DIA) : ");
                    evento.data = input.nextLine();
                    System.out.println("Descricao do evento: ");
                    evento.descricao = input.nextLine();

                    try {
                        FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data", true);

                        writer.write(
                                evento.categoria + "," +
                                        evento.nome + "," +
                                        evento.endereco + "," +
                                        evento.data + "," +
                                        evento.descricao + "," +
                                        evento.usuario + "\n"
                        );
                        writer.close();
                        System.out.println("Evento salvo");

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;


                    // *********************** SHOW ***************************

                } else if (tipoevento == 3) {
                    System.out.println("Criando uma evento do tipo: Show");
                    System.out.println(" ");
                    evento.categoria = "Show";
                    input.nextLine();
                    System.out.println("Digite um nome para o evento: ");
                    evento.nome = input.nextLine();
                    System.out.println("Digite um endereco para o evento: ");
                    evento.endereco = input.nextLine();
                    System.out.println("Digite uma data para o evento (ANO-MÊS-DIA) : ");
                    evento.data = input.nextLine();
                    System.out.println("Descricao do evento: ");
                    evento.descricao = input.nextLine();

                    try {
                        FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data", true);

                        writer.write(
                                evento.categoria + "," +
                                        evento.nome + "," +
                                        evento.endereco + "," +
                                        evento.data + "," +
                                        evento.descricao + "," +
                                        evento.usuario + "\n"
                        );
                        writer.close();
                        System.out.println("Evento salvo");

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;


                    // *********************** E-SPORTS ***************************
                } else if (tipoevento == 4) {
                    System.out.println("Criando uma evento do tipo: E-Sports");
                    System.out.println(" ");
                    evento.categoria = "E-Sports    ";
                    input.nextLine();
                    System.out.println("Digite um nome para o evento: ");
                    evento.nome = input.nextLine();
                    System.out.println("Digite um endereco para o evento: ");
                    evento.endereco = input.nextLine();
                    System.out.println("Digite uma data para o evento (ANO-MÊS-DIA +T+ hora EX: 2026-01-01T20:00) : ");
                    evento.data = input.nextLine();
                    LocalDateTime dataEvento = LocalDateTime.parse(evento.data);
                    input.nextLine();
                    System.out.println("Descricao do evento: ");
                    evento.descricao = input.nextLine();
                    evento.usuario = "";

                    try {
                        FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data", true);

                        writer.write(
                                evento.categoria + "," +
                                        evento.nome + "," +
                                        evento.endereco + "," +
                                        evento.data + "," +
                                        evento.descricao + "," +
                                        evento.usuario + "\n"
                        );
                        writer.close();
                        System.out.println("Evento salvo");

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;

                } else if (tipoevento == 5) {
                    break;
                } else {
                    System.out.println("número inválido");
                    break;
                }


            case 2:
                listaEventos.clear();
                Utils.carregarEventos(listaEventos);

                listaEventos.sort((e1, e2) -> {
                    LocalDateTime d1 = LocalDateTime.parse(e1.data);
                    LocalDateTime d2 = LocalDateTime.parse(e2.data);
                    return d1.compareTo(d2);
                });

                listaEventos.sort((e1, e2) -> {
                    LocalDateTime d1 = LocalDateTime.parse(e1.data);
                    LocalDateTime d2 = LocalDateTime.parse(e2.data);
                    return d1.compareTo(d2);
                });

                LocalDateTime agora = LocalDateTime.now();

                for (Eventos ev : listaEventos) {

                    System.out.println("Categoria: " + ev.categoria);
                    System.out.println("Nome: " + ev.nome);
                    System.out.println("Data: " + ev.data);
                    System.out.println("Descrição: " + ev.descricao);
                    if (ev.usuario.equals("null")){
                        System.out.println("Nenhum participante ");
                    } else {
                        System.out.println("Confirmados: " + ev.usuario);
                    }
                    System.out.println(" ");


                    LocalDateTime dataEvento = LocalDateTime.parse(ev.data);

                    if (dataEvento.isBefore(agora.plusHours(1)) && dataEvento.isAfter(agora.minusHours(1))) {
                        System.out.println(" Evento acontecendo agora!");
                    } else if (dataEvento.isBefore(agora)) {
                        System.out.println(" Evento já aconteceu");
                    } else {
                        System.out.println(" Evento futuro");
                    }

                    System.out.println("--------------------");
                }


                break;

            case 3:
                int i = 0;
                for (Eventos ev : listaEventos) {
                    System.out.println(i + " - " + ev.nome + " | " + ev.data);
                    i++;
                }

                System.out.println("Escolha o número do evento:");
                int escolha = input.nextInt();
                input.nextLine();

                listaEventos.get(escolha).usuario = user.nome;

                try {
                    FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data");

                    for (Eventos ev : listaEventos) {
                        writer.write(
                                ev.categoria + "," +
                                        ev.nome + "," +
                                        ev.endereco + "," +
                                        ev.data + "," +
                                        ev.descricao + "," +
                                        ev.usuario + "\n"
                        );
                    }

                    writer.close();
                    System.out.println("Presença confirmada!");

                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;

            case 4:

                System.out.println("Eventos confirmados");
                System.out.println(" ");
                listaEventos.clear();
                Utils.carregarEventos(listaEventos);

                for (Eventos ev : listaEventos) {
                    if (user.nome.equals(ev.usuario)){
                        System.out.println("Categoria: " + ev.categoria);
                        System.out.println("Nome: " + ev.nome);
                        System.out.println("Data: " + ev.data);
                        System.out.println("Descrição: " + ev.descricao);
                        System.out.println(" ");
                    }
                    }




                break;

            case 5:
                listaEventos.clear();
                Utils.carregarEventos(listaEventos);

                ArrayList<Integer> indices = new ArrayList<>();

                int j = 0;

                for (int k= 0; k < listaEventos.size(); k++) {
                    Eventos ev = listaEventos.get(k);

                    if (user.nome.equals(ev.usuario)) {
                        System.out.println(j + " - " + ev.nome + " | " + ev.data);
                        indices.add(k); // guarda o índice real
                        j++;
                    }
                }

                System.out.println("Escolha o número do evento:");
                int escolha2 = input.nextInt();
                input.nextLine();

                int indiceReal = indices.get(escolha2);


                listaEventos.get(indiceReal).usuario = "null";

                try {
                    FileWriter writer = new FileWriter("src/sistema_De_Entregas/events.data");

                    for (Eventos ev : listaEventos) {
                        writer.write(
                                ev.categoria + "," +
                                        ev.nome + "," +
                                        ev.endereco + "," +
                                        ev.data + "," +
                                        ev.descricao + "," +
                                        ev.usuario + "\n"
                        );
                    }

                    writer.close();
                    System.out.println("Presença cancelada!");

                } catch (IOException e) {
                    e.printStackTrace();
                }


                break;

            case 6:
                System.out.println("Fechando o programa");
                pararprograma = 4;
                break;

            default:
        }

    }


        input.close();




    }
}
