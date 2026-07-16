(ns association.facts-test
  (:require [clojure.test :refer [deftest is]]
            [association.facts :as facts]))

(deftest wko-has-spec-basis
  (let [sb (facts/spec-basis "wko")]
    (is (= 2 (count sb)))
    (is (every? #(= "9411" (:association-rule/isic %)) sb))
    (is (every? #(= "AUT" (:association-rule/country %)) sb))))

(deftest unknown-association-has-no-spec-basis
  (is (nil? (facts/spec-basis "fsc")))
  (is (nil? (facts/spec-basis "zzz"))))

(deftest coverage-is-honest
  (let [c (facts/coverage ["wko" "fsc"])]
    (is (= 2 (:requested c)))
    (is (= 1 (:covered c)))
    (is (= ["fsc"] (:missing-associations c)))))

(deftest by-topic-filters
  (is (= 2 (count (facts/by-topic "wko" :governance))))
  (is (empty? (facts/by-topic "wko" :labor)))
  (is (empty? (facts/by-topic "fsc" :governance))))
