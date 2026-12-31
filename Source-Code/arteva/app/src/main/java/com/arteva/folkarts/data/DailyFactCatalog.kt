package com.arteva.folkarts.data

import java.util.Calendar

data class DailyHeritageFact(
    val tag: String,
    val fact: String,
    val detail: String
)

object DailyFactCatalog {
    val facts = listOf(
        DailyHeritageFact(
            tag = "KOLAM • TAMIL NADU",
            fact = "Kolam designs feed ants and sparrows every morning.",
            detail = "Traditional kolam is drawn with dry rice flour rather than chalk so it becomes both welcoming art and a tiny daily offering to small creatures."
        ),
        DailyHeritageFact(
            tag = "DHOKRA • ODISHA & BASTAR",
            fact = "No two Dhokra sculptures can ever be identical.",
            detail = "Because the outer river-clay mold must be broken open to remove the cooled brass figure, every piece is literally one of a kind."
        ),
        DailyHeritageFact(
            tag = "MADHUBANI • BIHAR",
            fact = "Artists fill every empty gap in a Madhubani painting.",
            detail = "Blank space is avoided using flowers, birds, dots, and geometric borders—symbolizing abundance, harmony, and completeness."
        ),
        DailyHeritageFact(
            tag = "WARLI • MAHARASHTRA",
            fact = "Warli uses just three basic shapes for the whole world.",
            detail = "Circles represent the sun and moon, triangles stand for mountains and trees, and squares symbolize sacred land enclosures."
        ),
        DailyHeritageFact(
            tag = "KALAMKARI • ANDHRA PRADESH",
            fact = "A single Kalamkari cloth can take over 20 steps to dye.",
            detail = "It involves buffalo-milk soaking, burnt tamarind sketching, natural boiling baths, and repeated river washing so colours bond permanently."
        ),
        DailyHeritageFact(
            tag = "THAPPATTAM • TAMIL NADU",
            fact = "The circular parai drum is warmed near fire before playing.",
            detail = "Gentle heat tightens the natural drumhead so its crisp, resonant beat can carry across open village grounds during festivals."
        ),
        DailyHeritageFact(
            tag = "PHULKARI • PUNJAB",
            fact = "Phulkari patterns are stitched blindly from the back of the cloth.",
            detail = "Master embroiderers count threads on coarse khaddar from the reverse side so vibrant silk flowers bloom symmetrically on the front."
        ),
        DailyHeritageFact(
            tag = "CHHAU • JHARKHAND & WB",
            fact = "Chhau dancers tell entire epics without showing their faces.",
            detail = "Wearing handcrafted clay-and-paper masks, performers express emotion entirely through shoulder tilt, posture, and explosive leaps."
        )
    )

    fun indexForDayOfYear(dayOfYear: Int): Int {
        if (facts.isEmpty()) return 0
        return Math.floorMod(dayOfYear - 1, facts.size)
    }

    fun factForToday(dayOfYear: Int = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)): DailyHeritageFact {
        return facts[indexForDayOfYear(dayOfYear)]
    }
}
