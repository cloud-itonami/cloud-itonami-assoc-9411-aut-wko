(ns association.facts
  "Industry rule/history catalog for the Wirtschaftskammer Österreich
  (WKÖ, Austrian Federal Economic Chamber, formerly Bundeskammer der
  gewerblichen Wirtschaft) -- a 43rd industry-association-level source
  per ADR-2607141700 (cloud-itonami-compliance-fact-federation). The
  SECOND entry aligned to ISIC 9411 (activities of business,
  employers, and professional membership organizations), alongside
  cloud-itonami-assoc-9411-sau-fsc (Saudi Arabia). Fills Austria's
  previously-open association-axis gap (noted honestly at tick 126)
  -- Austria now has real, individually verified facts across ALL
  THREE axes (municipality: cloud-itonami-municipality-aut-vienna,
  tick 125; country: cloud-itonami-iso3166-aut statute.facts, tick
  126; association: this entry, tick 127).

  Both entries directly WebFetch-verified against wko.at's own
  history page ('Geschichte der Wirtschaftskammern Österreichs'):
  the 'Neues Handelskammergesetz' (new trade chamber law) passed 24
  July 1946, establishing the 'Bundeskammer der gewerblichen
  Wirtschaft' (WKÖ's predecessor name); and the 'Errichtung der
  ersten österreichischen Handelskammer in Wien' (establishment of
  Austria's first trade chamber in Vienna) in 1848 (year-only, the
  exact day was not confirmed on this page, so it was not guessed).

  Wikidata (Q248843) gives a conflicting 'inception date' of 1839,
  which could not be corroborated by any directly-read primary source
  and is therefore NOT used here -- :established-date on both entries
  reflects only what wko.at's own history page directly confirmed.

  An association not in `catalog` has NO spec-basis, full stop; never
  fabricate one.")

(def catalog
  "association-slug -> vector of association-rule entries."
  {"wko"
   [{:association-rule/id "wko.handelskammergesetz-1946-07-24"
     :association-rule/title "Neues Handelskammergesetz establishes Bundeskammer der gewerblichen Wirtschaft (Geschichte der Wirtschaftskammern Österreichs)"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.wko.at/stmk/wko/geschichte-wirtschaftskammern-oesterreichs-steiermark"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "1946-07-24"
     :association-rule/retrieved-at "2026-07-17"
     :association-rule/topic #{:governance}}
    {:association-rule/id "wko.first-handelskammer-wien-1848"
     :association-rule/title "Errichtung der ersten österreichischen Handelskammer in Wien (Geschichte der Wirtschaftskammern Österreichs)"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.wko.at/stmk/wko/geschichte-wirtschaftskammern-oesterreichs-steiermark"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "1848"
     :association-rule/retrieved-at "2026-07-17"
     :association-rule/topic #{:governance}}]})

(defn spec-basis [association] (get catalog association))

(defn coverage
  ([] (coverage (keys catalog)))
  ([associations]
   (let [have (filter catalog associations)
         missing (remove catalog associations)]
     {:requested (count associations)
      :covered (count have)
      :covered-associations (vec (sort have))
      :missing-associations (vec (sort missing))
      :note (str "cloud-itonami-assoc-9411-aut-wko Wave 0 (ADR-2607141700): "
                 (count (get catalog "wko")) " WKÖ entries seeded "
                 "with wko.at citations. "
                 "Extend `association.facts/catalog`, never fabricate an id/url.")})))

(defn by-topic [association topic]
  (filterv #(contains? (:association-rule/topic %) topic) (spec-basis association)))
