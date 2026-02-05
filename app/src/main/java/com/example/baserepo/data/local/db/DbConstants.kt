package com.example.baserepo.data.local.db


object DbConstants {

    object Tables {
        const val USERS = "users"
    }

    object CommonColumns {
        const val ID = "id"
    }
    object Users {
        const val TABLE = Tables.USERS
        object Columns {
            const val ID = CommonColumns.ID
            const val NAME = "name"
            const val EMAIL = "email"
        }

        object Sql {
            const val SELECT_ALL_USERS =
                "SELECT * FROM $TABLE ORDER BY ${Columns.ID} ASC"

            const val DELETE_ALL_USERS =
                "DELETE FROM $TABLE"
        }
    }

}
