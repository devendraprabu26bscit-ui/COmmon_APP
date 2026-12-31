package com.arteva.folkarts.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.arteva.folkarts.R

data class FolkArt(
    val id: String,
    val title: String,
    val region: String,
    val category: String,
    val originEra: String,
    val summary: String,
    val accentColor: Color,
    @DrawableRes val imageRes: Int,
    val materials: List<String> = emptyList(),
    val famousMotifs: List<String> = emptyList(),
    val technique: String = "",
    val heritageNote: String = "",
    val storyTitle: String = "",
    val shortStory: String = "",
    val filterTags: List<String> = emptyList()
) {
    fun matchesFilter(filter: String): Boolean {
        if (filter.equals("All", ignoreCase = true)) return true
        return category.equals(filter, ignoreCase = true) ||
            filterTags.any { it.equals(filter, ignoreCase = true) }
    }
}

object FolkArtCatalog {
    val categories = listOf(
        "All",
        "Painting",
        "Dance",
        "Music",
        "Crafts",
        "Storytelling",
        "Traditional Performance"
    )

    val items = listOf(
        FolkArt(
            id = "madhubani",
            title = "Madhubani (Mithila) Art",
            region = "Bihar",
            category = "Painting",
            originEra = "Ancient Tradition",
            summary = "Vibrant natural-pigment storytelling filled with double-lined motifs, lotus ponds, peacocks, and cosmic symbols.",
            accentColor = Color(0xFFC98A2B),
            imageRes = R.drawable.art_madhubani,
            materials = listOf("Handmade paper", "Turmeric", "Indigo", "Rice paste", "Bamboo nibs"),
            famousMotifs = listOf("Lotus ponds", "Peacocks", "Fish", "Sun & Moon", "Kohbar symbols"),
            technique = "Freehand double-outline drawing filled with fine hatching (kachni) or bold mineral pigments (bharni).",
            heritageNote = "Traditionally painted by women of the Mithila region on freshly plastered mud walls during weddings, harvests, and festivals.",
            storyTitle = "Walls That Remember a Wedding",
            shortStory = "Legend says King Janaka invited artists across Mithila to paint the courtyard walls for his daughter Sita’s wedding. Ever since, women have turned mud walls into living blessings—filling every corner with lotus ponds, twin peacocks, and cosmic suns so no space is left without beauty or good fortune.",
            filterTags = listOf("Painting", "Storytelling")
        ),
        FolkArt(
            id = "warli",
            title = "Warli Tribal Painting",
            region = "Maharashtra",
            category = "Painting",
            originEra = "c. 10th Century CE",
            summary = "Geometric rice-paste murals celebrating harvest rhythms, nature, and community circles on mud-ochre walls.",
            accentColor = Color(0xFFB84A2F),
            imageRes = R.drawable.art_warli,
            materials = listOf("Rice paste", "Gum arabic", "Red ochre mud", "Chewed bamboo stick"),
            famousMotifs = listOf("Tarpa dance circle", "Triangles", "Forests", "Harvest scenes"),
            technique = "Minimalist white pigment composed from circles, triangles, and squares representing sun, mountains, and sacred enclosures.",
            heritageNote = "Created by the Warli indigenous community of the Sahyadri hills to honor Palghat, the goddess of fertility and abundant harvests.",
            storyTitle = "The Circle of the Tarpa Dance",
            shortStory = "When the autumn harvest ends in the Sahyadri hills, villagers join hands around a single tarpa player. Painted with simple white rice paste on red-ochre walls, Warli figures hold hands in unbroken spirals—reminding every generation that life moves like the seasons, never in straight lines but in a shared circle.",
            filterTags = listOf("Painting", "Storytelling", "Dance")
        ),
        FolkArt(
            id = "pattachitra",
            title = "Pattachitra Scroll Art",
            region = "Odisha",
            category = "Painting",
            originEra = "c. 12th Century CE",
            summary = "Intricate cloth-based mythological scrolls outlined in lampblack with stone-ground mineral reds and yellows.",
            accentColor = Color(0xFFA63A2B),
            imageRes = R.drawable.art_pattachitra,
            materials = listOf("Tamarind-primed cotton", "Chalk", "Lampblack", "Cinnabar", "Conch-shell white"),
            famousMotifs = listOf("Floral borders", "Jagannath lore", "Mythic birds", "Lotus frames"),
            technique = "Layered cloth coated with chalk and tamarind gum, detailed with ultra-fine squirrel-hair brushes and sealed with natural lacquer.",
            heritageNote = "Rooted in the temple town of Raghurajpur, Pattachitra painters (Chitrakars) preserve sacred epics and classical dance postures.",
            storyTitle = "The Village Where Every Home Paints",
            shortStory = "Along the palm-lined lanes of Raghurajpur in Odisha, entire families prepare cotton cloth with tamarind paste and chalk stone before touching a brush. Before modern books, traveling Chitrakars unrolled these radiant lacquer-sealed scrolls in village squares to sing epic legends to glowing lantern light.",
            filterTags = listOf("Painting", "Storytelling", "Crafts")
        ),
        FolkArt(
            id = "kalamkari",
            title = "Kalamkari Hand-Painting",
            region = "Andhra Pradesh",
            category = "Textile",
            originEra = "c. 17th Century CE",
            summary = "Bamboo-pen cotton narratives dyed slowly with pomegranate, indigo, madder root, and iron-mordant ink.",
            accentColor = Color(0xFF2D5E4E),
            imageRes = R.drawable.art_kalamkari,
            materials = listOf("Handwoven cotton", "Bamboo kalam", "Myrobalan", "Madder root", "Indigo"),
            famousMotifs = listOf("Tree of Life", "Creepers & vines", "Temple arches", "Peacocks"),
            technique = "Multi-stage natural dyeing involving milk soaking, charcoal sketching, alum mordanting, boiling, and river washing.",
            heritageNote = "Named from 'kalam' (pen) and 'kari' (craftsmanship), thriving in Srikalahasti and Machilipatnam as a living storytelling textile.",
            storyTitle = "Painted With Earth, Rivers, and Time",
            shortStory = "A single Kalamkari cloth takes weeks of patience and running river water. Artisans sketch with burnt tamarind twigs, paint with pomegranate rind and madder root, and wash the fabric again and again until the colors bloom directly inside the cotton—creating moving murals sung aloud by ancient storytellers.",
            filterTags = listOf("Crafts", "Painting", "Storytelling")
        ),
        FolkArt(
            id = "gond",
            title = "Gond Art",
            region = "Madhya Pradesh",
            category = "Painting",
            originEra = "Ancient Tribal Heritage",
            summary = "Lyrical nature-inspired compositions textured with intricate dots, dashes, waves, and luminous organic patterns.",
            accentColor = Color(0xFF5D4536),
            imageRes = R.drawable.art_gond,
            materials = listOf("Natural earth pigments", "Charcoal", "Plant sap", "Handmade paper"),
            famousMotifs = listOf("Sacred trees", "Deer & tigers", "Birds in flight", "River spirits"),
            technique = "Distinctive 'signature patterns' of rhythmic dots, curved lines, and fine hatching that give wildlife and trees vibrant movement.",
            heritageNote = "Guided by the Pardhan Gond belief that viewing a good image brings good fortune, linking folklore, music, and ecology.",
            storyTitle = "Every Tree Holds a Song",
            shortStory = "For the Pardhan Gond community, art and music are two halves of the same memory. As painters fill a deer or sacred mahua tree with tiny rhythmic dots, curved dashes, and waves, each stroke recalls an ancestral song—turning quiet paper into a shimmering forest filled with spirit and movement.",
            filterTags = listOf("Painting", "Storytelling", "Music")
        ),
        FolkArt(
            id = "dhokra",
            title = "Dhokra Lost-Wax Cast",
            region = "Odisha & Bastar",
            category = "Metal",
            originEra = "4,000+ Years Old",
            summary = "Heirloom non-ferrous brass figurines shaped by coiled beeswax threads and cast inside sun-dried river clay molds.",
            accentColor = Color(0xFF8B5E3C),
            imageRes = R.drawable.art_dhokra,
            materials = listOf("Brass scrap", "Beeswax", "Dammer resin", "Fine river clay"),
            famousMotifs = listOf("Tribal dancers", "Owls & elephants", "Ritual oil lamps"),
            technique = "Cire perdue (lost-wax) casting where each clay mold is broken after pouring molten metal, making every piece one of a kind.",
            heritageNote = "One of the earliest known metal-casting traditions in the subcontinent, practiced continuously since the Indus era.",
            storyTitle = "One Mold, One Memory",
            shortStory = "Dhokra artisans sculpt delicate figures using hand-rolled threads of beeswax, wrap them in soft river clay, and pour molten brass inside. To reveal the finished sculpture, the clay mold must be broken forever—meaning no two Dhokra pieces can ever be identical.",
            filterTags = listOf("Crafts")
        ),
        FolkArt(
            id = "channapatna",
            title = "Channapatna Lacquerware",
            region = "Karnataka",
            category = "Woodcraft",
            originEra = "c. 18th Century CE",
            summary = "Turned ivory-wood toys and vessels polished with vegetable-dyed natural lac on hand-spun lathes.",
            accentColor = Color(0xFF3E6B5C),
            imageRes = R.drawable.art_channapatna,
            materials = listOf("Wrightia tinctoria wood", "Natural lac", "Turmeric", "Indigo", "Kumkum"),
            famousMotifs = listOf("Stacked dolls", "Spinning tops", "Lacquer bangles", "Rattles"),
            technique = "Smooth wood-turning followed by friction-heated sticks of plant-dyed lac polished to a satin finish with screwpine leaves.",
            heritageNote = "Known as the 'Town of Toys' (Gombegala Ooru), blending safe, eco-friendly materials with heirloom toy-making skills.",
            storyTitle = "Colors Spun From the Forest",
            shortStory = "Centuries ago, master turners in Channapatna learned to kiss spinning ivory wood with sticks of warm, vegetable-dyed lac. Using turmeric yellow, indigo blue, and terracotta red, they crafted toys polished smooth with screwpine leaves—heirlooms meant to be held safely in a child’s hands.",
            filterTags = listOf("Crafts")
        ),
        FolkArt(
            id = "kolam",
            title = "Kolam (Pulli & Sikku)",
            region = "Tamil Nadu",
            category = "Painting",
            originEra = "Ancient Sangam Era",
            summary = "Sacred dawn threshold mandalas drawn freehand with rice flour around symmetrical grids of dots (pulli).",
            accentColor = Color(0xFFB84A2F),
            imageRes = R.drawable.art_kolam,
            materials = listOf("Dry rice flour", "Coloured limestone powder", "Red kavi border", "Fingertips"),
            famousMotifs = listOf("Pulli dot grids", "Sikku unbroken loops", "Lotus blossoms", "Margazhi stars"),
            technique = "Freehand geometric weaving where continuous white lines loop gracefully around dots without lifting the hand.",
            heritageNote = "Drawn each morning outside homes across Tamil Nadu to welcome prosperity, express mathematical symmetry, and feed small birds and ants.",
            storyTitle = "Morning Prayers Written in Flour",
            shortStory = "Before sunrise in Tamil Nadu, doorsteps are swept and dampened as white rice flour slips gracefully between fingers around grids of dots. Drawn with dry flour rather than chalk, every kolam is both a quiet mathematical puzzle and a daily act of kindness—feeding ants and sparrows before the sun climbs high.",
            filterTags = listOf("Painting", "Crafts")
        ),
        FolkArt(
            id = "therukoothu",
            title = "Therukoothu Street Theatre",
            region = "Tamil Nadu",
            category = "Performing",
            originEra = "Ancient Folk Tradition",
            summary = "Overnight open-air musical drama blending vigorous dance, ornate crowns, painted faces, and Mahabharata epics.",
            accentColor = Color(0xFF9A6C17),
            imageRes = R.drawable.art_therukoothu,
            materials = listOf("Mirror-work kireedam crowns", "Facial mineral paints", "Wooden anklets", "Harmonium & mridangam"),
            famousMotifs = listOf("Heroic entrances", "Curved painted eyebrows", "Dramatic dialogue", "Epic storytelling"),
            technique = "High-energy vocal projection, rhythmic footwork, and stylized circling leaps performed directly in village streets without curtains.",
            heritageNote = "Literally meaning 'street play', Therukoothu celebrates community gatherings, temple festivals, and rain rituals across rural Tamil Nadu.",
            storyTitle = "When the Street Becomes a Palace",
            shortStory = "When evening lamps are lit at a village crossroads, no stage or curtain is needed. Performers in towering golden kireedam crowns and vivid mineral face paint leap straight into the crowd, singing Mahabharata epics until dawn so the entire neighborhood shares one unforgettable night of wonder.",
            filterTags = listOf("Traditional Performance", "Storytelling", "Dance", "Music")
        ),
        FolkArt(
            id = "karagattam",
            title = "Karagattam",
            region = "Tamil Nadu",
            category = "Performing",
            originEra = "c. 1st Millennium CE",
            summary = "Acrobatic folk dance balancing a flower-crowned brass or clay pot (karagam) gracefully on the head to festive beats.",
            accentColor = Color(0xFF8B321C),
            imageRes = R.drawable.art_karagattam,
            materials = listOf("Brass or clay karagam pot", "Marigold & jasmine garlands", "Neem leaves", "Nadaswaram & thavil"),
            famousMotifs = listOf("Flower-decked parrot finial", "Balanced spins", "Tapered bronze pot"),
            technique = "Performers execute brisk turns, rhythmic dips, and playful balances while keeping the sacred pot steady atop their head.",
            heritageNote = "Traditionally performed during Mariamman temple festivals in praise of the rain goddess and agricultural abundance.",
            storyTitle = "Balance Born From Devotion",
            shortStory = "During dry summers, communities gathered around the rhythm of the thavil and nadaswaram to invite the rains. Balancing a tall, jasmine-wrapped karagam pot topped with a bright parrot finial without a single slip became a living dance of grace, focus, and gratitude toward the clouds.",
            filterTags = listOf("Dance", "Traditional Performance", "Music")
        ),
        FolkArt(
            id = "oyilattam",
            title = "Oyilattam (Dance of Grace)",
            region = "Tamil Nadu",
            category = "Performing",
            originEra = "Traditional Folk Lineage",
            summary = "Synchronized group folk dance where rows of dancers swirl colorful handkerchiefs in rhythmic harmony.",
            accentColor = Color(0xFF2D5E4E),
            imageRes = R.drawable.art_oyilattam,
            materials = listOf("Vibrant silk kerchiefs", "Salangai ankle bells", "Thavil drum", "Traditional veshti"),
            famousMotifs = listOf("Twin-row formations", "Sweeping scarf arcs", "Crisp choral turns"),
            technique = "Precision step-counts and mirrored arm flourishes performed in lines that expand and cross to brisk percussion.",
            heritageNote = "Originating in southern Tamil Nadu, 'oyil' means grace or beauty, celebrating unity, joy, and storytelling through movement.",
            storyTitle = "Silk Waves Moving as One",
            shortStory = "In the harvest festivals of southern Tamil Nadu, dancers stand shoulder to shoulder in twin lines with bright silk kerchiefs tied around their fingers. On a single drum cue, every foot lands together and dozens of scarves ripple across the air like a wave of terracotta and gold.",
            filterTags = listOf("Dance", "Traditional Performance", "Music")
        ),
        FolkArt(
            id = "thappattam",
            title = "Thappattam (Parai Attam)",
            region = "Tamil Nadu",
            category = "Performing",
            originEra = "Ancient Sangam Heritage",
            summary = "Thunderous circular frame-drum performance combining athletic leaps, synchronized beats, and vibrant civic energy.",
            accentColor = Color(0xFF5D4536),
            imageRes = R.drawable.art_thappattam,
            materials = listOf("Neem-wood frame drum (parai)", "Natural drumhead", "Slim beating sticks (kuchi)", "Ankle bells"),
            famousMotifs = listOf("Circular drum ensembles", "Layered call-and-response beats", "Leaping turns"),
            technique = "Drummers play crisp syncopated rhythms on the circular parai with two slender sticks while executing dynamic group choreography.",
            heritageNote = "One of Tamil Nadu's oldest percussion arts, historically used for village announcements, festivals, celebrations, and social expression.",
            storyTitle = "The Heartbeat of the Village",
            shortStory = "Before bells or speakers, the warm thunder of the circular parai drum carried every news, festival, and celebration across the fields. Heated gently beside flame to tighten its voice, the drum unites drummers in leaping circles whose pulse echoes deep in Tamil Nadu’s Sangam roots.",
            filterTags = listOf("Music", "Dance", "Traditional Performance")
        )
    )
}
