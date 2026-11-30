# Three Card Poker 
This project implements a 3 card poker game using JavaFX, where players independently compete against the dealer


## Requirements
- JDK 25
- Maven 3.9+ (or compatible)

## Build & Run
```bash
mvn clean javafx:run
```

## Run the Automated Tests
```bash
mvn clean test
```
## Technologies Used
- Java 25
- Maven
- JUnit
- FXML
- JavaFX
- CSS

  
## Responsibilities of Major Software Components
- Main Class: 
  - This is a class that is used and responsible for loading the different screens, and putting together the navigation for how the user can travel between screens, and changing between the dark and light themes.
- Model Classes: 
  - These model classes, are responsible for storing the objects responsible for the deck, player, dealer, and defining what a card has and does. 
    - Card: Is used to determine what a card has, in this case it has a card type and a card value. 
    - Deck: This is used to determine how a deck needs to function, for example a deck must be shuffled and how it can be initialized is also handled in this class
    - Dealer: This class stores the dealer's hand, and helps in dealing the cards.
    - Player: This class stores a player's hand, ante bet, pair plus bet, and the total winnings.
- Game Logic Class:
  - Three Card Logic: This class is responsible for calculating the value of a hand, comparing players hands against the dealer, and calculating the pair plus winnings.
- Service Class:
  - GameService: This class is used to manage the game states, and determines how accepting bets are managed, handles the decisions of the players, helps in starting the next round.
- Controller Classes: These classes are responsible only for forwarding the button actions and interactions to the service layer and game layer, to get a response then show that to user, and updating the variables for state and bet amounts and all the other fields.

## Game Screen
- This screen is where the players make their bets. Where the majority of the round lives, after a round is completed it gets forwarded to the results screen.
- This screen shows both players and the dealer, it shows the players interactive buttons and feedback, contains current round number & the current stage of the round
  <img width="1926" height="1408" alt="GameScreen_1" src="https://github.com/user-attachments/assets/28e0b47c-0d3c-4b0a-8942-cb580752df9d" />
- The above image is the game screen, showing whose turn it currently is which is player 1's turn, and shows Player 2's interactive buttons staying disabled until Player 1 makes their decision. 

  <img width="2119" height="1312" alt="GameScreen_2" src="https://github.com/user-attachments/assets/abd16018-90dc-4cf1-8981-572b2165f051" />
- The above image is the game screen in an alternative state, where it reveals the dealer's cards after both players have finished making their decisions.

## Welcome Screen
- This screen is the first screen that the user sees as an introduction to this game
- It contains the start game button, contains the rules button, contains the exit, and the switch theme button.
- The start game button allows you to proceed to the game screen, and starts a new game.
- The rules button forwards you to a screen with the rules, in detail.  
- The exit button allows you to exit the application.
  
  <img width="2877" height="1795" alt="Screenshot 2026-11-29 180035" src="https://github.com/user-attachments/assets/d930aaac-920c-4395-8f09-b34142ec4c7a" />
- The above image showcases the welcome screen which contains the start game, rules, exit, and switch theme buttons.
  
## Rules Screen
- The rules screen has a list of rules for the game. 
- The rules screen also has a back button that will help the user return to the welcome screen, so that once they read the rules they proceed to either starting a game, or exiting
  <img width="2878" height="1799" alt="RulesScreen" src="https://github.com/user-attachments/assets/effe737c-dccf-49c5-9655-50f13039e0d5" />
- The above image showcases explaining how the game works, including betting rules, hand rankings, and pair plus winnings.

## Results screen
- This screen displays whether the dealer qualified, which player won lost or folded, and each players current round winnings and total winnings
- It has a next round button which forwards to a another game screen, with the round updated.
- The user reaches this screen after both players make their bets and their decisions.
  <img width="1646" height="1520" alt="Results_Screen" src="https://github.com/user-attachments/assets/4db95baf-20eb-4447-9d13-ea76d2715c68" />
- The above  image shows the results screen displaying whether the dealer qualified, each player's outcome, current round winnings, and total winnings.
  
