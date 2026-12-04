package org.muhna.catalagocerrado

// Modelo para mapear os quadros na parede principal
data class FrameArea(
    val frameId: Int,
    val xPercent: Float,      // Centro horizontal do quadro (0.0f a 1.0f)
    val yPercent: Float,      // Centro vertical do quadro (0.0f a 1.0f)
    val widthPercent: Float,  // Largura proporcional do quadro
    val heightPercent: Float  // Altura proporcional do quadro
)

object CerradoRepository {

    // Mapeamento dos 13 quadros sobre a foto 'parede_quadros.jpg'
    // Valores calculados de forma proporcional de cima para baixo
    val mainWallFrames = listOf(
        // Linha 1 (Os dois quadros grandes do topo)
        FrameArea(1, 0.31f, 0.14f, 0.23f, 0.15f),
        FrameArea(2, 0.62f, 0.14f, 0.22f, 0.13f),

        // Linha 2 (Os dois quadros grandes logo abaixo)
        FrameArea(3, 0.30f, 0.31f, 0.23f, 0.15f),
        FrameArea(4, 0.62f, 0.30f, 0.22f, 0.15f),

        // Linha 3 (Grade de 3 quadros)
        FrameArea(5, 0.24f, 0.47f, 0.22f, 0.15f),
        FrameArea(6, 0.48f, 0.47f, 0.22f, 0.15f),
        FrameArea(7, 0.71f, 0.47f, 0.22f, 0.15f),

        // Linha 4 (Grade de 3 quadros)
        FrameArea(8, 0.24f, 0.64f, 0.22f, 0.17f),
        FrameArea(9, 0.48f, 0.64f, 0.20f, 0.17f),
        FrameArea(10, 0.71f, 0.65f, 0.22f, 0.17f),

        // Linha 5 (Grade de 3 quadros da base)
        FrameArea(11, 0.20f, 0.85f, 0.22f, 0.18f),
        FrameArea(12, 0.47f, 0.83f, 0.22f, 0.18f),
        FrameArea(13, 0.73f, 0.85f, 0.22f, 0.18f)
    )

