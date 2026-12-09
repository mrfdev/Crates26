package com.hazebyte.crate.cratereloaded.util.item;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import java.util.UUID;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;

/** Created by wixu on 6/22/17. */
public class HeadTexture {

    private static final String TEXTURES_PROPERTY = "textures";

    public static SkullMeta applyToMeta(@NonNull SkullMeta meta, @NonNull String base64) {
        PlayerProfile profile = Bukkit.createProfileExact(UUID.randomUUID(), null);
        profile.setProperty(new ProfileProperty(TEXTURES_PROPERTY, base64));
        meta.setPlayerProfile(profile);
        return meta;
    }

    public static String fromMeta(SkullMeta meta) {
        if (meta == null) {
            throw new IllegalArgumentException("Meta cannot be null!");
        }
        PlayerProfile profile = meta.getPlayerProfile();
        if (profile == null) {
            return null;
        }

        return profile.getProperties().stream()
                .filter(property -> TEXTURES_PROPERTY.equals(property.getName()))
                .map(ProfileProperty::getValue)
                .findFirst()
                .orElse(null);
    }
}
