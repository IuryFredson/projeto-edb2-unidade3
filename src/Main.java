import estrutura.ArvoreAVL;
import modelo.*;
import java.util.Scanner;

public class Main {
    // Árvores AVL
    static ArvoreAVL<Usuario> usuarios = new ArvoreAVL<>();
    static ArvoreAVL<Grupo> grupos = new ArvoreAVL<>();
    static ArvoreAVL<Arquivo> arquivos = new ArvoreAVL<>();
    static ArvoreAVL<Diretorio> diretorios = new ArvoreAVL<>();
    static ArvoreAVL<Log> logs = new ArvoreAVL<>();
    static int logIdCounter = 1;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData(); // Popula dados iniciais
        while (true) {
            System.out.println("\n=== SISTEMA DE ARQUIVOS - CRUD COMPLETO ===");
            System.out.println("1. Gerenciar Usuários");
            System.out.println("2. Gerenciar Grupos");
            System.out.println("3. Gerenciar Arquivos");
            System.out.println("4. Gerenciar Diretórios");
            System.out.println("5. Gerenciar Logs (Audit)");
            System.out.println("6. Visualizar TODAS as Árvores");
            System.out.println("7. Teste de rotações");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            String op = scanner.nextLine();

            switch (op) {
                case "1": menuUsuario(); break;
                case "2": menuGrupo(); break;
                case "3": menuArquivo(); break;
                case "4": menuDiretorio(); break;
                case "5": menuLog(); break;
                case "6": visualizarTudo(); break;
                case "7": testeRotacoes(); break;
                case "0": return;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    // --- CRUD USUÁRIO ---
    static void menuUsuario() {
        System.out.println("\n--- USUÁRIOS ---");
        System.out.println("1. Criar | 2. Ler | 3. Atualizar | 4. Remover");
        String op = scanner.nextLine();

        if (op.equals("1")) {
            System.out.print("Login: "); String l = scanner.nextLine();
            System.out.print("Nome: "); String n = scanner.nextLine();
            System.out.print("Senha: "); String s = scanner.nextLine();
            usuarios.inserir(new Usuario(l, n, s));
            registrarLog("Create User: " + l);
        } else if (op.equals("2")) {
            System.out.print("Login busca: ");
            Usuario u = usuarios.buscar(new Usuario(scanner.nextLine(), "", ""));
            System.out.println(u != null ? u : "404 Not Found");
        } else if (op.equals("3")) {
            System.out.print("Login para editar: ");
            Usuario u = usuarios.buscar(new Usuario(scanner.nextLine(), "", ""));
            if (u != null) {
                System.out.print("Novo Nome: "); u.setNome(scanner.nextLine());
                System.out.print("Nova Senha: "); u.setSenha(scanner.nextLine());
                System.out.println("Atualizado!");
                registrarLog("Update User: " + u.getLogin());
            } else System.out.println("Não encontrado.");
        } else if (op.equals("4")) {
            System.out.print("Login remover: ");
            String l = scanner.nextLine();
            usuarios.remover(new Usuario(l, "", ""));
            registrarLog("Delete User: " + l);
        }
    }

    // --- CRUD GRUPO ---
    static void menuGrupo() {
        System.out.println("\n--- GRUPOS ---");
        System.out.println("1. Criar | 2. Ler | 3. Atualizar | 4. Remover");
        String op = scanner.nextLine();

        if (op.equals("1")) {
            System.out.print("Nome: "); String n = scanner.nextLine();
            System.out.print("Descricao: "); String d = scanner.nextLine();
            grupos.inserir(new Grupo(n, 1, d));
            registrarLog("Create Grupo: " + n);
        } else if (op.equals("2")) {
            System.out.print("Nome busca: ");
            Grupo g = grupos.buscar(new Grupo(scanner.nextLine(), 0, ""));
            System.out.println(g != null ? g : "Não encontrado");
        } else if (op.equals("3")) {
            System.out.print("Nome para editar: ");
            Grupo g = grupos.buscar(new Grupo(scanner.nextLine(), 0, ""));
            if (g != null) {
                System.out.print("Nova Descrição: "); g.setDescricao(scanner.nextLine());
                try {
                    System.out.print("Novo Nivel (numero): "); g.setNivelPermissao(Integer.parseInt(scanner.nextLine()));
                } catch(Exception e) {}
                System.out.println("Atualizado!");
                registrarLog("Update Grupo: " + g);
            }
        } else if (op.equals("4")) {
            System.out.print("Nome remover: ");
            grupos.remover(new Grupo(scanner.nextLine(), 0, ""));
        }
    }

    // --- CRUD ARQUIVO ---
    static void menuArquivo() {
        System.out.println("\n--- ARQUIVOS ---");
        System.out.println("1. Criar | 2. Ler | 3. Atualizar | 4. Remover");
        String op = scanner.nextLine();

        if (op.equals("1")) {
            System.out.print("Nome: "); String n = scanner.nextLine();
            System.out.print("Ext: "); String e = scanner.nextLine();
            arquivos.inserir(new Arquivo(n, e, 1024));
            registrarLog("Create File: " + n);
        } else if (op.equals("2")) {
            System.out.print("Nome busca: ");
            Arquivo a = arquivos.buscar(new Arquivo(scanner.nextLine(), "", 0));
            System.out.println(a != null ? a : "Não encontrado");
        } else if (op.equals("3")) {
            System.out.print("Nome arquivo para editar: ");
            Arquivo a = arquivos.buscar(new Arquivo(scanner.nextLine(), "", 0));
            if (a != null) {
                System.out.print("Nova Extensão: "); a.setExtensao(scanner.nextLine());
                System.out.print("Novo Tamanho: ");
                try { a.setTamanhoBytes(Integer.parseInt(scanner.nextLine())); } catch(Exception err){}
                registrarLog("Update File: " + a);
            }
        } else if (op.equals("4")) {
            System.out.print("Nome deletar: ");
            arquivos.remover(new Arquivo(scanner.nextLine(), "", 0));
        }
    }

    // --- CRUD DIRETORIO ---
    static void menuDiretorio() {
        System.out.println("\n--- DIRETÓRIOS ---");
        System.out.println("1. Criar | 2. Ler | 3. Atualizar | 4. Remover");
        String op = scanner.nextLine();

        if (op.equals("1")) {
            System.out.print("Caminho (/var/www): "); String c = scanner.nextLine();
            diretorios.inserir(new Diretorio(c, "root"));
            registrarLog("Mkdir: " + c);
        } else if (op.equals("2")) {
            System.out.print("Caminho busca: ");
            Diretorio d = diretorios.buscar(new Diretorio(scanner.nextLine(), ""));
            System.out.println(d != null ? d : "Não encontrado");
        } else if (op.equals("3")) {
            System.out.print("Caminho editar: ");
            Diretorio d = diretorios.buscar(new Diretorio(scanner.nextLine(), ""));
            if (d != null) {
                System.out.print("Novo Dono: "); d.setDono(scanner.nextLine());
                System.out.println("Atualizado!");
            }
        } else if (op.equals("4")) {
            System.out.print("Caminho remover: ");
            diretorios.remover(new Diretorio(scanner.nextLine(), ""));
        }
    }

    // --- CRUD LOG ---
    static void menuLog() {
        System.out.println("\n--- LOGS (AUDITORIA) ---");
        System.out.println("1. Listar Logs | 2. Adicionar Nota ao Log (Update)");
        String op = scanner.nextLine();

        if (op.equals("1")) logs.imprimir();
        else if (op.equals("2")) {
            System.out.print("ID do Log: ");
            try {
                int id = Integer.parseInt(scanner.nextLine());
                Log l = logs.buscar(new Log(id, ""));
                if (l != null) {
                    System.out.print("Adicionar nota: ");
                    l.setNota(scanner.nextLine());
                    System.out.println("Log atualizado!");
                } else System.out.println("ID inválido");
            } catch (Exception e) { System.out.println("Erro numérico"); }
        }
    }

    static void registrarLog(String msg) {
        logs.inserir(new Log(logIdCounter++, msg));
    }

    static void visualizingTudo() { visualizarTudo(); }
    static void visualizarTudo() {
        System.out.println("\n>> ARVORE DE USUARIOS:"); usuarios.imprimir();
        System.out.println("\n>> ARVORE DE GRUPOS:"); grupos.imprimir();
        System.out.println("\n>> ARVORE DE ARQUIVOS:"); arquivos.imprimir();
        System.out.println("\n>> ARVORE DE DIRETORIOS:"); diretorios.imprimir();
        System.out.println("\n>> ARVORE DE LOGS:"); logs.imprimir();
    }

    static void testeRotacoes() {
        System.out.println("\n1. TESTE LR (Esquerda-Direita)");
        ArvoreAVL<Usuario> testeLR = new ArvoreAVL<>();
    
        testeLR.inserir(new Usuario("C", "Usuario C", "")); //Raiz
        System.out.println("Inserindo C:");
        testeLR.imprimir();
        testeLR.inserir(new Usuario("A", "Usuario A", "")); //Filho esquerdo
        System.out.println("Inserindo A:");
        testeLR.imprimir();
        System.out.println("Inserindo B...");
        testeLR.inserir(new Usuario("B", "Usuario B", "")); //Neto de A
        System.out.println("\nResultado:");
        testeLR.imprimir(); // Rot. E em A -> Rot. D em C

        System.out.println("\n2. TESTE RL (Direita-Esquerda)");
        ArvoreAVL<Usuario> testeRL = new ArvoreAVL<>();
        testeRL.inserir(new Usuario("A", "Usuario A", "")); // Raiz
        System.out.println("Inserindo A:");
        testeRL.imprimir();
        testeRL.inserir(new Usuario("C", "Usuario C", "")); // Filho direito
        System.out.println("Inserindo C:");
        testeRL.imprimir();
        System.out.println("Inserindo B ..."); //Neto esquerdo C
        testeRL.inserir(new Usuario("B", "Usuario B", ""));
        System.out.println("\nResultado:");
        testeRL.imprimir(); // Rot. D em C -> Rot. E em A

        System.out.println("\nTeste concluído :)");
    }

    static void seedData() {
        usuarios.inserir(new Usuario("admin", "Admin System", "1234"));
        usuarios.inserir(new Usuario("aluno", "Aluno UFRN", "abcd"));
        grupos.inserir(new Grupo("sudo", 10, "Super usuarios"));
        arquivos.inserir(new Arquivo("projeto_edb2", "java", 5000));
        diretorios.inserir(new Diretorio("/home/aluno", "aluno"));
        registrarLog("Sistema iniciado.");
    }
}