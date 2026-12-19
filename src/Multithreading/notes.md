### Processes and Threads:

1. when we bring the program into the RAM to run it, it becomes a process. 
2. CPU is 2.2 GHz means it can execute 2.2 ^ 9 instructions per second
3. PCB - process control block.
PCB is a data structure which stores entire info of a process: pid, registers, list of variables used by process, program counter - pointer to next instruction to be executed, Threads
4. Process is itself not runnable, a CPU cannot execute a process. 

What does a CPU execute? -  it executes thread.

### Thread:
1. It is a unit of CPU execution. it is an executable unit of CPU.

    Example:
    IntelliJ is a process, I/O, code suggestion, compilation, etc are the threads.
    I/O has highest priority.

2. A process has atleast one thread.
3. Each core is used to execute one thread.
i3 - 4  cores, i5 - 8 cores, i7 - 8 + hyperthreads(splits a physical core into 2 cores)
4. Although we have only 8 cores but there are 1000s threads running in these. 
It is possible due to context switching. a thread is executed for sometime and then switched out of a core and another thresd is given core to execute. This happens very fast so we feel like our program is running continuously.
5. Threads are async


### Concurrency and Parallelism:

- Case 1: Singel core - no context swicthing, having 3 threads t1, t2, t3
t1 executes completely and then t2 and t3 executes compoletely. But if t1 takes 100 years to execute then t2, t3 will be waiting forever to get core to execute. it is called starvation.
It is neither concurrency & parallelism. it is sequential system

- Case 2: Single core - WITH context switching
t1 - executes for little while and gets switched out. t2 executes for little while and then switched.
so at any given point of time only one thread is progressing. and all 3 threads will be partially executed at any given point of time.
This is called concurrency.

- Case 3: Multi core and multi thread system with context switching
4 cores - C1, C2, C3, C4 and 10 threads
At any given time there will be 4 threads making progress hence its called parallelism
At any given time all 10 threads will be partially executed.

So concurrency happens wihtin 1 core and parallelism happens between multi cores

1. During context switching the OS saves the state of a thread.
2. if t1 takes 3 secs and t2 takes 5 secs to completely execute then in context switched environment, it will take more than 8 secs to complete. the extra time is for saving and loading the thread and its context.

### Steps to create a thread in java

Java has an inbuilt class called Thread which expects you to give a thread as task.

- Define a class
- Convert it to a task - class implements the Runnable interface.
- Hand over the task to a thread to execute it.

Why t.start() and why not t.run():

- start() is used to allocate memory, cpu scheduler, give it to the OS, etc and then run the thread so start() does every setup for a thread lifecycle and then internally executes run().


### Thread Pools

- a collection of threads
- types : Fixed Thread pool, Cached Thread pool.
- ExecuterService is used to create the thread pools
- after thread pool is created, assign task to the thread pool which will then assign the task to the available thread. this is done using submit() method.


