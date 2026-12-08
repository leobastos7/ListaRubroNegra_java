/* Exercício 2: (a) NÃO é rubro-negra: os caminhos têm alturas negras diferentes
 * (41-30 tem 1 nó negro, 41-77 tem 2 e 41-77-50-43 tem 3). (b) É: todos os nós são negros
 * e todo caminho tem 3 nós negros. (c) É: ligações vermelhas só à esquerda, nunca duas
 * seguidas, e todo caminho tem 2 nós negros. */
public class Exercicio2
{
	public static class No
	{
		private int chave;
		private boolean vermelho;
		private No esq, dir;

		public No(int chave, boolean vermelho, No esq, No dir)
		{
			this.chave = chave;
			this.vermelho = vermelho;
			this.esq = esq;
			this.dir = dir;
		}
	}

	/* Complexidade O(n): cada verificação visita cada nó uma vez. */
	public String verifica(No raiz)
	{
		if (!ordenada(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE))
			return "não é: não respeita a ordem de árvore binária de busca.";

		if (raiz != null && raiz.vermelho)
			return "não é: a raiz é vermelha.";

		if (!coresValidas(raiz))
			return "não é: há ligação vermelha à direita ou duas vermelhas seguidas.";

		if (alturaNegra(raiz) == -1)
			return "não é: os caminhos da raiz até as folhas têm alturas negras diferentes.";

		return "é rubro-negra (altura negra " + alturaNegra(raiz) + ").";
	}

	private boolean ordenada(No x, int min, int max)
	{
		if (x == null)
			return true;

		if (x.chave <= min || x.chave >= max)
			return false;

		return ordenada(x.esq, min, x.chave) && ordenada(x.dir, x.chave, max);
	}

	private boolean coresValidas(No x)
	{
		if (x == null)
			return true;

		if (x.dir != null && x.dir.vermelho)
			return false;

		if (x.vermelho && x.esq != null && x.esq.vermelho)
			return false;

		return coresValidas(x.esq) && coresValidas(x.dir);
	}

	/* Retorna -1 se as subárvores tiverem alturas negras diferentes. */
	private int alturaNegra(No x)
	{
		if (x == null)
			return 0;

		int esq = alturaNegra(x.esq);
		int dir = alturaNegra(x.dir);

		if (esq == -1 || dir == -1 || esq != dir)
			return -1;

		if (x.vermelho)
			return esq;
		else
			return esq + 1;
	}
}
