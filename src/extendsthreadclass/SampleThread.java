package extendsthreadclass;

public class SampleThread extends Thread {

    public SampleThread() {
        start();
    }

    @Override
    public void run() {
        try {
            System.out.println("Part2 - printing the numbers in descending order 10-1");
            for (int j = 10; j >= 1; j--) {
                System.out.println("j is : " + j);
                Thread.sleep(1);
            }
        }catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage());
        }
    }
}
