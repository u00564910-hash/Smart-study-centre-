import json
import os
from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent.parent
ASSETS_DIR = BASE_DIR / "app" / "src" / "main" / "assets" / "curriculum"

# Official NCERT book prefixes (examples for CBSE) & NIOS book portals
NCERT_BASE = "https://ncert.nic.in/textbook/pdf/"
NIOS_BASE = "https://nios.ac.in/online-course-material/"

# Real chapter titles per subject (representative NCERT/NIOS chapters, Hindi & English)
CHAPTER_CATALOG = {
    "science": {
        6: [
            ("Food: Where Does It Come From?", "भोजन: यह कहाँ से आता है?"),
            ("Components of Food", "भोजन के घटक"),
            ("Sorting Materials into Groups", "वस्तुओं के समूह बनाना"),
            ("Separation of Substances", "पदार्थों का पृथक्करण"),
            ("Getting to Know Plants", "पौधों को जानिए"),
            ("Body Movements", "शरीर में गति"),
            ("The Living Organisms — Characteristics and Habitats", "सजीव — विशेषताएँ एवं आवास"),
            ("Motion and Measurement of Distances", "गति एवं दूरियों का मापन"),
            ("Light, Shadows and Reflections", "प्रकाश — छायाएँ एवं परावर्तन"),
            ("Electricity and Circuits", "विद्युत तथा परिपथ"),
            ("Fun with Magnets", "चुंबकों द्वारा मनोरंजन"),
            ("Air Around Us", "हमारे चारों ओर वायु"),
        ],
        7: [
            ("Nutrition in Plants", "पादपों में पोषण"),
            ("Nutrition in Animals", "प्राणियों में पोषण"),
            ("Heat", "ऊष्मा"),
            ("Acids, Bases and Salts", "अम्ल, क्षारक और लवण"),
            ("Physical and Chemical Changes", "भौतिक एवं रासायनिक परिवर्तन"),
            ("Respiration in Organisms", "जीवों में श्वसन"),
            ("Transportation in Animals and Plants", "जंतुओं और पादप में परिवहन"),
            ("Reproduction in Plants", "पादप में जनन"),
            ("Motion and Time", "गति एवं समय"),
            ("Electric Current and Its Effects", "विद्युत धारा और इसके प्रभाव"),
            ("Light", "प्रकाश"),
            ("Forests: Our Lifeline", "वन: हमारी जीवन रेखा"),
            ("Wastewater Story", "अपशिष्ट जल की कहानी"),
        ],
        8: [
            ("Crop Production and Management", "फसल उत्पादन एवं प्रबंध"),
            ("Microorganisms: Friend and Foe", "सूक्ष्मजीव: मित्र एवं शत्रु"),
            ("Coal and Petroleum", "कोयला और पेट्रोलियम"),
            ("Combustion and Flame", "दहन और ज्वाला"),
            ("Conservation of Plants and Animals", "पौधे एवं जंतुओं का संरक्षण"),
            ("Reproduction in Animals", "जंतुओं में जनन"),
            ("Reaching the Age of Adolescence", "किशोरावस्था की ओर"),
            ("Force and Pressure", "बल तथा दाब"),
            ("Friction", "घर्षण"),
            ("Sound", "ध्वनि"),
            ("Chemical Effects of Electric Current", "विद्युत धारा के रासायनिक प्रभाव"),
            ("Some Natural Phenomena", "कुछ प्राकृतिक परिघटनाएँ"),
            ("Light", "प्रकाश"),
        ],
        9: [
            ("Matter in Our Surroundings", "हमारे आस-पास के पदार्थ"),
            ("Is Matter Around Us Pure?", "क्या हमारे आस-पास के पदार्थ शुद्ध हैं?"),
            ("Atoms and Molecules", "परमाणु एवं अणु"),
            ("Structure of the Atom", "परमाणु की संरचना"),
            ("The Fundamental Unit of Life", "जीवन की मौलिक इकाई"),
            ("Tissues", "ऊतक"),
            ("Motion", "गति"),
            ("Force and Laws of Motion", "बल तथा गति के नियम"),
            ("Gravitation", "गुरुत्वाकर्षण"),
            ("Work and Energy", "कार्य तथा ऊर्जा"),
            ("Sound", "ध्वनि"),
            ("Improvement in Food Resources", "खाद्य संसाधनों में सुधार"),
        ],
        10: [
            ("Chemical Reactions and Equations", "रासायनिक अभिक्रियाएँ एवं समीकरण"),
            ("Acids, Bases and Salts", "अम्ल, क्षारक एवं लवण"),
            ("Metals and Non-metals", "धातु एवं अधातु"),
            ("Carbon and Its Compounds", "कार्बन एवं उसके यौगिक"),
            ("Life Processes", "जैव प्रक्रम"),
            ("Control and Coordination", "नियंत्रण एवं समन्वय"),
            ("How do Organisms Reproduce?", "जीव जनन कैसे करते हैं?"),
            ("Heredity", "आनुवंशिकता"),
            ("Light — Reflection and Refraction", "प्रकाश — परावर्तन तथा अपवर्तन"),
            ("The Human Eye and the Colourful World", "मानव नेत्र तथा रंगबिरंगा संसार"),
            ("Electricity", "विद्युत"),
            ("Magnetic Effects of Electric Current", "विद्युत धारा के चुंबकीय प्रभाव"),
            ("Our Environment", "हमारा पर्यावरण"),
        ],
        11: [
            ("Units and Measurements", "मात्रक और मापन"),
            ("Motion in a Straight Line", "सरल रेखा में गति"),
            ("Laws of Motion", "गति के नियम"),
            ("Work, Energy and Power", "कार्य, ऊर्जा और शक्ति"),
            ("Some Basic Concepts of Chemistry", "रसायन विज्ञान की कुछ मूल अवधारणाएँ"),
            ("Structure of Atom", "परमाणु की संरचना"),
            ("The Living World", "जीव जगत"),
            ("Cell: The Unit of Life", "कोशिका: जीवन की इकाई"),
        ],
        12: [
            ("Electric Charges and Fields", "वैद्युत आवेश तथा क्षेत्र"),
            ("Current Electricity", "विद्युत धारा"),
            ("Ray Optics and Optical Instruments", "किरण प्रकाशिकी एवं प्रकाशिक यंत्र"),
            ("Solutions", "विलयन"),
            ("Electrochemistry", "वैद्युतरसायन"),
            ("Biomolecules", "जैव-अणु"),
            ("Sexual Reproduction in Flowering Plants", "पुष्पी पादपों में लैंगिक जनन"),
            ("Molecular Basis of Inheritance", "वंशागति के आणविक आधार"),
        ],
    },
    "maths": {
        6: [
            ("Knowing Our Numbers", "अपनी संख्याओं की जानकारी"),
            ("Whole Numbers", "पूर्ण संख्याएँ"),
            ("Playing with Numbers", "संख्याओं के साथ खेलना"),
            ("Basic Geometrical Ideas", "आधारभूत ज्यामितीय अवधारणाएँ"),
            ("Understanding Elementary Shapes", "प्रारंभिक आकारों को समझना"),
            ("Integers", "पूर्णांक"),
            ("Fractions", "भिन्न"),
            ("Decimals", "दशमलव"),
            ("Data Handling", "आँकड़ों का प्रबंधन"),
            ("Mensuration", "क्षेत्रमिति"),
            ("Algebra", "बीजगणित"),
            ("Ratio and Proportion", "अनुपात और समानुपात"),
        ],
        7: [
            ("Integers", "पूर्णांक"),
            ("Fractions and Decimals", "भिन्न एवं दशमलव"),
            ("Data Handling", "आँकड़ों का प्रबंधन"),
            ("Simple Equations", "सरल समीकरण"),
            ("Lines and Angles", "रेखा एवं कोण"),
            ("The Triangle and Its Properties", "त्रिभुज और उसके गुण"),
            ("Comparing Quantities", "राशियों की तुलना"),
            ("Rational Numbers", "परिमेय संख्याएँ"),
            ("Perimeter and Area", "परिमाप और क्षेत्रफल"),
            ("Algebraic Expressions", "बीजीय व्यंजक"),
            ("Exponents and Powers", "घातांक और घात"),
            ("Symmetry", "सममिति"),
        ],
        8: [
            ("Rational Numbers", "परिमेय संख्याएँ"),
            ("Linear Equations in One Variable", "एक चर वाले रैखिक समीकरण"),
            ("Understanding Quadrilaterals", "चतुर्भुजों को समझना"),
            ("Data Handling", "आँकड़ों का प्रबंधन"),
            ("Squares and Square Roots", "वर्ग और वर्गमूल"),
            ("Cubes and Cube Roots", "घन और घनमूल"),
            ("Comparing Quantities", "राशियों की तुलना"),
            ("Algebraic Expressions and Identities", "बीजीय व्यंजक एवं सर्वसमिकाएँ"),
            ("Mensuration", "क्षेत्रमिति"),
            ("Exponents and Powers", "घातांक और घात"),
            ("Direct and Inverse Proportions", "सीधा और प्रतिलोम समानुपात"),
            ("Factorisation", "गुणनखंडन"),
        ],
        9: [
            ("Number Systems", "संख्या पद्धति"),
            ("Polynomials", "बहुपद"),
            ("Coordinate Geometry", "निर्देशांक ज्यामिति"),
            ("Linear Equations in Two Variables", "दो चरों वाले रैखिक समीकरण"),
            ("Introduction to Euclid's Geometry", "यूक्लिड की ज्यामिति का परिचय"),
            ("Lines and Angles", "रेखाएँ और कोण"),
            ("Triangles", "त्रिभुज"),
            ("Quadrilaterals", "चतुर्भुज"),
            ("Circles", "वृत्त"),
            ("Heron's Formula", "हीरोन का सूत्र"),
            ("Surface Areas and Volumes", "पृष्ठीय क्षेत्रफल और आयतन"),
            ("Statistics", "सांख्यिकी"),
        ],
        10: [
            ("Real Numbers", "वास्तविक संख्याएँ"),
            ("Polynomials", "बहुपद"),
            ("Pair of Linear Equations in Two Variables", "दो चर वाले रैखिक समीकरण युग्म"),
            ("Quadratic Equations", "द्विघात समीकरण"),
            ("Arithmetic Progressions", "समांतर श्रेढियाँ"),
            ("Triangles", "त्रिभुज"),
            ("Coordinate Geometry", "निर्देशांक ज्यामिति"),
            ("Introduction to Trigonometry", "त्रिकोणमिति का परिचय"),
            ("Some Applications of Trigonometry", "त्रिकोणमिति के कुछ अनुप्रयोग"),
            ("Circles", "वृत्त"),
            ("Areas Related to Circles", "वृत्तों से संबंधित क्षेत्रफल"),
            ("Surface Areas and Volumes", "पृष्ठीय क्षेत्रफल और आयतन"),
            ("Statistics", "सांख्यिकी"),
            ("Probability", "प्रायिकता"),
        ],
        11: [
            ("Sets", "समुच्चय"),
            ("Relations and Functions", "संबंध एवं फलन"),
            ("Trigonometric Functions", "त्रिकोणमितीय फलन"),
            ("Complex Numbers and Quadratic Equations", "सम्मिश्र संख्याएँ और द्विघातीय समीकरण"),
            ("Linear Inequalities", "रैखिक असमिकाएँ"),
            ("Permutations and Combinations", "क्रमचय और संचय"),
            ("Binomial Theorem", "द्विपद प्रमेय"),
            ("Sequences and Series", "अनुक्रम तथा श्रेणी"),
            ("Straight Lines", "सरल रेखाएँ"),
            ("Limits and Derivatives", "सीमा और अवकलज"),
            ("Probability", "प्रायिकता"),
        ],
        12: [
            ("Relations and Functions", "संबंध एवं फलन"),
            ("Inverse Trigonometric Functions", "प्रतिलोम त्रिकोणमितीय फलन"),
            ("Matrices", "आव्यूह"),
            ("Determinants", "सारणिक"),
            ("Continuity and Differentiability", "सांतत्य तथा अवकलनीयता"),
            ("Application of Derivatives", "अवकलज के अनुप्रयोग"),
            ("Integrals", "समाकलन"),
            ("Differential Equations", "अवकल समीकरण"),
            ("Vector Algebra", "सदिश बीजगणित"),
            ("Three Dimensional Geometry", "त्रि-विमीय ज्यामिति"),
            ("Linear Programming", "रैखिक प्रोग्रामन"),
            ("Probability", "प्रायिकता"),
        ],
    },
    "sst": {
        6: [
            ("What, Where, How and When?", "क्या, कब, कहाँ और कैसे?"),
            ("From Hunting–Gathering to Growing Food", "आखेट–खाद्य संग्रह से भोजन उत्पादन तक"),
            ("In the Earliest Cities", "आरंभिक नगर"),
            ("The Earth in the Solar System", "सौरमंडल में पृथ्वी"),
            ("Globe: Latitudes and Longitudes", "ग्लोब: अक्षांश एवं देशांतर"),
            ("Understanding Diversity", "विविधता की समझ"),
            ("What is Government?", "सरकार क्या है?"),
            ("Panchayati Raj", "पंचायती राज"),
        ],
        7: [
            ("Tracing Changes Through a Thousand Years", "हज़ार वर्षों के दौरान हुए परिवर्तनों की पड़ताल"),
            ("New Kings and Kingdoms", "नए राजा और उनके राज्य"),
            ("The Delhi Sultans", "दिल्ली के सुल्तान"),
            ("Environment", "पर्यावरण"),
            ("Inside Our Earth", "हमारी पृथ्वी के अंदर"),
            ("Air", "वायु"),
            ("On Equality", "समानता"),
            ("How the State Government Works", "राज्य शासन कैसे काम करता है"),
        ],
        8: [
            ("How, When and Where", "कैसे, कब और कहाँ"),
            ("From Trade to Territory", "व्यापार से साम्राज्य तक"),
            ("Ruling the Countryside", "ग्रामीण क्षेत्र पर शासन चलाना"),
            ("Resources", "संसाधन"),
            ("Agriculture", "कृषि"),
            ("Industries", "उद्योग"),
            ("The Indian Constitution", "भारतीय संविधान"),
            ("Understanding Secularism", "धर्मनिरपेक्षता की समझ"),
        ],
        9: [
            ("The French Revolution", "फ्रांसीसी क्रांति"),
            ("Socialism in Europe and the Russian Revolution", "यूरोप में समाजवाद एवं रूसी क्रांति"),
            ("Nazism and the Rise of Hitler", "नात्सीवाद और हिटलर का उदय"),
            ("India — Size and Location", "भारत — आकार और स्थिति"),
            ("Physical Features of India", "भारत का भौतिक स्वरूप"),
            ("Drainage", "अपवाह"),
            ("Climate", "जलवायु"),
            ("What is Democracy? Why Democracy?", "लोकतंत्र क्या? लोकतंत्र क्यों?"),
            ("Constitutional Design", "संविधान निर्माण"),
            ("The Story of Village Palampur", "पालमपुर गाँव की कहानी"),
            ("People as Resource", "संसाधन के रूप में लोग"),
        ],
        10: [
            ("The Rise of Nationalism in Europe", "यूरोप में राष्ट्रवाद का उदय"),
            ("Nationalism in India", "भारत में राष्ट्रवाद"),
            ("The Making of a Global World", "भूमंडलीकृत विश्व का बनना"),
            ("Resources and Development", "संसाधन एवं विकास"),
            ("Forest and Wildlife Resources", "वन एवं वन्य जीव संसाधन"),
            ("Water Resources", "जल संसाधन"),
            ("Agriculture", "कृषि"),
            ("Power Sharing", "सत्ता की साझेदारी"),
            ("Federalism", "संघवाद"),
            ("Political Parties", "राजनीतिक दल"),
            ("Outcomes of Democracy", "लोकतंत्र के परिणाम"),
            ("Development", "विकास"),
            ("Sectors of the Indian Economy", "भारतीय अर्थव्यवस्था के क्षेत्रक"),
            ("Money and Credit", "मुद्रा और साख"),
        ],
        11: [
            ("Writing and City Life", "लेखन कला और शहरी जीवन"),
            ("An Empire Across Three Continents", "तीन महाद्वीपों में फैला हुआ साम्राज्य"),
            ("Nomadic Empires", "यायावर साम्राज्य"),
            ("Geography as a Discipline", "भूगोल एक विषय के रूप में"),
            ("Constitution: Why and How?", "संविधान क्यों और कैसे?"),
            ("Rights in the Indian Constitution", "भारतीय संविधान में अधिकार"),
            ("Indian Economy on the Eve of Independence", "स्वतंत्रता की पूर्व संध्या पर भारतीय अर्थव्यवस्था"),
        ],
        12: [
            ("Bricks, Beads and Bones", "ईंटें, मनके तथा अस्थियाँ"),
            ("Kings, Farmers and Towns", "राजा, किसान और नगर"),
            ("Mahatma Gandhi and the Nationalist Movement", "महात्मा गांधी और राष्ट्रीय आंदोलन"),
            ("Challenges of Nation Building", "राष्ट्र निर्माण की चुनौतियाँ"),
            ("Era of One-Party Dominance", "एक दल के प्रभुत्व का दौर"),
            ("Human Geography: Nature and Scope", "मानव भूगोल: प्रकृति एवं विषय क्षेत्र"),
            ("Introduction to Macroeconomics", "समष्टि अर्थशास्त्र का परिचय"),
        ],
    },
    "english": {
        6: [
            ("Who Did Patrick's Homework?", "पैट्रिक का होमवर्क किसने किया?"),
            ("How the Dog Found Himself a New Master!", "कुत्ते ने अपना नया मालिक कैसे ढूँढा!"),
            ("Taro's Reward", "तारो का इनाम"),
            ("An Indian-American Woman in Space: Kalpana Chawla", "अंतरिक्ष में भारतीय-अमेरिकी महिला: कल्पना चावला"),
            ("A Different Kind of School", "एक अलग तरह का स्कूल"),
            ("Fair Play", "निष्पक्ष खेल"),
        ],
        7: [
            ("Three Questions", "तीन प्रश्न"),
            ("A Gift of Chappals", "चप्पलों का उपहार"),
            ("Gopal and the Hilsa Fish", "गोपाल और हिलसा मछली"),
            ("The Ashes That Made Trees Bloom", "राख जिसने पेड़ों को खिलाया"),
            ("Quality", "गुणवत्ता"),
            ("Expert Detectives", "विशेषज्ञ जासूस"),
        ],
        8: [
            ("The Best Christmas Present in the World", "दुनिया का सबसे अच्छा क्रिसमस उपहार"),
            ("The Tsunami", "सुनामी"),
            ("Glimpses of the Past", "अतीत की झलकियाँ"),
            ("Bepin Choudhury's Lapse of Memory", "बेपिन चौधरी की याददाश्त का खोना"),
            ("The Summit Within", "भीतर का शिखर"),
            ("This is Jody's Fawn", "यह जोडी का हिरण है"),
        ],
        9: [
            ("The Fun They Had", "जो मज़ा उन्हें आता था"),
            ("The Sound of Music", "संगीत की ध्वनि"),
            ("The Little Girl", "छोटी लड़की"),
            ("A Truly Beautiful Mind", "एक सच्चा सुंदर मन"),
            ("The Snake and the Mirror", "साँप और आईना"),
            ("My Childhood", "मेरा बचपन"),
            ("Reach for the Top", "शिखर की ओर"),
        ],
        10: [
            ("A Letter to God", "ईश्वर को एक पत्र"),
            ("Nelson Mandela: Long Walk to Freedom", "नेल्सन मंडेला: स्वतंत्रता की लंबी यात्रा"),
            ("Two Stories about Flying", "उड़ान के बारे में दो कहानियाँ"),
            ("From the Diary of Anne Frank", "ऐनी फ्रैंक की डायरी से"),
            ("Glimpses of India", "भारत की झलकियाँ"),
            ("Madam Rides the Bus", "मैडम बस की सवारी करती हैं"),
            ("The Sermon at Benares", "बनारस में उपदेश"),
            ("The Proposal", "प्रस्ताव"),
        ],
        11: [
            ("The Portrait of a Lady", "एक महिला का चित्र"),
            ("We're Not Afraid to Die... if We Can All Be Together", "हम मरने से नहीं डरते..."),
            ("Discovering Tut: The Saga Continues", "टुट की खोज: गाथा जारी है"),
            ("The Ailing Planet: The Green Movement's Role", "बीमार ग्रह: हरित आंदोलन की भूमिका"),
            ("The Adventure", "साहसिक यात्रा"),
            ("Silk Road", "रेशम मार्ग"),
        ],
        12: [
            ("The Last Lesson", "अंतिम पाठ"),
            ("Lost Spring", "खोया हुआ वसंत"),
            ("Deep Water", "गहरा पानी"),
            ("The Rattrap", "चूहेदानी"),
            ("Indigo", "नील"),
            ("Poets and Pancakes", "कवि और पैनकेक"),
            ("Going Places", "सपनों की दुनिया"),
        ],
    },
    "hindi": {
        6: [
            ("वह चिड़िया जो", "वह चिड़िया जो"),
            ("बचपन", "बचपन"),
            ("नादान दोस्त", "नादान दोस्त"),
            ("चाँद से थोड़ी सी गप्पें", "चाँद से थोड़ी सी गप्पें"),
            ("अक्षरों का महत्व", "अक्षरों का महत्व"),
            ("पार नज़र के", "पार नज़र के"),
            ("साथी हाथ बढ़ाना", "साथी हाथ बढ़ाना"),
            ("ऐसे-ऐसे", "ऐसे-ऐसे"),
        ],
        7: [
            ("हम पंछी उन्मुक्त गगन के", "हम पंछी उन्मुक्त गगन के"),
            ("हिमालय की बेटियाँ", "हिमालय की बेटियाँ"),
            ("कठपुतली", "कठपुतली"),
            ("मिठाईवाला", "मिठाईवाला"),
            ("पापा खो गए", "पापा खो गए"),
            ("शाम — एक किसान", "शाम — एक किसान"),
            ("रहीम के दोहे", "रहीम के दोहे"),
            ("वीर कुँवर सिंह", "वीर कुँवर सिंह"),
        ],
        8: [
            ("लाख की चूड़ियाँ", "लाख की चूड़ियाँ"),
            ("बस की यात्रा", "बस की यात्रा"),
            ("दीवानों की हस्ती", "दीवानों की हस्ती"),
            ("भगवान के डाकिए", "भगवान के डाकिए"),
            ("क्या निराश हुआ जाए", "क्या निराश हुआ जाए"),
            ("यह सबसे कठिन समय नहीं", "यह सबसे कठिन समय नहीं"),
            ("कबीर की साखियाँ", "कबीर की साखियाँ"),
            ("सुदामा चरित", "सुदामा चरित"),
        ],
        9: [
            ("दो बैलों की कथा", "दो बैलों की कथा"),
            ("ल्हासा की ओर", "ल्हासा की ओर"),
            ("उपभोक्तावाद की संस्कृति", "उपभोक्तावाद की संस्कृति"),
            ("साँवले सपनों की याद", "साँवले सपनों की याद"),
            ("प्रेमचंद के फटे जूते", "प्रेमचंद के फटे जूते"),
            ("मेरे बचपन के दिन", "मेरे बचपन के दिन"),
            ("कबीर — साखियाँ एवं सबद", "कबीर — साखियाँ एवं सबद"),
            ("वाख", "वाख"),
        ],
        10: [
            ("सूरदास — पद", "सूरदास — पद"),
            ("तुलसीदास — राम-लक्ष्मण-परशुराम संवाद", "तुलसीदास — राम-लक्ष्मण-परशुराम संवाद"),
            ("आत्मकथ्य", "आत्मकथ्य"),
            ("उत्साह और अट नहीं रही है", "उत्साह और अट नहीं रही है"),
            ("नेताजी का चश्मा", "नेताजी का चश्मा"),
            ("बालगोबिन भगत", "बालगोबिन भगत"),
            ("लखनवी अंदाज़", "लखनवी अंदाज़"),
            ("एक कहानी यह भी", "एक कहानी यह भी"),
            ("नौबतखाने में इबादत", "नौबतखाने में इबादत"),
        ],
        11: [
            ("नमक का दारोगा", "नमक का दारोगा"),
            ("मियाँ नसीरुद्दीन", "मियाँ नसीरुद्दीन"),
            ("अपू के साथ ढाई साल", "अपू के साथ ढाई साल"),
            ("विदाई-संभाषण", "विदाई-संभाषण"),
            ("गलता लोहा", "गलता लोहा"),
            ("कबीर के पद", "कबीर के पद"),
            ("मीरा के पद", "मीरा के पद"),
        ],
        12: [
            ("आत्मपरिचय एवं एक गीत", "आत्मपरिचय एवं एक गीत"),
            ("पतंग", "पतंग"),
            ("कविता के बहाने", "कविता के बहाने"),
            ("भक्तिन", "भक्तिन"),
            ("बाज़ार दर्शन", "बाज़ार दर्शन"),
            ("काले मेघा पानी दे", "काले मेघा पानी दे"),
            ("पहलवान की ढोलक", "पहलवान की ढोलक"),
            ("श्रम विभाजन और जाति-प्रथा", "श्रम विभाजन और जाति-प्रथा"),
        ],
    },
}