    val plants = mapOf(
        // QUADRO 1
        "embirucu-peludo" to Plant(
            id = "embirucu-peludo",
            title = "EMBIRUÇÚ PELUDO",
            scientificName = "Pseudobombax tomentosum (Mart.) A.Robyns",
            description = "Árvore nativa do Cerrado mede entre 15 e 25 metros de altura. Seu tronco com até 85 cm de diâmetro possui casca cinza-esverdeada e fissuras esparsas. Possui flores brancas vistosas e frutos com paina (fibra semelhante ao algodão).",
            mainImage = ImageSource("embirucu_pelado1"),
            gallery = listOf(
                ImageSource("embirucu_pelado2"),
                ImageSource("embirucu_pelado3"),
                ImageSource("embirucu_pelado4", "Foto: Marcos Barbosa e Souza")
            )
        ),

        // QUADRO 2
        "embauba" to Plant(
            id = "embauba",
            title = "EMBAÚBA",
            scientificName = "Cecropia pachystachya Trécul",
            description = "Árvore de 4 a 7 m de altura, com tronco de casca cinzenta com manchas brancas e com marcas deixada pela queda das folhas. A copa tem forma de taça com galhos bem distribuídos e ascendentes. A inflorescência é axilar (no encontro da junção da folha com o ramo) e espiciforme (em forma de espiga) com inúmeras flores minúsculas e unissexuais. Árvore pode ser usada em reflorestamento como pioneira por ter crescimento rápido, resistir a seca e produzir alimento para os pássaros.",
            mainImage = ImageSource("embauba1"),
            gallery = listOf(ImageSource("embauba2"), ImageSource("embauba3"))
        ),

        // QUADRO 3
        "chicha" to Plant(
            id = "chicha",
            title = "CHICHÁ",
            scientificName = "Sterculia striata A.St.-Hil. &amp; Naudin",
            description = "Árvore pode alcançar até 20 metros de altura com tronco ereto e copa alta e ornamental. Suas características mais notáveis incluem folhas lobadas, flores pequenas e avermelhadas, e frutos que se abrem e liberam sementes pretas e comestíveis. É uma espécie adequada para plantios de recomposição de áreas degradadas.",
            mainImage = ImageSource("chicha1"),
            gallery = listOf(ImageSource("chicha2"), ImageSource("chicha3"), ImageSource("chicha4"))
        ),

        // QUADRO 4
        "embirucu" to Plant(
            id = "embirucu",
            title = "EMBIRUÇU",
            scientificName = "Pseudobombax longiflorum (Mart.) A.Robyns",
            description = "Árvore que mede entre 15 e 25 metros de altura. O tronco pode chegar até 80 centímetros de diâmetro, com casca grossa e ritidomas (camada exterior com células mortas). As flores, brancas, com 5 pétalas carnosas enroladas e muitos estames longos (órgão masculino da flor). Os frutos são cápsulas alongadas e esverdeadas que se abrem, revelando um tipo de paina que envolve muitas sementes pretas, muito procuradas pelos periquitos.",
            mainImage = ImageSource("embirucu1"),
            gallery = listOf(ImageSource("embirucu2"), ImageSource("embirucu3"))
        ),

        // QUADRO 5
        "jatoba-cerrado" to Plant(
            id = "jatoba-cerrado",
            title = "JATOBÁ DO CERRADO",
            scientificName = "Hymenaea stigonocarpa Mart. ex Hayne",
            description = "Árvore com 1,2-7 m de altura, flores brancas que se abrem à noite. Planta medicinal: infusão da casca do tronco usada como fortificante, cicatrizante, antitérmico, vermífugo e tintorial avermelhada. Flores são fonte de néctar para morcegos, beija-flores e insetos. Polpa pulverulenta dos furtos apreciada pela fauna (cutia, paca, anta, porco do mato e veado).",
            mainImage = ImageSource("jatoba_cerrado1"),
            gallery = listOf(ImageSource("jatoba_cerrado2"), ImageSource("jatoba_cerrado3"), ImageSource("jatoba_cerrado4"))
        ),
        "jatoba-mata" to Plant(
            id = "jatoba-mata",
            title = "JATOBÁ DA MATA",
            scientificName = "Hymenaea courbaril L.",
            description = "Árvore com 15 e 20m de altura, com tronco robusto e comum em matas ciliares. Mamíferos herbívoros como cutias, pacas, queixadas e antas são seus dispersores naturais e se alimentam de seus frutos de casca marrom a preta, dura e quebradiça, polpa carnosa e amarelada, de sabor adocicado e aspecto farináceo. A seiva, os frutos, a resina e os chás da casca são aproveitados medicinalmente. Historicamente, o Jatobá foi incluído no Decreto Real de 1799 como madeira de corte proibido, reservando seu uso apenas para a construção naval. Hoje, é uma madeira de grande valor comercial devido à sua resistência e durabilidade.",
            mainImage = ImageSource("jatoba_mata1"),
            gallery = listOf(ImageSource("jatoba_mata2"), ImageSource("jatoba_mata3"))
        ),
        "cajuru" to Plant(
            id = "cajuru",
            title = "CAJURÚ",
            scientificName = "Fridericia chica (Bonpl.) L.G.Lohmann",
            description = "Trepadeira, com ramos escandentes; as folhas são compostas, bi ou trifolioladas; as flores são campanuladas, de cores róseas ou violáceas, dispostas em panículas terminais; os frutos são cápsulas deiscentes. Propriedades medicinais: anti-inflamatória, antianêmica, tônica, hemostática, cicatrizante e antisséptica",
            mainImage = ImageSource("cajuru1"),
            gallery = listOf(ImageSource("cajuru2"), ImageSource("cajuru3"))
        ),
        "pequi" to Plant(
            id = "pequi",
            title = "PEQUI",
            scientificName = "Caryocar brasiliense Cambess.",
            description = "Árvore que pode ultrapassar 10 metros de altura ou ter porte pequeno, devido à baixa fertilidade do solo ou a fatores genéticos. O caule possui casca espessa e os ramos são grossos e angulosos. As folhas são trifolioladas e pubescentes. As flores são hermafroditas, com cinco sépalas de coloração verde-avermelhada e cinco pétalas de coloração amarela clara. O fruto é uma drupa, contendo de um a quatro caroços (putâmens ou pirênios). O epicarpo é fino e apresenta coloração verde ou arroxeada, enquanto o mesocarpo, que é amarelado, pode ser mais ou menos espesso sendo muito rico em óleo e com forte odor característico. Os pirênios são envolvidos por tecido carnoso (polpa comestível), de coloração que varia do branco ao amarelo e ao alaranjado. O endocarpo contém textura pétrea e é recoberto por fibras esclerificadas(espinhos).",
            mainImage = ImageSource("pequi1"),
            gallery = listOf(ImageSource("pequi2"), ImageSource("pequi3"))
        ),
        "carrapicho" to Plant(
            id = "carrapicho",
            title = "CARRAPICHO",
            scientificName = "Desmodium tortuosum (Sw.) DC.",
            description = "Arbusto ou subarbusto ereto com estípulas amplexicaules, auriculadas, persistentes, folíolos elíptico-rômbicos. Ocorre em ambientes alterados, principalmente, em beira de estradas, trilhas e terrenos baldios. Planta nativa dos trópicos americanos, mas foi distribuída por muitas partes do mundo pela sua utilidade como melhorador de Nitrogênio no solo. No entanto, muitos agricultores consideram essa espécie uma erva daninha problemática porque invade os campos lavrados.",
            mainImage = ImageSource("carrapicho1"),
            gallery = listOf(ImageSource("carrapicho2"), ImageSource("carrapicho3"), ImageSource("carrapicho4"))
        ),
        "mucuna-flor-vermelha" to Plant(
            id = "mucuna-flor-vermelha",
            title = "MUCUNA DA FLOR VERMELHA",
            scientificName = "Cerradicola elliptica (Desv) L.P.Queiroz",
            description = "Subarbusto ou pequeno arbusto muito ramificado formando densa touceira, às vezes apoiante. Folhas trifolioladas. flores vermelhas atrativas para beija-flores.",
            mainImage = ImageSource("mucuna1"),
            gallery = listOf(ImageSource("mucuna2"), ImageSource("mucuna3"))
        ),
        "ipe-branco-brejo" to Plant(
            id = "ipe-branco-brejo",
            title = "IPÊ BRANCO DO BREJO",
            scientificName = "Tabebuia insignis (Miq.) Sandwith",
            description = "Árvore de pequeno porte (até 6 m) que produz flores brancas exuberantes, ocorrendo em áreas úmidas do Cerrado, como brejos e beiras de rios. É uma espécie ornamental, ideal para arborização urbana e paisagismo.",
            mainImage = ImageSource("ipe_branco1"),
            gallery = listOf(ImageSource("ipe_branco2"), ImageSource("ipe_branco3"))
        ),

        // QUADRO 6
        "mamica-de-porca" to Plant(
            id = "mamica-de-porca",
            title = "MAMICA DE PORCA",
            scientificName = "Zanthoxylum rhoifolium Lam.",
            description = "Árvore semidecídua de 8 a 13 metros de altura, com diâmetro de até 40 cm. Muito ornamental, de bela folhagem e florada, cujo diferencial é um belo tronco com espinhos. É uma espécie muito indicada para a arborização urbana. Frutos servem de alimento para aves. Suas flores oferecem néctar para polinizadores.",
            mainImage = ImageSource("mamica1"),
            gallery = listOf(ImageSource("mamica2"), ImageSource("mamica3"), ImageSource("mamica4", "Foto: Daniela Zappi"))
        ),
        "amargosa" to Plant(
            id = "amargosa",
            title = "AMARGOSA",
            scientificName = "Vatairea macrocarpa (Benth.) Ducke",
            description = "Árvore de 5–12 m altura, casca muito grossa, rugosa, partida em pequenas placas retangulares. Folhas alternas compostas paripinadas. Flore de cor roxa ou róseo lilás, em panículas terminais amplas. Fruto sâmara alada. Beija-flores e abelhas visitam suas flores. Psitacideos apreciam suas sementes.",
            mainImage = ImageSource("amargosa1"),
            gallery = listOf(ImageSource("amargosa2"), ImageSource("amargosa3"), ImageSource("amargosa4"))
        ),
        "inga-de-metro" to Plant(
            id = "inga-de-metro",
            title = "INGÁ DE METRO",
            scientificName = "Inga edulis Mart.",
            description = "Árvores até 15 metros de altura. Os ramos formam uma copa larga, plana e moderadamente densa. As folhas são alternadas e paripinadas com 4-6 pares de folíolos ovais opostos. Ingá faz simbiose com formigas (por exemplo, Pheidole spp.), que obtêm o néctar dos nectários extraflorais. Em troca, as formigas irão patrulhar a planta ingá para protegê-la contra herbívoros. As flores são perfumadas, com pétalas brancas e contém numerosos estames brancos. Os frutos são vagens indeiscentes cilíndricas com até 1 m de comprimento. As sementes são envoltas no arilo doce, algodonoso e branco. Planta fixadora de nitrogênio.",
            mainImage = ImageSource("inga1"),
            gallery = listOf(ImageSource("inga2"), ImageSource("inga3"))
        ),
        "caneleiro-cassia-rodoviaria" to Plant(
            id = "caneleiro-cassia-rodoviaria",
            title = "CANELEIRO, CÁSSIA RODOVIÁRIA",
            scientificName = "Cenostigma macrophyllum Tul.",
            description = "Árvore de 10 a 20 metros de altura, de caule sulcado, copa alta e densa sendo uma planta de grande beleza principalmente quando inicia o período da floração, com cachos de flores amarelas que se assemelham a orquídeas e atraem muitos insetos e pássaros. O óleo da semente é rico em ácido linoleico, tocoferóis e carotenos. O ácido linoléico exerce grande influência sobre os mecanismos de regeneração celular em tecidos superficiais. Além deste, as biflavonas presentes em quantidades significativas nas folhas podem ser aproveitadas no tratamento de complicações crônicas do diabetes.",
            mainImage = ImageSource("caneleiro1"),
            gallery = listOf(ImageSource("caneleiro2"), ImageSource("caneleiro3"), ImageSource("caneleiro4"))
        ),

        //QUADRO 7
        "ipe-amarelo-da-mata" to Plant(
            id = "ipe-amarelo-da-mata",
            title = "IPÊ AMARELO DA MATA",
            scientificName = "Handroanthus serratifolius (Vahl) S.Grose",
            description = "Árvore de 15 a 30 metros de altura, com copa larga e densa. Flores amarelo-douradas, reunidas em cachos exuberantes. Seu néctar atrai abelhas, borboletas e beija-flores. As sementes, leves e aladas, são dispersas pelo vento. Planta ideal para sombreamento natural e composição de paisagens urbanas e rurais.",
            mainImage = ImageSource("ipe_amarelo1"),
            gallery = listOf(ImageSource("ipe_amarelo2", "Foto: Mauricio Mercadante"), ImageSource("ipe_amarelo3"))
        ),
        "corda-de-viola" to Plant(
            id = "corda-de-viola",
            title = "CORDA DE VIOLA",
            scientificName = "Ipomoea cairica",
            description = "Ipomoea cairica é uma herbácea  trepadeira muito florífera e perene, com folhas palmadas e grandes flores vistosas de cor branca a lavanda. É uma das espécies conhecidas como “glória da manhã” sendo amplamente utilizada na medicina popular brasileira. A infusão feita com as folhas é utilizada popularmente no tratamento de erupções cutâneas, especialmente aquelas acompanhadas por febre. Remédios preparados com as raízes são usados na hepatite e, tanto as folhas quanto as raízes, têm ação purgativa. O nome da espécie, cairica, traduz-se como \"do Cairo\", a cidade onde essa espécie foi coletada pela primeira vez.\n",
            mainImage = ImageSource("corda1"),
            gallery = listOf(ImageSource("corda2"))
        ),
        "munguba" to Plant(
            id = "munguba",
            title = "MUNGUBA",
            scientificName = "Pachira aquatica Aubl.",
            description = "Árvore conhecida como frondosa, cujas digitadas apresentam de 5 a 9 folíolos verde-escuros. A árvore vegeta em locais úmidos, nas margens e nos barrancos de rios e lagoas, ou em terrenos alagadiços e brejosos, de onde provém a palavra \"aquática\" do seu nome científico. Suas flores com 5 pétalas muito grandes são castanho-avermelhadas, perfumadas em forma de pincel. As sementes que têm gosto de amendoim ou castanha torrada podem ser cozidas, fritas, torradas e moídas para fazer uma bebida com sabor semelhante ao chocolate.",
            mainImage = ImageSource("munguba"),
            gallery = listOf(ImageSource("munguba2"), ImageSource("munguba3"))
        ),
        "paineira-do-cerrado" to Plant(
            id = "paineira-do-cerrado",
            title = "PAINEIRA DO CERRADO",
            scientificName = "Eriotheca gracilipes (K.Schum.) A.Robyns",
            description = "Árvores de pequeno a grande porte com 2-10 metros de altura, perenifólias, com tronco retilíneo ou tortuoso. As flores são fonte de néctar e pólen para insetos, principalmente abelhas e néctar para beija-flores. As sementes fazem parte da dieta dos Psitacídeos. A paina sedosa que envolve as sementes é aproveitada para rechear travesseiros e almofadas.",
            mainImage = ImageSource("paineira"),
            gallery = listOf(ImageSource("paineira2"), ImageSource("paineira3"))
        ),
        "ipe-caraiba" to Plant(
            id = "ipe-caraiba",
            title = "IPÊ CARAÍBA",
            scientificName = "Tabebuia aurea (Manso) Benth. & Hook. f. ex S. Moore",
            description = "Árvore nativa brasileira atinge de 5 a 20 metros de altura. É adaptada a solos secos e climas quentes. Seu grande destaque é a espetacular floração amarela que ocorre durante a seca. Fruto deiscente contendo cerca de 80 sementes, rosadas, achatadas e aladas. Um dos seus nomes populares \"paratudo\" deve-se ao fato dos pantaneiros utilizarem a casca como remédio para problemas no estômago, vermes, diabetes, inflamações e febres.",
            mainImage = ImageSource("ipe_caraiba1"),
            gallery = listOf(ImageSource("ipe_caraiba2"), ImageSource("ipe_caraiba3"))
        ),

        // QUADRO 8
        "catinga-de-tamandua" to Plant(
            id = "catinga-de-tamandua",
            title = "CATINGA DE TAMANDUÁ",
            scientificName = "Bauhinia holophylla (Bong.) Steud.",
            description = "Planta arbustiva de pequeno porte. Suas folhas são inteiras (sem a clássica separação em dois lóbulos típica de algumas outras \"patas-de-vaca\") e suas flores possuem pétalas brancas. Suas folhas e flores são utilizadas na medicina tradicional em chás ou infusões. Pesquisas indicam que o extrato aquoso da planta auxilia no controle da glicemia e do colesterol. Compostos Bioativos: lectinas e óleos essenciais.",
            mainImage = ImageSource("catinga_de_tamandua1"),
            gallery = listOf(ImageSource("catinga_de_tamandua2"), ImageSource("catinga_de_tamandua3"), ImageSource("catinga_de_tamandua4"))
        ),
        "pata-de-vaca-do-campo" to Plant(
            id = "pata-de-vaca-do-campo",
            title = "PATA DE VACA DO CAMPO",
            scientificName = " Bauhinia longifolia (Bong.) Steud.",
            description = "Árvore de pequeno porte nativo em formações florestais dos domínios do Cerrado e da Mata Atlântica. Apresenta folhas em formato de unha de vaca, flores brancas e frutos do tipo legumes, deiscentes, ferrugíneo-tomentosas quando jovens. A árvore é adequada para arborização de pequenos espaços urbanos, como ruas estreitas sob fiação elétrica.",
            mainImage = ImageSource("pata_vaca_campo1"),
            gallery = listOf(ImageSource("pata_vaca_campo2"), ImageSource("pata_vaca_campo3"), ImageSource("pata_vaca_campo4"))
        ),
        "unha-de-vaca" to Plant(
            id = "unha-de-vaca",
            title = "UNHA DE VACA",
            scientificName = "Bauhinia brevipes Vogel",
            description = "Arbusto de tronco cilíndrico e estriado, espécie de leguminosa com nativa do Cerrado Brasileiro. Possui características florais compatíveis com a síndrome da quiropterofilia: flores brancas que liberam odor forte durante a noite, produção de grande volume de néctar com baixa concentração de açúcar.",
            mainImage = ImageSource("unha_vaca1"),
            gallery = listOf(ImageSource("unha_vaca2"), ImageSource("unha_vaca3"), ImageSource("unha_vaca4"))
        ),
        "pata-de-bode" to Plant(
            id = "pata-de-bode",
            title = "PATA DE BODE",
            scientificName = "Bauhinia pulchella Benth.",
            description = "Arbusto nativo do Cerrado brasileiro, é reconhecida por suas folhas bilobadas e flores características do gênero. Na medicina popular, é utilizada no tratamento de diabetes. Estudos farmacológicos demonstraram diferentes propriedades, citotóxica e antioxidante, e diferentes constituintes químicos, como óleo essencial, triterpenoides, esteroides, alcaloides, compostos fenólicos, compostos lipofílicos, lignina, triterpenos e taninos.",
            mainImage = ImageSource("pata_bode1"),
            gallery = listOf(ImageSource("pata_bode2"), ImageSource("pata_bode3"), ImageSource("pata_bode4"))
        ),
        "escada-de-jaboti" to Plant(
            id = "escada-de-jaboti",
            title = "ESCADA DE JABOTI",
            scientificName = "Schnella outimouta (Aublet) Wunderlin",
            description = "Liana lenhosa que cresce nas formações florestais do Cerrado. As folhas e a casca do caule são comumente utilizadas em chás ou infusões na medicina popular como um remédio natural para controle da diabetes. Schnella também é utilizada contra diarreias e sífilis em outros países sul-americanos.",
            mainImage = ImageSource("escada_jaboti1"),
            gallery = listOf(ImageSource("escada_jaboti2"), ImageSource("escada_jaboti3"), ImageSource("escada_jaboti4"), ImageSource("escada_jaboti5"))
        ),
        "capa-bode" to Plant(
            id = "capa-bode",
            title = "CAPA BODE",
            scientificName = "Bauhinia pentandra (Bong) Vogel ex Steud.",
            description = "Arbusto nativo do Brasil, comum nos biomas Caatinga e Cerrado. Caracteriza-se por apresentar espinhos na base das folhas, que possuem formato bilobado. São polinizadas por morcegos. Sua folhagem e frutos jovens são utilizados como alimentos para os ruminantes. Estudos indicam que seus compostos podem atuar potenciando antibióticos frente a algumas bactérias. Extratos da casca e raízes têm demonstrado atividade de combate a radicais livres.",
            mainImage = ImageSource("capa_bode1"),
            gallery = listOf(ImageSource("capa_bode2"), ImageSource("capa_bode3"), ImageSource("capa_bode4"))
        ),

        //QUADRO 9
        "vermelhao" to Plant(
            id = "vermelhao",
            title = "VERMELHÃO",
            scientificName = "Hirtella glandulosa",
            description = "Árvore de pequeno a médio porte, alcança até 15 metros de altura. Suas folhas são coriáceas (consistência de couro), com a face superior glabra (lisa) e a inferior tomentosa (peluda). Apresentam longos estames projetados que atraem polinizadores, especialmente borboletas e abelhas. O fruto é uma drupa carnosa que serve de alimento para a fauna silvestre. Planta rústica, excelente para a recuperação de áreas degradadas e fundamental para a manutenção da biodiversidade de polinizadores.",
            mainImage = ImageSource("vermelhao"),
            gallery = listOf(ImageSource("vermelhao2"), ImageSource("vermelhao3"), ImageSource("vermelhao4"))
        ),
        "pindaiba-branca" to Plant(
            id = "pindaiba-branca",
            title = "PINDAÍBA BRANCA",
            scientificName = "Xylopia sericea",
            description = "Árvore de 6 a 13 m; “sericea” no nome é sobre os tricomas (pelos) curtos e densos que conferem textura aveludada à face abaxial (inferior) de suas folhas. Suas sementes possuem um perfil aromático complexo e picante devido à presença de óleos essenciais ricos em monoterpenos e sesquiterpenos. Na culinária tradicional e na gastronomia nativa, essas sementes são secas e moídas, atuando como um substituto direto da pimenta-do-reino. A espécie apresenta grande importância ecológica na avifauna e forte potencial biotecnológico em estudos farmacológicos.",
            mainImage = ImageSource("pindaiba_branca"),
            gallery = listOf(ImageSource("pindaiba_branca2"), ImageSource("pindaiba_branca3"), ImageSource("pindaiba_branca4", "Foto: João Medeiros"))
        ),
        "pindaiba-preta" to Plant(
            id = "pindaiba-preta",
            title = "PINDAÍBA PRETA",
            scientificName = "Xylopia emarginata",
            description = "Árvore que pode atingir a 20 m de altura. Com folhas estreitas, glabras (sem pelos), de coloração verde brilhante. Ocorre principalmente nas matas de galeria e ciliares, em áreas encharcadas. As folhas e frutos possuem alcalóides, flavonoides e terpenos com propriedades medicinais e biocidas. Tem grande importância ambiental pois seus frutos e sementes servem de alimentação para a fauna local, principalmente aves.",
            mainImage = ImageSource("pindaiba_preta"),
            gallery = listOf(ImageSource("pindaiba_preta2"), ImageSource("pindaiba_preta3"))
        ),
        "figueira-amazonica" to Plant(
            id = "figueira-amazonica",
            title = "FIGUEIRA AMAZÔNICA",
            scientificName = "Ficus amazonica",
            description = "Árvore que cresce até 18 m de altura e pode se comportar como uma figueira-estranguladora. Inicia sua vida como epífita nos galhos de alguma árvore e pode emitir raízes aéreas que, ao atingirem o solo, fornecem nutrientes extras que ajudam a planta a crescer com mais vigor. Essas raízes aéreas podem circundar completamente o tronco da árvore hospedeira, restringindo seu crescimento e, eventualmente, pode matá-la. As figueiras possuem uma forma única de fertilização, em que cada espécie depende de uma única espécie de vespa altamente especializada, que por sua vez é totalmente dependente dessa espécie de figueira para se reproduzir.",
            mainImage = ImageSource("figueira_amazonica", "Foto: Olivier Gaubert"),
            gallery = listOf(ImageSource("figueira_amazonica2"), ImageSource("figueira_amazonica3"))
        ),
        "acoita-cavalo" to Plant(
            id = "acoita-cavalo",
            title = "ACOITA CAVALO",
            scientificName = "Strychnos ignatii",
            description = "Árvore ou arbusto de copa piramidal densa, de 3 e 17 m de altura. Folhas com margens irregularmente denteadas, pubescência e coloração amarronzada na face inferior (são discolores); flores vistosas brancas quando se abrem ficando amarelas com o tempo, visitadas por morcegos e mariposas à noite e, durante o dia por insetos e beija-flores. Frutos secos do tipo cápsulas ovais, marrons, revestidas por tricomas estrelados ferrugíneos. A espécie pode ser utilizada na arborização urbana, além de ser muito relevante em trabalhos de reflorestamentos por atrair a fauna polinizadora.",
            mainImage = ImageSource("acoita_cavalo"),
            gallery = listOf(ImageSource("acoita_cavalo2"), ImageSource("acoita_cavalo3"), ImageSource("acoita_cavalo4"))
        ),
        "figueira" to Plant(
            id = "figueira",
            title = "FIGUEIRA",
            scientificName = "Ficus obtusiuscula",
            description = "Árvore com até 7 m de altura, com copa ampla e imponente. Produz látex branco e espesso quando cortada ou ferida. Folhas são simples, alternas, com lâmina oboval-elíptica e margem inteira. Os frutos são pequenos sicônios (os \"figuinhos\") que medem cerca de 7 a 13 mm. É muito comum na beira de rios, matas ciliares, florestas de galeria e áreas de cerrado com solos úmidos ou encharcados.",
            mainImage = ImageSource("figueira"),
            gallery = listOf(ImageSource("figueira2"), ImageSource("figueira3"))
        ),
        "pimenta-de-macaco" to Plant(
            id = "pimenta-de-macaco",
            title = "PIMENTA DE MACACO",
            scientificName = "Xylopia aromatica",
            description = "Árvore de 2 a 15 m de altura com folhas ovadas, densamente recobertas por pelos eretos na face inferior. Flores brancas. Frutos deiscentes com sementes providas de arilo branco. Dispersas por aves. Ocorre em Mata Ciliar, Mata Seca, Cerradão, Cerrado (stricto sensu) e Vereda. O fruto pode ser usado como condimento em substituição à pimenta-do-reino, depois de reduzido a pó. Do líber é extraída a embira para fabricação de cordoalha e até redes.",
            mainImage = ImageSource("pimenta_macaco"),
            gallery = listOf(ImageSource("pimenta_macaco2"), ImageSource("pimenta_macaco3"))
        ),
        "lacre" to Plant(
            id = "lacre",
            title = "LACRE",
            scientificName = "Vismia guianensis",
            description = "Árvore de pequeno porte ou arbusto, medindo geralmente entre 3 e 9 metros de altura. Produz um látex ou seiva de coloração alaranjada a avermelhada quando a casca é cortada. A infusão das folhas e a seiva alaranjada são usadas para tratar problemas de pele, como pano branco e micoses (impinges), além de febre e reumatismo.",
            mainImage = ImageSource("lacre"),
            gallery = listOf(ImageSource("lacre2"), ImageSource("lacre3", "Foto: Alex Popovkin"))
        ),
        "apui" to Plant(
            id = "apui",
            title = "APUI",
            scientificName = "Ficus donnell-smithii",
            description = "Árvore de grande porte, atingindo até cerca de 10 m de altura, sendo frequentemente de comportamento epífito (crescendo sobre outras árvores) em fases iniciais. Na medicina popular, as folhas são usadas como agente anti-helmíntico, antireumático, antifúngico, antibacteriano, devido à ação da \"aripuanina\".",
            mainImage = ImageSource("apui"),
            gallery = listOf(ImageSource("apui2"))
        ),

        //QUADRO 10
        "sucuuba" to Plant(
            id = "sucuuba",
            title = "SUCUUBA",
            scientificName = "Himatanthus articulatus",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("sucuuba"),
            gallery = listOf(ImageSource("sucuuba2"), ImageSource("sucuuba3"))
        ),
        "cambara" to Plant(
            id = "cambara",
            title = "CAMBARÁ",
            scientificName = "Qualea ingens",
            description = "Árvore de grande porte...",
            mainImage = ImageSource("cambara"),
            gallery = listOf(ImageSource("cambara2"), ImageSource("cambara3"))
        ),
        "aca-de-leite" to Plant(
            id = "aca-de-leite",
            title = "ACÁ DE LEITE",
            scientificName = "Ecclinusa ramiflora",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("aca_de_leite"),
            gallery = listOf(ImageSource("aca_de_leite2"), ImageSource("aca_de_leite3"))
        ),
        "escorrega-macaco" to Plant(
            id = "escorrega-macaco",
            title = "ESCORREGA MACACO",
            scientificName = "Vochysia haenkeana",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("escorrega_macaco"),
            gallery = listOf(ImageSource("escorrega_macaco2"), ImageSource("escorrega_macaco3"))
        ),
        "taquari" to Plant(
            id = "taquari",
            title = "TAQUARI",
            scientificName = "Mabea pohliana",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("taquari"),
            gallery = listOf(ImageSource("taquari2"), ImageSource("taquari3"))
        ),
        "canudinho" to Plant(
            id = "canudinho",
            title = "CANUDINHO",
            scientificName = "Mabea fistulifera",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("canudinho"),
            gallery = listOf(ImageSource("canudinho2"), ImageSource("canudinho3"))
        ),
        "mangaba" to Plant(
            id = "mangaba",
            title = "MANGABA",
            scientificName = "Hancornia speciosa",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("mangaba"),
            gallery = listOf(ImageSource("mangaba2"), ImageSource("mangaba3"))
        ),

        //QUADRO 11
        "araticum-do-cerrado" to Plant(
            id = "araticum-do-cerrado",
            title = "ARATICUM DO CERRADO",
            scientificName = "Annona coriacea",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("araticum_do_cerrado"),
            gallery = listOf(ImageSource("araticum_do_cerrado2"), ImageSource("araticum_do_cerrado3"))
        ),
        "bosta-de-cabra" to Plant(
            id = "bosta-de-cabra",
            title = "BOSTA DE CABRA",
            scientificName = "Hirtella gracilipes",
            description = "Planta herbácea...",
            mainImage = ImageSource("bosta_de_cabra"),
            gallery = listOf(ImageSource("bosta_de_cabra2"), ImageSource("bosta_de_cabra3"))
        ),
        "lixeira" to Plant(
            id = "lixeira",
            title = "LIXEIRA",
            scientificName = "Curatella americana",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("lixeira"),
            gallery = listOf(ImageSource("lixeira2"), ImageSource("lixeira3"))
        ),
        "jua" to Plant(
            id = "jua",
            title = "JUÁ",
            scientificName = "Celtis iguanaea",
            description = "Árvore de pequeno a médio...",
            mainImage = ImageSource("jua"),
            gallery = listOf(ImageSource("jua2"), ImageSource("jua3"))
        ),
        "salsa-brava" to Plant(
            id = "salsa-brava",
            title = "SALSA BRAVA",
            scientificName = "Ipomoea asarifolia",
            description = "Planta herbácea...",
            mainImage = ImageSource("salsa_brava"),
            gallery = listOf(ImageSource("salsa_brava2"), ImageSource("salsa_brava3"))
        ),
        "caqui-do-mato" to Plant(
            id = "caqui-do-mato",
            title = "CAQUI DO MATO",
            scientificName = "Diospyrus brasiliensis",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("caqui_do_mato")
        ),
        "cipo-de-leite" to Plant(
            id = "cipo-de-leite",
            title = "CIPÓ DE LEITE",
            scientificName = "Schubertia grandiflora",
            description = "Planta trepadeira...",
            mainImage = ImageSource("cipo_de_leite")
        ),
        "pau-polvora" to Plant(
            id = "pau-polvora",
            title = "PAU PÓLVORA",
            scientificName = "Trema micranthum",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("pau_polvora")
        ),
        "guamirim" to Plant(
            id = "guamirim",
            title = "GUAMIRIM",
            scientificName = "Myrcia sp.",
            description = "Árvore de pequeno a médio...",
            mainImage = ImageSource("guamirim")
        ),

        //QUADRO 12
        "flor-de-quaresma" to Plant(
            id = "flor-de-quaresma",
            title = "FLOR DE QUARESMA",
            scientificName = "Pleroma stenocarpum",
            description = "Planta herbácea...",
            mainImage = ImageSource("flor_de_quaresma")
        ),
        "mutamba" to Plant(
            id = "mutamba",
            title = "MUTAMBA",
            scientificName = "Guazuma ulmifolia",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("mutamba")
        ),
        "sacarrolha" to Plant(
            id = "sacarrolha",
            title = "SACARROLHA",
            scientificName = "Helicteres sacarolha",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("sacarrolha")
        ),
        "canela-de-velho" to Plant(
            id = "canela-de-velho",
            title = "CANELA DE VELHO",
            scientificName = "Miconia albicans",
            description = "Arbusto do Cerrado...",
            mainImage = ImageSource("canela_de_velho")
        ),
        "quina-do-cerrado" to Plant(
            id = "quina-do-cerrado",
            title = "QUINA DO CERRADO",
            scientificName = "Strychnos pseudoquina",
            description = "Árvore de médio porte...",
            mainImage = ImageSource("quina_do_cerrado")
        ),
        "formigueira" to Plant(
            id = "formigueira",
            title = "FORMIGUEIRA",
            scientificName = "Tococa guianensis",
            description = "Árvore de grande porte...",
            mainImage = ImageSource("formigueira")
        ),
        "pixirica" to Plant(
            id = "pixirica",
            title = "PIXIRICA",
            scientificName = "Miconia nervosa",
            description = "Planta trepadeira...",
            mainImage = ImageSource("pixirica")
        ),
        "cara-do-cerrado" to Plant(
            id = "cara-do-cerrado",
            title = "CARÁ DO CERRADO",
            scientificName = "Dioscorea orthogoneura",
            description = "Planta trepadeira...",
            mainImage = ImageSource("cara_do_cerrado")
        ),
        "japecanga" to Plant(
            id = "japecanga",
            title = "JAPECANGA",
            scientificName = "Smilax fluminensis",
            description = "Árvore de grande porte...",
            mainImage = ImageSource("japecanga")
        ),

        //QUADRO 13
        "pata-de-vaca-primeira-folha" to Plant(
            id = "pata-de-vaca-primeira-folha",
            title = "PATA DE VACA PRIMEIRA FOLHA",
            scientificName = "Bauhinia sp.",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("pata_de_vaca_primeira_folha")
        ),
        "cha-de-bugre" to Plant(
            id = "cha-de-bugre",
            title = "CHÁ DE BUGRE",
            scientificName = "Cordia sellowiana",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("cha_de_bugre")
        ),
        "sangra-dagua" to Plant(
            id = "sangra-dagua",
            title = "SANGRA D'ÁGUA",
            scientificName = "Croton urucurana",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("sangra_dagua")
        ),
        "quina" to Plant(
            id = "quina",
            title = "QUINA",
            scientificName = "Antonia ovata",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("quina")
        ),
        "quina-branca" to Plant(
            id = "quina-branca",
            title = "QUINA BRANCA",
            scientificName = "Coussarea hydrangeifolia",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("quina_branca")
        ),
        "cascudinho" to Plant(
            id = "cascudinho",
            title = "CASCUDINHO",
            scientificName = "Maprounea guianensis",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("cascudinho")
        ),
        "maracuja-mirim" to Plant(
            id = "maracuja-mirim",
            title = "MARACUJÁ MIRIM",
            scientificName = "Passiflora pohlii",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("maracuja_mirim")
        ),
        "maracuja-do-cerrado" to Plant(
            id = "maracuja-do-cerrado",
            title = "MARACUJÁ DO CERRADO",
            scientificName = "Passiflora mansoi",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("maracuja_do_cerrado")
        ),
        "jurubeba" to Plant(
            id = "jurubeba",
            title = "JURUBEBA",
            scientificName = "Solanum paniculatum",
            description = "Preencha a descrição aqui...",
            mainImage = ImageSource("jurubeba")
        )
    )

