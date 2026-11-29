# Notes Organizer

A Java command-line tool that sorts a messy notes file into topics using keywords.

## The Problem
When I jot things down in a hurry, everything ends up mixed together in one note: homework reminders, gym plans, songs I want to listen to, random to-dos. Going back later to find one specific thing is slow. I wanted something that takes all those mixed-up notes and sorts them under topics, so I can quickly find everything related to one topic.

## How It Works
1. Write notes in `inbox.txt`, one per line, in any order.
2. List your topics and their keywords in `topics.txt`.
3. The program checks each note:
   - If it starts with a `#tag` matching a topic name (like `#Music`), it goes straight to that topic.
   - Otherwise it goes to the first topic whose keyword appears in the note.
   - If nothing matches, it goes under **Uncategorized**.
4. It writes the result to `organized.txt`, grouped under topic headings. Topics with no notes are left out.

`organized.txt` is rebuilt from scratch on every run, so make changes in `inbox.txt` and `topics.txt`, not in `organized.txt`.

![Flowchart of how the program works](diagram.png)

## Tech Stack
- **Language:** Java (main program), Bash (run script)
- **Libraries:** Java standard library only (`java.nio.file` to read and write files, `java.util` for lists and maps). No external libraries.
- **Tools:** JDK 25, Git and GitHub, draw.io for the diagram
- **Data storage:** plain text files (`inbox.txt`, `topics.txt`, `organized.txt`)
- **External data sources:** none; runs fully offline

## Setup and Running
**You need:**
- Java 11 or newer. Check with `java -version`. If it's missing, install a JDK from [adoptium.net](https://adoptium.net).
- Git
- A Mac or Linux terminal (on Windows, use Git Bash)

**Steps:**
```bash
git clone https://github.com/arunima-dass/First-Project.git
cd First-Project
./organize.sh
```
You should see `Organized 8 notes into organized.txt`. Open `organized.txt` to see the result.

If you get `permission denied`, run `bash organize.sh` instead.

## Writing Your Own Notes and Topics
- **inbox.txt:** one note per line. Blank lines are ignored.
- **topics.txt:** one topic per line, written as `TopicName: keyword1, keyword2, ...`
- **#tags:** start a note with `#` plus a topic name (like `#Gym`) to put it in that topic no matter what keywords it contains. Tags ignore upper/lower case.

## Example
**topics.txt**
```
Homework: hw, study, quiz, assignment, due, exam
Gym: gym, equipment, protein, push, pull, legs, abs
Movies/Show: watch, movie, show, season, trailer, season, episode 
Music: song, album, playlist, artist, songs, music, listen 
```

**inbox.txt**
```
finish cs180 hw 10 by tuesday 
tmrrw gym push day 
listen to more beach weather songs 
study econ for exam 2 on wednesday 
make froggeh's birthday story by november 2nd 2:30pm
#Homework start stat113 project 4
#Music find more comfort music
#random update sanvi about everything
```

**Running it**
```
$ ./organize.sh
Organized 8 notes into organized.txt
```

**organized.txt**
```
## Homework
- finish cs180 hw 10 by tuesday
- study econ for exam 2 on wednesday
- #Homework start stat113 project 4

## Gym
- tmrrw gym push day

## Music
- listen to more beach weather songs
- #Music find more comfort music

## Uncategorized
- make froggeh's birthday story by november 2nd 2:30pm
- #random update sanvi about everything
```

## Roadmap
Features were planned using an [Eisenhower Matrix](MATRIX.md).
- [x] Read notes from `inbox.txt`
- [x] Load topics and keywords from `topics.txt`
- [x] Match each note to a topic by keyword
- [x] Group notes by topic and write them to `organized.txt`
- [x] Bash script to compile and run in one command
- [x] Handle missing files, bad topic lines, empty keywords, and empty topics
- [x] `#tag` override to put a note in a specific topic *(Schedule feature)*
- [ ] Keyword scoring when a note matches more than one topic
- [ ] Clear the inbox after sorting, without duplicating notes
- [ ] Add and remove topics with terminal commands
- [ ] Search command to print one topic's notes
- [ ] Match whole words only, so "lab" doesn't match "collab"

## Known Limitations
- Keywords also match inside longer words ("lab" matches "collab")
- If a note matches more than one topic, the first topic in `topics.txt` wins
- A `#tag` must match the full topic name, like `#Movies/Shows`

## Demo
[Video walkthrough](https://youtu.be/ZyCyG7IQGgA)