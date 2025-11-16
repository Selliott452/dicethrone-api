package com.dicethrone.api.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(
    name = "Abilities",
    description = "Used to retrieve information on Abilities"
)
@RestController
@RequestMapping("api/abilities")
class AbilityController {

    @Operation(
        summary = "Retrieve Abilities",
        description = "Retrieves a list of all Abilities"
    )
    @GetMapping("")
    fun getAbilities() : String = "Working on it"
}