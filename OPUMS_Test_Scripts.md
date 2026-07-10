# OPUMS Test Scripts (Appendix B Format)

Getters, plain setters with no validation logic, and pure screen-display
methods (`displayProfile`, `viewGroup`, `viewAll...`) are excluded per the
spec. Below are test cases for every method containing validation logic or
computation, with at least 3 test categories each.

## Class: Character

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| setStatus | 1 | Accepts a valid status | "Captured" | status = "Captured" | status = "Captured" | P |
| | 2 | Rejects an invalid status, keeps old value | "Retired" (current status = "Free") | status remains "Free" | status remains "Free" | P |
| | 3 | Rejects null | null (current status = "Free") | status remains "Free" | status remains "Free" | P |
| setWallet | 1 | Accepts a valid positive amount | 500.0 | wallet = 500.0 | wallet = 500.0 | P |
| | 2 | Accepts zero | 0.0 | wallet = 0.0 | wallet = 0.0 | P |
| | 3 | Rejects a negative amount | -100.0 (current wallet = 500.0) | wallet remains 500.0 | wallet remains 500.0 | P |
| addToWallet | 1 | Adds a positive amount | 200.0 (wallet = 300.0) | wallet = 500.0 | wallet = 500.0 | P |
| | 2 | Ignores zero | 0.0 (wallet = 300.0) | wallet remains 300.0 | wallet remains 300.0 | P |
| | 3 | Ignores a negative amount | -50.0 (wallet = 300.0) | wallet remains 300.0 | wallet remains 300.0 | P |
| deductFromWallet | 1 | Deducts when funds are sufficient | 100.0 (wallet = 300.0) | returns true; wallet = 200.0 | returns true; wallet = 200.0 | P |
| | 2 | Fails when funds are insufficient | 500.0 (wallet = 300.0) | returns false; wallet remains 300.0 | returns false; wallet remains 300.0 | P |
| | 3 | Fails on a non-positive amount | 0.0 (wallet = 300.0) | returns false; wallet remains 300.0 | returns false; wallet remains 300.0 | P |
| hasEnoughMoney | 1 | Wallet exactly equal to amount | 300.0 (wallet = 300.0) | true | true | P |
| | 2 | Wallet greater than amount | 100.0 (wallet = 300.0) | true | true | P |
| | 3 | Wallet less than amount | 400.0 (wallet = 300.0) | false | false | P |

## Class: Pirate

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| setBounty | 1 | Accepts a valid positive bounty | 1500000000.0 | bounty = 1500000000.0 | bounty = 1500000000.0 | P |
| | 2 | Accepts zero bounty | 0.0 | bounty = 0.0 | bounty = 0.0 | P |
| | 3 | Rejects a negative bounty | -100.0 (current bounty = 500.0) | bounty remains 500.0 | bounty remains 500.0 | P |
| performDuty | 1 | Role = "Cook" | pirateRole = "Cook" | prints "...is cooking for the crew..." | prints "...is cooking for the crew..." | P |
| | 2 | Role = "Captain" | pirateRole = "Captain" | prints "...is commanding the crew..." | prints "...is commanding the crew..." | P |
| | 3 | Role = "Navigator" | pirateRole = "Navigator" | prints "...is plotting the ship's course..." | prints "...is plotting the ship's course..." | P |
| | 4 | Unrecognized/custom role | pirateRole = "Musician's Apprentice" | prints generic "...performing duties as X..." | prints generic message | P |

## Class: Marine

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| promoteRank | 1 | Valid non-blank rank | "Rear Admiral" | rank = "Rear Admiral" | rank = "Rear Admiral" | P |
| | 2 | Blank string rejected | "   " (current rank = "Captain") | rank remains "Captain" | rank remains "Captain" | P |
| | 3 | Null rejected | null (current rank = "Captain") | rank remains "Captain" | rank remains "Captain" | P |

## Class: PirateHunter

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| setConfirmedCaptures | 1 | Accepts a valid positive count | 5 | confirmedCaptures = 5 | confirmedCaptures = 5 | P |
| | 2 | Accepts zero | 0 | confirmedCaptures = 0 | confirmedCaptures = 0 | P |
| | 3 | Rejects a negative count | -3 (current = 5) | confirmedCaptures remains 5 | confirmedCaptures remains 5 | P |
| incrementConfirmedCaptures | 1 | Increments from zero | confirmedCaptures = 0 | confirmedCaptures = 1 | confirmedCaptures = 1 | P |
| | 2 | Increments from a nonzero value | confirmedCaptures = 4 | confirmedCaptures = 5 | confirmedCaptures = 5 | P |
| | 3 | Consecutive calls accumulate | 3 calls starting at 0 | confirmedCaptures = 3 | confirmedCaptures = 3 | P |

## Class: PirateCrew

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| addMember | 1 | Adds an unaffiliated pirate | new Pirate, no crew | returns true; pirate in crewMembers; pirate.getPirateCrew() = this crew | returns true; added correctly | P |
| | 2 | Rejects a pirate already in a crew | pirate already assigned to another crew | returns false; not added | returns false; not added | P |
| | 3 | Rejects null | null | returns false | returns false | P |
| removeMember | 1 | Removes an existing member | pirate currently in crew | returns true; pirate removed; pirate.getPirateCrew() = null | returns true; removed correctly | P |
| | 2 | Fails to remove a non-member | pirate not in this crew | returns false | returns false | P |
| | 3 | Rejects null | null | returns false | returns false | P |
| getTotalCrewBounty | 1 | All members "Free" | 2 pirates, bounties 100, 200, both Free | 300 | 300 | P |
| | 2 | One member "Captured" is excluded | 2 pirates, bounties 100 (Free), 200 (Captured) | 100 | 100 | P |
| | 3 | No members | empty crew | 0 | 0 | P |
| | 4 | All members "Dead" | 2 pirates, both status = "Dead" | 0 | 0 | P |

