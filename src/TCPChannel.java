public class TCPChannel implements Channel {
    @Override
    public void getMessage() {
        System.out.println("Estamos usando o protocolo TCP para obter a mensagem.");
    }
}