# Latin Character Recognition MLP

<img title="" src="docs/images/screenshot.PNG" alt="Screenshot Java Client App" data-align="center" width="682">

Multilayer perceptron (MLP) trained to recognize Spanish Latin characters, digits, and symbols — inspired by the MNIST handwritten digit recognition approach, but extended to a full character set including accented letters and punctuation.

The dataset was generated synthetically: each character was rendered at 28×28 pixels across ~2700 Google Fonts using a Processing application, producing over 270,000 training samples. A separate Processing application lets the user draw characters freehand on a canvas and sends them via TCP socket to a Python inference server running the trained Keras model.

## Character Set

![Screenshot Sample Dataset](docs/images/sampledataset.png)

The network classifies 107 symbols:

```
A Á B C D E É F G H I Í J K L M N Ñ O Ó P Q R S T U Ú Ü V W X Y Z
a á b c d e é f g h i í j k l m n ñ o ó p q r s t u ú ü v w x y z
0 1 2 3 4 5 6 7 8 9
¡ ! ¿ ? * - + / \ ~ ' ' " " , ; . : < > = ° " ' ^ @ ( ) [ ] { } # $ % &
```

## Architecture

The MLP has a straightforward dense architecture:

| Layer  | Neurons               | Activation |
| ------ | --------------------- | ---------- |
| Input  | 784 (28×28 flattened) | ReLU       |
| Hidden | 184                   | ReLU       |
| Output | 107 (one per class)   | Softmax    |

Training parameters: Adam optimizer, categorical crossentropy loss, batch size 224, 5 epochs. Input pixels normalized from 0–255 to 0–1.

## How It Works

### 1. Dataset Generation (`dataset-generator/`)

A Java Processing application iterates over ~2700 `.ttf` font files. For each font, it renders every character in the set onto a 28×28 black canvas with white text. The glyph is centered within the cell using bounding box calculations. Pixel values are flattened into a 784-element row and written to CSV files:

- `X_Train.csv` / `X_Test.csv` — pixel values (784 columns, semicolon-separated)
- `Y_Train.csv` / `Y_Test.csv` — one-hot encoded labels (107 columns)
- `Y2_Train.csv` / `Y2_Test.csv` — human-readable character labels

The first ~2604 fonts are used for training, the remainder for testing. Invalid fonts (missing glyphs for required characters) are filtered out automatically.

### 2. Training (`training/`)

A Jupyter notebook loads the CSV data, normalizes pixel values, builds the MLP with Keras Sequential API, trains it, and saves the model as an `.h5` file. Training and test accuracy are reported at the end.

### 3. Inference Server (`inference-server/`)

A Python socket server loads the trained `.h5` model with Keras and listens on `localhost:12345`. When the drawing client connects and sends pixel data, the server runs `model.predict()`, returns the `argmax` index, and the client maps it back to the corresponding character.

### 4. Drawing Client (`drawing-client/`)

A Java Processing application with a freehand drawing canvas built using ControlP5. The user draws a character with the mouse, clicks "Calcular", and the canvas is captured, resized to 28×28, and sent pixel-by-pixel over TCP to the inference server. The predicted character is displayed on screen.

## Project Structure

```
├── dataset-generator/           # Processing app — renders fonts to CSV datasets
│   ├── src/
│   │   └── PGenerator/
│   │       ├── Generator.java   # Main Processing sketch + dataset generation
│   │       └── CSVFile.java     # CSV/file I/O utility
│   ├── assets/
│   │   └── fonts/               # ~2700 .ttf font files
│   └── lib/                     # Processing, ControlP5, PeasyCam JARs
│
├── training/                    # Model training
│   └── train_mlp.ipynb          # Jupyter notebook (Keras/TensorFlow)
│
├── inference-server/            # Python socket server
│   ├── server.py                # Loads model, listens for client connections
│   └── mlp_latin_chars.h5       # Trained model weights
│
├── drawing-client/              # Processing app — freehand drawing + prediction
│   ├── src/
│   │   └── JPPerceptron/
│   │       ├── Main.java
│   │       ├── MainJFrame.java  # Swing frame wrapper
│   │       ├── Canvas2D.java    # Drawing canvas + socket client
│   │       └── ...
│   ├── assets/
│   └── lib/                     # Processing, ControlP5 JARs
│
├── models/                      # Saved model files (.h5, SavedModel)
├── data/                        # Generated CSV datasets
│
└── tools/
    ├── char-visualizer/         # Processing sketch to preview character grid
    └── dataset-sketch/          # Early dataset generation prototype
```

## Requirements

- **Dataset generation / Drawing client:** Java 11+, Processing core library (included in `lib/`)
- **Training:** Python 3.8+, TensorFlow/Keras, NumPy, Pandas, Matplotlib
- **Inference server:** Python 3.8+, TensorFlow/Keras, NumPy, jpysocket

## Usage

Generate the dataset (run from `dataset-generator/`):

```bash
Open Generator.java as a Processing/NetBeans project and run the generateCSVData() method
```

Train the model:

```bash
jupyter notebook training/train_mlp.ipynb
```

Start the inference server:

```bash
cd inference-server
python mlp_server.py
```

Run the drawing client (from `app-java-client/`):

```bash
Open as a NetBeans project or run Main.java with Processing libraries in classpath
```

Draw a character on the canvas → click **Calcular** → the prediction appears on screen.

## References

- [Neural Networks and Deep Learning](http://neuralnetworksanddeeplearning.com/index.html) — Michael Nielsen (Dec 2019)
- [3Blue1Brown — Neural Networks](https://www.youtube.com/watch?v=aircAruvnKk&list=PLZHQObOWTQDNU6R1_67000Dx_ZCJB-3pi) — visual introduction to deep learning
- [Keras — MLP Image Classification](https://keras.io/examples/vision/mlp_image_classification/)
- [MNIST Database](http://yann.lecun.com/exdb/mnist/) — the original inspiration for this project

---

*Originally developed on 04 July 2021.*
