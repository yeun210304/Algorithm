def solution(arr, queries):

    for query in queries:
        print(f"query[0]: {query[0]}, query[1]: {query[1]}")

        for i in range(len(arr)):
            if query[0] <= i <= query[1]:
                arr[i] += 1

    return arr