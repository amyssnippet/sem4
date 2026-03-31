-- Program 5: Infinite List (Fibonacci Series)

-- This demonstrates Haskell's "Lazy Evaluation"
fibonacci = 0 : 1 : zipWith (+) fibonacci (tail fibonacci)