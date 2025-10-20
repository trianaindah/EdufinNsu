package com.example.edufinnsu.data


// Ganti impor lama (GoTrue) dengan Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage

object SupabaseClientInstance {
    val client by lazy {
        createSupabaseClient(
            supabaseUrl = "https://<YOUR_PROJECT_REF>.supabase.co",
            supabaseKey = "YOUR_ANON_KEY"
        ) {
            // ... Install fitur Supabase yang dibutuhkan
            install(Auth)     // KOREKSI DI SINI: Gunakan Auth, bukan GoTrue
            install(Postgrest)
            install(Storage)
            install(Realtime)
        }
    }
}
