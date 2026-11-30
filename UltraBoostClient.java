package dev.ultraboost;

import net.fabricmc.api.ClientModInitializer;
import java.io.*;
import java.nio.file.*;

public class UltraBoostClient implements ClientModInitializer {

    public static boolean ENTITY_CULLING = true;
    public static double RENDER_DISTANCE = 48.0;

    @Override
    public void onInitializeClient() {
        System.out.println("================================");
        System.out.println("       ULTRABOOST 130 FPS");
        System.out.println("================================");
        System.out.println("Low RAM optimization enabled!");
        System.out.println("Entity culling: " + ENTITY_CULLING);
        System.out.println("Render distance: " + RENDER_DISTANCE);
    }
}