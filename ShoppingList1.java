import java.util.Scanner;
import java.util.ArrayList;

public class ShoppingList1 {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();
        int option;
        Scanner sc = new Scanner(System.in);
        boolean test = true;
        
            while(test){
                System.out.println("Menú de tu Lista de Compras");
                System.out.println("1. Ver Productos");
                System.out.println("2. Buscar Producto");
                System.out.println("3. Eliminar Producto");
                System.out.println("4. Agregar Producto");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
            option = sc.nextInt();
            sc.nextLine(); // limpia los enters

            switch (option) {
                case 1:
                    if(shoppingList.isEmpty()) {
                        System.out.println("no hay productos en la lista");
                    } else {
                        System.out.println("Tus productos son: ");
                    }
                    for (String p: shoppingList) {
                        System.out.println("- " + p);

                    }
                    
                    break;
                case 2:
                    System.out.println("Que producto deseas buscar?");
                    String encontrarProducto = sc.nextLine();
                    if(shoppingList.contains(encontrarProducto)) {
                        System.out.println(encontrarProducto + " si esta en la lista");
                    }
                    else {
                        System.out.println(encontrarProducto + "no esta en la lista");
                    }
                    break;
                case 3:
                    System.out.println("Que producto deseas Eliminar?");
                     String eliminar= sc.nextLine() ;
                     shoppingList.remove(eliminar);                  
                    break;
                case 4:
                    System.out.println("Que producto deseas agregar?");
                    String agregar = sc.nextLine();
                    shoppingList.add(agregar);
                    break;
                case 5 :
                     test = false;
                System.out.println("Quieres agregar otra lista? (s/n)");
                String follow = sc.next();
                if(follow.contains("s")){

                   test= true;
                }else{
                    System.out.println("Hasta la proxima");
                }            
            }
            }
sc.close();            
        }
    }
