package com.dicethrone.api.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(
    name = "Cards",
    description = "Used to retrieve information on cards"
)
@RestController
@RequestMapping("api/cards")
class CardController {

    @Operation(
        summary = "Retrieve Cards",
        description = "Retrieves a list of all cards"
    )
    @GetMapping("")
    fun getCards() : String = "Working on it"
}