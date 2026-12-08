import java.util.NoSuchElementException;

/* Exercício 5 - Rubro-negra sem variável de cor. Cada nó guarda os filhos nos links "a" e "b":
 * negro -> a = esquerdo, b = direito; vermelho -> filhos invertidos (a = direito, b = esquerdo).
 * Um nó é vermelho se o filho em "a" é maior que o filho em "b".
 * Complexidade igual à da RedBlackBST, O(log n) em put, get e delete: só muda o isRed,
 * que passa a fazer uma comparação de chaves (O(1)) em vez de ler um bit. */
public class Exercicio5<Key extends Comparable<Key>, Value> {

    private static final boolean RED   = true;
    private static final boolean BLACK = false;

    private Node root;

    // subárvores vazias: VAZIO_ESQ vale -infinito e VAZIO_DIR vale +infinito,
    // assim até uma folha pode ter os filhos invertidos
    private final Node VAZIO_ESQ = new Node(null, null, 0);
    private final Node VAZIO_DIR = new Node(null, null, 0);

    private class Node {
        private Key key;
        private Value val;
        private Node a, b;
        private int size;

        public Node(Key key, Value val, int size) {
            this.key = key;
            this.val = val;
            this.size = size;
        }
    }

    public Exercicio5() {
    }

    private boolean maior(Node x, Node y) {
        if (x == VAZIO_DIR || y == VAZIO_ESQ) return true;
        if (x == VAZIO_ESQ || y == VAZIO_DIR) return false;
        return x.key.compareTo(y.key) > 0;
    }

    private boolean isRed(Node x) {
        if (x == null) return false;
        return maior(x.a, x.b);
    }

    private Node left(Node x) {
        Node t = isRed(x) ? x.b : x.a;
        if (t == VAZIO_ESQ) return null;
        return t;
    }

    private Node right(Node x) {
        Node t = isRed(x) ? x.a : x.b;
        if (t == VAZIO_DIR) return null;
        return t;
    }

    private void setLeft(Node x, Node t) {
        if (t == null) t = VAZIO_ESQ;
        if (isRed(x)) x.b = t;
        else          x.a = t;
    }

    private void setRight(Node x, Node t) {
        if (t == null) t = VAZIO_DIR;
        if (isRed(x)) x.a = t;
        else          x.b = t;
    }

    private void setColor(Node x, boolean color) {
        if (isRed(x) != color) {
            Node t = x.a;
            x.a = x.b;
            x.b = t;
        }
    }

    private int size(Node x) {
        if (x == null) return 0;
        return x.size;
    }

