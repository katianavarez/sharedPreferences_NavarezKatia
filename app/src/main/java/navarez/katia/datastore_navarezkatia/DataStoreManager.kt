package navarez.katia.datastore_navarezkatia

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


val Context.datastore by preferencesDataStore(name = "mis_prefs")

class DataStoreManager(private val context: Context) {

    companion object {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    }

    val isLoggedIn: Flow<Boolean> = context.datastore.data
        .map { preferencesDataStore -> preferencesDataStore[IS_LOGGED_IN] ?: false
        }

    suspend fun setLoggedIn(value: Boolean) {
        context.datastore.edit { preferences -> preferences[IS_LOGGED_IN] = value }
    }

    suspend fun logout() {
        context.datastore.edit { it.clear() }
    }
}