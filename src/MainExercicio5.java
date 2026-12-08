public class MainExercicio5
{
	public static void main(String args[])
	{
		int[] chaves = {23, 15, 41, 11, 13, 14, 50, 38, 1, 2, 3, 4, 5, 6, 7};
		Exercicio5<Integer, Integer> semCor = new Exercicio5<Integer, Integer>();
		RedBlackBST<Integer, Integer> rb = new RedBlackBST<Integer, Integer>();
		int i = 0;

		while (i < chaves.length)
		{
			semCor.put(chaves[i], i);
			rb.put(chaves[i], i);
			i++;
		}

		// teste: as duas linhas devem ser iguais
		System.out.print("Sem cor:     ");
		semCor.mostra();
		System.out.println();
		System.out.print("RedBlackBST: ");
		rb.mostra();
		System.out.println();

		semCor.delete(13);
		rb.delete(13);
		semCor.deleteMin();
		rb.deleteMin();

		// teste: iguais de novo depois de remover 13 e o mínimo (1)
		System.out.print("Sem cor:     ");
		semCor.mostra();
		System.out.println();
		System.out.print("RedBlackBST: ");
		rb.mostra();
		System.out.println();

		// teste: 2, null e 13
		System.out.println("get(41) = " + semCor.get(41) + ", get(13) = " + semCor.get(13)
				+ ", tamanho = " + semCor.size());
	}
}
