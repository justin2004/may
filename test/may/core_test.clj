(ns may.core-test
  (:require [clojure.test :refer :all]
            [may.core :as may]))

(defn prep [f]
  (try
    (do 
      (print "here0")
      (may/init)
      (f))
    (catch Exception e (do
                         (print (str "had ex:" (.getMessage e)))
                         (.printStackTrace e java.lang.System/out)))))

;printStackTrace (System.out)

(use-fixtures :once prep)

(deftest iota-test
  (is (= [1 2 3 4 5] (may/apl-c "⍳5"))))

(deftest identity-matrix-test
  (is (= [[1 0 0] [0 1 0] [0 0 1]] (may/apl-c "∘.=⍨⍳3"))))

(deftest interact-test
  (is (= [1 0 0] (first (may/apl-c "∘.=⍨⍳3")))))

(deftest send-data-test
  (is (= [3] (may/apl-c "⍴⊃∆" [2 4 6]))))

(deftest clojure-data-test
  (is (= [[2 4 6] [2 4 6] [2 4 6]] (may/apl-c "3 3 ⍴ ⊃∆" [2 4 6]))))
