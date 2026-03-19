# flow-shop-scheduler
A Java-based optimization tool using Dynamic Programming to solve Flow Shop Scheduling problems by minimizing task completion time and machine transition costs.

# Flow Shop Scheduling Optimizer

This project provides an optimal solution for the **Job Shop Scheduling Problem** using **Dynamic Programming**. It calculates the minimum completion time for a series of tasks that can be processed on multiple machines with specific transition costs.

## 🚀 The Problem
In a manufacturing or computing environment, moving a task from Machine A to Machine B often incurs a "transition cost" (setup time). This project aims to find the path that minimizes:
1. **Processing Time:** Time spent on the machine.
2. **Transition Cost:** Time/cost spent switching between different machines.

## 🛠 Technical Approach
- **Algorithm:** Dynamic Programming (Memoization)
- **Time Complexity:** $O(N \cdot M^2)$ where $N$ is the number of jobs and $M$ is the number of machines.
- **Language:** Java

## 📊 Logic Overview
The algorithm builds a DP table where each state `dp[i][j]` represents the minimum cost to complete the $i$-th job on the $j$-th machine, considering all possible previous machine states.

```java
// Core logic:
int cost = dp[i - 1][k] + transitionCost[k][j] + times[i][j];
dp[i][j] = Math.min(dp[i][j], cost);
