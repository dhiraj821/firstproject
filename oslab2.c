#include <stdio.h>
#include <stdlib.h>
typedef struct
{
    int pno;
    int pri;
    int btime;
    int wtime;
    int ttime;
} sp;
int main()
{
    int i, j, n;
    int tbm = 0, towtwtime = 0, tottime = 0;
    sp *p, *t;
    printf("\nPRIORITY SCHEDULING\n");
    printf("\nEnter the no of processes: ");
    scanf("%d", &n);
    p = (sp *)malloc(sizeof(sp) * n);
    printf("\nEnter the burst time and priority:\n");
    for (i = 0; i < n; i++)
    {
        printf("\nProcess %d: ", i + 1);
        scanf("%d%d", &p[i].btime, &p[i].pri);
        p[i].pno = i + 1;
        p[i].wtime = 0;
        p[i].ttime = 0;
    }
    for (i = 0; i < n - 1; i++)
    {
        for (j = i + 1; j < n; j++)
        {
            if (p[i].pri > p[j].pri)
            {
                t = &p[i];
                p[i] = p[j];
                p[j] = *t;
            }
        }
    }
    printf("\nProcess\tBurst Time\tPriority\tWaiting Time\tTurnaround Time\n");
    for (i = 0; i < n; i++)
    {
        p[i].wtime = tbm;
        p[i].ttime = p[i].wtime + p[i].btime;

        towtwtime += p[i].wtime;
        tottime += p[i].ttime;

        tbm += p[i].btime;

        printf("%d\t%d\t\t%d\t\t%d\t\t%d\n",
               p[i].pno,
               p[i].btime,
               p[i].pri,
               p[i].wtime,
               p[i].ttime);
    }
    printf("\nTotal waiting time: %d", towtwtime);
    printf("\nAverage waiting time: %.2f",
           (float)towtwtime / n);
    printf("\nTotal turnaround time: %d", tottime);
    printf("\nAverage turnaround time: %.2f",
           (float)tottime / n);
    free(p);
    return 0;
}