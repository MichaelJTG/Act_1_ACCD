import model.Cliente;
import model.Pedido;

import java.io.*;
import java.util.ArrayList;


public class Operaciones {

    /*

            METODOS PARA EL CSV

    */
    public void exportarClientes(String path) {
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        listaClientes.add(new Cliente(11,"Juan","Juan@gmail.com"));
        listaClientes.add(new Cliente(12,"Pedro","Pedro@gmail.com"));
        listaClientes.add(new Cliente(13,"Ramon","Ramon@gmail.com"));

        File file = new File(path);
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(file,true));
            printWriter.println("id,nombre,correo");
            for (Cliente cliente : listaClientes) {
                printWriter.println(cliente);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            printWriter.close();
        }

        for (Cliente cliente: listaClientes){
            System.out.println(cliente);
        }
    }

    public void exportarPedido(String path) {
        ArrayList<Pedido> listaPedidos = new ArrayList<>();
        listaPedidos.add(new Pedido(1,11,"Galletas",50));
        listaPedidos.add(new Pedido(2,12,"Chocolates 70%",100));
        listaPedidos.add(new Pedido(3,13,"Melon",20));
        listaPedidos.add(new Pedido(4,14,"Harina",150));
        listaPedidos.add(new Pedido(5,15,"Hielo",50));


        File file = new File(path);
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(file,true));
            printWriter.println("id,idCliente,producto,cantidad");
            for (Pedido pedido : listaPedidos) {
                printWriter.println(pedido);
            }
        } catch (IOException  e) {
            throw new RuntimeException(e);
        } finally {
            printWriter.close();
        }

        for (Pedido pedido : listaPedidos){
            System.out.println(pedido);
        }
    }
    /*

            METODOS PARA EL OBJETOS

         File (.dat) -> FileOutputStream(fos) -> ObjectOutputStrem(oos)

         File (.dat)=Archivo del que queremos sacar la informacion
         FileOutputStream(fos) = Ponemos en salida de datos
         ObjectOutputStrem(oos) = modo salida de OBJETO/OS
    */

    public void escribirObjetoCliente(String path) {
        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        ArrayList<Cliente> listaClientes = new ArrayList<>();
        listaClientes.add(new Cliente(11,"Juan","Juan@gmail.com"));
        listaClientes.add(new Cliente(12,"Pedro","Pedro@gmail.com"));
        listaClientes.add(new Cliente(13,"Ramon","Ramon@gmail.com"));


        try {
            fos =new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(listaClientes);


        } catch (FileNotFoundException e) {
            System.out.println("El fichero no existe ");
        } catch (IOException e) {
            System.out.println("No tienes permisos para escribir el objeto");
        }finally {
            try {
                oos.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar el fichero");
            }
        }
    }

    public void escribirObjetoPedido(String path) {
        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        ArrayList<Pedido> listaPedidos = new ArrayList<>();
        listaPedidos.add(new Pedido(1,11,"Galletas",50));
        listaPedidos.add(new Pedido(2,12,"Chocolates 70%",100));
        listaPedidos.add(new Pedido(3,13,"Melon",20));
        listaPedidos.add(new Pedido(4,14,"Harina",150));
        listaPedidos.add(new Pedido(5,15,"Hielo",50));


        try {
            fos =new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(listaPedidos);


        } catch (FileNotFoundException e) {
            System.out.println("El fichero no existe ");
        } catch (IOException e) {
            System.out.println("No tienes permisos para escribir el objeto");
        }finally {
            try {
                oos.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar el fichero");
            }
        }
    }



    public void leerObjetoCliente(String path) {
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);

            ArrayList<Cliente> listaClientes = (ArrayList<Cliente>) ois.readObject();
            for (Cliente cliente : listaClientes) {
                System.out.println(cliente);
            }

        } catch (FileNotFoundException e) {
            System.out.println("El fichero no existe ");
        } catch (IOException e) {
            System.out.println("No tienes permisos para leer el objeto");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura");
        } finally {
            try {
                fis.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar la lectura del fichero");
            }
        }
    }


    public void leerObjetoPedido(String path) {
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);

            ArrayList<Pedido> listaPedido=(ArrayList<Pedido>)ois.readObject();
            for (Pedido pedido : listaPedido) {
                System.out.println(pedido);
            }

        } catch (FileNotFoundException e) {
            System.out.println("El fichero no existe ");
        } catch (IOException e) {
            System.out.println("No tienes permisos para leer el objeto");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura");
        } finally {
            try {
                fis.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar la lectura del fichero");
            }
        }
    }

}
