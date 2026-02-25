package org.delcom.pam_p4_ifs23033.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23033.network.plants.service.IPlantAppContainer
import org.delcom.pam_p4_ifs23033.network.plants.service.IPlantRepository
import org.delcom.pam_p4_ifs23033.network.plants.service.PlantAppContainer
import org.delcom.pam_p4_ifs23033.network.watches.service.IWatchAppContainer
import org.delcom.pam_p4_ifs23033.network.watches.service.IWatchRepository
import org.delcom.pam_p4_ifs23033.network.watches.service.WatchAppContainer

@Module
@InstallIn(SingletonComponent::class)
object PlantModule { // Namanya tetap PlantModule tidak apa-apa, atau di-rename jadi AppModule

    // ==========================================
    // INJECTION UNTUK PLANTS
    // ==========================================
    @Provides
    fun providePlantContainer(): IPlantAppContainer {
        return PlantAppContainer()
    }

    @Provides
    fun providePlantRepository(container: IPlantAppContainer): IPlantRepository {
        return container.plantRepository
    }

    // ==========================================
    // INJECTION UNTUK WATCHES (TAMBAHAN BARU)
    // ==========================================
    @Provides
    fun provideWatchContainer(): IWatchAppContainer {
        return WatchAppContainer()
    }

    @Provides
    fun provideWatchRepository(container: IWatchAppContainer): IWatchRepository {
        return container.watchRepository
    }
}