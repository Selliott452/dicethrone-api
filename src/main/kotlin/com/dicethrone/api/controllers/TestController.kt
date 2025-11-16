package com.dicethrone.api.controllers

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@Tag(name = "Test Controller", description = "IDK its used for testing what do you want")
class TestController {

    @Operation(summary = "Pongs you", description = "Returns the string pong")
    @GetMapping("api/ping")
    fun ping() : String = "pong"
}