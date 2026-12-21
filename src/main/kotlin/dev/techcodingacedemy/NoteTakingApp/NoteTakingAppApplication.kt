package dev.techcodingacedemy.NoteTakingApp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NoteTakingAppApplication

fun main(args: Array<String>) {
	runApplication<NoteTakingAppApplication>(*args)
}
