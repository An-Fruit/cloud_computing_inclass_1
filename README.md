# In-class Activity 1

Prerequisite:

- Maven 3

- JDK 1.6 or higher

The java main classes are:

edu.cs.utexas.HadoopEx.T1Driver
edu.cs.utexas.HadoopEx.T2Driver 

Input file:  flights.csv.bz2.txt  

# Compilation/Running

### Step 1: Create a JAR Using Maven 

To compile the project and create a single jar file with all dependencies: 
	
```mvn clean package```


### Step 2: Run Task 1 as a Java Application

```java -cp target/topKHadoop-0.1-SNAPSHOT-jar-with-dependencies.jar edu.cs.utexas.HadoopEx.T1Driver flights.csv.bz2 output/t1-temp output/t1-output``` 


### Step 3: Run Task 2 as a Java Application

```java -cp target/topKHadoop-0.1-SNAPSHOT-jar-with-dependencies.jar edu.cs.utexas.HadoopEx.T2Driver flights.csv.bz2 output/t2-temp output/t2-output``` 


# Task 1 Results:

```
ATL	346836
ORD	285884
DFW	239551
```

# Task 2 Results:

```
NK	15.944765880783688
UA	14.435441010805953
F9	13.350858345331709
```
