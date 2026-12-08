import math

tree = {
    'A' : ['B','C'],
    'B' : ['D','E'],
    'C' : ['F','G'],
}

pruned = []

leaf_values = {
    'D':-1, 
    'E':3,
    'F':5, 
    'G':1
}

def minimax(node,maximizing,alpha,beta):

    if node in leaf_values:
        return leaf_values[node]

    if maximizing:
        best = -math.inf

        for child in tree[node]:
            value = minimax(child, False)
            best = max(best, value)
            alpha = max(best,alpha)

            if alpha>=beta:
                pruned.extend(tree[node][i+1:])
                break

        return best

    else:
        best = math.inf

        for child in tree[node]
            value = minimax(child, True)
            best = min(best, value)
            beta= min(best, beta)

        if alpha>=beta:
                pruned.extend(tree[node][i+1:])
                break 

        return best


answer = minimax ('A', True ,-math.inf, math.inf)
print (pruned)
print(answer)