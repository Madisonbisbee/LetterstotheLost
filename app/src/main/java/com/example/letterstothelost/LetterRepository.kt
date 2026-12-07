
package com.example.letterstothelost

object LetterRepository {

    val letters = listOf(

        Letter(
            date = "February 14, 1897",
            salutation = "My dearest,",
            message = "The roses you planted outside your little shop have finally begun to bloom. I still remember how you tucked a violet into my coat before I left. I have kept it pressed between the pages of my journal ever since.",
            signature = "Forever yours, Edmund",
            recipients = listOf(
                "Clara - The Florist",
                "Evelyn - The Librarian",
                "Margaret - The Seamstress"
            ),
            correctRecipient = "Clara - The Florist",
            explanation = "Edmund never forgot Clara or the flowers she gave him."
        ),

        Letter(
            date = "March 3, 1897",
            salutation = "My old friend,",
            message = "The pocket watch has stopped again. You always insisted that time could be repaired, even when the past could not. I hope you will take another look at it when I return.",
            signature = "Yours faithfully, Arthur",
            recipients = listOf(
                "Thomas - The Baker",
                "Henry - The Watchmaker",
                "Oliver - The Painter"
            ),
            correctRecipient = "Henry - The Watchmaker",
            explanation = "Henry had repaired Arthur's treasured watch for years."
        ),

        Letter(
            date = "March 21, 1897",
            salutation = "To my darling sister,",
            message = "I finished the novel you recommended. I left it upon the third shelf beside the poetry collection. Please forgive the tear on the final page. The ending reminded me of Mother.",
            signature = "With love, Eleanor",
            recipients = listOf(
                "Margaret - The Seamstress",
                "Clara - The Florist",
                "Evelyn - The Librarian"
            ),
            correctRecipient = "Evelyn - The Librarian",
            explanation = "Evelyn and Eleanor shared their mother's love of literature."
        ),

        Letter(
            date = "April 9, 1897",
            salutation = "Dear friend,",
            message = "The scent of warm bread still reminds me of our childhood. I remember waking before sunrise to help you knead the dough, though I was never particularly good at it.",
            signature = "Warmest wishes, Henry",
            recipients = listOf(
                "Thomas - The Baker",
                "Samuel - The Gardener",
                "Arthur - The Physician"
            ),
            correctRecipient = "Thomas - The Baker",
            explanation = "Thomas and Henry grew up baking bread together."
        ),

        Letter(
            date = "May 16, 1897",
            salutation = "My beloved,",
            message = "I wore the blue dress you made for me to the spring gathering. Everyone admired the delicate stitching along the sleeves. I wished you could have been there beside me.",
            signature = "Always, Rose",
            recipients = listOf(
                "Beatrice - The Musician",
                "Margaret - The Seamstress",
                "Clara - The Florist"
            ),
            correctRecipient = "Margaret - The Seamstress",
            explanation = "Margaret had sewn the dress especially for Rose."
        ),

        Letter(
            date = "June 2, 1897",
            salutation = "Dear sir,",
            message = "Your kindness during my illness will never be forgotten. The medicine you prescribed has restored my strength, and I am finally able to walk through the gardens again.",
            signature = "With gratitude, William",
            recipients = listOf(
                "Oliver - The Painter",
                "Henry - The Watchmaker",
                "Arthur - The Physician"
            ),
            correctRecipient = "Arthur - The Physician",
            explanation = "Arthur cared for William throughout his illness."
        ),

        Letter(
            date = "July 18, 1897",
            salutation = "My sweet friend,",
            message = "I heard your melody drifting through the open windows last evening. Every note reminded me of the summer we spent together. Please play it once more before you leave Ashbourne.",
            signature = "Affectionately, Clara",
            recipients = listOf(
                "Beatrice - The Musician",
                "Evelyn - The Librarian",
                "Margaret - The Seamstress"
            ),
            correctRecipient = "Beatrice - The Musician",
            explanation = "Beatrice had composed a melody just for Clara."
        ),

        Letter(
            date = "August 27, 1897",
            salutation = "My dear companion,",
            message = "The portrait remains above the fireplace. Somehow, you captured the way she smiled better than any photograph ever could. I find comfort in looking at it each morning.",
            signature = "Sincerely, Thomas",
            recipients = listOf(
                "Samuel - The Gardener",
                "Oliver - The Painter",
                "Henry - The Watchmaker"
            ),
            correctRecipient = "Oliver - The Painter",
            explanation = "Oliver painted a portrait of someone Thomas dearly loved."
        ),

        Letter(
            date = "September 12, 1897",
            salutation = "Dear friend,",
            message = "The apple trees have survived another season. Your advice about pruning their branches proved invaluable. I have gathered the first harvest and saved a basket for you.",
            signature = "Your neighbor, Edmund",
            recipients = listOf(
                "Thomas - The Baker",
                "Arthur - The Physician",
                "Samuel - The Gardener"
            ),
            correctRecipient = "Samuel - The Gardener",
            explanation = "Samuel helped Edmund restore his family's orchard."
        ),

        Letter(
            date = "December 24, 1897",
            salutation = "To the one I never forgot,",
            message = "I have returned to Ashbourne at last. The violet remains inside my journal, though its color has faded. If the roses still bloom outside your window, perhaps there is still a place for me in your heart.",
            signature = "Forever yours, Edmund",
            recipients = listOf(
                "Clara - The Florist",
                "Rose - The Schoolteacher",
                "Eleanor - The Writer"
            ),
            correctRecipient = "Clara - The Florist",
            explanation = "After nearly a year apart, Edmund finally returned to his first love."
        )
    )
}
