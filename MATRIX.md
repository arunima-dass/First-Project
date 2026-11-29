# Eisenhower Matrix

Planning for Notes Organizer. The "Do" quadrant is the MVP; "Schedule" is what comes after.

## Do (MVP)
- Read messy notes from `inbox.txt`, one note per line
- Load topics and keywords from `topics.txt`, so topics can be added or removed by editing that file
- Match each note to a topic by keyword, ignoring upper/lower case
- Write `organized.txt` with each note under its topic heading
- Put notes that match no topic under "Uncategorized"

## Schedule (V2.0+)
- `#tag` override: a note starting with `#gym` always goes to Gym *(built)*
- Keyword scoring for notes that match more than one topic
- Clear the inbox after sorting, and skip notes already in the organized file
- Add or remove topics with terminal commands
- Search command that prints one topic's notes

## Delegate (use a library or tool)
- Syncing notes between phone and laptop → Google Drive or iCloud folder
- Running the organizer automatically → `cron`
- Finding due dates in homework notes → Java's built-in `java.time`
- Backups and undo history → Git

## Delete (cut it)
- A graphical window (GUI)
- A mobile app
- Training a custom AI model to sort notes
- User accounts and logins
- Reading directly from Apple Notes or Google Keep, which don't store notes as plain text files