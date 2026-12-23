# assignment2-playlist

1) What programm does:
this is a song management program. Everything is validated and bad input doesnt crash the programm. Each song belongs to artist and you can create playlists and it stores likes and plays and songs can be in many playlists

<img width="848" height="721" alt="classes" src="https://github.com/user-attachments/assets/223a567e-9b67-44d9-ab4e-8e915948fb3a" />


2) How to compile and run

you need java 17+,
here is guide
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```
3) Output of Main: 

<img width="1221" height="770" alt="main1_2" src="https://github.com/user-attachments/assets/dfd3a899-27ab-44ee-9e2e-d6c711d443e0" />

<img width="993" height="673" alt="main2_2" src="https://github.com/user-attachments/assets/75f8a2e2-aeb6-475f-8a12-84332f64b8b0" />


Tests:

<img width="531" height="240" alt="test" src="https://github.com/user-attachments/assets/0501374c-2531-4aae-8348-ed72ac4bae3c" />

4) questions

1. why may getArtist() return the object itself, while getSongs() must return a new array?
since fields in Artist are final you can't change it either way so its safe but you need to receive a copy of array because it can be changed so you dont mess up the original
2. Why is the link between Playlist and Song an aggregation?
Because songs can exist without being in playlists.

3. One bug and how you fixed it
i made like() method wrong in Song.java because i wrote initially likes > plays in condition instead of likes == plays so when they were equal you could still like and it could be 101 likes and 100 plays hypothetically. I changed it to likes == plays so you would only be able to like if current likes are less than plays.

5) AI statement: 
I used AI to check for bugs and typos in my code, to help me create a class diagramm and to help me with second step of README to compile codes. I also used it to convert my screenshots into png files. 