## Animations
- The first animation in this project is the Fade Transition. This animation is used after both players have placed their bets. It makes player 1's card fade in and slowly appear to help the user notice that more, which shows the player 1 that their cards have been dealt, and they are able to make their decision.
- The second animation is the Translate Transition. This animation is used when both of the players have finished making their decisions. It reveals and moves the dealer cards into position before showing the results screen.
- The 3rd animation is the Scale Transition. This animation makes both of the player's round winnings change size briefly, which helps both players look at their round winnings faster. 

## Changes made as result of Part 1 Usability Testing
During the part 1 Usability Testing, I received feedback from students that they were slightly overwhelmed about understanding whose turn it was and which buttons they were supposed to click. To answer to this feedback, I added clear turn text and disabled the other player's interactive buttons and text fields, so they wait for current player to make their decision. I think that this would help the players understand whose turn it currently is, and prevents the users from making decision when they are not supposed to. 

Another change I made in this project after receiving feedback, was I simplified the results screen to be more straightforward. Both of the participants in the testing suggested that I slightly reduce the amount of information present for the user, and make the most important information appear easier to the user. One Change I made to address this is that I changed the results screen to focus on addressing which player won, lost or folded. Also included the current round winnings and total winnings. I think this changed made it really easy for even users new to 3 card poker easily understand the results and what it means.

## Design Questions
1. Why did you separate game logic from the FXML controllers?
- I separated the game logic from the FXML controllers, because it makes code easier to understand and organize. This also helps the future developers if this were a project in a company it helps them understand it easier and make changes to only the part that needs to change. In the project, the logic is handled by ThreeCardLogic class which evaluates the different poker hands, comparing hands, and any calculation helper methods. The service layer has the GameService class which is responsible for changing the game states, changing bets, and handling all the player decisions. The FXML controllers are used to handle the button actions and updating the information that is displayed to the user. 
2. What usability problems did other students identify?
- The usability problems that other students identified, was that both students had some trouble understanding whose turn it was and which buttons they were to press. One student that having both players buttons visible and active when they couldn't be clicked, the student suggested minimizing or stopping the user from doing something they weren't supposed to yet. Both of the students suggested that I simplify the results screen, since it had too much information which made the information harder to understand. 
3. Which wire-frame revisions most improved the user experience?
- The 2 revisions that most improved the user readability and easier to understand was simplifying the game screen and the results screen. 
  - For the first revision, I made more direct and clear whose turn it currently is and disabled the players button who is currently waiting on the other player to make a decision. This made it easier for the users to understand what interactive buttons were available to them at a specific time.
  - For the second revision, I made the results straightforward by removing some buttons that were on the initial setup, and focused more on each of the player's round summaries, which include the round winnings and total winnings. I think this change made the results screen easier to understand & stopped the user from being overwhelmed with information
4. How do the animations help users understand game events?
 The animations help users understand what is happening during different screen and states of the game. For example, I used Fade Transition to show when player 1's cards have been dealt, and used translate transition to reveal the dealers cards after both players have made their bets and decisions. I used Scale Transition to make the round winnings catch the users attention as much as possible as this is the most important information, and makes it easier for the players to understand and proceed with the round results. 
5. How could the interface be redesigned without changing the game rules?
- The interface could be redesigned by changing how the different screens look without having to change the actual game rules. For example, I could replace the current text based cards with actual card images for backgrounds, and improve the layout of the game screen to make it easier to understand whose turn it currently is.
6. How does your architecture make the application easier to test and maintain?
- The architecture makes the application easier to test and maintain because each class had its own responsibility and separated using layers. This makes it easier to test because I am able to write tests to test ThreeCardLogic class, separately without having to run the JavaFX application or have controller code. This separates the testing to groups and layers, which is easier to maintain in the long run.

## Video Demonstration

### [Watch the Three Card Poker Game Demo](https://drive.google.com/file/d/1ztetavcYY7kV1RRbY87oTwuyvDxuuq43/view?usp=sharing) 



