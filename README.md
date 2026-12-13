SportSync - Console Tournament Record Management
1. Start Apache and MySQL in XAMPP.
2. Import database.sql in http://localhost/phpmyadmin (skip if already created).
3. Copy MySQL Connector/J JAR into lib. Download from https://dev.mysql.com/downloads/connector/j/ if needed.
4. Open this folder in VS Code. In Windows PowerShell run:

   javac -cp "lib/*" -d out src/sportsync/*.java

   java -cp "out;lib/*" sportsync.Main
Default database: localhost:3306, root, empty password. Edit DBConnection.java if different.
Records save immediately. Update replaces all fields. Report overwrites reports/tournaments.txt.
Status must be Upcoming, Ongoing or Completed. Date: YYYY-MM-DD.
