public class MainExercicio6
{
	public static void main(String args[])
	{
		String[] chaves = {"S", "E", "A", "R", "C", "H", "X", "M", "P", "L"};
		Exercicio6<String, Integer> arv = new Exercicio6<String, Integer>();
		int i = 0;

		while (i < chaves.length)
		{
			arv.put(chaves[i], i);
			i++;
		}

		// teste: nível 0: [M] / nível 1: [E] [R] / nível 2: [A C] [H L] [P] [S X]
		arv.mostra();

		// teste: 10 chaves, altura 2, get(H) = 5, get(Z) = null
		System.out.println("tamanho = " + arv.tamanho() + ", altura = " + arv.altura());
		System.out.println("get(H) = " + arv.get("H") + ", get(Z) = " + arv.get("Z"));

		Exercicio6<Integer, Integer> nums = new Exercicio6<Integer, Integer>();
		i = 1;

		while (i <= 7)
		{
			nums.put(i, i);
			i++;
		}

		// teste: nível 0: [4] / nível 1: [2] [6] / nível 2: [1] [3] [5] [7]
		nums.mostra();
	}
}
