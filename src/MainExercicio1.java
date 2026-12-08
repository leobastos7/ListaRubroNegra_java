/* Exercício 1: a ABB depende da ordem de inserção e pode ficar desbalanceada (na c vira
 * uma lista, altura 6). A rubro-negra se rebalanceia com rotações e trocas de cor e
 * mantém altura O(log n) (na c fica perfeitamente balanceada, altura 2). */
public class MainExercicio1
{
	public static void main(String args[])
	{
		int[][] sequencias = {
			{70, 19, 11, 89, 13, 17},
			{23, 15, 41, 11, 13, 14, 50, 38},
			{1, 2, 3, 4, 5, 6, 7}
		};
		char letra = 'a';
		int i = 0;

		System.out.println("(* = nó vermelho)");

		while (i < sequencias.length)
		{
			ArvBinBusca<Integer, Integer> abb = new ArvBinBusca<Integer, Integer>();
			RedBlackBST<Integer, Integer> rb = new RedBlackBST<Integer, Integer>();
			int j = 0;

			while (j < sequencias[i].length)
			{
				abb.put(sequencias[i][j], j);
				rb.put(sequencias[i][j], j);
				j++;
			}

			System.out.println();
			System.out.println(letra + ")");
			System.out.print("ABB         (altura " + abb.altura() + "): ");
			abb.mostra();
			System.out.println();
			System.out.print("Rubro-negra (altura " + rb.height() + "): ");
			rb.mostra();
			System.out.println();

			letra++;
			i++;
		}
	}
}
