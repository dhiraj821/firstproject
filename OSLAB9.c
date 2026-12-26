#include <stdio.h>
#include <stdlib.h>

int main() {
    int n, m;

    // Read the number of processes
    printf("Enter number of processes: ");
    if (scanf("%d", &n) != 1 || n <= 0) {
        fprintf(stderr, "Invalid number of processes.\n");
        return 1;
    }

    // Read the number of resource types
    printf("Enter number of resource types: ");
    if (scanf("%d", &m) != 1 || m <= 0) {
        fprintf(stderr, "Invalid number of resources.\n");
        return 1;
    }

    int i, j;

    // Allocate matrices/vectors dynamically
    int **Allocation = malloc(n * sizeof(int *));
    int **Max = malloc(n * sizeof(int *));
    int **Need = malloc(n * sizeof(int *));
    for (i = 0; i < n; ++i) {
        Allocation[i] = malloc(m * sizeof(int));
        Max[i] = malloc(m * sizeof(int));
        Need[i] = malloc(m * sizeof(int));
    }

    int *Available = malloc(m * sizeof(int));
    int *Work = malloc(m * sizeof(int));
    int *Finish = malloc(n * sizeof(int));

    // Read Allocation matrix
    printf("Enter Allocation matrix (rows = processes, columns = resources):\n");
    for (i = 0; i < n; ++i) {
        printf("Allocation P%d: ", i);
        for (j = 0; j < m; ++j) {
            if (scanf("%d", &Allocation[i][j]) != 1) {
                fprintf(stderr, "Invalid input.\n");
                return 1;
            }
            if (Allocation[i][j] < 0) {
                fprintf(stderr, "Allocation cannot be negative.\n");
                return 1;
            }
        }
    }

    // Read Max matrix and calculate Need matrix
    printf("Enter Max matrix (rows = processes, columns = resources):\n");
    for (i = 0; i < n; ++i) {
        printf("Max P%d: ", i);
        for (j = 0; j < m; ++j) {
            if (scanf("%d", &Max[i][j]) != 1) {
                fprintf(stderr, "Invalid input.\n");
                return 1;
            }
            if (Max[i][j] < 0) {
                fprintf(stderr, "Max cannot be negative.\n");
                return 1;
            }
            if (Max[i][j] < Allocation[i][j]) {
                fprintf(stderr, "Error: Max < Allocation for process %d resource %d\n", i, j);
                return 1;
            }
            Need[i][j] = Max[i][j] - Allocation[i][j];
        }
    }

    // Read Available vector
    printf("Enter Available vector (available instances of each resource):\nAvailable: ");
    for (j = 0; j < m; ++j) {
        if (scanf("%d", &Available[j]) != 1) {
            fprintf(stderr, "Invalid input.\n");
            return 1;
        }
        if (Available[j] < 0) {
            fprintf(stderr, "Available cannot be negative.\n");
            return 1;
        }
        Work[j] = Available[j];
    }

    // Initialize Finish array
    for (i = 0; i < n; ++i) {
        Finish[i] = 0;
    }

    // Deadlock detection (Safety) algorithm
    int changed = 1;
    while (changed) {
        changed = 0;
        for (i = 0; i < n; ++i) {
            if (!Finish[i]) {
                int canFinish = 1;
                for (j = 0; j < m; ++j) {
                    if (Need[i][j] > Work[j]) {
                        canFinish = 0;
                        break;
                    }
                }
                if (canFinish) {
                    // Pretend process i finishes and releases its allocation
                    Finish[i] = 1;
                    changed = 1;
                    for (j = 0; j < m; ++j) {
                        Work[j] += Allocation[i][j];
                    }
                    // For debugging/trace purposes, show the execution sequence
                    printf("Process P%d can finish; releasing its allocation.\n", i);
                }
            }
        }
    }

    // Collect deadlocked processes
    int deadlock_count = 0;
    for (i = 0; i < n; ++i) {
        if (!Finish[i]) {
            deadlock_count++;
        }
    }

    if (deadlock_count == 0) {
        printf("\nNo deadlock detected. All processes can finish.\n");
    } else {
        printf("\nDeadlock detected! %d process(es) are deadlocked:\n", deadlock_count);
        for (i = 0; i < n; ++i) {
            if (!Finish[i]) {
                printf("P%d ", i);
            }
        }
        printf("\n");
    }

    // Free allocated memory
    for (i = 0; i < n; ++i) {
        free(Allocation[i]);
        free(Max[i]);
        free(Need[i]);
    }
    free(Allocation);
    free(Max);
    free(Need);
    free(Available);
    free(Work);
    free(Finish);

    return 0;
}