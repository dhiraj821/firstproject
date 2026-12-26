#include <stdio.h>
#include <stdlib.h>
typedef struct
{
    int pid;
    int btime;
    int wtime;
} sp;
int main()
{int 
 i, j, n, tbm = 0, towtwtime = 0, tottime = 0;
    sp *p, t;
    printf("\nSJF Scheduling...\n");
    printf("Enter the no of process: ");
    scanf("%d", &n);
    p = (sp *)malloc(sizeof(sp) * n); 
    printf("\nEnter the burst time\n");
    { for(int i=0;i<n;i++)
        printf("\nProcess %d\t", i + 1);
        scanf("%d", &p[i].btime);
        p[i].pid = i + 1;
        p[i].wtime = 0;
    }
    for (i = 0; i < n; i++)
    {
        for (j = i + 1; j < n; j++)
        {
            if (p[i].btime > p[j].btime)
            {
                t = p[i];
                p[i] = p[j];
                p[j] = t;
            }
        }
    }
    printf("\nProcess scheduling\n");
    printf("\nProcess\tBurst time\tWaiting time\tTurnaround time\n");
    for (i = 0; i < n; i++)
    {
        towtwtime += p[i].wtime = tbm;
        tbm += p[i].btime;
        tottime = tbm + towtwtime;
        printf("\n%d\t%d\t\t%d\t\t%d",
               p[i].pid,
               p[i].btime,
               p[i].wtime,
               tbm);
    }
    printf("\n\nTotal waiting time : %d", towtwtime);
    printf("\nAverage waiting time : %f", (float)towtwtime / n);
    printf("\nTotal turn around time : %d", tottime);
    printf("\nAverage turn around time : %f", (float)tottime / n);
    free(p);
    return 0;
}