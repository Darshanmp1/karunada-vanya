package com.darshanmp.karunadavanya.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "species")
data class SpeciesEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val commonNameEn: String,
    val commonNameKn: String,
    val scientificName: String,
    val category: String, // Mammal, Bird, Reptile, Tree
    val description: String,
    val funFact: String,
    val conservationStatus: String, // Endangered, Vulnerable, etc.
    val dangerLevel: Int, // 1: Safe, 2: Caution, 3: Dangerous
    val imageUrl: String, // URL to Wikimedia image
    val soundFile: String = ""
) {
    companion object {
        fun getSeedData(): List<SpeciesEntity> {
            return listOf(
                SpeciesEntity(
                    commonNameEn = "Bengal Tiger",
                    commonNameKn = "ಬಂಗಾಳ ಹುಲಿ",
                    scientificName = "Panthera tigris tigris",
                    category = "Mammal",
                    description = "The largest cat species in the world, the Bengal Tiger is a majestic predator found in Karnataka's Bandipur and Nagarhole forests.",
                    funFact = "A tiger's roar can be heard from over 3 kilometers away!",
                    conservationStatus = "Endangered",
                    dangerLevel = 3,
                    imageUrl = "tiger",
                    soundFile = "tiger_roar.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Indian Leopard",
                    commonNameKn = "ಭಾರತೀಯ ಚಿರತೆ",
                    scientificName = "Panthera pardus fusca",
                    category = "Mammal",
                    description = "Highly adaptable and elusive, leopards are common in the scrub and dense forests of Karnataka, often living close to human settlements.",
                    funFact = "Leopards are excellent climbers and can carry prey twice their weight up a tree.",
                    conservationStatus = "Vulnerable",
                    dangerLevel = 3,
                    imageUrl = "leopard",
                    soundFile = "leopard_growl.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Asian Elephant",
                    commonNameKn = "ಏಷ್ಯನ್ ಆನೆ",
                    scientificName = "Elephas maximus",
                    category = "Mammal",
                    description = "Karnataka holds the largest population of Asian Elephants in India. They are essential ecosystem engineers.",
                    funFact = "Elephants communicate using subsonic sounds that travel through the ground.",
                    conservationStatus = "Endangered",
                    dangerLevel = 3,
                    imageUrl = "elephant",
                    soundFile = "elephant_trumpet.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Indian Gaur",
                    commonNameKn = "ಕಾಡೆಮ್ಮೆ",
                    scientificName = "Bos gaurus",
                    category = "Mammal",
                    description = "The Gaur is the largest species of wild cattle, known for its massive strength and characteristic white 'socks'.",
                    funFact = "GAURs are surprisingly agile despite their huge size and can jump over high fences.",
                    conservationStatus = "Vulnerable",
                    dangerLevel = 2,
                    imageUrl = "gaur",
                    soundFile = "gaur_snort.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Indian Wild Dog",
                    commonNameKn = "ಕಾಡು ನಾಯಿ",
                    scientificName = "Cuon alpinus",
                    category = "Mammal",
                    description = "Also known as Dhole, these are highly social pack hunters known for their 'whistle' communication.",
                    funFact = "Dholes are one of the most successful hunters in the animal kingdom, with a very high kill rate.",
                    conservationStatus = "Endangered",
                    dangerLevel = 2,
                    imageUrl = "dhole",
                    soundFile = "dhole_whistle.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Sloth Bear",
                    commonNameKn = "ಕರಡಿ",
                    scientificName = "Melursus ursinus",
                    category = "Mammal",
                    description = "Recognized by their shaggy black fur and 'V' mark on the chest, they primarily eat termites and honey.",
                    funFact = "A sloth bear can close its nostrils to keep out dust and termites while vacuuming them up!",
                    conservationStatus = "Vulnerable",
                    dangerLevel = 3,
                    imageUrl = "bear",
                    soundFile = "bear_grunt.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "King Cobra",
                    commonNameKn = "ರಾಜ ನಾಗ",
                    scientificName = "Ophiophagus hannah",
                    category = "Reptile",
                    description = "The world's longest venomous snake, found in the rainforests of Agumbe and the Western Ghats.",
                    funFact = "King Cobras are the only snakes that build nests for their eggs.",
                    conservationStatus = "Vulnerable",
                    dangerLevel = 3,
                    imageUrl = "cobra",
                    soundFile = "cobra_hiss.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Indian Peacock",
                    commonNameKn = "ನವಿಲು",
                    scientificName = "Pavo cristatus",
                    category = "Bird",
                    description = "The national bird of India, famous for its magnificent plumage and dance during the rains.",
                    funFact = "Only the males have the long, colorful tail feathers used in courtship displays.",
                    conservationStatus = "Least Concern",
                    dangerLevel = 1,
                    imageUrl = "peacock",
                    soundFile = "peacock_call.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Common Kingfisher",
                    commonNameKn = "ರಾಜಮೀನುಗಾರ",
                    scientificName = "Alcedo atthis",
                    category = "Bird",
                    description = "A small, brightly colored bird often seen near water bodies in Karnataka.",
                    funFact = "They can dive into water at 40km/h without getting their eyes wet!",
                    conservationStatus = "Least Concern",
                    dangerLevel = 1,
                    imageUrl = "kingfisher",
                    soundFile = "kingfisher_chirp.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Malabar Giant Squirrel",
                    commonNameKn = "ಕೆಂಪು ಅಳಿಲು",
                    scientificName = "Ratufa indica",
                    category = "Mammal",
                    description = "Known for its vibrant multi-colored fur, this large squirrel is an inhabitant of the deciduous and evergreen forests of the Western Ghats.",
                    funFact = "They can leap up to 6 meters between trees!",
                    conservationStatus = "Least Concern",
                    dangerLevel = 1,
                    imageUrl = "squirrel",
                    soundFile = "squirrel_chat.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Lion-tailed Macaque",
                    commonNameKn = "ಸಿಂಹಬಾಲದ ಮಂಗ",
                    scientificName = "Macaca silenus",
                    category = "Mammal",
                    description = "An endangered primate found only in the evergreen forests of the Western Ghats, characterized by its silver mane and lion-like tail.",
                    funFact = "They are one of the most endangered primates in the world.",
                    conservationStatus = "Endangered",
                    dangerLevel = 2,
                    imageUrl = "macaque",
                    soundFile = "macaque_bark.mp3"
                ),
                SpeciesEntity(
                    commonNameEn = "Great Indian Hornbill",
                    commonNameKn = "ದೊಡ್ಡ ಮಲಬಾರ್ ಹಾರ್ನ್ ಬಿಲ್",
                    scientificName = "Buceros bicornis",
                    category = "Bird",
                    description = "A large bird with a distinctive yellow and black casque on its bill, found in the rainforests of the Western Ghats.",
                    funFact = "The female seals herself inside a tree cavity during nesting!",
                    conservationStatus = "Vulnerable",
                    dangerLevel = 1,
                    imageUrl = "hornbill",
                    soundFile = "hornbill_call.mp3"
                ),
                // Add remaining 18 species here as needed...
            )
        }
    }
}
