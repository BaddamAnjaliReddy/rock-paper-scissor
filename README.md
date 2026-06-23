# ✊🖐✌️ Rock Paper Scissors

> *"The world's most democratic decision-maker — no coins needed, no dice required, just the power of your fist and the audacity to choose scissors."*

---

## 🎉 What Is This?

Rock Paper Scissors (RPS) is one of humanity's greatest inventions — older than smartphones, more reliable than a coin flip, and infinitely more dramatic. It's a **zero-sum, simultaneous hand-game** where two players independently choose one of three gestures, and a simple rule set determines the winner. No board. No setup. No batteries. Just vibes and hand signals.

Whether you're settling a heated argument about who pays the bill, picking who gets the last slice of pizza, or building an AI opponent that crushes your dreams — RPS has your back.

---

## ✨ Features

- **3 Moves, Infinite Drama** — Rock, Paper, or Scissors. Simple inputs, surprisingly deep strategy.
- **Two-Player Mode** — Human vs Human: the classic face-off.
- **AI Opponent Mode** — Human vs Computer: from random choice to pattern-reading intelligence.
- **Win/Lose/Draw Detection** — Automatic outcome resolution with zero human bias.
- **Score Tracking** — Keep tabs across multiple rounds; best of 3, 5, or ∞.
- **Input Validation** — Rejects nonsense like "Rocket" or "Spoon".
- **Round History Log** — Review every move, every betrayal, every regret.
- **Extended Mode (Optional)** — Rock Paper Scissors Lizard Spock for when 3 options feel too limiting.

---

## 🎮 How to Play

```
Player 1 picks:  ✊ Rock
Player 2 picks:  ✌️ Scissors

Result: Rock crushes Scissors → Player 1 WINS! 🏆
```

### The Rules

| Move     | Beats      | Loses To  |
|----------|------------|-----------|
| ✊ Rock   | ✌️ Scissors | 🖐 Paper  |
| 🖐 Paper  | ✊ Rock     | ✌️ Scissors|
| ✌️ Scissors| 🖐 Paper  | ✊ Rock    |

> *"Paper covers Rock? Has anyone actually tested this? Rock seems pretty unconvinced."*

---

## 🧠 Algorithm Deep Dive

### Core Game Loop

```
START
  │
  ├── Initialize scores & history
  │
  └── LOOP:
        ├── Player selects move
        ├── AI selects move (random or strategic)
        ├── Compare moves
        │     ├── Same → DRAW
        │     ├── (p1 - p2) % 3 == 1 → P1 WINS
        │     └── else → P2 WINS
        ├── Update score & history
        ├── Display result
        └── Ask to play again → YES: loop | NO: show final score → END
```

### Complexity Analysis

| Operation          | Time Complexity | Space Complexity |
|--------------------|-----------------|------------------|
| Move comparison    | O(1)            | O(1)             |
| Random AI          | O(1)            | O(1)             |
| Frequency AI       | O(n)            | O(n)             |
| Markov Chain AI    | O(n)            | O(n²)            |
| Score update       | O(1)            | O(1)             |

Where `n` = number of rounds played.

---

## 🌍 Real-World Applications

Rock Paper Scissors isn't just a game — it's a surprisingly powerful model used across multiple serious domains:

### 1. 🎲 Game Theory & Decision Making
RPS is the canonical example of a **zero-sum game with mixed Nash Equilibrium**. The optimal strategy (play each move with 1/3 probability) is studied in economics, political science, and military strategy to model scenarios where no single pure strategy dominates.

### 2. 🤖 Machine Learning & AI Research
Used as a benchmark environment for:
- Reinforcement learning agents learning to exploit patterns
- Opponent modeling and theory of mind in AI
- Testing multi-agent adversarial learning systems

### 3. 🧬 Evolutionary Biology
The RPS dynamic appears in nature! Certain lizard species (*Uta stansburiana*) have three throat-color morphs that dominate each other in a rock-paper-scissors cycle — demonstrating how non-transitive relationships maintain biodiversity.

### 4. 💊 Chemical Oscillators
The **Belousov–Zhabotinsky reaction** produces spiral chemical waves that follow RPS-like cyclic dominance between chemical species — a real-world physical oscillator governed by the same logic.

### 5. 🏛️ Legal Disputes
In 2006, a US federal judge ordered opposing lawyers to resolve a procedural dispute using Rock Paper Scissors. The game has been used as a legitimate tie-breaking mechanism in auctions and business negotiations.

### 6. 🎮 Game Design
RPS is the foundation of **triangle balance systems** in game design:
- Infantry > Cavalry > Archers > Infantry (strategy games)
- Fire > Grass > Water > Fire (Pokémon)
- Tank > DPS > Healer > Tank (MMORPGs)

Any well-balanced competitive game with 3+ unit/class types is likely built on RPS logic.

### 7. 🔐 Cryptography & Commitment Schemes
Cryptographic versions of RPS (where players commit to encrypted moves before revealing) are used to teach:
- Zero-knowledge proofs
- Hash-based commitment schemes
- Secure multi-party computation protocols

---

## 🚀 Clone Repo

```bash
# Clone the repo
git clone https://github.com/yourusername/rock-paper-scissors.git
cd rock-paper-scissors


