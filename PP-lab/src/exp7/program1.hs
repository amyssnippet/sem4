-- Program 1: safetail Function (3 ways)

-- (a) Using Conditional Expression
safetail1 xs = if null xs then [] else tail xs

-- (b) Using Guarded Equations
safetail2 xs
    | null xs   = []
    | otherwise = tail xs

-- (c) Using Pattern Matching
safetail3 [] = []
safetail3 (_:xs) = xs