package com.actaks.demo

import org.springframework.data.repository.CrudRepository

interface MessageRepository : CrudRepository<Message, String>