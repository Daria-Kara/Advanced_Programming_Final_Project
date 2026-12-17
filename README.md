Final project for Advanced Programming (B202C Advanced Programming (WS0926))
Made by Daria Karakalchev (GH1050200)

Link to the GitHub repository: https://github.com/Daria-Kara/Advanced_Programming_Final_Project

Link to the recorded video demonstration: https://youtu.be/rVOD1zYxXCI

This is a console application, for the user to store the anime (Japanese cartoons) they have watched based on the anime currently available in the catalog. Inspired by the popular website MyAnimeList (https://myanimelist.net), this Java application has my own take on it, as that website may be too complex for people that want to simply store the anime they have seen.


Requirements and how to run:
This project uses JDK 21, IntelliJ IDEA and Maven, created from the JavaFX template.
To run it, clone the repo and then open it in IntelliJ. Run "Main.java". The "watchlist.txt" will appear in the same folder as the README only when you run option 8 in the console (Save and exit). 

---

Features:
1. Add the anime: add an anime from the catalog to your list
2. View the list: show the whole list
3. Search my list by title: searches your list
4. Set the status: sets the anime's status depending on which title you chose
5. Set the score: sets the anime's score depending on which title you chose
6. Set the episodes watched: sets the anime's episodes watched depending on which title you chose
7. Remove the anime: remove an anime from your list
8. Save and exit: creates/saves the changes into "watchlist.txt" and exits

There are also five custom exceptions:
InvalidScoreException, InvalidStatusException, InvalidEpisodesException, DuplicateAnimeException, AnimeNotFoundException.

Valid options:
Option 4: The valid statuses are: Watching, Completed, On-Hold, Dropped, Plan to Watch.
Option 5: The valid scores are: 1-10 or NA (no score).
Option 6: The maximum amount of episodes that can be entered is the same as the total episodes. It also has to be a whole number.

You have to press option 8 for it to be saved into "watchlist.txt". Until then it stores in the memory, which means that if you close the program, the changes won't be saved.


---

Project Structure:

- 'Anime'| Abstract parent: title, year, synopsis, genres; Methods: getTitle, getYear, getSynopsis, getGenres; Abstract methods: getTotalDuration, getTotalEpisodes
- 'Movie' | Subclass of Anime with an added runtimeInMinutes and method getRuntimeInMinutes
- 'TVSeries' | Subclass of Anime with an added episodes and episodeLength and methods getEpisodes and getEpisodeLength
- 'OVA' | Subclass of Anime with an added episodes and episodeLength and methods getEpisodes and getEpisodeLength
- 'WatchListEntry' | One entry/anime in the user's list; validates the changes such as status, score and episodes watched
- 'WatchList' | Holds all of the entries; add, search and remove
- 'FileStorage' | Saves and loads the list into "watchlist.txt", reads line by line
- 'Menu' | The console interface; prints all of the options available to the user and handles their input
- 'Main' | The main catalog; loads the list that was saved by the user and starts the menu
- 'InvalidScoreException' | Score is outside 1-10
- 'InvalidStatusException' | Not a valid status
- 'InvalidEpisodesException' | Episodes watched is either below zero or above the total episodes an anime has
- 'DuplicateAnimeException' | Anime is already in the list
- 'AnimeNotFoundException' | The title is not in the list


---

Object Oriented Programming (OOP) concepts used:

1. Abstraction: 'Anime' is an abstract class with abstract methods that each subclass implements
2. Inheritance: 'Movie', 'TVSeries' and 'OVA' extend 'Anime' and reuse the fields and getters ("is-a" relationship)
3. Polymorphism: getTotalDuration and getTotalEpisodes are called on from 'Anime' as a reference and then run in the respective subclass version
4. Encapsulation: the methods in WatchListEntry needs to be validated first before being assigned
5. Custom exceptions: five custom exception classes that are thrown by the methods and WatchList, and then caught in the Menu alongside FileStorage
6. Input/Output Operations: BufferedWriter and BufferedReader used in FileStorage
7. Collections: Both the catalog and the entries use ArrayList


---

Limitations:

- 'OVA' and 'TVSeries' have very similar code, which could be improved upon in the future.
- The users cannot add new anime to the catalog. It is hard-coded into Main, which in the future could be expanded upon (especially as otherwise, you would need to add all of the current anime in existance and keep updating it as new anime came out)
- The "|" is used as a delimiter, as the Anime name could have a colon and the synopsis could have a comma. However if either one has "|" inside of them, it breaks the save file format.
- The search requires the full exact title, which might be difficult to type every single time, especially if the title is long.
- The status needs to be typed out exactly as shown.
- If any error occurs before the user is able to save by using option 8, the changes that were not saved are lost.
- If the status changes from Completed to another one, the episodes need to be manually changed to how much the user watched. Otherwise, the episodes watched stay as the total amount of episodes.
