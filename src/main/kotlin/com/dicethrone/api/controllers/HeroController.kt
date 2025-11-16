package com.dicethrone.api.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(
    name = "Heroes",
    description = "Used to retrieve information on Heroes"
)
@RestController
@RequestMapping("api/heroes")
class HeroController {

    @Operation(
        summary = "Retrieve Heroes",
        description = "Retrieves a list of all heroes"
    )
    @GetMapping("")
    fun getHeroes() : String = "Working on it"
}