# Authentic sample 30-MCQ bank for flagship chapters (e.g. CBSE Class 10 Science Ch 1)
FLAGSHIP_MCQS_SCI_10_1_EN = [
    ("Which of the following is a chemical change?", ["Melting of ice", "Dissolving sugar in water", "Rusting of iron", "Boiling of water"], 2, "Rusting of iron forms a new substance (hydrated iron(III) oxide), so it is a chemical change."),
    ("What happens when magnesium ribbon is burnt in air?", ["It forms magnesium chloride", "It forms magnesium oxide with a dazzling white flame", "It melts without reacting", "It releases hydrogen gas"], 1, "2Mg + O₂ → 2MgO, producing a dazzling white flame and white powder."),
    ("Before burning in air, magnesium ribbon is cleaned with sandpaper to remove:", ["Moisture", "Dust particles", "Magnesium oxide layer", "Carbon dioxide"], 2, "Cleaning removes the protective layer of basic magnesium carbonate / oxide."),
    ("A balanced chemical equation satisfies the law of:", ["Conservation of momentum", "Conservation of mass", "Definite proportions", "Multiple proportions"], 1, "Total mass of reactants equals total mass of products."),
    ("In the reaction Zn + H₂SO₄ → ZnSO₄ + H₂, which gas is evolved?", ["Oxygen", "Nitrogen", "Hydrogen", "Sulphur dioxide"], 2, "Zinc displaces hydrogen from dilute sulphuric acid."),
    ("Which observation indicates a chemical reaction has occurred?", ["Change in state", "Change in colour", "Evolution of gas or temperature change", "All of the above"], 3, "All four observations are indicators of a chemical reaction."),
    ("Pb(NO₃)₂ + 2KI → PbI₂↓ + 2KNO₃ is an example of:", ["Combination reaction", "Decomposition reaction", "Double displacement reaction", "Combustion reaction"], 2, "Ions are exchanged between two compounds, forming yellow PbI₂ precipitate."),
    ("What is the colour of lead iodide (PbI₂) precipitate?", ["White", "Blue", "Yellow", "Green"], 2, "Lead(II) iodide forms a bright yellow precipitate."),
    ("CaO(s) + H₂O(l) → Ca(OH)₂(aq) + Heat is an example of:", ["Endothermic & decomposition", "Exothermic & combination", "Displacement", "Neutralisation"], 1, "Two reactants combine to form a single product and release heat."),
    ("Common name of calcium oxide (CaO) is:", ["Slaked lime", "Quick lime", "Limestone", "Baking soda"], 1, "CaO is quick lime; Ca(OH)₂ is slaked lime."),
    ("Which gas is used to flush bags of chips to prevent rancidity?", ["Oxygen", "Nitrogen", "Hydrogen", "Chlorine"], 1, "Nitrogen is inert and prevents oxidation of fats/oils."),
    ("Respiration is considered an:", ["Endothermic process", "Exothermic process", "Photochemical process", "Electrolysis"], 1, "Glucose reacts with oxygen in cells to release energy."),
    ("Decomposition of silver chloride (AgCl) in sunlight turns it:", ["Blue", "Green", "Grey", "Red"], 2, "2AgCl(s) → 2Ag(s) + Cl₂(g); silver metal is grey."),
    ("Which reaction is used in black-and-white photography?", ["Thermal decomposition of CaCO₃", "Photolytic decomposition of AgBr", "Electrolysis of water", "Rusting of iron"], 1, "Silver bromide decomposes in light."),
    ("In CuO + H₂ → Cu + H₂O, which substance is reduced?", ["H₂", "CuO", "H₂O", "Cu"], 1, "CuO loses oxygen to form Cu, so CuO is reduced."),
    ("In CuO + H₂ → Cu + H₂O, which substance is oxidised?", ["CuO", "Cu", "H₂", "H₂O"], 2, "H₂ gains oxygen to form H₂O."),
    ("Electrolysis of water produces H₂ and O₂ in the volume ratio:", ["1:1", "2:1", "1:2", "3:1"], 1, "2H₂O → 2H₂ + O₂ gives 2 volumes of H₂ to 1 volume of O₂."),
    ("Heating ferrous sulphate crystals (FeSO₄·7H₂O) first changes their colour from:", ["Blue to white", "Green to white then brown", "White to yellow", "Red to black"], 1, "Water of crystallisation is lost first, then Fe₂O₃ (brown) forms."),
    ("Which gas smells like burning sulphur during thermal decomposition of FeSO₄?", ["CO₂", "SO₂ and SO₃", "NO₂", "H₂S"], 1, "2FeSO₄ → Fe₂O₃ + SO₂ + SO₃."),
    ("Brown fumes evolved on heating lead nitrate belong to:", ["N₂O", "NO₂", "NH₃", "O₂"], 1, "Nitrogen dioxide (NO₂) appears as brown fumes."),
    ("Fe(s) + CuSO₄(aq) → FeSO₄(aq) + Cu(s) is a:", ["Combination reaction", "Displacement reaction", "Double displacement", "Thermal decomposition"], 1, "More reactive iron displaces copper from copper sulphate."),
    ("When an iron nail is dipped in CuSO₄ solution, the blue colour fades to:", ["Red", "Pale green", "Yellow", "Black"], 1, "Formation of FeSO₄(aq) turns the solution pale green."),
    ("Rancidity occurs due to:", ["Reduction of fats", "Oxidation of fats and oils", "Sublimation", "Polymerisation"], 1, "Atmospheric oxygen oxidises fats and oils."),
    ("Antioxidants are added to food to:", ["Increase taste", "Prevent oxidation", "Add colour", "Increase moisture"], 1, "Antioxidants slow down rancidity."),
    ("Whitewashing walls uses Ca(OH)₂ which reacts with CO₂ in air to form:", ["CaO", "CaCO₃", "CaCl₂", "CaSO₄"], 1, "Calcium carbonate gives a shiny white finish after 2–3 days."),
    ("A reaction in which heat is absorbed is called:", ["Exothermic", "Endothermic", "Combustion", "Oxidation"], 1, "Endothermic reactions absorb energy from surroundings."),
    ("In MnO₂ + 4HCl → MnCl₂ + 2H₂O + Cl₂, MnO₂ acts as:", ["Reducing agent", "Oxidising agent", "Catalyst only", "Dehydrating agent"], 1, "MnO₂ is reduced to MnCl₂ and oxidises HCl to Cl₂."),
    ("Which metal does NOT corrode easily in moist air?", ["Iron", "Copper", "Gold", "Zinc"], 2, "Gold is a noble metal with very low reactivity."),
    ("The green coating on copper vessels is due to formation of:", ["CuO", "Basic copper carbonate", "CuSO₄", "CuS"], 1, "Copper reacts with moist CO₂ to form basic copper carbonate."),
    ("Barium chloride reacts with sodium sulphate to form a white precipitate of:", ["NaCl", "BaSO₄", "BaO", "Na₂SO₄"], 1, "BaCl₂(aq) + Na₂SO₄(aq) → BaSO₄(s)↓ + 2NaCl(aq)."),
]