    val frames = listOf(
        Frame(1, "Embiruçu Peludo", true, "embirucu-peludo", "embirucu_pelado"),
        Frame(2, "Embaúba", true, "embauba", "embauba"),
        Frame(3, "Chichá", true, "chicha", "chicha"),
        Frame(4, "Embiruçu", true, "embirucu", "embirucu"),

        Frame(5, "Folhas Bifolioladas e Trifolioladas", false, null, "bi_tri_foliadas", listOf(
            ClickableArea("jatoba-cerrado", 0.22f, 0.18f, 0.16f, 0.14f),
            ClickableArea("jatoba-mata", 0.52f, 0.15f, 0.10f, 0.08f),
            ClickableArea("cajuru", 0.81f, 0.17f, 0.16f, 0.09f),
            ClickableArea("pequi", 0.52f, 0.51f, 0.35f, 0.20f),
            ClickableArea("carrapicho", 0.19f, 0.80f, 0.15f, 0.15f),
            ClickableArea("mucuna-flor-vermelha", 0.59f, 0.84f, 0.12f, 0.10f),
            ClickableArea("ipe-branco-brejo", 0.86f, 0.77f, 0.11f, 0.13f)
        )),

        Frame(6, "Folhas Compostas Pinadas", false, null, "folhas_compostas_pinadas", listOf(
            ClickableArea("mamica-de-porca", 0.23f, 0.24f, 0.18f, 0.18f),
            ClickableArea("amargosa", 0.74f, 0.27f, 0.19f, 0.19f),
            ClickableArea("inga-de-metro", 0.25f, 0.77f, 0.19f, 0.19f),
            ClickableArea("caneleiro-cassia-rodoviaria", 0.76f, 0.78f, 0.17f, 0.17f)
        )),

        Frame(7, "Folhas Compostas Palmadas ou Digitadas", false, null, "folhas_palmadas_digitadas", listOf(
            ClickableArea("ipe-amarelo-da-mata", 0.26f, 0.18f, 0.25f, 0.15f),
            ClickableArea("corda-de-viola", 0.76f, 0.16f, 0.14f, 0.14f),
            ClickableArea("munguba", 0.50f, 0.49f, 0.18f, 0.18f),
            ClickableArea("paineira-do-cerrado", 0.25f, 0.82f, 0.23f, 0.16f),
            ClickableArea("ipe-caraiba", 0.81f, 0.75f, 0.14f, 0.15f)
        )),

        Frame(8, "Folhas de Patas de Vaca", false, null, "folhas_pata_vaca", listOf(
            ClickableArea("catinga-de-tamandua", 0.22f, 0.13f, 0.13f, 0.10f),
            ClickableArea("pata-de-vaca-do-campo", 0.77f, 0.16f, 0.17f, 0.14f),
            ClickableArea("unha-de-vaca", 0.14f, 0.38f, 0.05f, 0.05f),
            ClickableArea("pata-de-bode", 0.84f, 0.44f, 0.05f, 0.05f),
            ClickableArea("unha-de-vaca", 0.13f, 0.55f, 0.05f, 0.05f),
            ClickableArea("escada-de-jaboti", 0.47f, 0.51f, 0.22f, 0.22f),
            ClickableArea("pata-de-bode", 0.86f, 0.57f, 0.05f, 0.05f),
            ClickableArea("pata-de-vaca-do-campo", 0.13f, 0.85f, 0.12f, 0.08f),
            ClickableArea("pata-de-vaca-do-campo", 0.45f, 0.84f, 0.12f, 0.08f),
            ClickableArea("capa-bode", 0.82f, 0.84f, 0.12f, 0.12f)
        )),

        Frame(9, "Folhas Simples 1", false, null, "folhas_simples", listOf(
            ClickableArea("vermelhao", 0.16f, 0.20f, 0.11f, 0.15f),
            ClickableArea("pindaiba-branca", 0.43f, 0.13f, 0.06f, 0.06f),
            ClickableArea("pindaiba-preta", 0.64f, 0.12f, 0.06f, 0.06f),
            ClickableArea("figueira-amazonica", 0.88f, 0.22f, 0.11f, 0.17f),
            ClickableArea("acoita-cavalo", 0.50f, 0.47f, 0.22f, 0.22f),
            ClickableArea("figueira", 0.13f, 0.73f, 0.12f, 0.20f),
            ClickableArea("pimenta-de-macaco", 0.42f, 0.84f, 0.08f, 0.12f),
            ClickableArea("lacre", 0.64f, 0.85f, 0.08f, 0.12f),
            ClickableArea("apui", 0.88f, 0.73f, 0.10f, 0.15f)
        )),

        Frame(10, "Folhas Simples 2", false, null, "folhas_simples_2", listOf(
            ClickableArea("sucuuba", 0.21f, 0.31f, 0.10f, 0.24f),
            ClickableArea("cambara", 0.78f, 0.30f, 0.06f, 0.15f),
            ClickableArea("aca-de-leite", 0.49f, 0.45f, 0.12f, 0.30f),
            ClickableArea("escorrega-macaco", 0.20f, 0.69f, 0.06f, 0.10f),
            ClickableArea("taquari", 0.37f, 0.78f, 0.05f, 0.10f),
            ClickableArea("canudinho", 0.60f, 0.78f, 0.04f, 0.08f),
            ClickableArea("mangaba", 0.75f, 0.71f, 0.06f, 0.10f)
        )),

        Frame(11, "Folhas Simples 3", false, null, "folhas_simples_3", listOf(
            ClickableArea("araticum-do-cerrado", 0.24f, 0.22f, 0.18f, 0.15f),
            ClickableArea("bosta-de-cabra", 0.56f, 0.19f, 0.06f, 0.08f),
            ClickableArea("lixeira", 0.78f, 0.19f, 0.10f, 0.12f),
            ClickableArea("jua", 0.16f, 0.50f, 0.05f, 0.05f),
            ClickableArea("salsa-brava", 0.56f, 0.51f, 0.24f, 0.19f),
            ClickableArea("caqui-do-mato", 0.92f, 0.45f, 0.06f, 0.06f),
            ClickableArea("cipo-de-leite", 0.20f, 0.82f, 0.13f, 0.13f),
            ClickableArea("pau-polvora", 0.52f, 0.84f, 0.06f, 0.09f),
            ClickableArea("guamirim", 0.81f, 0.82f, 0.08f, 0.13f)
        )),

        Frame(12, "Folhas Simples 4", false, null, "folhas_simples_4", listOf(
            ClickableArea("flor-de-quaresma", 0.17f, 0.17f, 0.07f, 0.13f),
            ClickableArea("mutamba", 0.37f, 0.09f, 0.06f, 0.06f),
            ClickableArea("sacarrolha", 0.63f, 0.08f, 0.06f, 0.06f),
            ClickableArea("canela-de-velho", 0.83f, 0.17f, 0.09f, 0.13f),
            ClickableArea("quina-do-cerrado", 0.17f, 0.47f, 0.07f, 0.07f),
            ClickableArea("formigueira", 0.51f, 0.38f, 0.17f, 0.19f),
            ClickableArea("pixirica", 0.17f, 0.72f, 0.11f, 0.11f),
            ClickableArea("cara-do-cerrado", 0.49f, 0.84f, 0.07f, 0.07f),
            ClickableArea("japecanga", 0.83f, 0.73f, 0.16f, 0.23f)
        )),

        Frame(13, "Folhas Simples 5", false, null, "folhas_simples_5", listOf(
            ClickableArea("pata-de-vaca-primeira-folha", 0.20f, 0.16f, 0.15f, 0.09f),
            ClickableArea("cha-de-bugre", 0.51f, 0.14f, 0.07f, 0.09f),
            ClickableArea("sangra-dagua", 0.83f, 0.18f, 0.10f, 0.10f),
            ClickableArea("quina", 0.13f, 0.55f, 0.06f, 0.08f),
            ClickableArea("quina-branca", 0.49f, 0.46f, 0.18f, 0.18f),
            ClickableArea("cascudinho", 0.81f, 0.54f, 0.07f, 0.07f),
            ClickableArea("maracuja-mirim", 0.23f, 0.78f, 0.12f, 0.09f),
            ClickableArea("maracuja-do-cerrado", 0.51f, 0.83f, 0.10f, 0.12f),
            ClickableArea("jurubeba", 0.84f, 0.81f, 0.11f, 0.10f)
        ))
    )
}