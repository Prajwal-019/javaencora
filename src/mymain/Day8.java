package mymain;

class ClassRoom{
	synchronized void takingClass(int num) {
		for(int i=1;i<=10;i++) {
			System.out.println(num*i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class TeacherOne extends Thread{
	ClassRoom classRoom;
	public TeacherOne(ClassRoom classRoom) {
		this.classRoom =classRoom;
	}
	@Override
	public void run() {
		super.run();
		classRoom.takingClass(5);
	}
}

class TeacherTwo extends Thread{
	ClassRoom classRoom;
	public TeacherTwo(ClassRoom classRoom) {
		this.classRoom =classRoom;
	}
	@Override
	public void run() {
		super.run();
		classRoom.takingClass(100);
	}
}
	

public class Day8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		var classRoom =new ClassRoom();
		var teacher1= new TeacherOne(classRoom);
		var teacher2= new TeacherTwo(classRoom);
		
		
		teacher1.start();
		teacher2.start();
		
		try {
			teacher1.join();
			teacher2.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}

	}

}
