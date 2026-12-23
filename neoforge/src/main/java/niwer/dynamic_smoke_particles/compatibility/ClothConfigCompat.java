package niwer.dynamic_smoke_particles.compatibility;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import niwer.dynamic_smoke_particles.config.Config;
import niwer.dynamic_smoke_particles.config.PerformanceProfile;

public class ClothConfigCompat {

    private ClothConfigCompat() {}

    public static Screen getConfigScreen(Screen parent, Config config) {
        if(config == null) return null;

        final ConfigBuilder BUILDER = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal(I18n.get("gui.config.title")))
            .setSavingRunnable(() -> config.saveConfig())
        ;
        final ConfigEntryBuilder ENTRY_BUILDER = BUILDER.entryBuilder();

        /* Global Category */
        {
            final ConfigCategory GLOBAL = BUILDER.getOrCreateCategory(Component.literal(I18n.get("gui.config.category.general")));
            GLOBAL.addEntry(
                ENTRY_BUILDER.startBooleanToggle(Component.literal(I18n.get("gui.config.category.general.enabled")), config.isEnabled())
                    .setDefaultValue(true)
                    .setSaveConsumer(config::setEnabled)
                    .build()
            );

            GLOBAL.addEntry(
                ENTRY_BUILDER.startEnumSelector(Component.literal(I18n.get("gui.config.category.general.performance")), PerformanceProfile.class, config.performanceProfile())
                    .setSaveConsumer(config::setPerformanceProfile)
                    .build()
            );

            GLOBAL.addEntry(
                ENTRY_BUILDER.startIntField(Component.literal(I18n.get("gui.config.category.general.signalLifetime")), config.signalLifetime())
                    .setDefaultValue(280)
                    .setSaveConsumer(config::setSignalLifetime)
                    .build()
            );

            GLOBAL.addEntry(
                ENTRY_BUILDER.startIntField(Component.literal(I18n.get("gui.config.category.general.normalLifetime")), config.normalLifetime())
                    .setDefaultValue(80)
                    .setSaveConsumer(config::setNormalLifetime)
                    .build()
            );
        }

        return BUILDER.build();
    }
}
