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

  The two history entries were directly WebFetch-verified against
  wko.at's own history page ('Geschichte der Wirtschaftskammern
  Österreichs'): the 'Neues Handelskammergesetz' (new trade chamber
  law) passed 24 July 1946, establishing the 'Bundeskammer der
  gewerblichen Wirtschaft' (WKÖ's predecessor name); and the
  'Errichtung der ersten österreichischen Handelskammer in Wien'
  (establishment of Austria's first trade chamber in Vienna) in 1848
  (year-only, the exact day was not confirmed on this page, so it was
  not guessed).

  The statutory and constitutive entries were read directly from the
  instruments WKÖ itself publishes under /oe/wko/rechtliches: the
  Wirtschaftskammergesetz 1998 (WKG) and, made under named sections
  of it, the Spartenordnung (§ 13), the Fachorganisationsordnung
  (§ 15), the Geschäftsordnung der Bundeskammer (§ 58) and the
  Umlagenordnung (§ 129). Each :established-date and
  :last-revised-date is the Beschluss date printed on the instrument's
  own cover page, not a date inferred from anywhere else.

  Wikidata (Q248843) gives a conflicting 'inception date' of 1839,
  which could not be corroborated by any directly-read primary source
  and is therefore NOT used here -- :established-date on the history
  entries reflects only what wko.at's own history page directly
  confirmed.

  An association not in `catalog` has NO spec-basis, full stop; never
  fabricate one.")

(def catalog
  "association-slug -> vector of association-rule entries."
  {"wko"
   [
    {:association-rule/id "wko.handelskammergesetz-1946-07-24"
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
     :association-rule/topic #{:governance}}
    {:association-rule/id "wko.wkg-1998-bgbl-i-103-1998"
     :association-rule/title "Wirtschaftskammergesetz 1998 (WKG), BGBl. I Nr. 103/1998, in der Fassung BGBl. I Nr. 50/2025: the federal act under which the Wirtschaftskammern and Fachorganisationen are established (text published by WKÖ)"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :statute
     :association-rule/url "https://www.wko.at/oe/wko/wkg.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "1998"
     :association-rule/last-revised-date "2025"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:governance :statute}}
    {:association-rule/id "wko.wkg-1998-para-2-mitgliedschaft"
     :association-rule/title "WKG 1998 § 2 Mitgliedschaft: members are all physische und juristische Personen sowie sonstige Rechtsträger lawfully carrying on undertakings of Gewerbe, Handwerk, Industrie, Bergbau, Handel, Geld-, Kredit- und Versicherungswesen, Verkehr, Nachrichtenverkehr, Rundfunk, Tourismus und Freizeitwirtschaft and other Dienstleistungen"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :membership-rule
     :association-rule/url "https://www.wko.at/oe/wko/wkg.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "1998"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:membership :statute}}
    {:association-rule/id "wko.wkg-1998-para-3-koerperschaften-oeffentlichen-rechts"
     :association-rule/title "WKG 1998 § 3 Wirtschaftskammerorganisation: the Landeskammern, the Bundeskammer, the Fachgruppen and the Fachverbände are Körperschaften öffentlichen Rechts and together form the Wirtschaftskammerorganisation"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :constitutive-instrument
     :association-rule/url "https://www.wko.at/oe/wko/wkg.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "1998"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:governance :corporate-form}}
    {:association-rule/id "wko.spartenordnung-sieben-sparten"
     :association-rule/title "Spartenordnung (SpO) für die Wirtschaftskammern (Rechtsgrundlage § 13 WKG 1998): seven Sparten - Gewerbe und Handwerk, Industrie, Handel, Bank und Versicherung, Transport und Verkehr, Tourismus und Freizeitwirtschaft, Information und Consulting"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.wko.at/oe/wko/spartenordnung.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "2004-06-23"
     :association-rule/last-revised-date "2013-11-27"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:governance}}
    {:association-rule/id "wko.fachorganisationsordnung"
     :association-rule/title "Fachorganisationsordnung (FOO) (Rechtsgrundlage § 15 WKG 1998): regulates the establishment of the Fachverbände and Fachgruppen, in particular their number, designation and Wirkungsbereich"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.wko.at/oe/wko/fachorganisationsordnung.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "2008-06-26"
     :association-rule/last-revised-date "2025-06-26"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:governance}}
    {:association-rule/id "wko.geschaeftsordnung-bundeskammer"
     :association-rule/title "Geschäftsordnung der Bundeskammer (WKÖ) (GO) (Rechtsgrundlage § 58 WKG 1998): rules of procedure for the conduct of business of the Bundeskammer"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :governance-program
     :association-rule/url "https://www.wko.at/oe/wko/geschaeftsordnung.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "2002-03-12"
     :association-rule/last-revised-date "2025-11-26"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:governance}}
    {:association-rule/id "wko.umlagenordnung-kammerumlage"
     :association-rule/title "Umlagenordnung der Bundeskammer (WKÖ) (UO) (Rechtsgrundlage § 129 WKG 1998): implements the Kammerumlage (§ 122) and Grundumlage (§ 123) through which members finance the Wirtschaftskammerorganisation"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :membership-rule
     :association-rule/url "https://www.wko.at/oe/wko/umlagenordnung.pdf"
     :association-rule/url-provenance :official-wko-at
     :association-rule/established-date "2003-01-22"
     :association-rule/last-revised-date "2014-06-25"
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:membership :finance}}
    {:association-rule/id "wko.mitgliedsbetriebe-605826"
     :association-rule/title "Die Wirtschaftskammern Österreichs vertreten 605.826 Mitgliedsbetriebe (WKÖ organisation page, as published on the retrieval date)"
     :association-rule/association "wko"
     :association-rule/isic "9411"
     :association-rule/country "AUT"
     :association-rule/kind :membership-rule
     :association-rule/url "https://www.wko.at/oe/wko/wirtschaftskammer-oesterreich"
     :association-rule/url-provenance :official-wko-at
     :association-rule/retrieved-at "2026-09-06"
     :association-rule/topic #{:membership}}]})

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
