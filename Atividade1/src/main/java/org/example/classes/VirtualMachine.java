package org.example.classes;

public class VirtualMachine {
    private int id;
    private OperatingSystem os;
    private NetworkCard networkCard;

    public VirtualMachine(int id) {
        this.id = id;
        this.os = new OperatingSystem(id);
        this.networkCard = new NetworkCard(this);
        System.out.println("Máquina virtual " + id + " foi criada.");
    }

    public int getId() {
        return id;
    }

    public NetworkCard getNetworkCard() {
        return networkCard;
    }

    public void generateSystemCall(SystemCall call) {
        System.out.println("VM " + id + ": Aplicação gerou uma chamada de sistema.");
        // Encaminha a chamada para o sistema operacional da VM
        os.handleSystemCall(call);
    }

    // Método para simular uma aplicação gerando uma requisição
    public void runApplication(String data) {
        System.out.println("VM " + id + ": Aplicação está em execução (modo usuário).");
        networkCard.receiveData(data);
    }
}
