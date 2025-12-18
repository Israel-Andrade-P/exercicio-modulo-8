//Obs: Estou usando Java 25, a declaração do main method está diferente por isso.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Qual o seu nome: ");
    String nome = sc.nextLine();

    boolean isValid = false;
    int num = 0;
    while(!isValid) {
        System.out.println("Digite um número positivo: ");
        if (!sc.hasNextInt()) {
            System.out.println("Isso não é um número!");
            sc.next();
            continue;
        }
        num = sc.nextInt();
        if (num < 0) {
            System.out.println("O número deve ser maior que ZERO.");
            continue;
        }
        isValid = true;
    }
    System.out.println("-----------CRESCENTE--------------");
    ascLoop(num);
    System.out.println("-----------DECRESCENTE--------------");
    descLoop(num);

    System.out.println("-----------NOME-------------------");
    displayName(nome, num);
}

private static void ascLoop(int n) {
    for (int i = 0; i <= n; i++) {
        System.out.println(i);
    }
}

private static void descLoop(int n) {
    for (int i = n; i >= 0; i--) {
        System.out.println(i);
    }
}

private static void displayName(String name, int repeat) {
    if (name.length() <= 6) {
        System.out.println(name);
        return;
    }
    for (int i = 0; i < repeat; i++) {
        System.out.println(name);
    }
}
