package com.example.data

import com.example.model.ApparatusItem
import com.example.model.Experiment
import com.example.model.NotificationItem
import com.example.model.QuizQuestion
import com.example.model.Subject

object ExperimentsRepository {

    val experiments: List<Experiment> = listOf(
        // 1. OHM'S LAW
        Experiment(
            id = "physics_ohm",
            subject = Subject.PHYSICS,
            titleEn = "Verification of Ohm's Law",
            titleKn = "ಓಮ್ ನಿಯಮದ ಸತ್ಯಾಪನೆ",
            titleHi = "ओम के नियम का सत्यापन",
            gradeLevel = "Class 10 - 12",
            estimatedDurationMin = 20,
            difficulty = "Medium",
            aimEn = "To determine the resistance per unit length of a given wire by plotting a graph of potential difference versus current.",
            aimKn = "ವಿಭವ ವ್ಯತ್ಯಾಸ ಮತ್ತು ವಿದ್ಯುತ್ ಪ್ರವಾಹದ ಗ್ರಾಫ್ ಅನ್ನು ಎಳೆಯುವ ಮೂಲಕ ವಾಹಕ ತಂತಿಯ ರೋಧವನ್ನು ಕಂಡುಹಿಡಿಯುವುದು.",
            aimHi = "विभवांतर और विद्युत धारा के बीच ग्राफ़ खींचकर दिए गए तार का प्रतिरोध ज्ञात करना।",
            syllabusEn = "NCERT / Karnataka State Board Physics Practicals - Chapter 12 (Electricity).",
            syllabusKn = "NCERT / ಕರ್ನಾಟಕ ರಾಜ್ಯ ಪಠ್ಯಕ್ರಮ - ಅಧ್ಯಾಯ ೧೨ (ವಿದ್ಯುಚ್ಛಕ್ತಿ).",
            syllabusHi = "NCERT / राज्य बोर्ड भौतिक विज्ञान प्रयोगात्मक - अध्याय 12 (विद्युत)।",
            learningObjectivesEn = listOf(
                "Understand the linear relation between Potential Difference (V) and Current (I).",
                "Measure potential difference using a voltmeter and current using an ammeter.",
                "Calculate resistance from the slope of the V-I characteristic graph.",
                "Verify Ohm's law under constant temperature conditions."
            ),
            learningObjectivesKn = listOf(
                "ವಿಭವ ವ್ಯತ್ಯಾಸ (V) ಮತ್ತು ವಿದ್ಯುತ್ ಪ್ರವಾಹದ (I) ನಡುವಿನ ನೇರ ಅನುಪಾತವನ್ನು ಗ್ರಹಿಸುವುದು.",
                "ವೋಲ್ಟ್ ಮೀಟರ್ ಮತ್ತು ಅಮ್ಮೀಟರ್ ಬಳಕೆ ಕಲಿಯುವುದು.",
                "V-I ಗ್ರಾಫ್ ನ ಇಳಿಜಾರಿನಿಂದ ರೋಧವನ್ನು (Resistance) ಲೆಕ್ಕಹಾಕುವುದು.",
                "ಸ್ಥಿರ ತಾಪಮಾನದಲ್ಲಿ ಓಮ್ ನಿಯಮವನ್ನು ದೃಢೀಕರಿಸುವುದು."
            ),
            learningObjectivesHi = listOf(
                "विभवांतर (V) और विद्युत धारा (I) के बीच रैखिक संबंध को समझना।",
                "वोल्टमीटर से विभवांतर और अमीटर से धारा मापना।",
                "V-I ग्राफ़ की ढलान से प्रतिरोध (Resistance) की गणना करना।",
                "स्थिर तापमान पर ओम के नियम का सत्यापन करना।"
            ),
            apparatusList = listOf(
                ApparatusItem("DC Battery Eliminator", "DC ಬ್ಯಾಟರಿ ಸರಬರಾಜು", "0 - 12 V Variable", "Provides regulated direct current voltage", "ಸ್ಥಿರ ವಿದ್ಯುತ್ ವಿಭವವನ್ನು ಒದಗಿಸುತ್ತದೆ", "DC बैटरी एलिमिनेटर", "नियंत्रित दिष्ट धारा वोल्टेज प्रदान करता है"),
                ApparatusItem("Ammeter", "ಅಮ್ಮೀಟರ್", "0 - 3 A range (0.05A div)", "Measures current in series", "ಸರಣಿ ಜೋಡಣೆಯಲ್ಲಿ ವಿದ್ಯುತ್ ಪ್ರವಾಹ ಅಳೆಯುತ್ತದೆ", "अमीटर", "श्रेणी क्रम में विद्युत धारा मापता है"),
                ApparatusItem("Voltmeter", "ವೋಲ್ಟ್ ಮೀಟರ್", "0 - 15 V range (0.1V div)", "Measures potential drop in parallel", "ಸಮಾಂತರವಾಗಿ ವಿಭವ ವ್ಯತ್ಯಾಸ ಅಳೆಯುತ್ತದೆ", "वोल्टमीटर", "समानांतर क्रम में विभवांतर मापता है"),
                ApparatusItem("Rheostat", "ರಿಯೋಸ್ಟಾಟ್", "Variable Resistor (1 - 50 Ω)", "Varies circuit resistance smoothly", "ಸರ್ಕ್ಯೂಟ್ ರೋಧವನ್ನು ಸರಿಹೊಂದಿಸುತ್ತದೆ", "रियोस्टेट", "परिपथ के प्रतिरोध को नियंत्रित करता है"),
                ApparatusItem("Nichrome Resistance Wire", "ನೈಕ್ರೋಮ್ ರೋಧ ತಂತಿ", "100 cm standard spool", "Fixed test resistance component", "ಪರೀಕ್ಷಿಸಲ್ಪಡುವ ವಾಹಕ ತಂತಿ", "नाइक्रोम प्रतिरोध तार", "परीक्षण हेतु निश्चित प्रतिरोध तार"),
                ApparatusItem("Plug Key Switch", "ಪ್ಲಗ್ ಕೀಲಿ ಸ್ವಿಚ್", "Single pole", "Safely completes/opens circuit", "ಸರ್ಕ್ಯೂಟ್ ಸಂಪರ್ಕ ಕಲ್ಪಿಸಲು ಅಥವಾ ಕಡಿತಗೊಳಿಸಲು", "प्लग कुंजी स्विच", "परिपथ को सुरक्षित रूप से जोड़ने/खोलने हेतु")
            ),
            corePrincipleEn = "Ohm's Law states that electric current flowing through a metallic conductor is directly proportional to the potential difference across its terminals, provided temperature and physical dimensions remain constant.",
            corePrincipleKn = "ಸ್ಥಿರ ತಾಪಮಾನದಲ್ಲಿ ವಾಹಕವೊಂದರ ಎರಡು ತುದಿಗಳ ನಡುವಿನ ವಿಭವ ವ್ಯತ್ಯಾಸವು ಅದರ ಮೂಲಕ ಹರಿಯುವ ವಿದ್ಯುತ್ ಪ್ರವಾಹಕ್ಕೆ ನೇರ ಅನುಪಾತದಲ್ಲಿರುತ್ತದೆ (V ∝ I).",
            corePrincipleHi = "ओम के नियम के अनुसार, स्थिर तापमान पर किसी धात्विक चालक से प्रवाहित होने वाली विद्युत धारा उसके सिरों के बीच के विभवांतर के अनुक्रमानुपाती होती है (V ∝ I)।",
            formulaDisplay = "V = I × R   ⟹   R = V / I",
            formulaExplanationEn = "Where V is potential difference in Volts, I is current in Amperes, and R is resistance in Ohms (Ω). The slope of the V vs I graph yields resistance R.",
            formulaExplanationKn = "ಇಲ್ಲಿ V = ವಿಭವ ವ್ಯತ್ಯಾಸ (ವೋಲ್ಟ್), I = ವಿದ್ಯುತ್ ಪ್ರವಾಹ (ಆಂಪಿಯರ್), ಮತ್ತು R = ರೋಧ (ಓಮ್). V-I ಗ್ರಾಫ್ ನ ಇಳಿಜಾರು ವಾಹಕದ ರೋಧ R ಅನ್ನು ನೀಡುತ್ತದೆ.",
            formulaExplanationHi = "जहाँ V = विभवांतर (वोल्ट), I = विद्युत धारा (एम्पियर), और R = प्रतिरोध (ओम) है। V-I ग्राफ़ की ढलान प्रतिरोध R देती है।",
            precautionsEn = listOf(
                "Clean the connecting wire ends with sandpaper before making contacts.",
                "Ensure the key is kept open while making electrical circuit connections.",
                "Connect the ammeter strictly in series and the voltmeter in parallel.",
                "Do not allow high current to pass for a prolonged duration to prevent overheating."
            ),
            precautionsKn = listOf(
                "ತಂತಿಗಳ ತುದಿಗಳನ್ನು ಮರಳು ಕಾಗದದಿಂದ ಸ್ವಚ್ಛಗೊಳಿಸಿ ಬಿಗಿಯಾಗಿ ಜೋಡಿಸಿ.",
                "ಜೋಡಣೆ ಮಾಡುವಾಗ ಪ್ಲಗ್ ಕೀಲಿಯನ್ನು ತೆಗೆದಿರಬೇಕು.",
                "ಅಮ್ಮೀಟರ್ ಅನ್ನು ಸರಣಿಯಲ್ಲೂ ಮತ್ತು ವೋಲ್ಟ್ ಮೀಟರ್ ಅನ್ನು ಸಮಾಂತರದಲ್ಲೂ ಜೋಡಿಸಿ.",
                "ತಂತಿ ಬಿಸಿಯಾಗುವುದನ್ನು ತಪ್ಪಿಸಲು ದೀರ್ಘಕಾಲ ವಿದ್ಯುತ್ ಹರಿಯಲು ಬಿಡಬೇಡಿ."
            ),
            precautionsHi = listOf(
                "संयोजन करने से पहले तारों के सिरों को रेगमाल से साफ़ करें।",
                "परिपथ जोड़ते समय प्लग कुंजी खुली रखें।",
                "अमीटर को हमेशा श्रेणी क्रम में और वोल्टमीटर को समानांतर क्रम में जोड़ें।",
                "तार को अधिक गर्म होने से बचाने के लिए लंबे समय तक उच्च धारा प्रवाहित न होने दें।"
            ),
            xLabelEn = "Current (I)",
            xLabelKn = "ವಿದ್ಯುತ್ ಪ್ರವಾಹ (I)",
            xLabelHi = "विद्युत धारा (I)",
            yLabelEn = "Potential Difference (V)",
            yLabelKn = "ವಿಭವ ವ್ಯತ್ಯಾಸ (V)",
            yLabelHi = "विभवांतर (V)",
            xUnit = "A",
            yUnit = "V",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "If the potential difference across a wire is doubled at constant temperature, the current will:",
                    questionKn = "ಸ್ಥಿರ ತಾಪಮಾನದಲ್ಲಿ ತಂತಿಯ ವಿಭವ ವ್ಯತ್ಯಾಸವನ್ನು ದ್ವಿಗುಣಗೊಳಿಸಿದರೆ, ವಿದ್ಯುತ್ ಪ್ರವಾಹವು:",
                    optionsEn = listOf("Remain unchanged", "Double", "Halve", "Become zero"),
                    optionsKn = listOf("ಬದಲಾಗುವುದಿಲ್ಲ", "ದ್ವಿಗುಣವಾಗುತ್ತದೆ", "ಅರ್ಧವಾಗುತ್ತದೆ", "ಶೂನ್ಯವಾಗುತ್ತದೆ"),
                    correctIndex = 1,
                    explanationEn = "According to Ohm's Law (V = I × R), current is directly proportional to potential difference.",
                    explanationKn = "ಓಮ್ ನಿಯಮದ ಪ್ರಕಾರ (V ∝ I), ವಿಭವ ವ್ಯತ್ಯಾಸ ದ್ವಿಗುಣಗೊಂಡರೆ ವಿದ್ಯುತ್ ಪ್ರವಾಹವೂ ದ್ವಿಗುಣವಾಗುತ್ತದೆ."
                ),
                QuizQuestion(
                    id = 2,
                    questionEn = "Why must an ammeter always be connected in series with the load resistor?",
                    questionKn = "ಅಮ್ಮೀಟರ್ ಅನ್ನು ಯಾವಾಗಲೂ ಸರಣಿ ಜೋಡಣೆಯಲ್ಲಿ ಏಕೆ ಸಂಪರ್ಕಿಸಬೇಕು?",
                    optionsEn = listOf("It has very high resistance", "It has very low resistance so total current flows through it", "To measure voltage drop", "To prevent sparks"),
                    optionsKn = listOf("ಇದು ಅಧಿಕ ರೋಧ ಹೊಂದಿರುತ್ತದೆ", "ಇದು ಕಡಿಮೆ ರೋಧ ಹೊಂದಿರುವುದರಿಂದ ಸಂಪೂರ್ಣ ವಿದ್ಯುತ್ ಇದರ ಮೂಲಕ ಹರಿಯುತ್ತದೆ", "ವೋಲ್ಟೇಜ್ ಅಳೆಯಲು", "ಕಿಡಿ ಉಂಟಾಗದಂತೆ ತಡೆಯಲು"),
                    correctIndex = 1,
                    explanationEn = "An ideal ammeter has zero internal resistance, ensuring it does not alter the circuit current while measuring.",
                    explanationKn = "ಆದರ್ಶ ಅಮ್ಮೀಟರ್ ಕಡಿಮೆ ಆಂತರಿಕ ರೋಧ ಹೊಂದಿರುತ್ತದೆ, ಇದರಿಂದ ಸರ್ಕ್ಯೂಟ್ ಪ್ರವಾಹಕ್ಕೆ ಅಡ್ಡಿಯಾಗುವುದಿಲ್ಲ."
                ),
                QuizQuestion(
                    id = 3,
                    questionEn = "What does the slope of a V-I graph (V on Y-axis, I on X-axis) represent?",
                    questionKn = "V-I ಗ್ರಾಫ್‌ನ ಇಳಿಜಾರು (Y-ಅಕ್ಷದಲ್ಲಿ V, X-ಅಕ್ಷದಲ್ಲಿ I) ಏನನ್ನು ಪ್ರತಿನಿಧಿಸುತ್ತದೆ?",
                    optionsEn = listOf("Conductance (G)", "Resistance (R)", "Electric Power (P)", "Energy (E)"),
                    optionsKn = listOf("ವಾಹಕತ್ವ (G)", "ರೋಧ (R)", "ವಿದ್ಯುತ್ ಸಾಮರ್ಥ್ಯ (P)", "ವಿದ್ಯುತ್ ಶಕ್ತಿ (E)"),
                    correctIndex = 1,
                    explanationEn = "Slope = ΔV / ΔI, which equals Resistance R in Ohms.",
                    explanationKn = "ಇಳಿಜಾರು = ΔV / ΔI, ಇದು ವಾಹಕದ ರೋಧ R (ಓಮ್) ಗೆ ಸಮನಾಗಿರುತ್ತದೆ."
                )
            )
        ),

        // 2. SIMPLE PENDULUM
        Experiment(
            id = "physics_pendulum",
            subject = Subject.PHYSICS,
            titleEn = "Simple Pendulum & Acceleration due to Gravity (g)",
            titleKn = "ಸರಳ ಲೋಲಕ ಮತ್ತು ಗುರುತ್ವಾಕರ್ಷಣ ವೇಗೋತ್ಕರ್ಷ (g)",
            titleHi = "सरल लोलक और गुरुत्वीय त्वरण (g)",
            gradeLevel = "Class 9 - 11",
            estimatedDurationMin = 25,
            difficulty = "Easy",
            aimEn = "To measure the time period of a simple pendulum for various lengths and determine the acceleration due to gravity (g) using an L-T² graph.",
            aimKn = "ವಿವಿಧ ಉದ್ದದ ಸರಳ ಲೋಲಕದ ಆವರ್ತನಾ ಕಾಲವನ್ನು ಅಳೆದು, L-T² ಗ್ರಾಫ್ ಬಳಸಿ ಗುರುತ್ವಾಕರ್ಷಣ ವೇಗೋತ್ಕರ್ಷವನ್ನು (g) ಕಂಡುಹಿಡಿಯುವುದು.",
            aimHi = "विभिन्न लंबाइयों के सरल लोलक का आवर्त काल मापकर L-T² ग्राफ़ द्वारा गुरुत्वीय त्वरण (g) ज्ञात करना।",
            syllabusEn = "Class 9/11 Motion & Gravitation Practicals (CBSE / KSEEB).",
            syllabusKn = "೯ ಮತ್ತು ೧೧ ನೇ ತರಗತಿ ಚಲನೆ ಮತ್ತು ಗುರುತ್ವಾಕರ್ಷಣೆ ಪ್ರಾಯೋಗಿಕ ಪಠ್ಯಕ್ರಮ.",
            syllabusHi = "कक्षा 9/11 गति और गुरुत्वाकर्षण प्रयोगात्मक पाठ्यक्रम।",
            learningObjectivesEn = listOf(
                "Observe simple harmonic oscillation of a small metallic bob.",
                "Understand how pendulum length (L) affects its time period (T).",
                "Learn precision time measurement using a digital stopwatch.",
                "Calculate local acceleration due to gravity g accurately."
            ),
            learningObjectivesKn = listOf(
                "ಸರಳ ಆವರ್ತಕ ಚಲನೆಯ ಮೂಲ ತತ್ವಗಳನ್ನು ಪ್ರಾಯೋಗಿಕವಾಗಿ ನೋಡುವುದು.",
                "ಲೋಲಕದ ಉದ್ದ (L) ಮತ್ತು ಆವರ್ತನಾ ಕಾಲ (T) ದ ನಡುವಿನ ಸಂಬಂಧ ತಿಳಿಯುವುದು.",
                "ಸ್ಟಾಪ್ ವಾಚ್ ಬಳಸಿ ನಿಖರವಾಗಿ ಕಾಲವನ್ನು ಮಾಪನ ಮಾಡುವುದು.",
                "ಭೂಮಿಯ ಗುರುತ್ವಾಕರ್ಷಣ ವೇಗೋತ್ಕರ್ಷ g ಮೌಲ್ಯವನ್ನು ನಿರ್ಧರಿಸುವುದು."
            ),
            apparatusList = listOf(
                ApparatusItem("Heavy Brass Bob with Hook", "ಹಿತ್ತಾಳೆ ಲೋಲಕದ ಗುಂಡು", "Spherical 50g mass", "Oscillating point mass", "ಆವರ್ತಿಸುವ ಕಾಯ"),
                ApparatusItem("Inextensible Fine Thread", "ಸ್ಥಿತಿಸ್ಥಾಪಕವಲ್ಲದ ದಾರ", "Length up to 150 cm", "Suspends the pendulum bob", "ಗುಂಡನ್ನು ತೂಗುಹಾಕುವ ದಾರ"),
                ApparatusItem("Rigid Stand & Clamp", "ಸ್ಟ್ಯಾಂಡ್ ಮತ್ತು ಕ್ಲ್ಯಾಂಪ್", "Heavy iron base", "Provides firm fixed pivot point", "ಭದ್ರವಾದ ಆಧಾರ ಒದಗಿಸುತ್ತದೆ"),
                ApparatusItem("Digital Lab Stopwatch", "ಡಿಜಿಟಲ್ ಸ್ಟಾಪ್ ವಾಚ್", "0.01 sec precision", "Measures oscillation duration", "ಆವರ್ತನ ಕಾಲ ಅಳೆಯಲು"),
                ApparatusItem("Vernier Callipers & Meter Scale", "ವರ್ನಿಯರ್ ಕ್ಯಾಲಿಪರ್ಸ್ & ಮೀಟರ್ ಪಟ್ಟಿ", "Standard lab calibration", "Measures bob radius and string length", "ಉದ್ದವನ್ನು ನಿಖರವಾಗಿ ಅಳೆಯಲು")
            ),
            corePrincipleEn = "For small angular displacements (< 10°), a simple pendulum executes Simple Harmonic Motion (SHM). The time period depends solely on length and gravity, independent of the bob's mass.",
            corePrincipleKn = "ಕಡಿಮೆ ಕೋನದ ವಿಸ್ಥಾಪನೆಯಲ್ಲಿ ಸರಳ ಲೋಲಕವು ಸರಳ ಆವರ್ತಕ ಚಲನೆ ತೋರುತ್ತದೆ. ಆವರ್ತನಾ ಕಾಲವು ದಾರದ ಉದ್ದ ಮತ್ತು ಗುರುತ್ವವನ್ನು ಮಾತ್ರ ಅವಲಂಬಿಸಿರುತ್ತದೆ, ಗುಂಡಿನ ತೂಕವನ್ನಲ್ಲ.",
            formulaDisplay = "T = 2π √(L / g)   ⟹   g = 4π² × (L / T²)",
            formulaExplanationEn = "L = Effective length (string + bob radius). Slope of L vs T² graph equals g / (4π²), yielding g ≈ 9.8 m/s².",
            formulaExplanationKn = "L = ಪರಿಣಾಮಕಾರಿ ಉದ್ದ. L-T² ಗ್ರಾಫ್ ನ ಇಳಿಜಾರಿನಿಂದ g = 4π² × (L / T²) ಮೂಲಕ g ಮೌಲ್ಯವನ್ನು ಲೆಕ್ಕಹಾಕಲಾಗುತ್ತದೆ (ಅಂದಾಜು 9.8 m/s²).",
            precautionsEn = listOf(
                "Keep angular amplitude small (less than 10 degrees) so sin θ ≈ θ.",
                "Ensure oscillations are strictly planar and free from circular motion.",
                "Measure the effective length from the point of suspension to the center of gravity of the bob.",
                "Conduct timing over 20 complete oscillations to minimize human reaction time errors."
            ),
            precautionsKn = listOf(
                "ಆವರ್ತನ ಕೋನ ೧೦ ಡಿಗ್ರಿಗಿಂತ ಕಡಿಮೆಯಿರಬೇಕು.",
                "ಗುಂಡು ಕೇವಲ ಒಂದೇ ಸಮತಲದಲ್ಲಿ ಸರಳವಾಗಿ ಚಲಿಸಬೇಕು, ಸುತ್ತಬಾರದು.",
                "ತೂಗುಹಾಕಿದ ಬಿಂದುವಿನಿಂದ ಗುಂಡಿನ ಕೇಂದ್ರದವರೆಗೆ ನಿಖರ ಉದ್ದ ಅಳೆಯಿರಿ.",
                "ನಿಖರತೆಗಾಗಿ ಕನಿಷ್ಠ ೨೦ ಆವರ್ತನಗಳ ಸರಾಸರಿ ಸಮಯವನ್ನು ಲೆಕ್ಕಹಾಕಿ."
            ),
            xLabelEn = "Effective Length (L)",
            xLabelKn = "ಪರಿಣಾಮಕಾರಿ ಉದ್ದ (L)",
            yLabelEn = "Time Period Squared (T²)",
            yLabelKn = "ಆವರ್ತನ ಕಾಲದ ವರ್ಗ (T²)",
            xUnit = "m",
            yUnit = "s²",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "If a pendulum is taken to the Moon where gravity is 1/6th of Earth, its time period will:",
                    questionKn = "ಲೋಲಕವನ್ನು ಭೂಮಿಯ ೧/೬ ರಷ್ಟು ಗುರುತ್ವವಿರುವ ಚಂದ್ರನ ಮೇಲೆ ಕೊಂಡೊಯ್ದರೆ, ಅದರ ಆವರ್ತನ ಕಾಲ:",
                    optionsEn = listOf("Decrease", "Increase by √6 times", "Remain identical", "Become zero"),
                    optionsKn = listOf("ಕಡಿಮೆಯಾಗುತ್ತದೆ", "√೬ ರಷ್ಟು ಹೆಚ್ಚಾಗುತ್ತದೆ", "ಹಾಗೆಯೇ ಇರುತ್ತದೆ", "ಶೂನ್ಯವಾಗುತ್ತದೆ"),
                    correctIndex = 1,
                    explanationEn = "Since T is inversely proportional to √g, lower gravity increases the time period (it swings slower).",
                    explanationKn = "T ∝ 1/√g ಆಗಿರುವುದರಿಂದ, ಗುರುತ್ವ ಕಡಿಮೆಯಾದಂತೆ ಲೋಲಕ ನಿಧಾನವಾಗಿ ತೂಗುತ್ತದೆ (ಆವರ್ತನ ಕಾಲ ಹೆಚ್ಚುತ್ತದೆ)."
                ),
                QuizQuestion(
                    id = 2,
                    questionEn = "Does replacing a 50g brass bob with a 100g lead bob change the pendulum's time period?",
                    questionKn = "೫೦ ಗ್ರಾಂ ಗುಂಡಿನ ಬದಲಿಗೆ ೧೦೦ ಗ್ರಾಂ ಗುಂಡನ್ನು ತೂಗುಹಾಕಿದರೆ ಆವರ್ತನ ಕಾಲ ಬದಲಾಗುವುದೇ?",
                    optionsEn = listOf("Yes, it doubles", "Yes, it halves", "No, mass does not affect time period", "Depends on room temperature"),
                    optionsKn = listOf("ಹೌದು, ದ್ವಿಗುಣವಾಗುತ್ತದೆ", "ಹೌದು, ಅರ್ಧವಾಗುತ್ತದೆ", "ಇಲ್ಲ, ತೂಕವು ಆವರ್ತನ ಕಾಲದ ಮೇಲೆ ಪ್ರಭಾವ ಬೀರದು", "ಕೋಣೆಯ ಉಷ್ಣತೆಯನ್ನು ಅವಲಂಬಿಸಿದೆ"),
                    correctIndex = 2,
                    explanationEn = "The period formula T = 2π√(L/g) contains no mass term m.",
                    explanationKn = "T = 2π√(L/g) ಸೂತ್ರದಲ್ಲಿ ದ್ರವ್ಯರಾಶಿ (m) ಇಲ್ಲದಿರುವುದರಿಂದ ಆವರ್ತನ ಕಾಲ ಬದಲಾಗುವುದಿಲ್ಲ."
                )
            )
        ),

        // 3. ACID-BASE TITRATION
        Experiment(
            id = "chem_titration",
            subject = Subject.CHEMISTRY,
            titleEn = "Acid-Base Titration (HCl vs NaOH)",
            titleKn = "ಆಮ್ಲ-ಪ್ರತ್ಯಾಮ್ಲ ಟೈಟ್ರೇಶನ್ (HCl vs NaOH)",
            titleHi = "अम्ल-क्षार अनुमापन (HCl बनाम NaOH)",
            gradeLevel = "Class 10 - 12",
            estimatedDurationMin = 25,
            difficulty = "Medium",
            aimEn = "To determine the molar concentration (strength) of hydrochloric acid (HCl) by titrating it against standard sodium hydroxide (NaOH) solution with phenolphthalein indicator.",
            aimKn = "ಫಿನಾಫ್ಥಲೀನ್ ಸೂಚಕ ಬಳಸಿ, ಪ್ರಮಾಣಿತ NaOH ದ್ರಾವಣದೊಂದಿಗೆ HCl ಆಮ್ಲದ ಸಾರತೆಯನ್ನು (Concentration) ಟೈಟ್ರೇಶನ್ ಮೂಲಕ ನಿರ್ಧರಿಸುವುದು.",
            aimHi = "फिनॉल्फथेलिन सूचक का उपयोग करके मानक NaOH विलयन के साथ अनुमापन द्वारा HCl अम्ल की मोलर सांद्रता ज्ञात करना।",
            syllabusEn = "Senior Secondary Chemistry Lab - Volumetric Analysis (Neutralization).",
            syllabusKn = "ರಸಾಯನಶಾಸ್ತ್ರ ಪ್ರಾಯೋಗಿಕ - ಗಾತ್ರ ಮಾಪನ ವಿಶ್ಲೇಷಣೆ (ತಟಸ್ಥೀಕರಣ).",
            syllabusHi = "रसायन विज्ञान प्रयोगशाला - आयतनी विश्लेषण (उदासीनीकरण)।",
            learningObjectivesEn = listOf(
                "Master the technique of burette manipulation and dropwise titration.",
                "Detect sharp stoichiometric equivalence point via color transition (colorless to light pink).",
                "Apply volumetric molarity equation N₁V₁ = N₂V₂.",
                "Understand proton neutralization reaction mechanics."
            ),
            learningObjectivesKn = listOf(
                "ಬ್ಯುರೆಟ್ ಬಳಸಿ ಹನಿ-ಹನಿಯಾಗಿ ದ್ರಾವಣ ಬೆರೆಸುವ ಕೌಶಲ ಕಲಿಯುವುದು.",
                "ಬಣ್ಣ ಬದಲಾವಣೆಯ (ವರ್ಣರಹಿತದಿಂದ ತಿಳಿ ಗುಲಾಬಿ) ಮೂಲಕ ತಟಸ್ಥೀಕರಣ ಬಿಂದು ಗುರುತಿಸುವುದು.",
                "N₁V₁ = N₂V₂ ಸೂತ್ರ ಬಳಸಿ ಅಪರಿಚಿತ ಸಾರತೆಯನ್ನು ಲೆಕ್ಕಹಾಕುವುದು.",
                "ಆಮ್ಲ ಮತ್ತು ಪ್ರತ್ಯಾಮ್ಲದ ರಾಸಾಯನಿಕ ಕ್ರಿಯೆಯನ್ನು ಅರ್ಥೈಸಿಕೊಳ್ಳುವುದು."
            ),
            apparatusList = listOf(
                ApparatusItem("Burette & Stand", "ಬ್ಯುರೆಟ್ ಮತ್ತು ಸ್ಟ್ಯಾಂಡ್", "50 mL graduated (0.1 mL)", "Holds standard titrant solution (NaOH)", "ಪ್ರಮಾಣಿತ ಕ್ಷಾರ ದ್ರಾವಣ ತುಂಬಲು"),
                ApparatusItem("Conical Flask", "ಕೋನಿಕಲ್ ಫ್ಲಾಸ್ಕ್", "250 mL Borosilicate", "Contains acid analyte with indicator", "ಆಮ್ಲ ಮತ್ತು ಸೂಚಕ ದ್ರಾವಣವನ್ನು ಇರಿಸಲು"),
                ApparatusItem("Volumetric Pipette", "ಪಿಪೆಟ್", "10 mL calibrated", "Accurately dispenses HCl aliquot", "ನಿಖರವಾಗಿ ೧೦ mL ಆಮ್ಲ ಅಳೆಯಲು"),
                ApparatusItem("Phenolphthalein Indicator", "ಫಿನಾಫ್ಥಲೀನ್ ಸೂಚಕ", "0.1% ethanolic solution", "pH-sensitive organic dye (changes at pH 8.2)", "pH ಬದಲಾವಣೆಗೆ ಸ್ಪಂದಿಸುವ ಸಾವಯವ ಸೂಚಕ"),
                ApparatusItem("Standard NaOH Solution", "ಪ್ರಮಾಣಿತ NaOH ದ್ರಾವಣ", "0.100 M", "Primary neutralizing base", "ತಟಸ್ಥಗೊಳಿಸುವ ಕ್ಷಾರ")
            ),
            corePrincipleEn = "Neutralization reaction: HCl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l). Phenolphthalein remains colorless in acidic medium (pH < 8.2) and transforms into a distinct permanent light pink at the faint alkaline equivalence point.",
            corePrincipleKn = "ತಟಸ್ಥೀಕರಣ ಕ್ರಿಯೆ: HCl + NaOH → NaCl + H₂O. ಆಮ್ಲೀಯ ಮಾಧ್ಯಮದಲ್ಲಿ ಫಿನಾಫ್ಥಲೀನ್ ವರ್ಣರಹಿತವಾಗಿರುತ್ತದೆ ಮತ್ತು ತಟಸ್ಥ ಬಿಂದು ತಲುಪಿದ ತಕ್ಷಣ ಕ್ಷಾರೀಯತೆಯಲ್ಲಿ ತಿಳಿ ಗುಲಾಬಿ ಬಣ್ಣಕ್ಕೆ ತಿರುಗುತ್ತದೆ.",
            formulaDisplay = "M₁ × V₁ = M₂ × V₂   ⟹   M(Acid) = (M(Base) × V(Base)) / V(Acid)",
            formulaExplanationEn = "Where M₁ and V₁ are molarity and volume of HCl, while M₂ and V₂ are molarity and concordant volume of NaOH used.",
            formulaExplanationKn = "ಇಲ್ಲಿ M₁ ಮತ್ತು V₁ ಆಮ್ಲದ ಸಾರತೆ ಹಾಗೂ ಗಾತ್ರ, M₂ ಮತ್ತು V₂ ಕ್ಷಾರ NaOH ನ ಸಾರತೆ ಮತ್ತು ಖರ್ಚಾದ ಗಾತ್ರವಾಗಿದೆ.",
            precautionsEn = listOf(
                "Rinse the burette with distilled water, then with standard NaOH before filling.",
                "Ensure no air bubble is trapped in the burette nozzle below the stopcock.",
                "Swirl the conical flask gently and continuously while adding the titrant.",
                "Stop at the first appearance of a permanent faint pink tint persisting for 30 seconds."
            ),
            precautionsKn = listOf(
                "ಬ್ಯುರೆಟ್ ಅನ್ನು ಮೊದಲು ಶುದ್ಧ ನೀರಿನಿಂದ, ನಂತರ NaOH ನಿಂದ ತೊಳೆದು ತುಂಬಿಸಿ.",
                "ಬ್ಯುರೆಟ್ ನ ನಳಿಕೆಯಲ್ಲಿ ಯಾವುದೇ ಗಾಳಿಯ ಗುಳ್ಳೆ ಇರದಂತೆ ನೋಡಿಕೊಳ್ಳಿ.",
                "ದ್ರಾವಣ ಬೆರೆಸುವಾಗ ಫ್ಲಾಸ್ಕ್ ಅನ್ನು ನಿಧಾನವಾಗಿ ವೃತ್ತಾಕಾರದಲ್ಲಿ ತಿರುಗಿಸುತ್ತಿರಿ.",
                "ತಿಳಿ ಗುಲಾಬಿ ಬಣ್ಣ ೩೦ ಸೆಕೆಂಡುಗಳ ಕಾಲ ಸ್ಥಿರವಾಗಿ ಕಂಡ ತಕ್ಷಣ ನಳಿಕೆಯನ್ನು ಮುಚ್ಚಿ."
            ),
            xLabelEn = "Titration Trial #",
            xLabelKn = "ಪ್ರಯೋಗ ಸಂಖ್ಯೆ #",
            yLabelEn = "Volume of NaOH consumed (mL)",
            yLabelKn = "ಖರ್ಚಾದ NaOH ಗಾತ್ರ (mL)",
            xUnit = "Trial",
            yUnit = "mL",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "What is the color change of phenolphthalein indicator at the end point of acid-base titration?",
                    questionKn = "ಆಮ್ಲ-ಕ್ಷಾರ ಟೈಟ್ರೇಶನ್ ಅಂತ್ಯದಲ್ಲಿ ಫಿನಾಫ್ಥಲೀನ್ ಸೂಚಕದ ಬಣ್ಣ ಬದಲಾವಣೆ ಏನು?",
                    optionsEn = listOf("Pink to Colorless", "Colorless to Faint Pink", "Yellow to Blue", "Red to Green"),
                    optionsKn = listOf("ಗುಲಾಬಿಯಿಂದ ವರ್ಣರಹಿತ", "ವರ್ಣರಹಿತದಿಂದ ತಿಳಿ ಗುಲಾಬಿ", "ಹಳದಿಯಿಂದ ನೀಲಿ", "ಕೆಂಪಿನಿಂದ ಹಸಿರು"),
                    correctIndex = 1,
                    explanationEn = "In acid, phenolphthalein is protonated and colorless; at equivalence pH > 8.2 it turns light pink.",
                    explanationKn = "ಆಮ್ಲದಲ್ಲಿ ವರ್ಣರಹಿತವಾಗಿದ್ದು, ತಟಸ್ಥ ಬಿಂದುವಿನಲ್ಲಿ ಕ್ಷಾರ ಹೆಚ್ಚಿದಂತೆ ತಿಳಿ ಗುಲಾಬಿ ಬಣ್ಣ ಬರುತ್ತದೆ."
                ),
                QuizQuestion(
                    id = 2,
                    questionEn = "If 10 mL of 0.1M HCl requires exactly 10 mL of NaOH, what is the molarity of the NaOH?",
                    questionKn = "೧೦ mL ೦.೧M HCl ತಟಸ್ಥಗೊಳ್ಳಲು ನಿಖರವಾಗಿ ೧೦ mL NaOH ಬೇಕಾದರೆ, NaOH ನ ಸಾರತೆ ಎಷ್ಟು?",
                    optionsEn = listOf("0.05 M", "0.10 M", "0.20 M", "1.00 M"),
                    optionsKn = listOf("೦.೦೫ M", "೦.೧೦ M", "೦.೨೦ M", "೧.೦೦ M"),
                    correctIndex = 1,
                    explanationEn = "M₁V₁ = M₂V₂ => (0.1 M × 10 mL) = M₂ × 10 mL => M₂ = 0.1 M.",
                    explanationKn = "M₁V₁ = M₂V₂ ಸೂತ್ರದಿಂದ: ೦.೧ × ೧೦ = M₂ × ೧೦, ಆದ್ದರಿಂದ M₂ = ೦.೧ M."
                )
            )
        ),

        // 4. DETERMINATION OF PH
        Experiment(
            id = "chem_ph",
            subject = Subject.CHEMISTRY,
            titleEn = "Determination of pH of Common Solutions",
            titleKn = "ಸಾಮಾನ್ಯ ದ್ರಾವಣಗಳ pH ಮೌಲ್ಯ ನಿರ್ಧರಿಸುವುದು",
            titleHi = "सामान्य विलयनों का pH मान ज्ञात करना",
            gradeLevel = "Class 9 - 11",
            estimatedDurationMin = 15,
            difficulty = "Easy",
            aimEn = "To determine the pH value of various everyday laboratory and domestic solutions using pH paper and universal indicator color chart.",
            aimKn = "pH ಕಾಗದ ಮತ್ತು ಸಾರ್ವತ್ರಿಕ ಸೂಚಕ ಬಳಸಿ ವಿವಿಧ ನಿತ್ಯಬಳಕೆಯ ದ್ರಾವಣಗಳ pH ಮೌಲ್ಯವನ್ನು ಕಂಡುಹಿಡಿಯುವುದು.",
            aimHi = "pH पेपर और सार्वत्रिक सूचक रंग चार्ट का उपयोग करके दैनिक और प्रयोगशाला विलयनों का pH मान ज्ञात करना।",
            syllabusEn = "Class 10 Science Chapter 2 - Acids, Bases and Salts.",
            syllabusKn = "೧೦ನೇ ತರಗತಿ ವಿಜ್ಞಾನ - ಆಮ್ಲಗಳು, ಪ್ರತ್ಯಾಮ್ಲಗಳು ಮತ್ತು ಲವಣಗಳು.",
            syllabusHi = "कक्षा 10 विज्ञान अध्याय 2 - अम्ल, क्षारक एवं लवण।",
            learningObjectivesEn = listOf(
                "Understand the logarithmic pH scale from 0 (strongly acidic) to 14 (strongly basic).",
                "Observe distinct color transitions on universal indicator test paper strips.",
                "Classify common substances into acidic, neutral, or alkaline categories."
            ),
            learningObjectivesKn = listOf(
                "೦ ರಿಂದ ೧೪ ರವರೆಗಿನ pH ಮಾಪಕದ ತತ್ವಗಳನ್ನು ತಿಳಿಯುವುದು.",
                "ವಿವಿಧ ದ್ರಾವಣಗಳಿಗೆ pH ಕಾಗದದ ಬಣ್ಣ ಬದಲಾವಣೆಯನ್ನು ವೀಕ್ಷಿಸುವುದು.",
                "ಪದಾರ್ಥಗಳನ್ನು ಆಮ್ಲೀಯ, ತಟಸ್ಥ ಅಥವಾ ಪ್ರತ್ಯಾಮ್ಲೀಯ ಎಂದು ವರ್ಗೀಕರಿಸುವುದು."
            ),
            apparatusList = listOf(
                ApparatusItem("Universal pH Paper Strips", "ಸಾರ್ವತ್ರಿಕ pH ಪಟ್ಟಿಗಳು", "Full range 1 - 14", "Changes color based on hydrogen ion concentration", "H+ ಅಯಾನುಗಳಿಗೆ ತಕ್ಕಂತೆ ಬಣ್ಣ ಬದಲಾಯಿಸುತ್ತದೆ"),
                ApparatusItem("Standard pH Color Chart", "ಪ್ರಮಾಣಿತ pH ಬಣ್ಣದ ಚಾರ್ಟ್", "Calibrated visual comparison chart", "Matches color to numerical pH index", "ಬಣ್ಣವನ್ನು ಹೋಲಿಸಿ pH ಸಂಖ್ಯೆ ತಿಳಿಯಲು"),
                ApparatusItem("Watch Glasses / Test Tubes", "ವಾಚ್ ಗ್ಲಾಸ್ / ಪ್ರಣಾಳಗಳು", "Clean dry borosilicate", "Holds sample droplets", "ಪರೀಕ್ಷಾ ದ್ರಾವಣಗಳನ್ನು ಇರಿಸಲು"),
                ApparatusItem("Glass Dropper", "ಗಾಜಿನ ಡ್ರಾಪರ್", "Fine tip pipette", "Transfers solution droplets without contamination", "ಹನಿಗಳನ್ನು ಹಾಕಲು")
            ),
            corePrincipleEn = "pH is defined as the negative logarithm of hydrogen ion concentration: pH = -log₁₀[H⁺]. Acidic solutions have pH < 7, neutral pure water has pH = 7, and basic solutions have pH > 7.",
            corePrincipleKn = "pH ಮೌಲ್ಯವು ಹೈಡ್ರೋಜನ್ ಅಯಾನುಗಳ ಸಾರತೆಯ ಋಣಾತ್ಮಕ ಲಾಗರಿಥಮ್ ಆಗಿದೆ: pH = -log₁₀[H⁺]. ಆಮ್ಲೀಯ ದ್ರಾವಣಗಳ pH < ೭, ತಟಸ್ಥ ದ್ರಾವಣಗಳ pH = ೭ ಮತ್ತು ಕ್ಷಾರೀಯ ದ್ರಾವಣಗಳ pH > ೭ ಆಗಿರುತ್ತದೆ.",
            formulaDisplay = "pH = -log₁₀ [H⁺]   ;   pH + pOH = 14",
            formulaExplanationEn = "Red corresponds to pH 1-2 (strong acid), yellow/green corresponds to pH 6-7 (neutral), blue/violet corresponds to pH 10-14 (strong base).",
            formulaExplanationKn = "ಕೆಂಪು ಬಣ್ಣ pH ೧-೨ (ತೀವ್ರ ಆಮ್ಲ), ಹಸಿರು ಬಣ್ಣ pH ೭ (ತಟಸ್ಥ ನೀರು), ನೀಲಿ/ನೇರಳೆ ಬಣ್ಣ pH ೧೦-೧೪ (ತೀವ್ರ ಕ್ಷಾರ) ವನ್ನು ಸೂಚಿಸುತ್ತದೆ.",
            precautionsEn = listOf(
                "Do not touch the test end of the pH paper strip with bare fingers.",
                "Use a clean separate dropper or rinse thoroughly between different solutions to prevent cross-contamination.",
                "Read the color match immediately while the test strip is still moist."
            ),
            precautionsKn = listOf(
                "pH ಪಟ್ಟಿಯ ತುದಿಯನ್ನು ಬರಿಗೈಯಿಂದ ಮುಟ್ಟಬೇಡಿ.",
                "ಪ್ರತಿ ದ್ರಾವಣಕ್ಕೂ ಪ್ರತ್ಯೇಕ ಡ್ರಾಪರ್ ಬಳಸಿ ಅಥವಾ ಚೆನ್ನಾಗಿ ತೊಳೆದು ಬಳಸಿ.",
                "ಕಾಗದ ತೇವವಿರುವಾಗಲೇ ತಕ್ಷಣ ಚಾರ್ಟ್‌ನೊಂದಿಗೆ ಹೋಲಿಸಿ ನೋಡಿ."
            ),
            xLabelEn = "Sample ID",
            xLabelKn = "ಮಾದರಿ ಸಂಖ್ಯೆ",
            yLabelEn = "Measured pH Value",
            yLabelKn = "ಅಳೆದ pH ಮೌಲ್ಯ",
            xUnit = "#",
            yUnit = "pH",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "What is the pH of pure neutral water at 25°C?",
                    questionKn = "೨೫°C ತಾಪಮಾನದಲ್ಲಿ ಶುದ್ಧ ತಟಸ್ಥ ನೀರಿನ pH ಎಷ್ಟು?",
                    optionsEn = listOf("0", "1", "7", "14"),
                    optionsKn = listOf("೦", "೧", "೭", "೧೪"),
                    correctIndex = 2,
                    explanationEn = "Pure water dissociates into equal [H⁺] and [OH⁻] at 10⁻⁷ M, resulting in pH = 7.",
                    explanationKn = "ಶುದ್ಧ ನೀರಿನಲ್ಲಿ [H+] = 10^-7 M ಇರುವುದರಿಂದ pH = ೭ (ತಟಸ್ಥ) ಆಗಿರುತ್ತದೆ."
                )
            )
        ),

        // 5. PHOTOSYNTHESIS
        Experiment(
            id = "bio_photosynthesis",
            subject = Subject.BIOLOGY,
            titleEn = "Light Intensity & Photosynthesis Rate",
            titleKn = "ಬೆಳಕಿನ ತೀವ್ರತೆ ಮತ್ತು ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆಯ ದರ",
            titleHi = "प्रकाश की तीव्रता और प्रकाश संश्लेषण की दर",
            gradeLevel = "Class 10 - 12",
            estimatedDurationMin = 20,
            difficulty = "Medium",
            aimEn = "To investigate the effect of varying light intensity (by altering lamp distance) on the rate of oxygen bubble evolution during photosynthesis in aquatic plant Elodea.",
            aimKn = "ದೀಪದ ದೂರವನ್ನು ಬದಲಾಯಿಸುವ ಮೂಲಕ (ಬೆಳಕಿನ ತೀವ್ರತೆ) ಜಲಸಸ್ಯದಲ್ಲಿ ಆಮ್ಲಜನಕದ ಗುಳ್ಳೆಗಳು ಬಿಡುಗಡೆಯಾಗುವ ದರವನ್ನು ಅಧ್ಯಯನ ಮಾಡುವುದು.",
            aimHi = "लैंप की दूरी बदलकर जलीय पौधे में प्रकाश संश्लेषण के दौरान ऑक्सीजन के बुलबुलों के निकलने की दर का अध्ययन करना।",
            syllabusEn = "Biology Life Processes - Plant Physiology & Autotrophic Nutrition.",
            syllabusKn = "ಜೀವವಿಜ್ಞಾನ ಜೈವಿಕ ಕ್ರಿಯೆಗಳು - ಸಸ್ಯ ಶರೀರಕ್ರಿಯಾಶಾಸ್ತ್ರ ಮತ್ತು ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆ.",
            syllabusHi = "जीव विज्ञान जैव प्रक्रम - पादप कार्यिकी एवं प्रकाश संश्लेषण।",
            learningObjectivesEn = listOf(
                "Demonstrate that light is an indispensable limiting factor in photosynthesis.",
                "Understand the Inverse Square Law: Light Intensity I ∝ 1 / (Distance d)².",
                "Count released oxygen (O₂) gas bubbles per minute as a quantitative measure of photochemical reaction rate.",
                "Plot light distance vs bubble rate and interpret the physiological saturation curve."
            ),
            learningObjectivesKn = listOf(
                "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆಗೆ ಬೆಳಕು ಅತ್ಯಗತ್ಯ ಎಂಬುದನ್ನು ಪ್ರಾಯೋಗಿಕವಾಗಿ ದೃಢೀಕರಿಸುವುದು.",
                "ದೂರ ಹೆಚ್ಚಿದಂತೆ ಬೆಳಕಿನ ತೀವ್ರತೆ ಕ್ಷೀಣಿಸುವ ವಿಲೋಮ ವರ್ಗ ನಿಯಮ (I ∝ 1/d²) ತಿಳಿಯುವುದು.",
                "ಪ್ರತಿ ನಿಮಿಷಕ್ಕೆ ಬಿಡುಗಡೆಯಾಗುವ ಆಕ್ಸಿಜನ್ ಗುಳ್ಳೆಗಳ ಸಂಖ್ಯೆಯನ್ನು ಎಣಿಸುವುದು.",
                "ದೂರ ಮತ್ತು ಗುಳ್ಳೆಗಳ ದರದ ಗ್ರಾಫ್ ಎಳೆದು ಅಧ್ಯಯನ ಮಾಡುವುದು."
            ),
            apparatusList = listOf(
                ApparatusItem("Fresh Elodea / Hydrilla Twig", "ಹೈಡ್ರಿಲ್ಲಾ ಜಲಸಸ್ಯದ ಕುಡಿ", "Healthy aquatic sprig with cut stem", "Releases oxygen bubbles from cut base", "ಕತ್ತರಿಸಿದ ತುದಿಯಿಂದ ಆಮ್ಲಜನಕ ಬಿಡುಗಡೆ ಮಾಡುತ್ತದೆ"),
                ApparatusItem("Glass Beaker & Funnel", "ಗಾಜಿನ ಬೀಕರ್ ಮತ್ತು ಆಲಿಕೆ", "1000 mL water tank with inverted funnel", "Submerges plant and funnels gas upwards", "ಸಸ್ಯವನ್ನು ಮುಳುಗಿಸಿ ಅನಿಲವನ್ನು ಮೇಲಕ್ಕೆ ಸಂಗ್ರಹಿಸಲು"),
                ApparatusItem("Inverted Graduated Test Tube", "ಪ್ರಣಾಳ", "Filled with pond water + NaHCO₃", "Captures evolved O₂ gas", "ಬಿಡುಗಡೆಯಾದ ಆಮ್ಲಜನಕ ಅನಿಲ ಸಂಗ್ರಹಿಸಲು"),
                ApparatusItem("Movable High-Intensity Lamp", "ಚಲಿಸಬಲ್ಲ ಬೆಳಕಿನ ಲ್ಯಾಂಪ್", "100W Incandescent / LED", "Provides adjustable light intensity at measured distances", "ವಿವಿಧ ದೂರಗಳಲ್ಲಿ ಬೆಳಕು ಒದಗಿಸಲು"),
                ApparatusItem("Meter Ruler & Stopwatch", "ಮೀಟರ್ ಅಳತೆಗೋಲು & ಸ್ಟಾಪ್ ವಾಚ್", "Precise distance & 60s timer", "Measures distance d and timing", "ದೂರ ಮತ್ತು ಕಾಲ ಅಳೆಯಲು")
            ),
            corePrincipleEn = "Photosynthesis equation: 6CO₂ + 6H₂O + Light → C₆H₁₂O₆ + 6O₂↑. At lower light levels, light is the primary limiting factor (Blackman's Law of Limiting Factors). Light intensity varies inversely with the square of distance (I = k / d²).",
            corePrincipleKn = "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆ ಕ್ರಿಯೆ: ೬CO₂ + ೬H₂O + ಬೆಳಕು → C₆H₁₂O₆ + ೬O₂↑. ಬೆಳಕು ಹೆಚ್ಚಿದಂತೆ ಆಕ್ಸಿಜನ್ ಗುಳ್ಳೆಗಳ ಬಿಡುಗಡೆ ವೇಗವಾಗುತ್ತದೆ. ಬೆಳಕಿನ ತೀವ್ರತೆಯು ದೂರದ ವರ್ಗಕ್ಕೆ ವಿಲೋಮ ಅನುಪಾತದಲ್ಲಿರುತ್ತದೆ.",
            formulaDisplay = "Intensity (I) ∝ 1 / d²   ;   Rate (Bubbles/min) ∝ Light Intensity",
            formulaExplanationEn = "Where d is distance of the lamp from the beaker in cm. Doubling the distance drops light intensity to 25%, resulting in a proportional drop in bubble production rate.",
            formulaExplanationKn = "ಲ್ಯಾಂಪ್ ನ ದೂರ d ದ್ವಿಗುಣಗೊಂಡರೆ, ಬೆಳಕಿನ ತೀವ್ರತೆಯು ೧/೪ ರಷ್ಟು ಕುಸಿಯುತ್ತದೆ, ಇದರಿಂದ ಗುಳ್ಳೆಗಳ ದರವೂ ಗಣನೀಯವಾಗಿ ಕಡಿಮೆಯಾಗುತ್ತದೆ.",
            precautionsEn = listOf(
                "Add a pinch of sodium bicarbonate (NaHCO₃) to provide dissolved carbon dioxide.",
                "Allow the plant 2 minutes to equilibrate after changing the lamp position before recording.",
                "Cut the stem obliquely underwater with a sharp razor to prevent air embolism in xylem.",
                "Place a clear water heat shield between the lamp and beaker if an incandescent bulb is used."
            ),
            precautionsKn = listOf(
                "ನೀರಿಗೆ ಚಿಟಿಕೆ ಅಡಿಗೆ ಸೋಡಾ (NaHCO₃) ಸೇರಿಸಿ CO₂ ಲಭ್ಯತೆ ಹೆಚ್ಚಿಸಿ.",
                "ದೂರ ಬದಲಾಯಿಸಿದ ನಂತರ ಸಸ್ಯ ಹೊಂದಿಕೊಳ್ಳಲು ೨ ನಿಮಿಷ ಕಾಯಿರಿ.",
                "ಸಸ್ಯದ ತುದಿಯನ್ನು ನೀರಿನೊಳಗೇ ಓರೆಯಾಗಿ ಕತ್ತರಿಸಿ.",
                "ಲ್ಯಾಂಪ್ ನಿಂದ ಶಾಖ ಹೆಚ್ಚಾಗದಂತೆ ಎಚ್ಚರವಹಿಸಿ."
            ),
            xLabelEn = "Lamp Distance (d)",
            xLabelKn = "ಲ್ಯಾಂಪ್ ನ ದೂರ (d)",
            yLabelEn = "Oxygen Bubbles evolved per minute",
            yLabelKn = "ಪ್ರತಿ ನಿಮಿಷಕ್ಕೆ ಬಿಡುಗಡೆಯಾದ ಆಕ್ಸಿಜನ್ ಗುಳ್ಳೆಗಳು",
            xUnit = "cm",
            yUnit = "bubbles/min",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "Which gas is released during photosynthesis and forms visible bubbles in aquatic plants?",
                    questionKn = "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆಯ ಸಮಯದಲ್ಲಿ ಸಸ್ಯಗಳಿಂದ ಬಿಡುಗಡೆಯಾಗುವ ಗುಳ್ಳೆಗಳ ಅನಿಲ ಯಾವುದು?",
                    optionsEn = listOf("Carbon Dioxide (CO₂)", "Oxygen (O₂)", "Nitrogen (N₂)", "Methane (CH₄)"),
                    optionsKn = listOf("ಇಂಗಾಲದ ಡೈಆಕ್ಸೈಡ್ (CO₂)", "ಆಮ್ಲಜನಕ (O₂)", "ಸಾರಜನಕ (N₂)", "ಮೀಥೇನ್ (CH₄)"),
                    correctIndex = 1,
                    explanationEn = "Photolysis of water inside chloroplasts releases oxygen gas as a byproduct.",
                    explanationKn = "ಕ್ಲೋರೋಪ್ಲಾಸ್ಟ್‌ನಲ್ಲಿ ನೀರಿನ ವಿಭಜನೆಯಿಂದ (Photolysis) ಆಮ್ಲಜನಕ ಅನಿಲ ಉಪಉತ್ಪನ್ನವಾಗಿ ಬಿಡುಗಡೆಯಾಗುತ್ತದೆ."
                ),
                QuizQuestion(
                    id = 2,
                    questionEn = "Why is sodium bicarbonate (NaHCO₃) added to the water in this experiment?",
                    questionKn = "ಈ ಪ್ರಯೋಗದಲ್ಲಿ ನೀರಿಗೆ ಸೋಡಿಯಂ ಬೈಕಾರ್ಬೋನೇಟ್ ಅನ್ನು ಏಕೆ ಸೇರಿಸಲಾಗುತ್ತದೆ?",
                    optionsEn = listOf("To increase pH to 14", "To supply dissolved carbon dioxide (CO₂)", "To kill bacteria", "To change water color"),
                    optionsKn = listOf("pH ಹೆಚ್ಚಿಸಲು", "ಕರಗಿದ ಇಂಗಾಲದ ಡೈಆಕ್ಸೈಡ್ (CO₂) ಒದಗಿಸಲು", "ಬ್ಯಾಕ್ಟೀರಿಯಾ ಕೊಲ್ಲಲು", "ಬಣ್ಣ ಬದಲಾಯಿಸಲು"),
                    correctIndex = 1,
                    explanationEn = "Carbon dioxide is a required substrate for the Calvin Cycle; NaHCO₃ dissolves to release HCO₃⁻ / CO₂.",
                    explanationKn = "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆಗೆ ಬೇಕಾದ ಇಂಗಾಲದ ಡೈಆಕ್ಸೈಡ್ ಅನಿಲವನ್ನು ಒದಗಿಸಲು NaHCO₃ ಸೇರಿಸಲಾಗುತ್ತದೆ."
                )
            )
        ),

        // 6. COMPOUND MICROSCOPE - ONION EPIDERMAL PEEL
        Experiment(
            id = "bio_microscope",
            subject = Subject.BIOLOGY,
            titleEn = "Microscopic Study of Onion Peel Cells",
            titleKn = "ಈರುಳ್ಳಿ ಸಿಪ್ಪೆಯ ಜೀವಕೋಶಗಳ ಸೂಕ್ಷ್ಮದರ್ಶಕೀಯ ಅಧ್ಯಯನ",
            titleHi = "प्याज की झिल्ली की कोशिकाओं का सूक्ष्मदर्शी अध्ययन",
            gradeLevel = "Class 8 - 10",
            estimatedDurationMin = 20,
            difficulty = "Easy",
            aimEn = "To prepare a temporary stained mount of an onion epidermal peel and examine plant cell structural components under low and high magnification.",
            aimKn = "ಈರುಳ್ಳಿ ಒಳಸಿಪ್ಪೆಯ ತಾತ್ಕಾಲಿಕ ಜಾರುಪಟ್ಟಿ ತಯಾರಿಸಿ, ಸೂಕ್ಷ್ಮದರ್ಶಕದಲ್ಲಿ ಸಸ್ಯ ಕೋಶಗಳ ರಚನೆಯನ್ನು (ಕೋಶಭಿತ್ತಿ, ಕೋಶಕೇಂದ್ರ) ವೀಕ್ಷಿಸುವುದು.",
            aimHi = "प्याज की झिल्ली की अस्थायी अभिरंजित स्लाइड तैयार करके सूक्ष्मदर्शी द्वारा पादप कोशिका की संरचना का अध्ययन करना।",
            syllabusEn = "Class 8/9 NCERT Science - Chapter 8 (Cell - Structure and Functions).",
            syllabusKn = "೮ ಮತ್ತು ೯ ನೇ ತರಗತಿ ವಿಜ್ಞಾನ - ಜೀವಕೋಶದ ರಚನೆ ಮತ್ತು ಕಾರ್ಯಗಳು.",
            syllabusHi = "कक्षा 8/9 NCERT विज्ञान - अध्याय 8 (कोशिका: संरचना एवं कार्य)।",
            learningObjectivesEn = listOf(
                "Prepare a bubble-free temporary mount using a coverslip and mounting needle.",
                "Identify distinctive plant cell features: rigid cellulosic cell wall, large central vacuole, and stained nucleus.",
                "Operate a compound light microscope using coarse and fine focusing knobs across 10x, 40x, and 100x objectives."
            ),
            learningObjectivesKn = listOf(
                "ಕವರ್ ಸ್ಲಿಪ್ ಬಳಸಿ ಗುಳ್ಳೆಗಳಿಲ್ಲದ ಜಾರುಪಟ್ಟಿ (Slide) ತಯಾರಿಸುವುದು.",
                "ಸಸ್ಯಕೋಶದ ಪ್ರಮುಖ ಅಂಗಾಂಶಗಳಾದ ಕೋಶಭಿತ್ತಿ, ಕೋಶಕೇಂದ್ರ, ಮತ್ತು ಕೋಶದ್ರವ್ಯವನ್ನು ಗುರುತಿಸುವುದು.",
                "ಸೂಕ್ಷ್ಮದರ್ಶಕದ 10x ಮತ್ತು 40x ಮಸೂರಗಳಲ್ಲಿ ಫೋಕಸ್ ಹೊಂದಿಸುವುದನ್ನು ಕಲಿಯುವುದು."
            ),
            apparatusList = listOf(
                ApparatusItem("Compound Optical Microscope", "ಸಂಯುಕ್ತ ಸೂಕ್ಷ್ಮದರ್ಶಕ", "10x Eyepiece with 10x & 40x objectives", "Magnifies cellular microstructures", "ಜೀವಕೋಶಗಳನ್ನು ದೊಡ್ಡದಾಗಿ ವೀಕ್ಷಿಸಲು"),
                ApparatusItem("Glass Slide & Coverslip", "ಗಾಜಿನ ಸ್ಲೈಡ್ & ಕವರ್ ಸ್ಲಿಪ್", "Clean rectangular glass", "Supports the specimen", "ಮಾದರಿಯನ್ನು ಇರಿಸಲು"),
                ApparatusItem("Safranin / Methylene Blue Stain", "ಸ್ಯಾಫ್ರನಿನ್ / ಮೀಥಿಲೀನ್ ಬ್ಲೂ ಕಲೆ", "Dilute laboratory stain", "Selectively colors nucleic acids and cell walls", "ಕೋಶಕೇಂದ್ರ ಮತ್ತು ಬಿತ್ತಿಗಳನ್ನು ಎದ್ದು ಕಾಣುವಂತೆ ಬಣ್ಣ ಮಾಡಲು"),
                ApparatusItem("Mounting Needle & Forceps", "ಸೂಜಿ ಮತ್ತು ಚಿಮಟ", "Fine dissecting tools", "Peels and flattens thin epidermal layer without folding", "ಸಿಪ್ಪೆಯನ್ನು ಸುಕ್ಕುಗಟ್ಟದಂತೆ ಹರಡಲು")
            ),
            corePrincipleEn = "Plant cells possess a rigid outer cellulose cell wall that maintains rectangular brick-like architecture. Staining with safranin highlights the dense spherical nucleus and peripheral cytoplasm surrounding a translucent central vacuole.",
            corePrincipleKn = "ಸಸ್ಯಕೋಶಗಳು ಬಾಹ್ಯ ಸೆಲ್ಯುಲೋಸ್ ಕೋಶಭಿತ್ತಿಯನ್ನು ಹೊಂದಿದ್ದು ಇಟ್ಟಿಗೆಯಂತಹ ಆಕಾರದಲ್ಲಿ ಜೋಡಿಸಲ್ಪಟ್ಟಿರುತ್ತವೆ. ಕಲೆ ಹಾಕಿದಾಗ ಕೋಶಕೇಂದ್ರವು ಗಾಢ ಕೆಂಪು/ನೀಲಿ ಬಣ್ಣದಲ್ಲಿ ಎದ್ದು ಕಾಣುತ್ತದೆ.",
            formulaDisplay = "Total Magnification = Eyepiece (10×) × Objective (10× or 40×) = 100× to 400×",
            formulaExplanationEn = "At 100x (low power), cell layout and brick patterns are visible. At 400x (high power), granular nucleus, nucleolus, and cytoplasmic strands are resolved.",
            formulaExplanationKn = "೧೦x ನೇತ್ರ ಮಸೂರ ಮತ್ತು ೪೦x ವಸ್ತು ಮಸೂರ ಬಳಸಿದಾಗ ಒಟ್ಟು ೪೦೦ ಪಟ್ಟು ದೊಡ್ಡದಾಗಿ ಕೋಶದ ವಿವರಗಳು ಕಾಣುತ್ತವೆ.",
            precautionsEn = listOf(
                "Lower the coverslip gently at a 45-degree angle with a needle to prevent air bubble formation.",
                "Blot excess stain with filter paper to avoid messy stage observation.",
                "Always focus first under low power (10x) before switching to high power (40x).",
                "Ensure the epidermal peel is completely flat and not folded over itself."
            ),
            precautionsKn = listOf(
                "ಗಾಳಿಯ ಗುಳ್ಳೆ ಬರದಂತೆ ಕವರ್ ಸ್ಲಿಪ್ ಅನ್ನು ೪೫ ಡಿಗ್ರಿಯಲ್ಲಿ ನಿಧಾನವಾಗಿ ಇಳಿಸಿ.",
                "ಹೆಚ್ಚುವರಿ ಬಣ್ಣವನ್ನು ಫಿಲ್ಟರ್ ಪೇಪರ್ ನಿಂದ ಹೀರಿಕೊಳ್ಳಿ.",
                "ಮೊದಲು ೧೦x ನಲ್ಲಿ ಫೋಕಸ್ ಮಾಡಿದ ನಂತರವೇ ೪೦x ಗೆ ಬದಲಾಯಿಸಿ.",
                "ಸಿಪ್ಪೆಯು ಮಡಚಿಕೊಳ್ಳದಂತೆ ಜಾರುಪಟ್ಟಿಯ ಮೇಲೆ ನೇರವಾಗಿ ಹರಡಿರಬೇಕು."
            ),
            xLabelEn = "Observed Cell #",
            xLabelKn = "ವೀಕ್ಷಿಸಿದ ಕೋಶ #",
            yLabelEn = "Estimated Cell Length (µm)",
            yLabelKn = "ಕೋಶದ ಅಂದಾಜು ಉದ್ದ (ಮೈಕ್ರಾನ್)",
            xUnit = "#",
            yUnit = "µm",
            quizQuestions = listOf(
                QuizQuestion(
                    id = 1,
                    questionEn = "What is the primary function of the rigid cell wall in onion epidermal cells?",
                    questionKn = "ಈರುಳ್ಳಿ ಜೀವಕೋಶದಲ್ಲಿರುವ ಗಟ್ಟಿಯಾದ ಕೋಶಭಿತ್ತಿಯ ಮುಖ್ಯ ಕಾರ್ಯವೇನು?",
                    optionsEn = listOf("Protein synthesis", "Structural support and protection", "Digesting food", "Absorbing sunlight"),
                    optionsKn = listOf("ಪ್ರೋಟೀನ್ ಸಂಶ್ಲೇಷಣೆ", "ರಚನಾತ್ಮಕ ರಕ್ಷಣೆ ಮತ್ತು ಆಕಾರ ನೀಡುವುದು", "ಆಹಾರ ಜೀರ್ಣಿಸುವುದು", "ಬೆಳಕು ಹೀರುವುದು"),
                    correctIndex = 1,
                    explanationEn = "The cellulose cell wall provides mechanical rigidity and prevents cells from bursting under osmotic pressure.",
                    explanationKn = "ಸೆಲ್ಯುಲೋಸ್ ಕೋಶಭಿತ್ತಿಯು ಸಸ್ಯಕೋಶಗಳಿಗೆ ಗಟ್ಟಿತನ ಮತ್ತು ನಿಖರವಾದ ಆಕಾರವನ್ನು ನೀಡುತ್ತದೆ."
                )
            )
        )
    )

    val sampleNotifications = listOf(
        NotificationItem(
            id = "notif_1",
            titleEn = "Welcome to Virtual Labs for Science!",
            titleKn = "ವಿಜ್ಞಾನ ವರ್ಚುವಲ್ ಲ್ಯಾಬ್‌ಗೆ ಸುಸ್ವಾಗತ!",
            titleHi = "विज्ञान वर्चुअल लैब में आपका स्वागत है!",
            bodyEn = "Interactive 2D physics, chemistry, and biology labs are ready for your experiments with complete offline support.",
            bodyKn = "ಸಂಪೂರ್ಣ ಆಫ್‌ಲೈನ್ ಬೆಂಬಲದೊಂದಿಗೆ ಸಂವಾದಾತ್ಮಕ ಭೌತಶಾಸ್ತ್ರ, ರಸಾಯನಶಾಸ್ತ್ರ ಮತ್ತು ಜೀವಶಾಸ್ತ್ರ ಲ್ಯಾಬ್‌ಗಳು ಸಿದ್ಧವಾಗಿವೆ.",
            bodyHi = "संपूर्ण ऑफ़लाइन समर्थन के साथ इंटरैक्टिव 2D भौतिकी, रसायन और जीव विज्ञान प्रयोगशालाएँ तैयार हैं।",
            timeAgo = "Just now",
            isRead = false,
            tag = "Announcements"
        ),
        NotificationItem(
            id = "notif_2",
            titleEn = "Karnataka State Board Practicals Aligned",
            titleKn = "ಕರ್ನಾಟಕ ರಾಜ್ಯ ಪಠ್ಯಕ್ರಮಕ್ಕೆ ಜೋಡಣೆಗೊಂಡಿದೆ",
            titleHi = "CBSE और राज्य बोर्ड प्रयोगात्मक पाठ्यक्रम के अनुरूप",
            bodyEn = "All 6 experiments are calibrated against Class 8-12 CBSE and Karnataka State Science practical syllabi.",
            bodyKn = "ಎಲ್ಲಾ ೬ ಪ್ರಯೋಗಗಳು ಸಿಬಿಎಸ್‌ಇ ಮತ್ತು ಕರ್ನಾಟಕ ರಾಜ್ಯ ಮಂಡಳಿಯ ಪ್ರಾಯೋಗಿಕ ಪರೀಕ್ಷಾ ಪಠ್ಯಕ್ರಮಕ್ಕೆ ಹೊಂದಿಕೆಯಾಗುತ್ತವೆ.",
            bodyHi = "सभी 6 प्रयोग कक्षा 8-12 के CBSE और राज्य विज्ञान प्रयोगात्मक पाठ्यक्रम के अनुसार तैयार किए गए हैं।",
            timeAgo = "1 hour ago",
            isRead = false,
            tag = "Curriculum"
        ),
        NotificationItem(
            id = "notif_3",
            titleEn = "Multilingual (English / ಕನ್ನಡ / हिन्दी) Enabled",
            titleKn = "ಬಹುಭಾಷಾ (English / ಕನ್ನಡ / हिन्दी) ಬೆಂಬಲ ಸಕ್ರಿಯವಾಗಿದೆ",
            titleHi = "बहुभाषी (English / ಕನ್ನಡ / हिन्दी) मोड सक्रिय",
            bodyEn = "Toggle between English, Kannada, and Hindi anytime via the top bar icon.",
            bodyKn = "ಮೇಲಿನ ಬಾರ್‌ನಲ್ಲಿರುವ ಬಟನ್ ಮೂಲಕ ಯಾವುದೇ ಸಮಯದಲ್ಲಿ ಇಂಗ್ಲಿಷ್, ಕನ್ನಡ ಮತ್ತು ಹಿಂದಿಗೆ ಬದಲಾಯಿಸಿಕೊಳ್ಳಬಹುದು.",
            bodyHi = "शीर्ष बार आइकन से किसी भी समय अंग्रेज़ी, कन्नड़ और हिन्दी के बीच स्विच करें।",
            timeAgo = "2 hours ago",
            isRead = true,
            tag = "Feature"
        ),
        NotificationItem(
            id = "notif_4",
            titleEn = "Teacher Submission Reminder",
            titleKn = "ಶಿಕ್ಷಕರಿಗೆ ಸಲ್ಲಿಕೆ ಜ್ಞಾಪನೆ",
            titleHi = "शिक्षक सबमिशन अनुस्मारक",
            bodyEn = "Remember to export your Observation Tables in CSV / Text format after completing each lab session.",
            bodyKn = "ಪ್ರತಿ ಪ್ರಯೋಗದ ನಂತರ ನಿಮ್ಮ ವೀಕ್ಷಣಾ ಕೋಷ್ಟಕವನ್ನು CSV ರೂಪದಲ್ಲಿ ರಫ್ತು ಮಾಡಲು ಮರೆಯಬೇಡಿ.",
            bodyHi = "प्रत्येक लैब सत्र पूरा करने के बाद अपनी प्रेक्षण तालिका को CSV / टेक्स्ट प्रारूप में निर्यात करना न भूलें।",
            timeAgo = "1 day ago",
            isRead = true,
            tag = "Teacher Notice"
        )
    )
}
