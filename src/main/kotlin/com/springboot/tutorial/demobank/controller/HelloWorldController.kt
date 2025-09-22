package com.springboot.tutorial.demobank.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/hello")
class HelloWorldController {

    @GetMapping("springboot")
    fun helloworld() : String = "Hello to the Spring boot world, it is awesome"
}
