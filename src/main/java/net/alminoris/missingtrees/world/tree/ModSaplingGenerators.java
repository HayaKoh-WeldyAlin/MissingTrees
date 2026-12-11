package net.alminoris.missingtrees.world.tree;

import net.alminoris.missingtrees.world.ModConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;

import java.util.Arrays;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Optional;

import static net.alminoris.missingtrees.util.helper.ModBlockSetsHelper.WOOD_NAMES;

public class ModSaplingGenerators
{
    public static final Dictionary<String, RegistryKey<ConfiguredFeature<?, ?>>> keys = new Hashtable<>()
    {{
        put("apple", ModConfiguredFeatures.APPLE_KEY);
        put("scots_pine", TreeConfiguredFeatures.PINE);
        put("swamp_oak", TreeConfiguredFeatures.SWAMP_OAK);
    }};

    public static final Dictionary<String, RegistryKey<ConfiguredFeature<?, ?>>> megaKeys = new Hashtable<>() {{
        put("scots_pine", TreeConfiguredFeatures.MEGA_PINE);
    }};
    
    public static final Dictionary<String, SaplingGenerator> saplingGenerators = new Hashtable<>()
    {{
        for(String name : Arrays.stream(WOOD_NAMES).filter(name -> !name.equals("azalea")).toArray(String[]::new))
        {
            put(name, new SaplingGenerator(
                    name,
                    0f,
                    Optional.ofNullable(megaKeys.get(name)),
                    Optional.empty(),
                    Optional.ofNullable(keys.get(name)),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty()
            ));
        }
    }};
}
