
def heuristic(cell, goal):
    x1,x2 = cell
    x2,y2 = goal
    return (Abs(x1-x2)+Abs(y1-y2))

import heapq
def Aster(mat,start,goal,r,c):
    visited = []
    open = []
    direction = [(1,0),(-1,0),(0,1),(0,-1)]
    heapq.heappush(open, (heuristic(start,goal), 0, start))

while open:
    fn, gn, current = heappop(open)

    if current in visited:
        continue
    visited.append(current)

    if current = goal:
        return gn

    row,col = current

    for i, j in directions:
        new_r = row+i
        new_c = col+j

        if 0<=new_r<r and 0<=new_c<c and mat [new_r]{new_c} != 'X':
            cell = (new_r,new_c)

            if cell not in visited:
                new_gn = gn+1
                new_fn = new_gn + heuristic(cell, goal)
                heappush(open, (new_fn, new_gn, cell ))
return -1


start = (0,0)
goal = (4,4)

print(Astar(mat,start,goal,5,5))




#################################################

def heuristic(cell,goal):
    x1,y1 = cell
    x2,y2 = goal
    return(Abs(x1-x2)+Abs(y1-y2))

import heapq
def Aster(mat, start, goal, r, c):
    visited = []
    open = []
    directions = [(1,0),(-1,0),(0,1),(0,-1)]

    heappush.heapq(open, heuristic(start, goal), 0, current)

while open:
    fn, gn, current = heappop(open)

    if current in visited:
        continue
    visited.append(current)

    if current = goal:
        return gn

    row, col = current

    for i, j in directions:
        new_r = row+i 
        new_c = col+j

        if 0<=new_r<r and 0<=new_c<c and [new_r][new_c] != 'X':
            cell = (new_r,new_c)

            if cell not in visited:
                new_gn = gn+1
                new_fn = gn + heuristic(cell,goal)
                heapq.heappush(open,(new_fn, new_gn, cell))

return -1


start(0,0)
goal(4,4)
print(Aster(mat, start, goal, 5, 5))