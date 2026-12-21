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

    - Fixed Thread Pool:
        - creates a specified fixed number of threads called worker threads.
        - when a new task comes and if no threads are available then the task gets stored in worker queue and worker queue is unbound.
        - when ever a worker thread gets free, a task is assigned to that thread.
        - Threads are reused hence reduces the overhead.
        - How to choose the number of threads to create? we do performance testing with different number and choose best number.

    - Cached Thread Pool:
        - No upper bound in thread creation.
        - Whenever a new task comes a new thread is created, if no thread is free. If a thread is available then it doesn't create a new thread.
        - There wont be a worker queue here.
        - it performs worst for huge tasks. As it creates new threads, maintains thread pool, also checks if thread is available.
        - When we have I/O bound task, we cant wait for any thread availability then we need cached pool. we can keep user's waiting. we also need cached pool for short lived task.

    I/O bound tasks are the one which requires user input to give output. Hence print is not I/O task, it is CPU task.

### Callables

- it is used when we want return value.
- it provides call() which can return a value of the type defined by you. call() provides a generic return type hence you need to specify the return value type when you define it.
- we submit the task and get a Future object whcih is promise in the form of future token, when we give the future token to get the return value.
- Pizza analogy: you submit an pizza order, they give you a promse in the form of token that they will give you pizza in future when ready.
- when the pizza will be ready, you give the token and get the pizza.

- You use execute when you dont want to block a thread i.e when you dont want to wait for any return value, you use submit when you want to block a thread and wait to get a return value from another thread task.
- when you use runnable interface, then once adder finishes the task then it will not wait for subtracter thread, the main thread will proceed and complete.

### Problem of synchronization

- when a adder thread and subtractor thread run parallely, and switching out of thread from core, the thread might read wrong values and update wrong values.

- Race condition: both threads are racing to complete their task.
- Critical section: piece of code where threads are tryign to access some shared value or resources.
- Context switching: threads swithced any time during the thread doing the task hence leaves the task incomplete.

Locking: we can solve this problem using lock.
Adder comes and gets the lock and manipulates the value and get switched out. Subtractor comes but it cant access the shared resource as the Adder has not released the lock.

lock()
value
unlock()

this i called explicit locking and can have human error when programmer forget to unlock.

syntactical sugar: synchronized(value) : takes care of both locking and unlocking.
you do not need Lock object.
if the task is not completed yet it will release the lock after some time. (Need to check fact)

- when we have a block of code to be synchronized then you can create a function of that block of code and make it a synchronized method.
- synchronized is actually applied on the object so in practice the object of Value gets locked so when Adder thread has locked the Value object then subtract cannot get Value object to call decrement().


### Producer and Consumer problem:

- We have a store with 5 slots.
- We create 8 producers to produce items inside a store.
- We create 20 consumers to consume the produced item.
- such that at any time either a producer can produce an item in any slot if we have an empty slot (items < 5) or a consumer can consume an item in a slot if atleast 1 slot has an item (items > 0). Both cannot enter a slot together to produce and consume at a time.
- So this way, at any time, we can only have total of 5 threads i.e (producer + consumer) <= 5
- When we synchronize the item producing and item consuming block, i.e lock the store object, it locks entre store so at any time only one thread can be inside the store although we can have max 5 threads. Also, now the production and consumption has become a sequential job.

- **Mutex** : Mutual exclusion, only one thread is allowed inside the critical section. all synchronized blocks allow only 1 thread inside the critical section.
- Above implementation is a mutex, but we want to have more than 1 thread inside the store(monitor) at any given time. Hence, we need semaphores. 

### Semaphores

- When you want to allow multiple threads inside critical section then you implement semaphores.

- when store opens, we can have 5 producers and 0 consumers.
In a producer task:
    - when a producer enter a slot in store, we decrement producer as now only 4 producers are remained to enter the store.
    - Entered producer will add an item.
    - Now since an item is available to consume, we can allow the consumer to consume an item so we increment the consumer.
In a consumer task:
    - since a consumer will consume an item, so we decrement the consumer.
    - remove an item.
    - now since after consumer consumed an item, an empty slot is created so we can allow a producer to produce an item so we increment the producer.
    - Technically, semaphores are the locks, so when a producer enters the store, we say a lock is acquired and it produces an item, and then an item is available for consumer to consume so we signal the consumer.
    - So a decrement operation is said to acquire lock and increment is said to signal or release the lock on the critical section or monitor.

Basically, in each task we update the count of producer and consumer, so that, a producer task thread can notify the other task that x number of consumers can consume the items at this instance of time and we notify the producer task thread that the consumer has consumed an item so at this instance of time x number of producers canbe allowed to enter store to produce an item.

    - List<Object> items; // not thread safe, so although we use semaphores , at any time we multiple producer threads, which reads the same index and try to add an item at same index. similarly, consumer will try to remive item from list.
    - Although, we use semaphores we are not able to avoid the race condition on the list object and list object is still our shared object. Which means, semaphores only controls the number of threads inside the shared object. Also when you want to control the sequencing or order of execution of tasks then we als owe can control it using semaphores. 

### Practical use cases:

- Semaphores: we want to limit the database connections to 1000, so we can create a connect semaphore to 1000 and release semaphore to 0, so when you make 1 DB connection, we acquire 1 connect semaphore and perform queries and then release the release semaphore.
- 

### Doubts

- if we have Object class which can hold every type of object then why do we need generics
- difference between mutex & semphore.
- if we want to use thread safe data structure, then we use concurrent DS, so semaphore is also doing a synchronization along with the control the number of threads and execution sequence.
- is it always any object that we want to synchornize or some set of instructions like printing foo and the bar.
