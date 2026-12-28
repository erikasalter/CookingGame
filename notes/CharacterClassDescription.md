# Character Class Description

Character is an abstract class meant to provide the basis of Player-NPC interaction.

## Types of Character
- Player
- Customer (Children, Adults, Elders)
- Waiter
- Host
- Cook
- Janitor
- Bartender

## Roles and Responsibilities

### Customer

Customers have the least amount of roles in the restaurant. They have a hunger and a satisfaction scale. The scales go up and down as time goes on and will affect their review of the restraunt and their tip.

- Leave a review - positve or negative.
- Request a table
- Leave a tip
- Leave without paying
- Leave with paying - no tip
- Order from the menu
- Go to the washroom
- Go to the bar
- Wait for a table

These customers may not go to the kitchen, the freezers, nor the manager's office.

### Waiter/Waitress

These employees interact with customers the most during their stay, and have one of the greatest impact on customer satisfaction.

- Take orders
- Go to the washroom
- Bring food from the kitchen
- Bring drinks from the bar
- Serve food to a table
- Clean up tables
- 'Check out' customers at their tables
- Ask customers to leave
- Greet customers at their table
- Leave work early / on time / late
- Get into work early / on time / late
- Get fired / hired
- Get training
- Quit

### Host/Hostess

- Take a review
- Assign seating
- Ask a customer to wait for seating
- Go to the washroom
- Greet customers whent they come in
- Take on the responsibilies of a waiter

### Chef

These employees stay in the kitchen mostly. As they level-up their skill, they may prepare dishes faster and better, and will be able to prepare fancier dishes.

*Note to self:* Ensure this extensible for many different types of Chef

- Receive meal orders
- Prepare orders
- Go to the washroom
- Go to training
- Quit
- Request help


### Bartender

These characters tend to stay only in the bar area.

- Take orders
- Prepare orfders
- Go to the washroom
- Go to training
- Quit
- Request help

### Janitor/Dishwasher

These characters can go anywhere in the restaurant.

- Get called to clean an object
- Get called to cleant the floor
- Clean
- Get hired / fired
- Quit
- Request help
- Go to the washroom


### Manager

These characters may go anywhere in the restaurant.

- Fire / hire employees
- Ask customers to leave
- Take on any employee role - *Note:* Chef skill for managers?
- Ask employees to leave early
- Motivate employees
- Be mean to employees
- Report to the owner
- Take customer reviews


### Player

Acts as the owner and executive manager of the restaurant. It can perform any task its employees can perform.

- Serve customers at their tables (bring them food, drinks)
- Clean tables and trash
- Take orders
- Assign seating
- Greet customers at the door
- Fire / hire employees
- Manage wages