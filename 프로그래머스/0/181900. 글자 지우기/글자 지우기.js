function solution(my_string, indices) {
    let myStrArr = Array.from(my_string);
    
    for (let i = indices.length - 1; 0 <= i; i --) {
        myStrArr[indices[i]] = ``;
    }

    return myStrArr.join(``);
}