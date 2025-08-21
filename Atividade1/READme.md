*Simulação OO de Chamadas de
Sistema em um Hipervisor Nativo com Máquinas Virtuais*


Desenvolver uma aplicação
orientada a objetos que simule o funcionamento de um sistema operacional
rodando sobre um hipervisor nativo, no qual:
Há duas máquinas virtuais executando.
Cada máquina pode gerar uma chamada de sistema em
modo usuário, que será encaminhada para o modo núcleo do
sistema operacional.
O cenário simula especificamente a recepção de
dados em uma placa de rede.

*Descrição*

Implemente as seguintes classes:

Classe Hypervisor

Responsável por gerenciar múltiplas máquinas
virtuais.
Mantém uma lista de VirtualMachines em
execução.
Encaminha chamadas de sistema feitas pelas VMs para
o SO correspondente.

Classe VirtualMachine
Representa uma máquina virtual.
Executa aplicações em modo usuário.
Ao precisar receber dados da rede, gera uma SystemCall
que deve ser tratada pelo SO da VM.

Classe OperatingSystem
Representa o sistema operacional rodando dentro
da VM.
Tem dois níveis:

Modo Usuário → onde as aplicações rodam.
Modo Núcleo → onde chamadas de sistema são
atendidas.

Deve conter um método handleSystemCall(SystemCall
call) que trata pedidos.

Classe NetworkCard
Simula a placa de rede da VM.
Possui um método receiveData(String data) que gera
uma interrupção, disparando a chamada de sistema para o SO.

Classe SystemCall
Representa uma requisição de serviço do modo
usuário para o modo núcleo.
Contém informações como tipo da chamada (RECEIVE_DATA)
e dados recebidos.

*Fluxo da Simulação*


A NetworkCard de uma VM recebe um pacote de
dados (ex.: "Hello VM1").
Isso gera uma SystemCall em modo usuário.
A VM envia a chamada ao seu OperatingSystem,
que troca para modo núcleo.
O OperatingSystem processa a chamada (handleSystemCall)
e imprime/loga o dado recebido.
O Hypervisor mantém duas VMs ativas, ambas
podem receber dados da rede.


*Exemplo de saída de simulação:*

[VM Usuário - VM1] Requisitando
acesso à rede...
[NetworkCard] Dados recebidos: Hello from
network to VM1
[OS Núcleo - VM1_OS] Atendendo
chamada: RECEIVE_DATA
[OS Núcleo - VM1_OS] Processando
dados recebidos: Hello from network to VM1!


--------------------------------------------------


[VM Usuário - VM2] Requisitando
acesso à rede...
[NetworkCard] Dados recebidos:
Ping request to VM2
[OS Núcleo - VM2_OS] Atendendo
chamada: RECEIVE_DATA
[OS Núcleo - VM2_OS] Processando
dados recebidos: Ping request to VM2