package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages entity data that needs to persist across world sessions.
 * Replaces the static collections from the original mod.
 */
public class EntityDataManager {

    private static final List<Object> activeEntityData = new ArrayList<>();

    public static void registerEntity(Object data) {
        activeEntityData.add(data);
    }

    public static void unregisterEntity(Object data) {
        activeEntityData.remove(data);
    }

    public static void onWorldClosed() {
        activeEntityData.clear();
    }

    public static List<Object> getActiveEntities() {
        return activeEntityData;
    }
}