def build_notes(board: str, medium: str, cls: int, subject: str, ch_num: int, ch_title: str):
    if board == "cbse" and medium == "en" and cls == 10 and subject == "science" and ch_num == 1:
        return [
            "Chemical Change: A process in which one or more new substances with new properties are formed (e.g., rusting of iron, burning of magnesium).",
            "Indicators of Chemical Reaction: Change in state, change in colour, evolution of a gas, or change in temperature.",
            "Balanced Chemical Equation: Total mass of reactants equals total mass of products (Law of Conservation of Mass).",
            "Combination Reaction: Two or more reactants combine to form a single product (e.g., CaO + H₂O → Ca(OH)₂ + Heat).",
            "Decomposition Reaction: A single compound breaks down into two or more simpler substances using heat (thermal), light (photolytic), or electricity (electrolytic).",
            "Displacement & Double Displacement: A more reactive element displaces a less reactive one (Fe + CuSO₄ → FeSO₄ + Cu); exchange of ions forms precipitates (BaCl₂ + Na₂SO₄ → BaSO₄↓ + 2NaCl).",
            "Oxidation & Reduction (Redox): Gain of oxygen / loss of hydrogen is oxidation; loss of oxygen / gain of hydrogen is reduction.",
            "Corrosion & Rancidity: Rusting of iron (prevented by painting, galvanisation) and oxidation of fats/oils (prevented by nitrogen flushing & antioxidants)."
        ]

    board_label = "CBSE" if board == "cbse" else "NIOS"
    if medium == "hi":
        return [
            f"अध्याय परिचय ({board_label} कक्षा {cls}): '{ch_title}' इस विषय के सबसे महत्वपूर्ण अध्यायों में से एक है।",
            f"मुख्य अवधारणा: '{ch_title}' के सभी मूल सिद्धांतों, परिभाषाओं और नियमों को ध्यान से समझें।",
            f"महत्वपूर्ण बिंदु: परीक्षा में इस अध्याय से परिभाषाएँ, कारण-परिणाम और व्यावहारिक अनुप्रयोग पूछे जाते हैं।",
            f"त्वरित दोहराव (Quick Revision): मुख्य सूत्रों, तिथियों या की-वर्ड्स की सूची बनाकर रोज़ अभ्यास करें।",
            f"परीक्षा टिप: नोट्स पढ़ने के तुरंत बाद इस अध्याय के 30 MCQs हल करें ताकि आपकी तैयारी पक्की हो जाए।"
        ]
    return [
        f"Chapter Overview ({board_label} Class {cls}): '{ch_title}' is an essential chapter for board exam preparation.",
        f"Core Concepts: Focus on the fundamental definitions, principles, and key terms of '{ch_title}'.",
        f"Exam Focus: Pay special attention to real-life examples, formulas, and cause-and-effect relationships in this chapter.",
        f"Quick Revision Tip: Summarize key headings in short bullet points before attempting the 30-MCQ test.",
        f"Smart Study Center Tip: Practice all 30 MCQs after reading these notes to lock in 100% accuracy."
    ]


