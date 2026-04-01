public class MyArrayList implements MyTADList {
    private int[] items;
    private int count;
    private int capacity;

    public MyArrayList(int size) {
        this.capacity = size;
        this.items = new int[capacity];
        this.count = 0;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public boolean isFull() {
        return count == capacity;
    }

    @Override
    public int count() {
        return count;
    }

    @Override
    public void addLast(int newItem) {

        // Verifica se a lista está cheia
        if (isFull()) {
            System.out.println("Erro: Lista cheia!");
            return;
        }

        // Insere o novo elemento na última posição disponível
        items[count] = newItem;

        // Atualiza a quantidade de elementos da lista
        count += 1;

    }

    @Override
    public void addFirst(int newItem) {

        // Verifica se a lista está cheia
        if (isFull()) {
            System.out.println("Erro: Lista cheia!");
            return;
        }

        // Desloca todos os elementos uma posição para a direita
        for (int i = count; i > 0; i--) {
            items[i] = items[i - 1];
        }

        // Insere o novo elemento na primeira posição
        items[0] = newItem;

        // Atualiza a quantidade de elementos
        count += 1;
    }

    @Override
    public void insertAt(int index, int newItem) {

        // 1 - Verifica se a lista está cheia
        if (isFull()) {
            System.out.println("Erro: Lista cheia!");
            return;
        }

        // 2 - Verifica se o índice é válido
        if (index < 0 || index > count) {
            System.out.println("Erro: Índice inválido!");
            return;
        }

        // 3 - Desloca os elementos para a direita
        for (int i = count; i > index; i--) {
            items[i] = items[i - 1];
        }

        // 4 - Insere o novo elemento na posição desejada
        items[index] = newItem;

        // 5 - Atualiza a quantidade de elementos
        count += 1;
    }

    @Override
    public void addSorted(int newItem) {

        // 1 - Verifica se a lista está cheia
        if (isFull()) {
            System.out.println("Erro: Lista cheia!");
            return;
        }

        // 2 - Começa a comparação a partir do último elemento
        int i = count - 1;

        // 3 - Desloca elementos maiores que o novo item
        while (i >= 0 && items[i] > newItem) {
            items[i + 1] = items[i];
            i = i - 1;
        }

        // 4 - Insere o novo elemento na posição correta
        items[i + 1] = newItem;

        // 5 - Atualiza o número de elementos
        count += 1;
    }

    @Override
    public void removeLast() {

        // Verifica se a lista está vazia
        if (isEmpty()) {
            System.out.println("Erro: Lista vazia!");
            return;
        }

        // Remove o último elemento diminuindo o contador
        count -= 1;

    }

    @Override
    public void removeFirst() {

        // Verifica se a lista está vazia
        if (isEmpty()) {
            System.out.println("Erro: Lista vazia!");
            return;
        }

        // Desloca todos os elementos uma posição para a esquerda
        for (int i = 0; i < count - 1; i++) {

            items[i] = items[i + 1];

        }

        // Atualiza a quantidade de elementos
        count -= 1;
    }

    @Override
    public void removeAt(int index) {

        // 1. Validação de limites (O índice existe no array?)
        if (index < 0 || index >= count) {
            System.out.println("Erro: Índice inválido!");
            return;
        }

        // 2. Deslocamento (Shift) para a esquerda
        // Começamos no índice do elemento removido e trazemos o próximo para o lugar dele
        for (int i = index; i < count - 1; i++) {

            // O item atual recebe o valor do vizinho da direita
            items[i] = items[i + 1];

        }

        // 3. Atualização do controle
        // Reduzimos o contador de elementos ocupados
        count--;

        // Opcional: Limpar a última posição (boa prática para objetos)
        // items[count] = null;
    }

    @Override
    public void remove(int item) {

        // 1. Localização: Onde está o item?
        // Usamos o metodo find que percorre o array e retorna o índice (ou -1)
        int index = find(item);

        // 2. Decisão: O item foi encontrado?
        if (index != -1) {

            // 3. Ação: Delega a remoção para o metodo que já sabe "shifta" os itens
            removeAt(index);

            System.out.println("Item " + item + " removido com sucesso.");

        } else {

            // Caso o find retorne -1, significa que o item não existe na lista
            System.out.println("Erro: Item " + item + " não encontrado na lista.");

        }
    }

    @Override
    public int find(int item) {

        // 1. Percorrer a lista
        // O laço vai do primeiro (0) até o último elemento válido (count - 1)
        for (int i = 0; i < count; i++) {
            // 2. Comparação
            // Se o valor na posição atual for igual ao que procuramos...
            if (items[i] == item) {

                // Retornamos imediatamente o índice (a posição) onde ele está
                return i;

            }
        }

        // 3. Caso de falha
        // Se o laço terminar e não encontrarmos nada, retornamos -1
        // O -1 é um padrão na programação para "não encontrado" ou "erro"
        return -1;
    }

    @Override
    public int get(int index) {

        // 1. Validação de Segurança
        // O índice precisa estar dentro do intervalo de elementos que realmente existem (0 até count-1)
        if (index < 0 || index >= count) {

            // Em Java, é padrão lançar essa exceção para indicar acesso inválido
            throw new IndexOutOfBoundsException("Erro: Índice " + index + " fora dos limites.");

        }

        // 2. Acesso Direto
        // Como arrays em Java são mapeados na memória, o acesso é instantâneo
        return items[index];
    }

    @Override
    public void set(int index, int newItem) {

        // 1. Validação de Segurança
        // Não podemos alterar uma posição que ainda não foi "preenchida" (maior que count)
        // ou uma posição negativa.
        if (index < 0 || index >= count) {

            throw new IndexOutOfBoundsException("Erro: Índice " + index + " inválido para alteração.");

        }

        // 2. Atualização (Sobrescrita)
        // O valor antigo que estava em items[index] é descartado
        // e o newItem toma o seu lugar.
        items[index] = newItem;

        // Nota: O valor de 'count' NÃO muda, pois não adicionamos nem removemos itens.
    }

    @Override
    public void display() {

        // 1. Cabeçalho Visual
        // Indica para o usuário o que está sendo impresso
        System.out.print("Lista atual: [ ");

        // 2. Percorrer os elementos VÁLIDOS
        // Importante: usamos 'count' para não imprimir os espaços vazios do array
        for (int i = 0; i < count; i++) {

            // 3. Impressão formatada
            // Imprime o item seguido de um espaço para não grudar os números
            System.out.print(items[i] + " ");

        }

        // 4. Fechamento
        // Finaliza a linha para que o próximo comando do console não fique na mesma linha
        System.out.println("]");
    }
}
