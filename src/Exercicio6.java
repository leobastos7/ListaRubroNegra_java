/* Exercício 6 - Árvore 2-3 com nós binários (No2) e ternários (No3).
 * Complexidade O(log n) em get e put: a árvore fica sempre perfeitamente balanceada
 * (todas as folhas no mesmo nível), então tem altura entre log3(n) e log2(n), e cada nó
 * visitado faz no máximo 2 comparações e uma divisão O(1). */
public class Exercicio6<Chave extends Comparable<Chave>, Valor>
{
	private No raiz;
	private int n;
	private boolean subiu; /* put retornou um No2 que deve ser absorvido pelo pai. */

	private abstract class No
	{
	}

	private class No2 extends No
	{
		private Chave chave;
		private Valor valor;
		private No esq, dir;

		public No2(Chave chave, Valor valor, No esq, No dir)
		{
			this.chave = chave;
			this.valor = valor;
			this.esq = esq;
			this.dir = dir;
		}
	}

	private class No3 extends No
	{
		private Chave chave1, chave2; /* chave1 < chave2 */
		private Valor valor1, valor2;
		private No esq, meio, dir;

		public No3(Chave chave1, Valor valor1, Chave chave2, Valor valor2, No esq, No meio, No dir)
		{
			this.chave1 = chave1;
			this.valor1 = valor1;
			this.chave2 = chave2;
			this.valor2 = valor2;
			this.esq = esq;
			this.meio = meio;
			this.dir = dir;
		}
	}

	public Exercicio6()
	{
		raiz = null;
		n = 0;
	}

	public boolean vazia()
	{
		return raiz == null;
	}

	public int tamanho()
	{
		return n;
	}

	public boolean contem(Chave chave)
	{
		return get(chave) != null;
	}

	public Valor get(Chave chave)
	{
		if (chave == null)
			throw new IllegalArgumentException("A chave fornecida é null!");

		No x = raiz;

		while (x != null)
		{
			if (x instanceof No2)
			{
				No2 no = (No2) x;
				int cmp = chave.compareTo(no.chave);

				if (cmp == 0)
					return no.valor;
				else if (cmp < 0)
					x = no.esq;
				else
					x = no.dir;
			}
			else
			{
				No3 no = (No3) x;
				int cmp1 = chave.compareTo(no.chave1);
				int cmp2 = chave.compareTo(no.chave2);

				if (cmp1 == 0)
					return no.valor1;
				else if (cmp2 == 0)
					return no.valor2;
				else if (cmp1 < 0)
					x = no.esq;
				else if (cmp2 < 0)
					x = no.meio;
				else
					x = no.dir;
			}
		}

		return null;
	}

	public void put(Chave chave, Valor valor)
	{
		if (chave == null)
			throw new IllegalArgumentException("A chave fornecida é null!");

		/* Se a raiz se dividiu, o No2 promovido vira a nova raiz e a altura cresce. */
		raiz = put(raiz, chave, valor);
		subiu = false;
	}

	private No put(No x, Chave chave, Valor valor)
	{
		if (x == null)
		{
			n++;
			subiu = true;
			return new No2(chave, valor, null, null);
		}

		if (x instanceof No2)
		{
			No2 no = (No2) x;
			int cmp = chave.compareTo(no.chave);

			if (cmp == 0)
			{
				no.valor = valor;
				return no;
			}

			if (cmp < 0)
			{
				No r = put(no.esq, chave, valor);

				if (!subiu)
				{
					no.esq = r;
					return no;
				}

				/* Absorve a chave promovida: o nó binário vira ternário. */
				No2 p = (No2) r;
				subiu = false;
				return new No3(p.chave, p.valor, no.chave, no.valor, p.esq, p.dir, no.dir);
			}
			else
			{
				No r = put(no.dir, chave, valor);

				if (!subiu)
				{
					no.dir = r;
					return no;
				}

				No2 p = (No2) r;
				subiu = false;
				return new No3(no.chave, no.valor, p.chave, p.valor, no.esq, p.esq, p.dir);
			}
		}

		No3 no = (No3) x;
		int cmp1 = chave.compareTo(no.chave1);
		int cmp2 = chave.compareTo(no.chave2);

		if (cmp1 == 0)
		{
			no.valor1 = valor;
			return no;
		}

		if (cmp2 == 0)
		{
			no.valor2 = valor;
			return no;
		}

		/* Nos três casos abaixo, se o filho se dividiu, o nó ternário fica com 3 chaves:
		 * ele se divide em dois nós binários e a chave do meio sobe para o pai. */
		if (cmp1 < 0)
		{
			No r = put(no.esq, chave, valor);

			if (!subiu)
			{
				no.esq = r;
				return no;
			}

			return new No2(no.chave1, no.valor1, r, new No2(no.chave2, no.valor2, no.meio, no.dir));
		}
		else if (cmp2 < 0)
		{
			No r = put(no.meio, chave, valor);

			if (!subiu)
			{
				no.meio = r;
				return no;
			}

			No2 p = (No2) r;
			return new No2(p.chave, p.valor,
					new No2(no.chave1, no.valor1, no.esq, p.esq),
					new No2(no.chave2, no.valor2, p.dir, no.dir));
		}
		else
		{
			No r = put(no.dir, chave, valor);

			if (!subiu)
			{
				no.dir = r;
				return no;
			}

			return new No2(no.chave2, no.valor2, new No2(no.chave1, no.valor1, no.esq, no.meio), r);
		}
	}

	/* Todas as folhas estão no mesmo nível, então basta descer pela esquerda. */
	public int altura()
	{
		int altura = -1;
		No x = raiz;

		while (x != null)
		{
			altura++;

			if (x instanceof No2)
				x = ((No2) x).esq;
			else
				x = ((No3) x).esq;
		}

		return altura;
	}

	/* Mostra a árvore nível por nível: [k] é nó binário e [k1 k2] é nó ternário. */
	public void mostra()
	{
		int nivel = 0;

		while (nivel <= altura())
		{
			System.out.print("nível " + nivel + ": ");
			mostra(raiz, nivel);
			System.out.println();
			nivel++;
		}
	}

	private void mostra(No x, int nivel)
	{
		if (x == null)
			return;

		if (x instanceof No2)
		{
			No2 no = (No2) x;

			if (nivel == 0)
				System.out.print("[" + no.chave + "] ");
			else
			{
				mostra(no.esq, nivel - 1);
				mostra(no.dir, nivel - 1);
			}
		}
		else
		{
			No3 no = (No3) x;

			if (nivel == 0)
				System.out.print("[" + no.chave1 + " " + no.chave2 + "] ");
			else
			{
				mostra(no.esq, nivel - 1);
				mostra(no.meio, nivel - 1);
				mostra(no.dir, nivel - 1);
			}
		}
	}
}
