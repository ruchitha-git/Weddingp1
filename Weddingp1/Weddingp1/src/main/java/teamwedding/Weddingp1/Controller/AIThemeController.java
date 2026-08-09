package teamwedding.Weddingp1.Controller;



import teamwedding.Weddingp1.DTO.AIThemeRequest;
import teamwedding.Weddingp1.DTO.AIThemeResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai-theme")
@CrossOrigin(origins = "http://localhost:3000")
public class AIThemeController {

    @PostMapping("/generate")
    public AIThemeResponse generateTheme(
            @RequestBody AIThemeRequest request
    ) {

        String theme =
                request.getTheme()
                        .trim()
                        .toLowerCase();

        AIThemeResponse response =
                new AIThemeResponse();

        response.setName(
                request.getTheme()
        );

        // =================================
        // ROYAL RAJASTHANI
        // =================================

        if (theme.contains("rajasthani")) {

            response.setCategory(
                    "Royal Traditional"
            );

            response.setDescription(
                    "A magnificent Rajasthani royal wedding inspired by historic palaces, traditional culture and vibrant royal celebrations."
            );

            response.setColorPalette(
                    "Royal Red, Maroon, Golden, Orange and Deep Blue"
            );

            response.setDecorations(
                    "Palace-style mandap, traditional jharokhas, colorful bandhani fabrics, royal umbrellas and antique décor."
            );

            response.setFlowers(
                    "Marigold, Roses, Jasmine and Orchids"
            );

            response.setLighting(
                    "Golden lanterns, traditional diyas, chandeliers and warm palace lighting."
            );

            response.setVenue(
                    "Heritage Palace, Fort or Luxury Royal Resort"
            );

            response.setDress(
                    "Royal Rajasthani Lehenga, Sherwani, Traditional Jewelry and Colorful Turban"
            );

            response.setImageUrl(
                    "https://images.unsplash.com/photo-1519225421980-715cb0215aed"
            );
        }

        // =================================
        // BEACH
        // =================================

        else if (theme.contains("beach")) {

            response.setCategory(
                    "Destination Wedding"
            );

            response.setDescription(
                    "A romantic beach wedding designed around the ocean, soft sand, tropical flowers and a peaceful sunset atmosphere."
            );

            response.setColorPalette(
                    "Ocean Blue, White, Coral, Sand and Pastel Pink"
            );

            response.setDecorations(
                    "Floral arch, wooden seating, seashell décor, tropical leaves and beach-inspired mandap."
            );

            response.setFlowers(
                    "Orchids, Frangipani, Roses and Tropical Flowers"
            );

            response.setLighting(
                    "Fairy lights, candles, lanterns and sunset lighting."
            );

            response.setVenue(
                    "Private Beach, Beach Resort or Oceanfront Venue"
            );

            response.setDress(
                    "Lightweight Wedding Dress, Pastel Lehenga and Casual Linen Sherwani"
            );

            response.setImageUrl(
                    "https://images.unsplash.com/photo-1519741497674-611481863552"
            );
        }

        // =================================
        // JAPANESE
        // =================================

        else if (
                theme.contains("japanese")
                        ||
                        theme.contains("cherry")
        ) {

            response.setCategory(
                    "Japanese Garden"
            );

            response.setDescription(
                    "A peaceful Japanese-inspired wedding surrounded by cherry blossoms, elegant minimalism and traditional cultural elements."
            );

            response.setColorPalette(
                    "Soft Pink, White, Red, Green and Natural Wood"
            );

            response.setDecorations(
                    "Cherry blossom arches, Japanese lanterns, bamboo elements and minimalist floral arrangements."
            );

            response.setFlowers(
                    "Cherry Blossoms, Peonies and White Orchids"
            );

            response.setLighting(
                    "Japanese paper lanterns, candles and soft ambient lighting."
            );

            response.setVenue(
                    "Japanese Garden, Luxury Resort or Zen-inspired Venue"
            );

            response.setDress(
                    "Traditional Kimono-inspired Wedding Outfit with Modern Bridal Styling"
            );

            response.setImageUrl(
                    "https://images.unsplash.com/photo-1522673607200-164d1b6ce486"
            );
        }

        // =================================
        // DEFAULT CUSTOM THEME
        // =================================

        else {

            response.setCategory(
                    "AI Personalized Wedding Theme"
            );

            response.setDescription(
                    "A personalized wedding concept created specifically around your requested theme, combining unique decorations, colors, flowers and venue styling."
            );

            response.setColorPalette(
                    "Colors selected according to the requested theme"
            );

            response.setDecorations(
                    "Customized decorations designed around "
                            + request.getTheme()
            );

            response.setFlowers(
                    "Flowers selected to complement the "
                            + request.getTheme()
                            + " concept"
            );

            response.setLighting(
                    "Creative lighting designed to match the atmosphere of "
                            + request.getTheme()
            );

            response.setVenue(
                    "A venue specially styled for "
                            + request.getTheme()
            );

            response.setDress(
                    "Wedding outfits customized according to the "
                            + request.getTheme()
            );

            response.setImageUrl(
                    "https://images.unsplash.com/photo-1519225421980-715cb0215aed"
            );
        }

        return response;
    }
}