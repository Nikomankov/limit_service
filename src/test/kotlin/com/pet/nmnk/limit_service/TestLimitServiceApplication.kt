package com.pet.nmnk.limit_service

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<LimitServiceApplication>().with(TestcontainersConfiguration::class).run(*args)
}
