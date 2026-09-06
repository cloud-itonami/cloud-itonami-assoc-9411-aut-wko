(ns association.facts-test
  (:require [clojure.test :refer [deftest is]]
            [association.facts :as facts]))

(deftest wko-has-spec-basis
  (let [sb (facts/spec-basis "wko")]
    (is (= 10 (count sb)))
    (is (every? #(= "9411" (:association-rule/isic %)) sb))
    (is (every? #(= "AUT" (:association-rule/country %)) sb))))

(deftest every-entry-carries-a-citation-to-the-association-itself
  ;; The whole value of this catalog is that each entry names where it was read.
  ;; An entry without a url is a claim with no basis, which is the one thing the
  ;; ns docstring says must never happen.
  (let [sb (facts/spec-basis "wko")]
    (is (every? #(re-find #"^https://www\.wko\.at/" (:association-rule/url %)) sb)
        "every url is on the association's own domain")
    (is (every? #(= :official-wko-at (:association-rule/url-provenance %)) sb))
    (is (every? #(seq (:association-rule/retrieved-at %)) sb))))

(deftest ids-are-unique
  ;; :association-rule/id is :db.unique/identity in the schema, so a duplicate
  ;; would silently collapse two entries into one on transact.
  (let [ids (map :association-rule/id (facts/spec-basis "wko"))]
    (is (= (count ids) (count (distinct ids))))))

(deftest unknown-association-has-no-spec-basis
  (is (nil? (facts/spec-basis "fsc")))
  (is (nil? (facts/spec-basis "zzz"))))

(deftest coverage-is-honest
  (let [c (facts/coverage ["wko" "fsc"])]
    (is (= 2 (:requested c)))
    (is (= 1 (:covered c)))
    (is (= ["fsc"] (:missing-associations c)))))

(deftest by-topic-filters
  (is (= 7 (count (facts/by-topic "wko" :governance))))
  (is (= 3 (count (facts/by-topic "wko" :membership))))
  (is (= 2 (count (facts/by-topic "wko" :statute))))
  (is (= 1 (count (facts/by-topic "wko" :corporate-form))))
  (is (= 1 (count (facts/by-topic "wko" :finance))))
  (is (empty? (facts/by-topic "wko" :labor)))
  (is (empty? (facts/by-topic "fsc" :governance))))
