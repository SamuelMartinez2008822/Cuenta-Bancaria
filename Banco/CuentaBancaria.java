package POO.Banco;

import java.util.Scanner;

public class CuentaBancaria {
    String titular;
    Integer numCuenta;
    Integer saldo;

    public CuentaBancaria(String titular, Integer numCuenta, Integer saldo) {
        this.titular = titular;
        this.numCuenta = numCuenta;
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(Integer monto) {
        saldo += monto;
        System.out.println("Depósito realizado");
    }

    public void retirar(Integer monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public void transferir(CuentaBancaria destino, Integer monto) {
        if (monto <= saldo) {
            saldo -= monto;
            destino.saldo += monto;
            System.out.println("Transferencia realizada con éxito");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public static void main(String[] args) {
        Scanner miCuenta = new Scanner(System.in);

        System.out.print("Ingrese un titular para la primer cuenta: ");
        String titular1 = miCuenta.nextLine();
        System.out.print("Ingrese el número de la primer cuenta: ");
        Integer numCuenta1 = miCuenta.nextInt();
        System.out.print("Ingrese el saldo inicial de la primer cuenta: ");
        Integer saldo1 = miCuenta.nextInt();
        miCuenta.nextLine();
        CuentaBancaria cuenta1 = new CuentaBancaria(titular1, numCuenta1, saldo1);

        System.out.print("Ingrese un titular para la segunda cuenta: ");
        String titular2 = miCuenta.nextLine();
        System.out.print("Ingrese el número de la segunda cuenta: ");
        Integer numCuenta2 = miCuenta.nextInt();
        System.out.print("Ingrese el saldo inicial de la segunda cuenta: ");
        Integer saldo2 = miCuenta.nextInt();
        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numCuenta2, saldo2);

        int opcion;
        do {
            System.out.println("\n Menú");
            System.out.println("1. Mostrar primer cuenta");
            System.out.println("2. Mostrar segunda cuenta");
            System.out.println("3. Depositar");
            System.out.println("4. Retirar");
            System.out.println("5. Transferir");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = miCuenta.nextInt();

            switch (opcion) {
                case 1:
                    cuenta1.mostrarDatos();
                    break;
                case 2:
                    cuenta2.mostrarDatos();
                    break;
                case 3:
                    System.out.print("Monto a depositar: ");
                    cuenta1.depositar(miCuenta.nextInt());
                    break;
                case 4:
                    System.out.print("Monto a retirar: ");
                    cuenta1.retirar(miCuenta.nextInt());
                    break;
                case 5:
                    System.out.print("Ingrese el número de cuenta destino: ");
                    Integer numDestino = miCuenta.nextInt();
                    CuentaBancaria destino = null;

                    if (numDestino.equals(cuenta1.numCuenta)) {
                        destino = cuenta1;
                    } else if (numDestino.equals(cuenta2.numCuenta)) {
                        destino = cuenta2;
                    } else {
                        System.out.println("Cuenta destino no encontrada.");
                        break;
                    }

                    System.out.print("Monto a transferir: ");
                    cuenta1.transferir(destino, miCuenta.nextInt());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        miCuenta.close();
    }
}
