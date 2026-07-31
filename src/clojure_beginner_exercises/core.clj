(ns clojure-beginner-exercises.core
  (:gen-class))

;; This file contains 10 beginner-friendly solved exercises.
;; The examples are intentionally small and written in tutorial style.

(defn section [n title]
  (println)
  (println (str "Exercise " n ": " title))
  (println (apply str (repeat (+ 12 (count title)) "-"))))

;; Exercise 1
;; Add three numbers and print the result.
(defn exercise-1 []
  (section 1 "Add Three Numbers")
  (println "Problem: Calculate the sum of 10, 20, and 30.")
  (println "Solution:" (+ 10 20 30)))

;; Exercise 2
;; Join strings to build a sentence.
(defn exercise-2 []
  (section 2 "Build a Sentence")
  (println "Problem: Create a sentence using three strings.")
  (println "Solution:" (str "Clojure " "is " "fun to learn.")))

;; Exercise 3
;; Store values with def and use them later.
(def student-name "Ana")
(def study-hours 2)

(defn exercise-3 []
  (section 3 "Use def to Store Values")
  (println "Problem: Store a name and number of study hours.")
  (println "Student name:" student-name)
  (println "Study hours per day:" study-hours))

;; Exercise 4
;; Create a function that doubles a number.
(defn double-number [n]
  (* 2 n))

(defn exercise-4 []
  (section 4 "Create a Simple Function")
  (println "Problem: Create a function that doubles a number.")
  (println "Solution for 7:" (double-number 7)))

;; Exercise 5
;; Work with a vector and access its elements.
(defn exercise-5 []
  (section 5 "Read Data from a Vector")
  (println "Problem: Get the first and last item from a vector.")
  (let [languages ["Clojure" "Dart" "TypeScript"]]
    (println "Vector:" languages)
    (println "First item:" (first languages))
    (println "Last item:" (last languages))))

;; Exercise 6
;; Work with a map and read values by key.
(defn exercise-6 []
  (section 6 "Read Data from a Map")
  (println "Problem: Read values from a map using keywords.")
  (let [user {:name "Ana" :role "Software Engineer" :company "Nubank"}]
    (println "Name:" (:name user))
    (println "Role:" (:role user))
    (println "Company:" (:company user))))

;; Exercise 7
;; Use conditionals to classify a number.
(defn even-or-odd [n]
  (if (even? n) "even" "odd"))

(defn exercise-7 []
  (section 7 "Use a Conditional")
  (println "Problem: Check if a number is even or odd.")
  (println "8 is" (even-or-odd 8))
  (println "11 is" (even-or-odd 11)))

;; Exercise 8
;; Transform a collection using map.
(defn exercise-8 []
  (section 8 "Transform a Sequence")
  (println "Problem: Multiply every number in a vector by 3.")
  (let [numbers [1 2 3 4 5]
        tripled (map #(* % 3) numbers)]
    (println "Original:" numbers)
    (println "Transformed:" (into [] tripled))))

;; Exercise 9
;; Show how immutable updates create new data.
(defn exercise-9 []
  (section 9 "Update Immutable Data")
  (println "Problem: Add points to a player without changing the original map.")
  (let [player {:name "Ana" :points 10}
        updated-player (update player :points + 15)]
    (println "Original player:" player)
    (println "Updated player:" updated-player)))

;; Exercise 10
;; Use recursion with loop/recur to compute a factorial.
(defn factorial [n]
  (loop [counter n
         result 1]
    (if (zero? counter)
      result
      (recur (dec counter) (* result counter)))))

(defn exercise-10 []
  (section 10 "Use Recursion")
  (println "Problem: Calculate the factorial of 5.")
  (println "Solution:" (factorial 5)))

(defn -main []
  (println "Clojure Beginner Exercises")
  (println "This project contains 10 simple solved exercises.")
  (exercise-1)
  (exercise-2)
  (exercise-3)
  (exercise-4)
  (exercise-5)
  (exercise-6)
  (exercise-7)
  (exercise-8)
  (exercise-9)
  (exercise-10)
  (println)
  (println "Done. Try editing the exercises and creating your own versions."))
