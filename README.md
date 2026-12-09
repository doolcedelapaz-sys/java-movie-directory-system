# Java Movie Directory System

![Java](https://img.shields.io/badge/Language-Java-orange)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blue)
![CLI](https://img.shields.io/badge/Interface-CLI-black)

## 1. Project Overview

A console-based movie directory management system designed to
apply Object-Oriented Programming (OOP), dynamic collections,
data filtering, and exception handling in Java.

## 2. Functional Requirements

- Add movies with a unique ID, title, and rating.
- Remove movies using their ID.
- Filter movies by a user-defined minimum rating.
- Manage movie records through an interactive menu.

## 3. Java Concepts Applied

| Concept | Application |
|---|---|
| Classes and Objects | Represent individual movies. |
| Encapsulation | Protect ID, title, and rating. |
| Constructors | Initialize movie attributes. |
| Getters | Access object information. |
| ArrayList | Store a dynamic collection of movies. |
| For Loop | Iterate through movie records. |
| If Statement | Filter movies by rating or ID. |
| Try-Catch | Handle exceptions. |
| Scanner | Receive user input. |
| Do-While | Keep the menu active. |
| Switch | Execute selected operations. |

## 4. Key Learning Insights

### 4.1. Dynamic Collections — ArrayList

An ArrayList allows multiple objects to be stored in a
collection that can grow or shrink dynamically.

```java
ArrayList<Movie> movies = new ArrayList<>();
```

Instead of declaring individual variables for every movie,
a collection provides a scalable way to manage objects.

### 4.2. Essential ArrayList Methods

| Method | Purpose |
|---|---|
| add(element) | Add an element. |
| remove(index) | Remove an element by position. |
| get(index) | Retrieve an element. |
| size() | Return the number of elements. |
| isEmpty() | Check whether the list is empty. |
| set(index, element) | Replace an element. |
| clear() | Remove all elements. |
| contains(element) | Check whether an element exists. |
| indexOf(element) | Return its index or -1. |

### 4.3. Traditional vs. Enhanced For Loop

Traditional for loop:

```java
for (int i = 0; i < movies.size(); i++) {
    Movie movie = movies.get(i);
    System.out.println(movie.getTitle());
}
```

Enhanced for loop:

```java
for (Movie movie : movies) {
    System.out.println(movie.getTitle());
}
```

The enhanced for loop simplifies collection traversal
without manually managing indexes or increments.

- Movie: Object type.
- movie: Current individual object.
- movies: Complete collection.

### 4.4. Conditional Data Filtering

```java
for (Movie movie : movies) {
    if (movie.getRating() >= minimumRating) {
        System.out.println(movie.getTitle());
    }
}
```

Combining loops with conditional statements allows records
to be selected according to specific criteria.

### 4.5. Object ID vs. Collection Index

An object's ID identifies a movie, while its index
represents its current position within the ArrayList.

These values are independent and should not be confused
when searching or removing objects.

## 5. Technical Skills Developed

- Object-Oriented Programming
- Dynamic Data Structures
- Collection Traversal
- Conditional Data Filtering
- Object Search and Removal
- Exception Handling
- Algorithmic Thinking

## 6. Author

**Dulce de la Paz Ortiz**

[LinkedIn](https://www.linkedin.com/in/dulce-de-la-paz-ortiz-5bb7b9210/)
