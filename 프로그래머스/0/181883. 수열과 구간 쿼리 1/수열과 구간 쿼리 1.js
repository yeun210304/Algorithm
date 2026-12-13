function solution(arr, queries) {
    queries.forEach((e) => {
        arr.forEach((_, i) => {
            if (e[0] <= i && i <= e[1]) {
                arr[i] += 1;
            }
        });
    });
    
    return arr;
}