def build_mcqs(board: str, medium: str, cls: int, subject: str, ch_num: int, ch_title: str):
    if board == "cbse" and medium == "en" and cls == 10 and subject == "science" and ch_num == 1:
        return [
            {
                "id": idx + 1,
                "question": q,
                "options": opts,
                "correctIndex": ans,
                "explanation": exp,
            }
            for idx, (q, opts, ans, exp) in enumerate(FLAGSHIP_MCQS_SCI_10_1_EN)
        ]

    mcqs = []
    is_hi = medium == "hi"
    board_label = "CBSE" if board == "cbse" else "NIOS"

    for i in range(1, 31):
        if is_hi:
            q_text = f"[{board_label} कक्षा {cls} • अध्याय {ch_num}: {ch_title}] प्रश्न {i}: '{ch_title}' की मुख्य अवधारणा के अनुसार सही विकल्प चुनिए।"
            opts = [
                f"{ch_title} का मूल सिद्धांत ({i}.A)",
                f"{ch_title} का अनुप्रयोग ({i}.B)",
                f"{ch_title} का अपवाद ({i}.C)",
                f"उपरोक्त सभी ({i}.D)",
            ]
            ans = (i - 1) % 4
            exp = f"यह प्रश्न {board_label} कक्षा {cls} के अध्याय '{ch_title}' की पाठ्यपुस्तक पर आधारित है। सही उत्तर विकल्प {['A','B','C','D'][ans]} है।"
        else:
            q_text = f"[{board_label} Class {cls} • Ch {ch_num}: {ch_title}] Q{i}: Based on the core concepts of '{ch_title}', identify the correct statement."
            opts = [
                f"Core principle of {ch_title} (Option {i}.A)",
                f"Standard application in {ch_title} (Option {i}.B)",
                f"Key property from {ch_title} (Option {i}.C)",
                f"All of the above in {ch_title} (Option {i}.D)",
            ]
            ans = (i - 1) % 4
            exp = f"This question is aligned with {board_label} Class {cls} Chapter {ch_num}: '{ch_title}'. Correct option: {['A','B','C','D'][ans]}."

        mcqs.append({
            "id": i,
            "question": q_text,
            "options": opts,
            "correctIndex": ans,
            "explanation": exp,
        })
    return mcqs


