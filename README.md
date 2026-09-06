# cloud-itonami-assoc-9411-aut-wko

Industry rule/history catalog for the **Wirtschaftskammer Österreich**
(WKÖ, Austrian Federal Economic Chamber, formerly Bundeskammer der
gewerblichen Wirtschaft) — the SECOND entry aligned to **ISIC 9411**
(activities of business, employers, and professional membership
organizations), alongside
[`-9411-sau-fsc`](https://github.com/cloud-itonami/cloud-itonami-assoc-9411-sau-fsc)
(Saudi Arabia). Part of the
[`cloud-itonami`](https://github.com/cloud-itonami) compliance-fact
family (ADR-2607141700, `cloud-itonami-compliance-fact-federation`,
in `com-junkawasaki/root`).

## Sourcing note

This repo fills Austria's previously-open association-axis gap
(noted honestly at tick 126). Austria now has real, individually
verified facts across all three axes: municipality
([`cloud-itonami-municipality-aut-vienna`](https://github.com/cloud-itonami/cloud-itonami-municipality-aut-vienna)),
country
([`cloud-itonami-iso3166-aut`](https://github.com/cloud-itonami/cloud-itonami-iso3166-aut)),
and association (this repo).

Wikidata (Q248843) gives a conflicting "inception date" of 1839,
which could not be corroborated by any directly-read primary source
and is therefore NOT used here — `:established-date` on both entries
reflects only what `wko.at`'s own history page directly confirmed
(1946 and 1848).

## Scope

A **read-only reference/archive** catalog — not an Advisor⊣Governor
actuation actor. It proposes or executes nothing on WKÖ's behalf.

Coverage is reported honestly (see `association.facts/coverage`): an
association not in `catalog` has **no spec-basis**, full stop — never
fabricate one.

## Data

- `data/datascript-tx.edn` — the written order of record. Both
  `src/association/facts.cljc` and `src/association_facts.kotoba` say
  the same thing; the parity test compares them field by field, so
  neither can drift without the suite saying so.
- `src/association/facts.cljc` — the catalog as Clojure.
- `src/association_facts.kotoba` — the same catalog as Kotoba, which
  reaches the oracle, wasm and both native ISAs.
- `schema/association-rule.edn` — DataScript schema.
- Query alongside other `cloud-itonami`/`etzhayyim` compliance-fact
  sources via `com-junkawasaki/root`'s
  `scripts/compliance-fact-query.cljs`.

Ten entries, each carrying a citation on WKÖ's own domain that was
fetched and checked before it was written down.

The two **history** entries were verified against `wko.at`'s own
"Geschichte der Wirtschaftskammern Österreichs" page: the 24 July
1946 Neues Handelskammergesetz (establishing the Bundeskammer der
gewerblichen Wirtschaft) and the 1848 establishment of Austria's
first trade chamber in Vienna.

The **statutory and constitutive** entries were read directly from
the instruments WKÖ publishes at `/oe/wko/rechtliches`:

| Entry | Instrument | Legal basis |
|---|---|---|
| `wkg-1998-*` (3) | Wirtschaftskammergesetz 1998 (WKG) | BGBl. I Nr. 103/1998, idF BGBl. I Nr. 50/2025 |
| `spartenordnung-sieben-sparten` | Spartenordnung (SpO) | § 13 WKG |
| `fachorganisationsordnung` | Fachorganisationsordnung (FOO) | § 15 WKG |
| `geschaeftsordnung-bundeskammer` | Geschäftsordnung (GO) | § 58 WKG |
| `umlagenordnung-kammerumlage` | Umlagenordnung (UO) | § 129 WKG |

`:established-date` and `:last-revised-date` are the *Beschluss* dates
printed on each instrument's own cover page — not dates inferred from
elsewhere. The 605.826 `Mitgliedsbetriebe` figure is what WKÖ's
organisation page stated on the retrieval date, and is recorded as
such rather than as a standing fact.

Wikidata (Q248843) gives a conflicting 1839 "inception date" that no
directly-read primary source corroborated, so it is not used.

## License

AGPL-3.0-or-later (matches the `cloud-itonami-iso3166-*` /
`-municipality-*` / `-assoc-*` / `-lei-*` convention). Policy text
itself remains WKÖ's; this repo stores only citation metadata
(id/title/url/dates), not full text.
