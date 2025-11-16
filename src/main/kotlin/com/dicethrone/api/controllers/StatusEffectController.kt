package com.dicethrone.api.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(
    name = "Status Effects",
    description = "Used to retrieve information on status effects"
)
@RestController
@RequestMapping("api/status-effect")
class StatusEffectController {

    @Operation(
        summary = "Retrieve Status Effects",
        description = "Retrieves a list of all status effects"
    )
    @GetMapping("")
    fun getStatusEffects() : String = "Working on it"
}