package org.example.classes;

import java.util.ArrayList;
import java.util.List;

public class Hypervisor {
    private List<VirtualMachine> virtualMachines;

    public Hypervisor() {
        this.virtualMachines = new ArrayList<>();
        System.out.println("Hypervisor inicializado.");
    }

    public void addVirtualMachine(VirtualMachine vm) {
        this.virtualMachines.add(vm);
        System.out.println("Hypervisor: Adicionou a VM " + vm.getId() + " à lista.");
    }

    public void sendDataToVm(int vmId, String data) {
        System.out.println("Hypervisor: Encaminhando dados para a VM " + vmId + ".");
        for (VirtualMachine vm : virtualMachines) {
            if (vm.getId() == vmId) {
                // O hypervisor simula o envio de dados para a placa de rede da VM
                vm.getNetworkCard().receiveData(data);
                return;
            }
        }
        System.out.println("Hypervisor: VM " + vmId + " não encontrada.");
    }
}