package mymain;


class SenderMessage{
	void sendingMessage(String msg) {
		synchronized (this) {
			System.out.println("Sending message " + msg);
			try {
				Thread.sleep(3000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Sent Message");
	}
}


class SenderThread extends Thread{
	SenderMessage senderMessage;
	String msg;
	public SenderThread(SenderMessage senderMessage, String msg) {
		super();
		this.senderMessage =senderMessage;
		this.msg=msg;
	}
	
	@Override
	public void run() {
		super.run();
		senderMessage.sendingMessage( "hello " + msg);
		
		
	}
}
public class Day8c {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		var senderMessage = new SenderMessage();
		var senderOne = new SenderThread(senderMessage,"sarika");
		var senderTwo = new SenderThread(senderMessage,"siri");
		
		senderOne.start();
		senderTwo.start();

	}

}
