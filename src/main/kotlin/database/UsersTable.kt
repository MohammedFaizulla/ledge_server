package com.faizulla.database
import org.jetbrains.exposed.sql.Table

object UsersTable : Table() {
    val id  =  integer("id").autoIncrement()
    val userName = varchar("username",50)
    val email = varchar("email",100)
    val password = varchar("password",255)
    override val primaryKey = PrimaryKey(id)

}