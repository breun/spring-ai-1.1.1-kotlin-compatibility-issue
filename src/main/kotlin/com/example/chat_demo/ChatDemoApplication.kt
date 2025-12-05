package com.example.chat_demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ChatDemoApplication

fun main(args: Array<String>) {
	runApplication<ChatDemoApplication>(*args)
}
