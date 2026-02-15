# 🎬 Movie Recommendation Engine

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![JUnit](https://img.shields.io/badge/JUnit-5-green.svg)](https://junit.org/junit5/)

A console-based movie recommendation system using **Weighted Cosine Similarity** algorithm. Recommends movies based on vector similarity of weighted features.

## 🎯 Features

- Recommend movies based on existing movie selection
- Recommend movies based on personal preferences
- Weighted feature similarity calculations
- Clean modular architecture
- Comprehensive JUnit testing

## 🧠 Algorithm

Each movie is a feature vector with importance weights. Similarity is calculated using:

```
                    Σ(wᵢ · v₁ᵢ · v₂ᵢ)
Similarity = ─────────────────────────────────────
             √(Σ(wᵢ · v₁ᵢ²)) · √(Σ(wᵢ · v₂ᵢ²))
```

- **1.0** = Identical movies
- **0.0** = Completely different
- Higher values = Greater similarity

## 📁 Project Structure

```
src/
├── model/          # Movie entity
├── io/             # CSV data loading
├── engine/         # Recommendation logic
├── ui/             # Console interface
└── Main.java

test/
└── engine/         # JUnit tests
```

## 🚀 How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/movie-recommendation-engine.git
   cd movie-recommendation-engine
   ```

2. **Place `movies.csv` in project root:**
   ```csv
   Title,Action,Comedy,Emotion,Thriller,Horror,CognitiveLoad,MovieLength
   Weights,0.15,0.15,0.15,0.15,0.1,0.2,0.1
   The Matrix,0.9,0.1,0.3,0.8,0.1,0.8,0.7
   Inception,0.8,0.1,0.5,0.9,0.1,1.0,0.8
   Titanic,0.3,0.2,1.0,0.4,0.1,0.4,1.0
   ```

3. **Run the program:**
   ```bash
   javac Main.java
   java Main
   ```

## 🧪 Testing

Run JUnit tests:
```bash
mvn test
```

Tests cover:
- Algorithm correctness (identical/orthogonal vectors)
- Edge cases (null, empty, mismatched vectors)
- Recommendation sorting and top-K selection

## 🛠️ Technologies

- Java 17+
- JUnit 5
- CSV file processing
- Vector mathematics

## 📈 Future Improvements

- GUI interface
- REST API
- Database integration
- Performance optimization for large datasets
- Hybrid recommendation algorithms

## 📝 License

MIT License

---

⭐ Star this project if you find it helpful!
