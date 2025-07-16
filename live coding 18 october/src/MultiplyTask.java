public class MultiplyTask implements Runnable{
    private int[] arr;
    private int index;
    public MultiplyTask(int[] arr, int index){
        this.arr = arr;
        this.index = index;
    }
    public void run() {
        arr[index] *= 2;
    }
}