    public int size() {
        return size(root);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public Value get(Key key) {
        if (key == null) throw new IllegalArgumentException("argument to get() is null");
        Node x = root;
        while (x != null) {
            int cmp = key.compareTo(x.key);
            if      (cmp < 0) x = left(x);
            else if (cmp > 0) x = right(x);
            else              return x.val;
        }
        return null;
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    public void put(Key key, Value val) {
        if (key == null) throw new IllegalArgumentException("first argument to put() is null");
        if (val == null) {
            delete(key);
            return;
        }

        root = put(root, key, val);
        setColor(root, BLACK);
    }

    private Node put(Node h, Key key, Value val) {
        if (h == null) {
            Node x = new Node(key, val, 1);
            x.a = VAZIO_DIR;
            x.b = VAZIO_ESQ;
            return x;
        }

        int cmp = key.compareTo(h.key);
        if      (cmp < 0) setLeft(h, put(left(h), key, val));
        else if (cmp > 0) setRight(h, put(right(h), key, val));
        else              h.val = val;

        if (isRed(right(h)) && !isRed(left(h)))       h = rotateLeft(h);
        if (isRed(left(h))  &&  isRed(left(left(h)))) h = rotateRight(h);
        if (isRed(left(h))  &&  isRed(right(h)))      flipColors(h);
        h.size = size(left(h)) + size(right(h)) + 1;

        return h;
    }

    public void deleteMin() {
        if (isEmpty()) throw new NoSuchElementException("BST underflow");

        if (!isRed(left(root)) && !isRed(right(root)))
            setColor(root, RED);

        root = deleteMin(root);
        if (!isEmpty()) setColor(root, BLACK);
    }

    private Node deleteMin(Node h) {
        if (left(h) == null)
            return null;

        if (!isRed(left(h)) && !isRed(left(left(h))))
            h = moveRedLeft(h);

        setLeft(h, deleteMin(left(h)));
        return balance(h);
    }

    public void delete(Key key) {
        if (key == null) throw new IllegalArgumentException("argument to delete() is null");
        if (!contains(key)) return;

        if (!isRed(left(root)) && !isRed(right(root)))
            setColor(root, RED);

        root = delete(root, key);
        if (!isEmpty()) setColor(root, BLACK);
    }

    private Node delete(Node h, Key key) {
        if (key.compareTo(h.key) < 0)  {
            if (!isRed(left(h)) && !isRed(left(left(h))))
                h = moveRedLeft(h);
            setLeft(h, delete(left(h), key));
        }
        else {
            if (isRed(left(h)))
                h = rotateRight(h);
            if (key.compareTo(h.key) == 0 && (right(h) == null))
                return null;
            if (!isRed(right(h)) && !isRed(left(right(h))))
                h = moveRedRight(h);
            if (key.compareTo(h.key) == 0) {
                Node x = min(right(h));
                h.key = x.key;
                h.val = x.val;
                setRight(h, deleteMin(right(h)));
            }
            else setRight(h, delete(right(h), key));
        }
        return balance(h);
    }

    private Node rotateRight(Node h) {
        Node x = left(h);
        setLeft(h, right(x));
        setRight(x, h);
        setColor(x, isRed(h));
        setColor(h, RED);
        x.size = h.size;
        h.size = size(left(h)) + size(right(h)) + 1;
        return x;
    }

    private Node rotateLeft(Node h) {
        Node x = right(h);
        setRight(h, left(x));
        setLeft(x, h);
        setColor(x, isRed(h));
        setColor(h, RED);
        x.size = h.size;
        h.size = size(left(h)) + size(right(h)) + 1;
        return x;
    }

    private void flipColors(Node h) {
        setColor(h, !isRed(h));
        setColor(left(h), !isRed(left(h)));
        setColor(right(h), !isRed(right(h)));
    }

    private Node moveRedLeft(Node h) {
        flipColors(h);
        if (isRed(left(right(h)))) {
            setRight(h, rotateRight(right(h)));
            h = rotateLeft(h);
            flipColors(h);
        }
        return h;
    }

    private Node moveRedRight(Node h) {
        flipColors(h);
        if (isRed(left(left(h)))) {
            h = rotateRight(h);
            flipColors(h);
        }
        return h;
    }

    private Node balance(Node h) {
        if (isRed(right(h)) && !isRed(left(h)))       h = rotateLeft(h);
        if (isRed(left(h))  &&  isRed(left(left(h)))) h = rotateRight(h);
        if (isRed(left(h))  &&  isRed(right(h)))      flipColors(h);

        h.size = size(left(h)) + size(right(h)) + 1;
        return h;
    }

    private Node min(Node x) {
        if (left(x) == null) return x;
        else                 return min(left(x));
    }

    public int height() {
        return height(root);
    }

    private int height(Node x) {
        if (x == null) return -1;
        return 1 + Math.max(height(left(x)), height(right(x)));
    }

    // mesmo formato do mostra() da RedBlackBST; nós vermelhos com '*'
    public void mostra() {
        mostra(root);
    }

    private void mostra(Node x) {
        if (x == null) return;
        System.out.print("[");
        mostra(left(x));
        System.out.print("<" + x.key + (isRed(x) ? "*" : "") + ">");
        mostra(right(x));
        System.out.print("]");
    }
}
