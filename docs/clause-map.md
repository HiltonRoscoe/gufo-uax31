# Clause-to-phase map

Unicode Standard Annex #31, Unicode Identifiers and Syntax, revision 45, dated 2026-09-01, part of Unicode 18.0.0. The pinned copy is `references/tr31-45.html` (`https://www.unicode.org/reports/tr31/tr31-45.html`). The undated latest URL `https://www.unicode.org/reports/tr31/` is not the pin.

No corrigendum of this revision is pinned. Revision 43 is an earlier edition and is not imported. The pin's bibliography is the link to Unicode Standard Annex #41, revision 38, dated 2026-10-01 (`tr41-38.html`). That annex lists both a versioned copy and an undated latest URL for several works. "Latest" is not a dated edition.

## How this ontology refers to others

The queue edge is markup. The spine imports gUFO and markup only. A reasoned module does not import `https://hiltonroscoe.com/ns/gufo/citation#`. The citation-record module does.

| Document | Cited edition | Ontology and modeled edition | Test and row |
|---|---|---|---|
| gUFO | gUFO 1.0.0 | `http://purl.org/nemo/gufo#` | Import. Not a reference-table choice. |
| markup | the middle ontology | `https://hiltonroscoe.com/ns/gufo/markup#` | Import. The queue edge. Publication, formal language, constraint, violation, amends, and alignsWith stay there. |
| UAX #31 | revision 45, 2026-09-01, Unicode 18.0.0 | this ontology | The pin. "Latest" is not a dated edition. |
| The Unicode Standard | Version 18.0.0 | none | T4. Citation in the spine A-box. Not an import. |
| UAX #41 | revision 38, 2026-10-01, the common references annex the pin links | none | T4. Citation. Not an import. |
| UAX #44 | the character database for Unicode 18.0.0 | none | T4. Citation. Property values stay there. Not an import. |
| UAX #15 | Unicode 18.0 `tr15-58.html`, and the undated latest URL, as UAX #41 revision 38 lists both | `https://hiltonroscoe.com/ns/gufo/uax15#` models revision 58, 2026-08-12, Unicode 18.0.0 | T2. Citation in `ontology/references.ttl`. The spine does not import that ontology. Not a subclass. No normalization-form class is declared here. |
| UAX #9 | the bidirectional algorithm named from the whitespace clauses | none | T4. Citation. The ordering algorithm is recorded. Not an import. |
| UTS #39 | Unicode security mechanisms, the general security profile | none | T4. Citation. Not an import. |
| UTS #35 | UnicodeSet notation | none | T4. Citation. The notation is not a class here. |
| UTS #46 | IDNA compatibility processing, named as a display-format example | none | T4. Citation. Not an import. |
| UTS #51 | emoji properties for the Unicode version, from Version 11.0 onward | none | T4. Citation. The emoji continue set is recorded. Not an import. |
| UTS #55 | Unicode source code handling | none | T4. Citation. Not an import. |
| UTR #36 | Unicode security considerations, named from the customization note | none | T4. Citation. Not an import. |
| Identifier stability policy | the consortium policy the stability clause names | none | T4. Citation. Not an import. |
| XML 1.0 | 5th Edition or later | `https://hiltonroscoe.com/ns/gufo/xml#` models XML 1.0 (Fifth Edition, 26 November 2008) | T2. Citation in `ontology/references.ttl`. The spine does not import that ontology. An immutable identifier is not an XML name. Not a subclass. Not `markup:alignsWith`. |
| XDM, the function library, serialization, the grove | not named | not used | Not a row. The spine does not import those IRIs. |

No owner axiom of markup is false of the identifier syntax: it is a rule-set, and the annex that states it is a different individual. No owner axiom of `markup:Constraint` is false of a conformance requirement: each requirement is one rule, and the requirement does not itself obtain or fail.

## Phases

| Phase | Module | Leaves |
|---|---|---|
| P1 | `ontology/foundational.ttl` | None. The spine declares no domain class. |
| P2 | `ontology/identifiers.ttl` | The encoded and recorded leaves below. |

The leaf enumeration is `ontology/clauses.ttl`. Coverage is `ontology/coverage.ttl`. One entry per leaf. Predicates are the `cov` vocabulary at `https://hiltonroscoe.com/ns/gufo/coverage#`. Individuals stay in this namespace, and coverage local names use `Coverage-`.

