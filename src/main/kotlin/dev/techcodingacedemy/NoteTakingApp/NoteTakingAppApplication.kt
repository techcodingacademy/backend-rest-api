package dev.techcodingacedemy.NoteTakingApp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
@SpringBootApplication(
    scanBasePackages = ["dev.techcodingacedemy"]
)
class NoteTakingAppApplication

fun main(args: Array<String>) {
	runApplication<NoteTakingAppApplication>(*args)
}
