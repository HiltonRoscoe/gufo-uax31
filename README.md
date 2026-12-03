# gUFO-Unicode Identifiers and Syntax

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/uax31#`. Turtle prefix `uax31`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary.

## Edition

Unicode Standard Annex #31, Unicode Identifiers and Syntax, revision 45, dated 2026-09-01, part of Unicode 18.0.0. The pinned copy is `references/tr31-45.html`. The undated latest URL is not the pin.

The spine cites the Unicode Standard, Version 18.0.0, UAX #41 revision 38, UAX #44, UAX #9, UTS #39, UTS #35, UTS #46, UTS #51, UTS #55, UTR #36, and the identifier stability policy. None of those is imported.

UAX #15 and XML 1.0 are citation records in `ontology/references.ttl`. The cited UAX #15 edition is the Unicode 18.0 copy together with the undated latest URL. The modeled edition is revision 58, dated 2026-08-12. The cited XML edition is 5th Edition or later. The modeled edition is XML 1.0 (Fifth Edition, 26 November 2008). The spine does not import either ontology.

The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`.

## Gate

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the use-rules audit, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` and `cq/identifiers-cq.ttl` are the question list. A negative is an inconsistency probe. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `uax31:specQuote` is declared and unused. The pinned HTML is the edition the extractor reads. It is not copied into the Turtle.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## What is encoded

The six lexical properties are a closed set of abstract individuals. Pattern syntax and pattern white space are the immutable pair, and their character sets are disjoint from the identifier properties. The six permitted changes of stability category are a closed set. The twelve conformance requirements are a closed set of constraints. Withdrawn requirement R1a is not one of them. The three hashtag start characters are a closed set. The three standard profiles are a closed set. The default syntax and the hashtag syntax are formal languages the annex defines.

Code-point membership, the NFKC adjustments, case-fold edge cases, bidirectional ordering, and the order of required spaces are recorded. Each rationale names the character database, UAX #9, or an order OWL 2 DL cannot state.

## Event-B

Camille text under `eventb/` is the behavioral source. The translator is `com.hiltonroscoe.gufo.harness.eventb.CamilleToRodin`. This repository does not commit a Rodin save.

A later Unicode version may move a character into ID_Start from Unassigned, Other Assigned, or ID_Nonstart; into ID_Nonstart from Unassigned or Other Assigned; and into Other Assigned only from Unassigned. Each of those is one development. The four stability categories are copied. The six change individuals stay in the ontology.

Once a string qualifies as an identifier, a later version leaves it qualified. That is `eventb/stable-identifier/`. The character list that achieves it is not determined by the annex.

A hashtag is recognized only when no continue character precedes the start, and it is not recognized when one does. The three number-sign markers stay in the ontology.

Closed sets, disjointness, the identifier shape, and the twelve requirements stay in OWL. A choice the annex leaves to an implementation, a character table, and a normalization form are recorded. UAX #15 is not imported, so a normalization result is not a carrier. The registry is the `*-coverage.ttl` files under `eventb/`. The reasoned modules do not import it.

## Layout

```
references/tr31-45.html          pinned UAX #31 revision 45
ontology/foundational.ttl        Phase 1 spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl   the annex, and T4 citations
ontology/references.ttl          T2 citation records. Not in the reasoned spine
ontology/identifiers.ttl         Phase 2. Properties, requirements, profiles, markers, changes
ontology/identifiers-abox.ttl    the annex defines the two syntaxes
ontology/clauses.ttl             leaves of this claim
ontology/coverage.ttl            one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv          requirement rows from that extraction
cq/                              competency-question catalogs the gate executes
docs/clause-map.md               clause to phase map, written before the domain axioms
eventb/                          Camille developments and their coverage rows
```
