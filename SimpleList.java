public class SimpleList<T> {
	 private SimpleNode<T> head;
	 private int size;

   public SimpleList() {
     this.head = null;
     this.size = 0;
   }

   public boolean isEmpty() {
     return head == null;
   }

   public int size() {
     return this.size;
   }

   public void addFirst(T dato) {
     if (this.isEmpty()) {
       this.head = new SimpleNode<T>(dato);
       this.size = 1;
     } else {
       SimpleNode<T> nuevo = new SimpleNode<T>(dato, head);
       this.head = nuevo;
       this.size += 1;
     }
   }

   public void addLast(T dato) {
     if (this.isEmpty()) {
       this.head = new SimpleNode<T>(dato);
       this.size = 1;
     } else {
       SimpleNode<T> aux = head;
       while (aux.next != null)
 			   aux = aux.next;
       aux.next = new SimpleNode<T>(dato);
 			 size += 1;
     }
   }
   public void add(T dato,int n){
    if(n<=size){
      if(n<=1){
        this.addFirst(dato);
      }else{
        int contador = 1;
        SimpleNode<T> aux = head;
        SimpleNode<T> aux2 = head;
        while(contador!=n){
          if(contador==n-2){
            aux2 = aux.next;
          }
          aux = aux.next;
          contador+=1;
        }
        aux2.next = new SimpleNode<T>(dato,aux);
      }

    }else{
      //System.out.println("Ingreso un numero mayor al tamaño por lo que se agregara al final");
      this.addLast(dato);
    }
   }

   public String toString() {
     String s = "|->";
     if (!this.isEmpty()) {
       s += this.head.toString();
     }
     return s;
   }

}
