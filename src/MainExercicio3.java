public class MainExercicio3
{
	public static void main(String args[])
	{
		int[][] sequencias = {
			{},
			{70, 19, 11, 89, 13, 17},
			{23, 15, 41, 11, 13, 14, 50, 38},
			{1, 2, 3, 4, 5, 6, 7}
		};
		int i = 0;

		// teste: 0, 2, 3 e 3
		while (i < sequencias.length)
		{
			RedBlackBST<Integer, Integer> rb = new RedBlackBST<Integer, Integer>();
			int j = 0;

			while (j < sequencias[i].length)
			{
				rb.put(sequencias[i][j], j);
				j++;
			}

			rb.mostra();
			System.out.println(" -> altura negra: " + rb.alturaNegra());
			i++;
		}
	}
}
