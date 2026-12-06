# Ghost movement: plan

Notes for the next session. Nothing here is implemented yet:
every ghost has an empty `move` for now.

## Design: Template Method

Every ghost moves the same way; only its **target cell** differs.

- `Ghost.move(...)` is the template (final): the same steps for every ghost.
  1. Ask the ghost for its target: `chooseTarget(...)`.
  2. Pick the best direction toward that target (shared code).
  3. Take one step: `step(board)`, already in `Actor`.
- `Ghost` declares `protected abstract Position chooseTarget(...)`.
- Each colored ghost only implements `chooseTarget`: that is its personality.

Strategy is not needed: each ghost's behaviour is fixed and never swapped while the game runs.
When ghosts get frightened by a power pellet, an `if (frightened)` in `Ghost.move` should be enough;
if modes grow, revisit with State or Strategy.

## Personalities (our own rules)

| Ghost  | Role        | Target                                                                 |
|--------|-------------|------------------------------------------------------------------------|
| Red    | Chaser      | Pac-Man's cell, following the shortest path.                           |
| Blue   | Interceptor | The next crossing Pac-Man is heading to, to cut him off.               |
| Yellow | Flanker     | The side of Pac-Man opposite the red ghost, to trap him between them.  |
| Green  | Undecided   | Chases when far from Pac-Man, wanders off when close.                  |

The exact rules will be tuned once we can see them play.

## Shortest path: BFS

The maze is a grid where every step costs 1, so breadth-first search (BFS)
always finds the shortest path and is the simplest algorithm that does.

Run it **from Pac-Man**, not from the ghost, to get a distance map:

1. Put Pac-Man's cell in a queue (`ArrayDeque`) with distance 0.
2. Take a cell out of the queue and look at its 4 neighbours.
3. Each walkable neighbour not visited yet gets distance + 1 and joins the queue.
4. Repeat until the queue is empty. Every cell now knows how many steps it is from Pac-Man.

The ghost then moves to its neighbour with the **smallest distance**, never turning back
(the cell behind it is not considered).

- One BFS per tick serves every ghost that needs it.
- The tunnel counts: the neighbour of an edge cell is the one on the other side
  (`Board.calculatePositionAfterTeletransportation`).
- Cost is tiny: 28 x 31 cells, about 300 walkable.
- Put it in its own class, for example `PathFinder`.

Alternatives considered: A* (only pays off on huge maps), Dijkstra (only needed when steps cost
differently), straight-line distance (simple, but gets stuck behind walls).

## To solve before ghosts can move

1. **Ghost house door:** `GHOST_DOOR` is not walkable, so ghosts cannot leave the house.
   Let ghosts cross it, or start them outside.
2. **Knowing where Pac-Man is:** `move(Board board)` only gets the board.
   Pass the target information in (for example `move(Board board, Position pacMan)`), or let `Game` provide it.
3. **A tick in `Game`:** each tick, move Pac-Man and then every ghost.
   The console and GUI controllers would call `game.tick()` instead of moving Pac-Man themselves.
