package org.example.classes;

public class OperatingSystem {
    private int vmId;
    private String mode; // "user" ou "kernel"

    public OperatingSystem(int vmId) {
        this.vmId = vmId;
        this.mode = "user";
    }

    private void switchToKernelMode() {
        System.out.println("SO da VM " + vmId + ": Trocando para o modo núcleo.");
        this.mode = "kernel";
    }

    private void switchToUserMode() {
        System.out.println("SO da VM " + vmId + ": Trocando para o modo usuário.");
        this.mode = "user";
    }

    public void handleSystemCall(SystemCall call) {
        // A chamada de sistema é tratada no modo núcleo
        switchToKernelMode();
        System.out.println("SO da VM " + vmId + ": Atendendo 6a chamada de sistema de tipo '" + call.getType() + "'.");

        if (call.getType().equals(SystemCall.RECEIVE_DATA)) {
            System.out.println("SO da VM " + vmId + ": Processando dados recebidos - '" + call.getData() + "'.");
        }

        switchToUserMode();
        System.out.println("SO da VM " + vmId + ": Chamada de sistema tratada com sucesso.");
    }
}
