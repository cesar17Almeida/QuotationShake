package dadm.cealmeid.quotationshake.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dadm.cealmeid.quotationshake.data.newquotation.NewQuotationDataSource
import dadm.cealmeid.quotationshake.data.newquotation.NewQuotationDataSourceImpl
import dadm.cealmeid.quotationshake.data.newquotation.NewQuotationRepository
import dadm.cealmeid.quotationshake.data.newquotation.NewQuotationRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class NewQuotationBinderModule {

    @Binds
    abstract fun bindNewQuotationRepository(
        newQuotationRepositoryImpl: NewQuotationRepositoryImpl
    ): NewQuotationRepository

    @Binds
    abstract fun bindNewQuotationDataSource(
        newQuotationDataSourceImpl: NewQuotationDataSourceImpl
    ): NewQuotationDataSource
}
