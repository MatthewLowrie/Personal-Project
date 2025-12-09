## High level summary:

1. Takes job input title string 
2. Cleans it (lowercase, trims, handle blank/nulls)
3. Scores it against each known "normalised" job title
4. Picks best match
5. Returns normalised version

### Example:
"Java Eningeer" -> "Software Engineer"

## Architecture:

I separated the logic into small, single-responsibility classes so each piece is testable and easy to maintain. This also follows SOLID and makes mock/fake components easy in tests.

1. Normaliser

This is the public entry point.
When someone calls normalise(), this class handles it.

2. JobTitleMatcher

 - Core logic:

   - input validation
   - loop over titles
   - compute similarity score
   - choose the best

3. StringSimilarity (interface)

Defines how similarity scoring works.

4. DiceCoefficientSimilarity: 
    
I used the Dice Coefficient because it is very simple to implement, fast, and well-suited for comparing short text strings like job titles.
   It works on character bigrams, which makes it good at spotting similarity even when words aren’t exactly the same, like ‘Java engineer’ vs ‘Software engineer’.


5. TitleRepository (interface)

Provides the list of titles.

6. StaticTitleRepository (implementation)

Simply returns the list:

- Architect

- Software engineer

- Quantity surveyor

- Accountant

