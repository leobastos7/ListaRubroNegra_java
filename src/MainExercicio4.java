public class MainExercicio4
{
	public static void main(String args[])
	{
		RedBlackBST<Integer, String> rb = new RedBlackBST<Integer, String>();

		rb.put(10, "dez");
		rb.put(20, "vinte");
		rb.put(5, "cinco");

		// teste: cinco (último inserido), dez, dez (mesmo nó de novo), null
		System.out.println("get(5)  = " + rb.get(5));
		System.out.println("get(10) = " + rb.get(10));
		System.out.println("get(10) = " + rb.get(10));
		System.out.println("get(7)  = " + rb.get(7));

		// teste: DEZ, depois null (o nó guardado foi removido)
		rb.put(10, "DEZ");
		System.out.println("get(10) = " + rb.get(10));
		rb.delete(10);
		System.out.println("get(10) = " + rb.get(10));
		System.out.println("get(20) = " + rb.get(20));
	}
}
