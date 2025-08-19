package org.example;

import org.example.classes.Hypervisor;
import org.example.classes.VirtualMachine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Início da Simulação ---");

        // 1. Instanciar o Hypervisor
        Hypervisor hypervisor = new Hypervisor();

        // 2. Criar e adicionar duas VMs ao hypervisor
        VirtualMachine vm1 = new VirtualMachine(1);
        VirtualMachine vm2 = new VirtualMachine(2);

        hypervisor.addVirtualMachine(vm1);
        hypervisor.addVirtualMachine(vm2);

        System.out.println("\n--- VM1 recebe dados da rede ---");
        // 3. Simular o envio de dados para a VM1, partindo do Hypervisor
        hypervisor.sendDataToVm(1, "Hello VM1!");

        System.out.println("\n--- VM2 recebe dados da rede ---");
        // 4. Simular o envio de dados para a VM2
        hypervisor.sendDataToVm(2, "Hello VM2!");

        System.out.println("\n--- Simulação Concluída ---");
    }
}