## Class: MarineCorps

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| setOperationalFunds | 1 | Accepts a valid positive amount | 10000.0 | operationalFunds = 10000.0 | operationalFunds = 10000.0 | P |
| | 2 | Accepts zero | 0.0 | operationalFunds = 0.0 | operationalFunds = 0.0 | P |
| | 3 | Rejects a negative amount | -500.0 (current = 10000.0) | operationalFunds remains 10000.0 | operationalFunds remains 10000.0 | P |
| addMember | 1 | Adds an unaffiliated marine | new Marine, no corps | returns true; marine added | returns true; added correctly | P |
| | 2 | Rejects a marine already in a unit | marine already assigned elsewhere | returns false | returns false | P |
| | 3 | Rejects null | null | returns false | returns false | P |
| removeMember | 1 | Removes an existing member | marine currently in unit | returns true; removed; marine.getMarineCorps() = null | returns true; removed correctly | P |
| | 2 | Fails to remove a non-member | marine not in this unit | returns false | returns false | P |
| | 3 | Rejects null | null | returns false | returns false | P |

## Class: DevilFruit

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| assignToNewUser | 1 | Assigns to an unclaimed fruit | fruit.currentOwner = null, valid character | returns true; currentOwner = character; character.devilFruitPower = fruitName | returns true; assigned correctly | P |
| | 2 | Rejects assignment when already owned | fruit.currentOwner != null | returns false; currentOwner unchanged | returns false; unchanged | P |
| | 3 | Rejects null character | null (fruit unclaimed) | returns false | returns false | P |
| triggerReincarnation | 1 | Releases a currently-owned fruit | fruit.currentOwner = Luffy | returns true; Luffy added to historicalOwners; currentOwner = null; Luffy.devilFruitPower = "" | returns true; correct state | P |
| | 2 | Fails when fruit has no owner | fruit.currentOwner = null | returns false; historicalOwners unchanged | returns false; unchanged | P |
| | 3 | Historical owners accumulate over multiple reincarnations | assign to A, reincarnate, assign to B, reincarnate | historicalOwners = [A, B]; currentOwner = null | historicalOwners = [A, B] | P |

## Class: CharacterDatabase

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| addCharacter | 1 | Adds a new, unique character | new Pirate object | returns true; character in list | returns true; added correctly | P |
| | 2 | Rejects null | null | returns false | returns false | P |
| | 3 | Rejects a duplicate (same object) reference already added | same Pirate object added twice | returns false on 2nd call | returns false | P |
| viewCharacter | 1 | Finds an existing character by ID | ID of a registered character | returns matching Character object | returns matching Character object | P |
| | 2 | Returns null for a non-existent ID | ID = 9999 (unused) | returns null | returns null | P |
| | 3 | Returns null on an empty database | any ID, empty DB | returns null | returns null | P |
| deleteCharacter | 1 | Deletes an existing character | ID of a registered character | returns true; character no longer in list | returns true; removed correctly | P |
| | 2 | Fails to delete a non-existent ID | ID = 9999 | returns false | returns false | P |
| | 3 | Fails on an empty database | any ID, empty DB | returns false | returns false | P |

## Class: AffiliationDatabase

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| createPirateCrew | 1 | Creates and registers a crew | ("Foxy Pirates", "Sea Fox", "Foxy") | returns new PirateCrew; present in getAllPirateCrews() | returns new crew; registered | P |
| | 2 | Auto-generates a unique crewId | two separate calls | each crew has a distinct crewId | distinct IDs confirmed | P |
| | 3 | Registers crew with no initial members | any valid names | crew.getCrewMembers() is empty | empty list | P |
| createMarineCorps | 1 | Creates and registers a unit | ("G-5", "Vergo", 20000.0) | returns new MarineCorps; present in getAllMarineCorpsUnits() | returns new unit; registered | P |
| | 2 | Auto-generates a unique corpsId | two separate calls | each unit has a distinct corpsId | distinct IDs confirmed | P |
| | 3 | Registers unit with no initial members | any valid input | corps.getMembers() is empty | empty list | P |

## Class: DevilFruitDatabase

| Method | # | Test Description | Sample Input Data | Expected Output | Actual Output | P/F |
|---|---|---|---|---|---|---|
| createDevilFruit | 1 | Creates and registers a fruit | ("Mera Mera no Mi", "Logia", "Grants fire control.") | returns new DevilFruit; present in getAllDevilFruits() | returns new fruit; registered | P |
| | 2 | Auto-generates a unique fruitId | two separate calls | each fruit has a distinct fruitId | distinct IDs confirmed | P |
| | 3 | New fruit starts unclaimed | any valid input | getCurrentOwner() = null | null | P |
| viewDevilFruit | 1 | Finds an existing fruit by ID | ID of a registered fruit | returns matching DevilFruit object | returns matching object | P |
| | 2 | Returns null for a non-existent ID | ID = 9999 | returns null | returns null | P |
| | 3 | Returns null on an empty database | any ID, empty DB | returns null | returns null | P |
| releaseFruitOnDeath | 1 | Character currently owns a fruit | character = Luffy, Luffy owns Gomu Gomu no Mi | returns true; fruit's currentOwner = null; Luffy added to historicalOwners | returns true; fruit released correctly | P |
| | 2 | Character owns no fruit | character = Sanji, no fruit assigned to Sanji | returns false; no fruit state changed | returns false; unchanged | P |
| | 3 | Rejects null | null | returns false | returns false | P |

---
**Source of information:** https://onepiece.fandom.com/wiki/One_Piece_Wiki
