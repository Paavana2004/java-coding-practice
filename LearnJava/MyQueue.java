public class MyQueue {
    private int[] values;
    private int first = 0;
    private int last = 0;
    private int size = 0;
    private int count = 0;

    public MyQueue(int size) {
        this.size = size;
        this.values = new int[size];
    }

    public int enqueue(int value) {
        // queue if full
        if (this.count == this.size) {
            return -1;
        }
        // queue is full but i have space at start
        // last has reacheed end , but count is lesss than the size
        if (this.last == this.size && this.first > 0) {
            // shift the elemnts to start
            // start is zero
            // first is the middle
            // loop for count times
            for (int i = 1; i <= this.count; i++) {
                // Source this.first copy it to zero
                this.values[i] = this.values[this.first + i];
            }
            this.first = 0;

        }
        this.values[this.last] = value;
        this.last++;
        this.count++;
        return 0;
    }

    public int dequeue() {
        if (this.count == 0) {
            return 0;
        }
        int index = this.first;
        this.first++;
        return this.values[index];
    }

    public boolean isEmpty() {
        /*
         * if (first == last && first == 0) {
         * return true;
         * }
         * if (first > last) {
         * return true;
         * }
         * return false;
         */

        /*
         * if(this.count == 0){
         * return true;
         * }
         * return false;
         */
        return (this.count == 0);
    }

    public int getCount() {
        return this.count;
    }
}
