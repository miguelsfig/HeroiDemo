import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nome;
        int frustracaoTaverna = 0;
        int frustracaoBosque = 0;
        int escolha;
        boolean principal = false;
        int tentativa = 0;


        System.out.println("───────────────────────────────────────────────");
        System.out.println("              O HERÓI RELUTANTE");
        System.out.println("───────────────────────────────────────────────\n");

        System.out.println("[Narrador] Ah... os tempos antigos. Era uma era de heróis, de glória e de grandes feitos!");
        System.out.println("[Narrador] Uma época em que cavaleiros destemidos enfrentavam dragões, resgatavam reinos...");
        System.out.println("[Narrador] E ganhavam um salário absolutamente simbólico por isso.\n");

        System.out.println("[Narrador] Mas esta não é uma história sobre coragem. Ou sabedoria. Ou qualquer virtude realmente útil.");
        System.out.println("[Narrador] Esta é a história de... bem... um sujeito que estava no lugar errado, na hora errada.");
        System.out.println("[Narrador] Um verdadeiro exemplo de que o destino adora pregar peças.\n");

        System.out.println("[Narrador] E assim começa a lenda de...");
        System.out.print("Digite o nome do seu herói: ");
        nome = input.nextLine();
        System.out.println("\n[Narrador] " + nome + "? Sério? Vamos ver o que dá pra fazer com isso... É, não vejo nenhum procedimento ");
        System.out.println("[Narrador] que me prepare para isso... Bom, mas se você tem certeza, ok. " + nome + " então.");

        System.out.println("[Narrador] Sabe, eu esperava algo mais grandioso. Tipo 'Balthazar, o Impiedoso', ou 'Throg, o Destruidor de Reinos'.");
        System.out.println("[Narrador] Mas tudo bem. Essa é a história de " + nome + ", um cidadão comum que, por motivos que nem ele entende,");
        System.out.println("[Narrador] acabou sendo voluntário — ou vítima — de uma aventura lendária.\n");

        System.out.println("[Narrador] Nosso... herói... foi incumbido de uma missão nobre:");
        System.out.println("[Narrador] salvar a vila do temido dragão, o reino de um rei ligeiramente incompetente,");
        System.out.println("[Narrador] e, claro, garantir que eu, o narrador, não perca meu emprego no processo.\n");

        System.out.println("[Narrador] Porque, convenhamos, narradores épicos de RPG andam em falta desde que os contadores de história viraram influencers.");
        System.out.println("[Narrador] Mas você não veio aqui pra ouvir minhas lamentações. Quer aventura? Drama? Emoção?");
        System.out.println("[Narrador] Pois bem! Coloque sua capa, empunhe sua... pá? E prepare-se para o que vem a seguir.\n");

        System.out.println("[Narrador] Esta é a história de " + nome + " — o incrível cidadão que... fez algo.");
        System.out.println("[Narrador] Ou... pelo menos vai tentou.\n");

        System.out.println("───────────────────────────────────────────────");
        System.out.println("          UMA MANHÃ ESTRANHA NA TAVERNA");
        System.out.println("───────────────────────────────────────────────\n");


        System.out.println("[Narrador] E então, lá está " + nome + ". Que acabara de acordar nas profundezas de uma taverna no campo, ");
        System.out.println("[Narrador] com uma ressaca levemente habitual para uma segunda-feira de manhã. ");

        System.out.println("[Narrador]O sol atravessava as frestas sujas da janela, iluminando uma taberna que cheirava a madeira velha, álcool e decisões ruins.");
        System.out.println("[Narrador]Entre mesas viradas, um bardo desacordado e um gato usando um chapéu de papel, " + nome + " acordava, com a sutileza de um trovão.\n");

        System.out.println("[Narrador]" + nome + " piscou, tentou levantar e percebeu que algo... diferente estava acontecendo.");
        System.out.println("No ar, bem acima de sua cabeça, palavras começaram a se formar — brilhando, como se o próprio mundo estivesse digitando algo.\n");

        System.out.println("[Narrador] O herói desperta em uma manhã gloriosa, pronto para o dever!");
        System.out.println(nome + ": 'O quê... o que foi isso? Alguém escreveu isso no ar?'\n");

        System.out.println("[Narrador] Sem tempo para dúvidas existenciais, o herói deve ir até o castelo!");
        System.out.println(nome + ": 'Castelo...? Que herói? Eu só queria dormir mais um pouco...'\n");

        System.out.println("[Narrador] As palavras se apagaram lentamente, deixando um leve brilho no ar — e um incômodo ainda maior na mente de " + nome + ".");
        System.out.println("[Narrador] Por um momento, pensou que ainda estava bêbado. O que era uma hipótese bem razoável.\n");

        System.out.println("[Narrador] Mas então, novas palavras surgiram, em letras ligeiramente impacientes:");
        System.out.println("[Narrador] Sim, o castelo. Vamos, anda logo, o roteiro não vai se resolver sozinho.");
        System.out.println(nome + ": 'Roteiro...? Eu... acho que preciso de ar fresco.'\n");

        System.out.println("[Narrador] Sem entender exatamente por quê, " + nome + " levantou-se, tropeçou em um barril vazio e saiu da taberna.");
        System.out.println("[Narrador] Do lado de fora, a manhã parecia normal... exceto pelo fato de que o ar ainda parecia cheio de expectativa.\n");

        System.out.println("───────────────────────────────────────────────");
        System.out.println("         NOVO OBJETIVO: IR ATÉ O CASTELO");
        System.out.println("───────────────────────────────────────────────\n");

        System.out.println("[Narrador] Ao sair da taberna, " + nome + " se vê em um campo, aberto e próximo ao castelo do rei. \n");

        System.out.println("1 - Seguir até o castelo.");
        System.out.println("2 - Explorar a taverna.");
        System.out.println("3 - Explorar o misterioso bosque da opção suspeita.");
        escolha = input.nextInt();

        if (escolha == 1) {


            System.out.println("[Narrador] Excelente escolha! Nosso herói resolveu ir para o castelo!");
            System.out.println("'" + nome + " olha para o teto, meio incerto.");
            System.out.println("[" + nome + "] : Herói? Eu só queria uma toalha!");
            System.out.println("[Narrador] Do lado de fora, a vila desperta. Um vendedor de repolhos grita no canto da rua, ");
            System.out.println("[Narrador] e um cachorro usa um elmo por algum motivo.");
            System.out.println("[Narrador] Um velho acena e diz: Boa sorte escolhido!");
            System.out.println("[Velho] sorte escolhido!");
            System.out.println("[" + nome + "] Escolhido? pra quê?);");
            System.out.println("[Velho] Ninguém sabe. É tradição.");
            System.out.println("E assim, " + nome + "segue para o castelo, provavelmente de mal humor, onde o destino o aguarda.");


            System.out.println("Você revira a taverna novamente. O garçom derruba água no chão perto de você.");
            System.out.println("Narrador: 'Sério? Já esteve aqui antes e ainda nada. A menos que queira virar parte da decoração,\n talvez seja hora de seguir em frente.'");


        } else if (escolha == 2) {
            while (!principal) {
                frustracaoTaverna++;


                switch (frustracaoTaverna) {
                    case 1:

                        System.out.println("[Narrador] Mas antes de prosseguir, " + nome + "decide explorar a taberna.");
                        System.out.println("[Narrador] Ele anda pela taberna: o chão range, há uma cadeira quebrada e um bilhete preso sob uma caneca.");
                        System.out.println("[Narrador] O bilhete diz: Não abrir o barril grande. Assinado: Todo mundo.");
                        System.out.println("[Narrador] Naturalmente, " + nome + " abre o barril.");
                        System.out.println("[Narrador] Jatos de espuma o cobrem da cabeça aos pés. Letras douradas surgem no ar:");
                        System.out.println("[Narrador] Parabéns. Você derrotou o barril de cerveja. Impressionante! Enfim, talvez agora queira ir para o castelo?\n");
                        break;
                    case 2:
                        System.out.println("Você revira a taverna novamente. O garçom derruba água no chão perto de você.");
                        System.out.println("[Narrador] Sério? Já esteve aqui antes e ainda nada. A menos que queira virar parte da decoração, talvez seja hora de " +
                                "seguir em frente.\n");
                        break;
                    case 3:
                        System.out.println("Você olha sob cada mesa, mas nada muda. O garçom te olha com pena.");
                        System.out.println("[Narrador] Ok, agora você parece um fantasma curioso. Mas fantasmas também têm limites… é melhor seguir em frente.\n");
                        break;
                    default:
                        System.out.println("[Narrador] O ambiente parece zombar de você. Até o garçom faz sinal de 'vai logo' com o rodo.");
                        System.out.println("[Narrador] Chega! A taverna não tem mais nada. Hora de seguir o caminho principal, herói preguiçoso!");
                        System.out.println("[Narrador] Parabéns! Você foi capaz de encontrar a saída! Que tal continuarmos para o castelo? Hein?\n");
                        principal = true;

                }

                System.out.println("O que deseja fazer?");
                System.out.println("1 - Seguir outro caminho.");
                System.out.println("2 - Explorar a taverna.");
                escolha = input.nextInt();

                if (escolha == 1) {

                    principal = true;
                    System.out.println("Parabéns! Você foi capaz de encontrar a saída! Que tal continuarmos para o castelo? Hein?");

                }

                if (escolha == 2) {

                    frustracaoTaverna++;

                }


            }


        } else if (escolha == 3) {
            while (!principal) {
                frustracaoBosque++;

                switch (frustracaoBosque) {

                    case 1:
                        System.out.println(nome + " entra no bosque. Árvores altas e sombras estranhas encaram " + nome);
                        System.out.println("[Narrador] Bem vido ao bosque da opção suspeita! Aqui tudo parece suspeito... Inclusive você\n");
                        break;

                    case 2:
                        System.out.println(nome + " tenta observar cada folha. Um esquilo te encara e parece rir.");
                        System.out.println("[Narrador] Esse esquilo claramente tem planos secretos. Talvez seja melhor você ter também.\n");
                        break;
                    case 3:
                        System.out.println(nome + " tropeça em uma raiz, cai no chão e percebe que está dando voltas.");
                        System.out.println("[Narrador] 'Parabéns, você descobriu a dança da confusão no bosque suspeito! Hora de tomar uma decisão séria.'\n");
                        break;
                    default:
                        System.out.println("[Narrador] O bosque parece te expulsar: galhos batem, pássaros gritam, o diretor faz sinal de 'CORTA'," +
                                " claramente não há mais nada aqui.);");
                        System.out.println("[Narrador]: 'Chega de aventura improvisada! O bosque não aguenta mais suas voltas. Siga o caminho principal," +
                                " herói atrapalhado!'");
                        System.out.println("[Narrador] Após uma quantia (desnecessária) de vezes explorando o bosque, " + nome + "Decidiu ir por outro" +
                                " caminho. \nUfa, pensei que ficaríamos presos aqui pra sempre!");
                        principal = true;

                }

                while (true) {
                    System.out.println("O que deseja fazer?");
                    System.out.println("1 - Seguir outro caminho");
                    System.out.println("2 - Explorar o bosque");
                    escolha = input.nextInt();
                    if (escolha == 1 || escolha == 2) {
                        break; // sai do loop quando for válida
                    } else {
                        System.out.println("[Narrador] Isso não é uma opção válida, herói. Tente novamente.\n");
                    }
                }
            }

            if (escolha == 1) {
                principal = true;
                System.out.println("[Narrador] Após uma quantia (desnecessária) de vezes explorando o bosque, " + nome + "Decidiu ir por outro" +
                        " caminho. \nUfa, pensei que ficaríamos presos aqui pra sempre!");
            } else if (escolha == 2) {

                frustracaoBosque++;

            } else {

                System.out.println("Opção inválida.");

            }


        }

    }


}




