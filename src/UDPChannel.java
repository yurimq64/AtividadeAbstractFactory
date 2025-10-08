public class UDPChannel implements Channel {
    @Override
    public void getMessage() {
        System.out.println("Estamos usando o protocolo UDP para obter a mensagem.");
    }
}