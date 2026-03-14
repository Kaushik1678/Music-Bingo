all: MusicBingo.class

MusicBingo.class: MusicBingo.java
	javac MusicBingo.java

run: MusicBingo.class
	java MusicBingo

clean:
	rm -f *.class
