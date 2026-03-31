-- Program 6: Simple Calculator

calculator x y op
    | op == '+' = x + y
    | op == '-' = x - y
    | op == '*' = x * y
    | op == '/' = x / y
    | otherwise = error "Invalid operator"