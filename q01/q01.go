package main

import (
    "fmt"
    "os"
    "strings"
    "slices"
    "strconv"
)

func topK(freq [][]int, k int) int {
    product := 1

    for i, _ := range slices.Backward(freq) {
        for _, id := range freq[i] {
            product *= id
            k--

            if k == 0 {
                return product
            }
        }
    }
    return product
}

func bottomK(freq [][]int, k int) int {
    product := 1

    for i, _ := range freq {
        for _, id := range freq[i] {
            product *= id
            k--

            if k == 0 {
                return product
            }
        }
    }
    return product
}

func main() {
	data, err := os.ReadFile("input.txt")
	if err != nil {
		panic(err)
	}

	lines := strings.Split(strings.TrimRight(string(data), "\n"), "\n")

	counter := make(map[string]int)
    for _, id := range lines {
        counter[id]++
    }

    freq := make([][]int, len(lines)+1)
    for id, count := range counter {
        idInt, err := strconv.Atoi(id)
        if err != nil {
            panic(err)
        }
        freq[count] = append(freq[count], idInt)
    }

    fmt.Println(topK(freq, 3))
    fmt.Println(bottomK(freq, 3))
}
