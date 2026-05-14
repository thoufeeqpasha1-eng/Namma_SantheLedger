package com.nammasanthe.ledger

import android.app.Application
import com.nammasanthe.ledger.data.database.AppDatabase
import com.nammasanthe.ledger.data.repository.LedgerRepository

class LedgerApplication : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy {
        LedgerRepository(database.customerDao(), database.transactionDao())
    }
}