### Encoded leaves

| Leaf | What addresses it |
|---|---|
| `1-1-stability` | `uax31:PermittedCategoryChange`, the six permitted category changes |
| `1-4-conformance` | `uax31:ConformanceRequirement`, the twelve requirements an implementation may observe |
| `2-default-identifiers` | `uax31:IdentifierSyntax` |
| `3-immutable-identifiers` | `uax31:r2` |
| `4-whitespace-and-syntax` | `uax31:r3` |
| `4-1-whitespace` | `uax31:r3a` |
| `4-2-syntax` | `uax31:r3b` |
| `4-2-1-user-defined-operators` | `uax31:r3c` |
| `4-3-pattern-syntax` | `uax31:ImmutableLexicalProperty` |
| `5-normalization-and-case` | `uax31:ConformanceRequirement` |
| `6-hashtag-identifiers` | `uax31:HashtagMarker` |
| `7-standard-profiles` | `uax31:StandardProfile` |
| `7-1-mathematical-compatibility-notation-profile` | `uax31:mathematicalCompatibility` |
| `7-2-emoji-profile` | `uax31:emojiProfile` |
| `7-3-default-ignorable-exclusion-profile` | `uax31:defaultIgnorableExclusion` |

Sections 2, 4.1, and 4.2 have child sections. Each opening states a normative requirement, so each opening is its own leaf.

### Recorded leaves

| Leaf | Why it is recorded |
|---|---|
| `2-4-specific-character-adjustments` | Recommended, excluded, and limited-use scripts, and the optional start, medial, and continue characters, are code-point tables for Unicode 18.0.0. |
| `4-1-1-bidirectional-ordering` | The ordering is the UAX #9 algorithm. This ontology cites that annex and does not import it. |
| `4-1-2-required-spaces` | Where a space is required is an order over lexical elements. OWL 2 DL does not state that order. |
| `4-1-3-contexts-for-ignorable-format-controls` | The contexts are sequences of format controls. OWL 2 DL does not state those sequences. |
| `5-1-1-modifications-for-characters-that-behave-like-combining-marks` | The affected characters are derived from the character database. |
| `5-1-2-modifications-for-irregularly-decomposing-characters` | The affected characters are derived from decomposition mappings. |
| `5-1-3-identifier-closure-under-normalization` | Closure walks those mappings. UAX #15 is cited, not imported. |
| `5-2-1-edge-cases-for-folding` | The edge cases are rows of the case-fold data for Unicode 18.0.0. |

Other sections of the annex are not leaves of this claim. They are the introduction, customization, display format, notation, combining marks, modifier letters, layout and format controls, backward compatibility, the NFKC modifications opening, case and stability opening, acknowledgments, references, migration, and the revision note. Requirement R1a is withdrawn. It is not one of the twelve requirements.

## Leaf rules

- Status is `encoded` or `recorded` for the leaves above.
- `recorded` needs `nonAxiomatizationRationale`. Each rationale names the character database, UAX #9, or an order OWL 2 DL cannot state. None of them says that the clause is not an axiomatizable concept.
- Pin the edition in `references/` before adding a leaf. The gate re-extracts the HTML. `ontology/extracted-manifest.txt` is that extraction. `ontology/provisions.tsv` is the requirement rows. This HTML has no uppercase RFC 2119 requirement word, so the provisions table is empty.
- Competency questions live in `cq/`. A negative is `cq:form` `inconsistency`. An expected count of 0 does not pass.

## Type / token

A lexical property, a conformance requirement, a standard profile, a hashtag marker, and a permitted category change are abstract individuals. Each class is a closed enumeration. Particular: abstract individual. Stereotype: `gufo:AbstractIndividualType`.

The identifier syntax is a formal language, a subclass of `markup:FormalLanguage`. The annex is an individual of `markup:NormativePublication` in the host role. It is not a new publication kind. A conformance requirement is a subclass of `markup:Constraint`. A profile is not that requirement. An immutable identifier is not a default identifier requirement, and it is not an XML name.

The character-by-character membership of `ID_Start`, `XID_Start`, and the other properties is not a class. It is recorded.
