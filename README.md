# cardPriceTracker
The goal: to make an application for use the command line as a final project for CS 193. 
The Minimum Viable Product: Application that allows the user to input a card name and output the card's price.
Future Plans: Add ability to see price changes, wish list of cards with their prices, recommended times to buy cards.

How it works: Fetches card information based on user input from the command line using TCGAPI, uses Jackson library to parse information and retrieve set, name, id, and price for each card.

Language: Java
Libraries: Jackson
External Tools: TCGAPI

Usage: Run JAR in artifacts and input the name of a card as the first argument. Returns all cards containing that argument alongside set number and price. Enclose args in quotes if you want to use spaces in card name. 

ADDITIONAL FEATURE: Put card ID number instead of name and put a second argument after to get price change in the last 7 days

Video: https://drive.google.com/file/d/1S2iyJA9gokpCvqjjpjX0rJFkb1Lu1YiA/view?usp=sharing
