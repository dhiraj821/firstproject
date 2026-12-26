#include <stdio.h>
#define MAX 25
int main() {
    int frag[MAX], b[MAX], f[MAX], i, j, nb, nf, temp, highest = 0;
    static int bf[MAX], ff[MAX];
    printf("\033[H\033[J"); 
    printf("\n\tMemory Management Scheme - Worst Fit\n");
    printf("Enter the number of blocks: ");
    if (scanf("%d", &nb) != 1) return 1;   
    printf("Enter the number of files: ");
    if (scanf("%d", &nf) != 1) return 1;
    printf("\nEnter the size of the blocks:-\n");
    for(i = 1; i <= nb; i++) {
        printf("Block %d: ", i);
        if (scanf("%d", &b[i]) != 1) return 1;
    }
    printf("Enter the size of the files :-\n");
    for(i = 1; i <= nf; i++) {
        printf("File %d: ", i);
        if (scanf("%d", &f[i]) != 1) return 1;
    }    
    for(i = 1; i <= nf; i++) {
        for(j = 1; j <= nb; j++) {
            if(bf[j] != 1) { 
                temp = b[j] - f[i];
                if(temp >= 0) {
                    if(highest < temp) {
                        ff[i] = j;
                        highest = temp;
                    }
                }
            }
        }
        frag[i] = highest;
        bf[ff[i]] = 1;
        highest = 0;
    }    
    printf("\nFile_no:\tFile_size:\tBlock_no:\tBlock_size:\tFragment");
    for(i = 1; i <= nf; i++) {
        printf("\n%d\t\t%d\t\t%d\t\t%d\t\t%d", i, f[i], ff[i], b[ff[i]], frag[i]);
    }
    printf("\n");   
    printf("\nPress Enter to exit...");
    getchar(); 
    getchar(); 
    return 0;
}