#include <stdio.h>
#include <omp.h>
int main() {
    int N;
    printf("Enter the number of temperatures: ");
    scanf("%d", &N);
    double celsius[N], fahrenheit[N];
    printf("Enter %d temperatures in Celsius:\n", N);
    for (int i = 0; i < N; i++) {
        scanf("%lf", &celsius[i]);
    }
    #pragma omp parallel for
    for (int i = 0; i < N; i++) {
        fahrenheit[i] = (celsius[i] * 9.0 / 5.0) + 32;
        printf("Thread %d: %0.2f C = %0.2f F\n", omp_get_thread_num(), celsius[i], fahrenheit[i]);
    }
    #pragma omp parallel for
    for (int i = 0; i < N; i++) {
        celsius[i] = (fahrenheit[i] - 32) * 5.0 / 9.0;
        printf("Thread %d: %0.2f F = %0.2f C\n", omp_get_thread_num(), fahrenheit[i], celsius[i]);
    }
    return 0;
}
