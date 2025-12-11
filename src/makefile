JAVAC = javac
JAR = mssql-jdbc-11.2.0.jre11.jar
CP = .:$(JAR)

SRC = DBConnection.java DBLoader.java FifaInterface.java FifaMain.java Printer.java Queries.java
CLS = $(SRC:.java=.class)

all: $(CLS)

%.class: %.java
	$(JAVAC) -cp $(CP) $<

run: all
	java -cp $(CP) FifaMain

clean:
	rm -f *.class
