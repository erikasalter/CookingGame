# Gameboard Description

- The game shall be played on an extensible grid. 
- The game shall keep track of the monetary balance of the resturant, the number of employees and their character descriptions, the overall customer satisfaction, the summary of profits for all days open, and the number of characters currently at the restaurant and in total.
- The game shall track if the restaurant is currently open or closed
- When the restaurant is closed, there should be no customers or employees in the restaurant (with the exception of the player). If there are characters, they must leave the restaurant immediately. Customers who are sufficiently satisfied with their meal and have eaten enough of it will pay for their meal before leaving, but will not leave a tip.
- They player shall be able to place objects on the grid.
- The player shall be able to build rooms by building walls, and set the name for each room (manager's office, washroom, kitchen...).
- The player shall be able to change the wallpaper and flooring for each room.
- The player shall be shown a list of available items to place in the restaurant, categorized by function and style
- The player shall not be able to place items they are not able to purchase

## Board

The board should be minimum 4x4 grid, maximum 60x60 grid. Not all Squares must be used in the grid

## Object Rules

The Player should be able to sort through different objects in the UI, grouped as Decor, Seating, Tables/Counters, Craftable, etc.

### Chairs

- The Player, the Employees, and the Customers should all be able to sit at a chair
- Chairs should be able to 'clip' to a table, and where it 'clips' should mark a spot on the table where the person can receive their meal / drink.
