package com.example.edufinnsu.data.repository

import com.example.edufinnsu.data.SupabaseClientInstance
import com.example.edufinnsu.data.model.User
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.filter.eq
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UsersRepository {

    private val postgrest = SupabaseClientInstance.client.postgrest

    suspend fun getUsers(): List<User> = withContext(Dispatchers.IO) {
        postgrest["users"]
            .select()
            .decodeList<User>()
    }

    suspend fun getUserById(id: String): User? = withContext(Dispatchers.IO) {
        postgrest["users"]
            .select {
                eq("id", id)  
            }
            .decodeSingleOrNull<User>()
    }
}

