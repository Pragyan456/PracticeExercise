package example.deisgnSample;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ProcessingQueue {
    /*
    4 parallel producers producing letters, A, B C, D producing to single processing queue
    4 parallel processors processing produced element by producers
    barrier for every batch of elements produced by 4 processors and then produce to output
    one consumer consuming output - print to console
     */
    public static void main(String[] args) throws InterruptedException {
        ProcessingQueue processingQueue = new ProcessingQueue();
        processingQueue.start();
        processingQueue.join();
        System.out.println("Finished processing");
        System.out.println("Processing queue size: " + processingQueue.queue.size());
        processingQueue.queue.forEach(System.out::println);
        System.out.println("---------------------------------------------");
        System.out.println("Output size: " + processingQueue.output.size());
        processingQueue.output.forEach(System.out::println);
        System.out.println("---------------------------------------------");
        System.out.println("Finished waiting for threads to finish");
        processingQueue.consumer.interrupt();
        System.out.println("Consumer interrupted");
    }
    private final Queue<Character> queue = new ConcurrentLinkedQueue<>();
    private final Queue<Character> output = new ConcurrentLinkedQueue<>();
    private final Thread[] producers = new Thread[4];
    private final Thread[] processors = new Thread[4];

    private final Thread consumer = new Thread(() -> {
        while (!Thread.interrupted()) {
            if (!output.isEmpty()) {
                System.out.println("Consuming: " + output.poll());
            }
        }
    });

    public void start() {
        for (int i = 0; i < 4; i++) {
            int finalI = i;
            producers[i] = new Thread(() -> {
                for (int j = 0; j < 10; j++) {
                    queue.add((char) ('A' + finalI));
                }
            });
            producers[i].start();
        }

        for (int i = 0; i < 4; i++) {
            processors[i] = new Thread(() -> {
                while (!Thread.interrupted()) {
                    if (!queue.isEmpty()) {
                        output.add(queue.poll());
                    }
                }
            });
            processors[i].start();
        }

        consumer.start();
    }

    public void join() throws InterruptedException {
        for (int i = 0; i < 4; i++) {
            producers[i].join();
        }

        for (int i = 0; i < 4; i++) {
            processors[i].interrupt();
            processors[i].join();
        }

        consumer.join();
        consumer.interrupt();
        for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();
        producers[2].join();
        producers[3].join();
        consumer.join();
        consumer.interrupt();

        for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();


        producers[2].join();
        producers[3].join();
        consumer.join();
        consumer.interrupt();
        for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();
        producers[2].join();
        producers[3].join();
        consumer.join();
        consumer.interrupt();
        for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();

        producers[2].join();
        producers[3].join();
        consumer.join();
        consumer.interrupt();
        for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();
        producers[2].join();
        producers[3].join();
        consumer.join();
        consumer.interrupt();
            for (int i = 0; i < 4; i++) {
            processors[i].join();
        }
        producers[0].join();
        producers[1].join();
    }


}
