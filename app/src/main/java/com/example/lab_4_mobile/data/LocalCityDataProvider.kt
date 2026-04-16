package com.example.lab_4_mobile.data

import com.example.lab_4_mobile.R
import com.example.lab_4_mobile.model.Category
import com.example.lab_4_mobile.model.Place
import com.example.lab_4_mobile.model.PlaceIconType

object LocalCityDataProvider {
    val categories = listOf(
        Category(
            id = "coffee",
            titleRes = R.string.category_coffee,
            subtitleRes = R.string.category_coffee_desc,
            imageRes = R.drawable.paris_category_coffee
        ),
        Category(
            id = "restaurants",
            titleRes = R.string.category_restaurants,
            subtitleRes = R.string.category_restaurants_desc,
            imageRes = R.drawable.paris_rest_ambroisie
        ),
        Category(
            id = "parks",
            titleRes = R.string.category_parks,
            subtitleRes = R.string.category_parks_desc,
            imageRes = R.drawable.paris_park_luxembourg
        ),
        Category(
            id = "kids",
            titleRes = R.string.category_kids,
            subtitleRes = R.string.category_kids_desc,
            imageRes = R.drawable.paris_category_kids
        )
    )

    val places = listOf(
        Place("cafe_flore", "coffee", R.string.place_cafe_flore, R.string.place_cafe_flore_desc, R.drawable.paris_cafe_flore, PlaceIconType.COFFEE),
        Place("deux_magots", "coffee", R.string.place_deux_magots, R.string.place_deux_magots_desc, R.drawable.paris_cafe_deux_magots, PlaceIconType.COFFEE),
        Place("cafe_paix", "coffee", R.string.place_cafe_paix, R.string.place_cafe_paix_desc, R.drawable.paris_cafe_paix, PlaceIconType.COFFEE),
        Place("le_procope", "coffee", R.string.place_le_procope, R.string.place_le_procope_desc, R.drawable.paris_cafe_procope, PlaceIconType.COFFEE),
        Place("angelina", "coffee", R.string.place_angelina, R.string.place_angelina_desc, R.drawable.paris_cafe_angelina, PlaceIconType.COFFEE),

        Place("l_ambroisie", "restaurants", R.string.place_l_ambroisie, R.string.place_l_ambroisie_desc, R.drawable.paris_rest_ambroisie, PlaceIconType.RESTAURANT),
        Place("le_jules_verne", "restaurants", R.string.place_le_jules_verne, R.string.place_le_jules_verne_desc, R.drawable.paris_rest_jules_verne, PlaceIconType.RESTAURANT),
        Place("tour_dargent", "restaurants", R.string.place_tour_dargent, R.string.place_tour_dargent_desc, R.drawable.paris_rest_tour_dargent, PlaceIconType.RESTAURANT),
        Place("maxims", "restaurants", R.string.place_maxims, R.string.place_maxims_desc, R.drawable.paris_rest_maxims, PlaceIconType.RESTAURANT),
        Place("fouquets", "restaurants", R.string.place_fouquets, R.string.place_fouquets_desc, R.drawable.paris_rest_fouquets, PlaceIconType.RESTAURANT),

        Place("jardin_luxembourg", "parks", R.string.place_jardin_luxembourg, R.string.place_jardin_luxembourg_desc, R.drawable.paris_park_luxembourg, PlaceIconType.PARK),
        Place("jardin_tuileries", "parks", R.string.place_jardin_tuileries, R.string.place_jardin_tuileries_desc, R.drawable.paris_park_tuileries, PlaceIconType.PARK),
        Place("buttes_chaumont", "parks", R.string.place_buttes_chaumont, R.string.place_buttes_chaumont_desc, R.drawable.paris_park_buttes, PlaceIconType.PARK),
        Place("parc_monceau", "parks", R.string.place_parc_monceau, R.string.place_parc_monceau_desc, R.drawable.paris_park_monceau, PlaceIconType.PARK),
        Place("bois_vincennes", "parks", R.string.place_bois_vincennes, R.string.place_bois_vincennes_desc, R.drawable.paris_park_vincennes, PlaceIconType.PARK),

        Place("jardin_acclimatation", "kids", R.string.place_jardin_acclimatation, R.string.place_jardin_acclimatation_desc, R.drawable.paris_kids_acclimatation, PlaceIconType.KIDS),
        Place("cite_sciences", "kids", R.string.place_cite_sciences, R.string.place_cite_sciences_desc, R.drawable.paris_kids_sciences, PlaceIconType.KIDS),
        Place("paris_zoo", "kids", R.string.place_paris_zoo, R.string.place_paris_zoo_desc, R.drawable.paris_kids_zoo, PlaceIconType.KIDS),
        Place("aquarium_paris", "kids", R.string.place_aquarium_paris, R.string.place_aquarium_paris_desc, R.drawable.paris_kids_aquarium, PlaceIconType.KIDS),
        Place("museum_natural_history", "kids", R.string.place_museum_natural_history, R.string.place_museum_natural_history_desc, R.drawable.paris_kids_museum, PlaceIconType.KIDS)
    )
}
