package net.alminoris.missingtrees.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

import static net.alminoris.missingtrees.util.helper.ModBlockSetsHelper.*;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider
{
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture)
    {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup)
    {
        for (String name : WOOD_NAMES)
        {
            if (!name.equals("azalea"))
            {
                getOrCreateTagBuilder(ItemTags.SAPLINGS)
                        .add(WOODEN_SAPLINGS.get(name).asItem());
            }

            getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                    .add(LOGS.get(name).asItem())
                    .add(STRIPPED_LOGS.get(name).asItem())
                    .add(WOODS.get(name).asItem())
                    .add(STRIPPED_WOODS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.PLANKS)
                    .add(WOODEN_PLANKS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_FENCES)
                    .add(WOODEN_FENCES.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_SLABS)
                    .add(WOODEN_SLABS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_STAIRS)
                    .add(WOODEN_STAIRS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_BUTTONS)
                    .add(WOODEN_BUTTONS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_PRESSURE_PLATES)
                    .add(WOODEN_PRESSURE_PLATES.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_TRAPDOORS)
                    .add(WOODEN_TRAPDOORS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.WOODEN_DOORS)
                    .add(WOODEN_DOORS.get(name).asItem());

            getOrCreateTagBuilder(ItemTags.HANGING_SIGNS)
                    .add(WOODEN_HANGING_SIGN_ITEMS.get(name));

            getOrCreateTagBuilder(ItemTags.SIGNS)
                    .add(WOODEN_SIGN_ITEMS.get(name));
        }
    }
}
