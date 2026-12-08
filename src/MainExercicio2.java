public class MainExercicio2
{
	private static Exercicio2.No negro(int chave, Exercicio2.No esq, Exercicio2.No dir)
	{
		return new Exercicio2.No(chave, false, esq, dir);
	}

	private static Exercicio2.No vermelho(int chave, Exercicio2.No esq, Exercicio2.No dir)
	{
		return new Exercicio2.No(chave, true, esq, dir);
	}

	public static void main(String args[])
	{
		Exercicio2 ex = new Exercicio2();

		Exercicio2.No a = negro(41,
				vermelho(30, null, null),
				negro(77, negro(50, vermelho(43, null, null), null), null));

		Exercicio2.No b = negro(77,
				negro(50, negro(13, null, null), negro(65, null, null)),
				negro(80, negro(79, null, null), negro(91, null, null)));

		Exercicio2.No c = negro(39,
				negro(21, vermelho(11, null, null), null),
				negro(46, vermelho(43, null, null), null));

		// teste: a) não é; b) é; c) é
		System.out.println("a) " + ex.verifica(a));
		System.out.println("b) " + ex.verifica(b));
		System.out.println("c) " + ex.verifica(c));
	}
}
