package dadm.cealmeid.quotationshake.data.favourites.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.COLUMN_AUTHOR
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.COLUMN_ID
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.COLUMN_TEXT
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.TABLE_NAME

@Entity(tableName = TABLE_NAME)
data class DatabaseQuotationDto(
    @PrimaryKey
    @ColumnInfo(name = COLUMN_ID)
    val id: String,
    @ColumnInfo(name = COLUMN_TEXT)
    val text: String,
    @ColumnInfo(name = COLUMN_AUTHOR)
    val author: String
)
