-- Program 4: Recursive Multiplication

add x y = x + y

-- Base case: multiplying by 0 gives 0
multiply 0 _ = 0
-- Recursive step: x * y is the same as y + ((x-1) * y)
multiply x y = add y (multiply (x-1) y)