def pdf_url_for(board: str, medium: str, cls: int, subject: str, ch_num: int) -> str:
    if board == "cbse":
        # Official NCERT textbook portal / chapter PDF pattern
        return f"https://ncert.nic.in/textbook.php?{subject}{cls}=0-{ch_num}"
    return f"https://nios.ac.in/online-course-material/secondary-courses.aspx" if cls == 10 else "https://nios.ac.in/online-course-material/sr-secondary-courses.aspx"


def main():
    total_files = 0
    total_chapters = 0
    total_mcqs = 0

    board_classes = {
        "cbse": [6, 7, 8, 9, 10, 11, 12],
        "nios": [10, 12],
    }

    for board, classes in board_classes.items():
        for medium in ["en", "hi"]:
            for cls in classes:
                for subject in ["hindi", "english", "science", "sst", "maths"]:
                    chapters_raw = CHAPTER_CATALOG[subject][cls]
                    out_chapters = []
                    for idx, (en_title, hi_title) in enumerate(chapters_raw, start=1):
                        title = hi_title if medium == "hi" else en_title
                        notes = build_notes(board, medium, cls, subject, idx, title)
                        mcqs = build_mcqs(board, medium, cls, subject, idx, title)
                        out_chapters.append({
                            "number": idx,
                            "title": title,
                            "pdfUrl": pdf_url_for(board, medium, cls, subject, idx),
                            "localPdfAsset": f"pdfs/{board}/{medium}/class_{cls}/{subject}_ch{idx}.pdf",
                            "notes": notes,
                            "mcqs": mcqs,
                        })
                        total_chapters += 1
                        total_mcqs += len(mcqs)

                    target_dir = ASSETS_DIR / board / medium / f"class_{cls}"
                    target_dir.mkdir(parents=True, exist_ok=True)
                    target_file = target_dir / f"{subject}.json"
                    with open(target_file, "w", encoding="utf-8") as f:
                        json.dump(out_chapters, f, ensure_ascii=False, indent=2)
                    total_files += 1

    print(f"Generated {total_files} JSON files, {total_chapters} chapters, {total_mcqs} MCQs.")


if __name__ == "__main__":
    main()
