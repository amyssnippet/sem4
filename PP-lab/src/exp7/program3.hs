-- Program 3: Higher-Order Functions

-- Using map to apply a function to every element
doubleList = map (*2) [1,2,3,4]

-- Using filter to keep only elements that satisfy a condition
evenList = filter even [1,2,3,4,5,6]

-- Using foldr to reduce a list to a single value
sumList = foldr (+) 0 [1,2,3,4]