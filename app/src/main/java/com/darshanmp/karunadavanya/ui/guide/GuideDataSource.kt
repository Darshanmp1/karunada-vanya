package com.darshanmp.karunadavanya.ui.guide

object GuideDataSource {

    fun getAnimals(): List<GuideAnimal> {
        return listOf(
            GuideAnimal(
                id = "elephant",
                nameEn = "Elephant",
                nameKn = "ಆನೆ",
                emoji = "🐘",
                dangerLevel = 3,
                whatToDo = listOf(
                    "Stay completely still and silent if it hasn't seen you",
                    "Slowly back away keeping a large tree between you and it",
                    "Climb a sturdy tree if one is within 3-4 steps",
                    "Run in a zigzag pattern downhill if it charges",
                    "Make loud noise with a group — elephants fear large crowds",
                    "Report immediately to Forest Dept: 1926"
                ),
                whatNotToDo = listOf(
                    "Never run uphill — elephants are faster uphill than humans",
                    "Never get between a mother and her calf",
                    "Never shine a torch directly at its eyes at night",
                    "Never throw stones or provoke it",
                    "Never approach a lone tusker — most dangerous scenario"
                ),
                didYouKnow = "Elephants can smell a human from 5 km away and remember " +
                    "faces for decades. A mock charge (ears spread wide, loud trumpet) " +
                    "is a warning. A real charge is silent and fast.",
                animalType = "ELEPHANT"
            ),
            GuideAnimal(
                id = "leopard",
                nameEn = "Leopard",
                nameKn = "ಚಿರತೆ",
                emoji = "🐆",
                dangerLevel = 3,
                whatToDo = listOf(
                    "Make yourself look bigger — raise your arms, open jacket",
                    "Maintain direct eye contact — never look away or turn back",
                    "Speak in a firm, loud, steady voice",
                    "Back away very slowly without turning your back",
                    "If attacked, fight back hard — target the eyes and nose",
                    "Travel in groups at dawn and dusk near forest edges"
                ),
                whatNotToDo = listOf(
                    "Never bend down or crouch — it triggers predator instinct",
                    "Never run — it will chase; leopards can reach 58 km/h",
                    "Never play dead — unlike bears, leopards will continue",
                    "Never corner a leopard — a cornered leopard always attacks",
                    "Never let children go near forest edges alone at night"
                ),
                didYouKnow = "Leopards are mostly active between 6 PM and 6 AM. They " +
                    "rarely attack adults in groups. Most attacks happen to lone " +
                    "individuals or children near village edges at night.",
                animalType = "LEOPARD"
            ),
            GuideAnimal(
                id = "tiger",
                nameEn = "Tiger",
                nameKn = "ಹುಲಿ",
                emoji = "🐅",
                dangerLevel = 3,
                whatToDo = listOf(
                    "Face the tiger — never turn your back",
                    "Raise arms to appear larger and speak firmly and calmly",
                    "Back away slowly toward a vehicle, building, or large tree",
                    "If in a group, stay together and move as one unit",
                    "Report any tiger near village immediately: 1926",
                    "Wear a mask on the back of your head in tiger areas (tigers prefer to attack from behind)"
                ),
                whatNotToDo = listOf(
                    "Never run — tigers instinctively chase fleeing prey",
                    "Never make sudden movements or loud screams",
                    "Never approach a tiger that appears injured or sick",
                    "Never go into forest alone between sunset and sunrise",
                    "Never leave children or livestock unattended at forest edge"
                ),
                didYouKnow = "Wearing a face mask on the back of your head has been " +
                    "shown to reduce tiger attacks significantly. Tigers stalk prey " +
                    "from behind and are less likely to attack if they think they " +
                    "are being watched.",
                animalType = "TIGER"
            ),
            GuideAnimal(
                id = "snake",
                nameEn = "Snake",
                nameKn = "ಹಾವು",
                emoji = "🐍",
                dangerLevel = 2,
                whatToDo = listOf(
                    "Stay completely still — most snakes only attack movement",
                    "Wait for it to move away on its own (usually 5-10 mins)",
                    "If bitten: keep the bitten limb BELOW heart level",
                    "Mark the bite site with pen and note the time",
                    "Remove rings, watches, tight clothing near bite area",
                    "Rush to nearest government hospital immediately",
                    "Try to note snake color/pattern for anti-venom selection",
                    "Call: 108 (Ambulance) or 1926 (Forest Dept)"
                ),
                whatNotToDo = listOf(
                    "Never cut the bite and try to suck out venom — dangerous",
                    "Never apply a tourniquet — it causes tissue death",
                    "Never apply ice, heat, or any home remedy",
                    "Never give alcohol or any medication without doctor advice",
                    "Never try to catch or kill the snake — causes more bites"
                ),
                didYouKnow = "80% of snakebite deaths happen due to delay in reaching " +
                    "hospital, not the venom itself. Karnataka's most dangerous snakes " +
                    "are the Big Four: King Cobra, Russell's Viper, Common Krait, " +
                    "and Saw-scaled Viper.",
                animalType = "SNAKE"
            ),
            GuideAnimal(
                id = "bear",
                nameEn = "Sloth Bear",
                nameKn = "ಕರಡಿ",
                emoji = "🐻",
                dangerLevel = 2,
                whatToDo = listOf(
                    "Make noise while walking in forest — clap, talk, use bells",
                    "If it stands up on hind legs, it is assessing you — stay still",
                    "Back away slowly if it hasn't charged",
                    "If attacked: PLAY DEAD — lie face down, protect neck with hands, legs spread to resist being flipped over",
                    "Stay still until bear leaves the area completely",
                    "Call: 1926 (Forest Dept) after you are safe"
                ),
                whatNotToDo = listOf(
                    "Never surprise a bear — most attacks are surprise encounters",
                    "Never run or climb a tree — bears are excellent climbers",
                    "Never get near a mother with cubs — most aggressive scenario",
                    "Never imitate or mimic bear sounds"
                ),
                didYouKnow = "Unlike tigers and leopards, sloth bears have poor eyesight. " +
                    "Most attacks near Karnataka's Nagarhole and Bandipur are due to " +
                    "accidental close encounters, not predatory behavior. Making noise " +
                    "while walking is the #1 prevention.",
                animalType = "BEAR"
            ),
            GuideAnimal(
                id = "wild_boar",
                nameEn = "Wild Boar",
                nameKn = "ಕಾಡುಹಂದಿ",
                emoji = "🐗",
                dangerLevel = 1,
                whatToDo = listOf(
                    "Climb any elevated surface immediately — wall, rock, tree",
                    "Make loud noise — wild boars are easily startled by humans",
                    "Stand behind a large tree if no elevated surface available",
                    "If knocked down, protect your legs and inner thighs (tusks target lower body)",
                    "Report crop raids to Forest Dept for compensation: 1926"
                ),
                whatNotToDo = listOf(
                    "Never corner a wild boar — it will charge without warning",
                    "Never come between a boar and its escape route",
                    "Never approach piglets — mother is always nearby",
                    "Never try to chase it off your field alone at night"
                ),
                didYouKnow = "Wild boars are responsible for the most crop damage in " +
                    "Karnataka's forest-fringe villages. The Forest Dept has a crop " +
                    "damage compensation scheme — document the damage with photos and " +
                    "report within 48 hours to claim it.",
                animalType = "WILD_BOAR"
            )
        )
    }
}
