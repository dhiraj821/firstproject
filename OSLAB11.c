#include <stdio.h>
#define MAX 25
int main()
{
    int block[MAX], file[MAX], frag[MAX];
    int bf[MAX] = {0};       
    int ff[MAX] = {0};      
    int nb, nf;
    int i, j;
    printf("\nMemory Management Scheme - First Fit\n");
    printf("\nEnter the number of blocks: ");
    scanf("%d", &nb);
    printf("Enter the number of files: ");
    scanf("%d", &nf);
    printf("\nEnter the size of the blocks:\n");
    for (i = 1; i <= nb; i++)
    {
        printf("Block %d: ", i);
        scanf("%d", &block[i]);
    }
    printf("\nEnter the size of the files:\n");
    for (i = 1; i <= nf; i++)
    {
        printf("File %d: ", i);
        scanf("%d", &file[i]);
    }
    for (i = 1; i <= nf; i++)
    {
        for (j = 1; j <= nb; j++)
        {
            if (bf[j] == 0 && block[j] >= file[i])
            {
                ff[i] = j;
                frag[i] = block[j] - file[i];
                bf[j] = 1;
                break;
            }
        }
        if (j > nb)
        {
            ff[i] = 0;
            frag[i] = 0;
        }
    }
    printf("\nFile No.\tFile Size\tBlock No.\tBlock Size\tFragment");

    for (i = 1; i <= nf; i++)
    {
        if (ff[i] != 0)
        {
            printf("\n%d\t\t%d\t\t%d\t\t%d\t\t%d",
                   i,
                   file[i],
                   ff[i],
                   block[ff[i]],
                   frag[i]);
        }
        else
        {
            printf("\n%d\t\t%d\t\tNot Allocated\t-\t\t-",
                   i,
                   file[i]);
        }
    }
    return 0;
}