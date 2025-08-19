package org.example.classes;

public class NetworkCard {
    private VirtualMachine vm;

    public NetworkCard(VirtualMachine vm) {
        this.vm = vm;
    }

    public void receiveData(String data) {
        System.out.println("Placa de rede da VM " + vm.getId() + " recebeu um pacote de dados: '" + data + "'");
        // Gera uma interrupção, disparando a chamada de sistema para o SO da VM
        vm.generateSystemCall(new SystemCall(SystemCall.RECEIVE_DATA, data));
    }
}