public class Main {

    private Channel channel;

    public void communicate(ChannelFactory factory) {
        channel = factory.create();
        channel.getMessage();
    }

    public static void main(String[] args) {
        Main client = new Main();

        System.out.println("--- Testando com a fábrica TCP ---");
        ChannelFactory tcpFactory = new TCPChannelFactory();
        client.communicate(tcpFactory);

        System.out.println("\n--- Testando com a fábrica UDP ---");
        ChannelFactory udpFactory = new UDPChannelFactory();
        client.communicate(udpFactory);
    }
}