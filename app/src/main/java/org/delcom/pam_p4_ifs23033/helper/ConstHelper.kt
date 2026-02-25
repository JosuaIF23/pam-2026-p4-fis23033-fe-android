package org.delcom.pam_p4_ifs23033.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Plants(path = "plants"),
        PlantsAdd(path = "plants/add"),

        PlantsDetail(path = "plants/{plantId}"),
        PlantsEdit(path = "plants/{plantId}/edit"),


        // --- TAMBAHKAN INI UNTUK WATCHES ---
        Watches(path = "watches"),
        WatchesAdd(path = "watches/add"),
        WatchesDetail(path = "watches/{watchId}"),
        WatchesEdit(path = "watches/{watchId}/edit")

    }
}