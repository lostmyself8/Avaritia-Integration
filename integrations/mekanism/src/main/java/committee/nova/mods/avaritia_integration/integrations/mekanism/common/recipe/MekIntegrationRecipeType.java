package committee.nova.mods.avaritia_integration.integrations.mekanism.common.recipe;

import committee.nova.mods.avaritia_integration.integrations.mekanism.api.recipes.chemicals.ChemicalStackToItemStackRecipe;

import committee.nova.mods.avaritia_integration.integrations.mekanism.mixin.MixinMekanismRecipeType;
import mekanism.common.Mekanism;
import net.minecraft.world.item.crafting.SingleRecipeInput;

import mekanism.api.recipes.ItemStackToItemStackRecipe;
import mekanism.api.recipes.vanilla_input.SingleChemicalRecipeInput;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleChemical;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.SingleItem;
import mekanism.common.registration.impl.RecipeTypeRegistryObject;

public class MekIntegrationRecipeType {

    private MekIntegrationRecipeType() {
    }

    public static void register() {
        COLLECTING = MixinMekanismRecipeType.avaritia$register(Mekanism.rl("collector"), type -> new SingleChemical<>(type, ChemicalStackToItemStackRecipe::getInput));
        MEK_COMPRESSING = MixinMekanismRecipeType.avaritia$register(Mekanism.rl("compressor"), type -> new SingleItem<>(type, ItemStackToItemStackRecipe::getInput));
    }

    public static RecipeTypeRegistryObject<SingleChemicalRecipeInput, ChemicalStackToItemStackRecipe, SingleChemical<ChemicalStackToItemStackRecipe>> COLLECTING;
    public static RecipeTypeRegistryObject<SingleRecipeInput, ItemStackToItemStackRecipe, SingleItem<ItemStackToItemStackRecipe>> MEK_COMPRESSING;
}
