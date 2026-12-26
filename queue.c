#include<stdio.h>
#define MAX 5
int queue[MAX];
int front = -1;
int rear = -1;

void enqueue() {
    int value;
     
    if (rear == MAX - 1) {
        printf("queue overflow! queue is full.\n");
    }else {
        printf("enter the element to insert:");
        scanf("%d", &value);
         
        if (front == -1) {
            front = 0;
        }
        rear++;
        queue[rear] = value;
        printf("%d inserted into the queue.\n", value);
    }
}

void dequeue() {
    if (front == -1 || front > rear) {
        printf("queue underflow! queue is empty.\n");
    } else {
        printf("%d deleted from the queue.\n",queue[front]);
        front++;
        if (front > rear) {
            front = -1;
            rear = -1;
        }
    }
}
void display() {
    int i;
    if (front == -1) {
        printf("queue is empty.\n");
    } else {
        printf("queue elements are: ");
        for (i = front; i <= rear; i++) {
            printf("%d ", queue[i]);
        }
        printf("\n");
    }
}
int main() {
    int choice;
    while(1) {
        printf("1. Enqueue\n");
        printf("2. Dqueue\n");
        printf("3. Display\n");
        printf("4. Exit\n");
        printf("enter your choice: ");
        scanf("%d", &choice);
        switch (choice) {
            case 1:
            enqueue();
            break;

            case 2:
            dequeue();
            break;

            case 3:
            display();
            break;

            case 4:
            printf("exiting program...\n");
            return 0;

            default:
            printf("invalid choice! please try again.\n");
        }   
    }
    return 0;
}
