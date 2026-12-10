package androsa.gaiadimension.item.tools;

import androsa.gaiadimension.GaiaDimensionMod;
import androsa.gaiadimension.registry.values.GaiaToolMaterials;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class MalachiteGuardSwordItem extends Item {

    public static final Identifier KNOCKBACK_ID = Identifier.fromNamespaceAndPath(GaiaDimensionMod.MODID, "base_knockback");

    public MalachiteGuardSwordItem(Properties props) {
        super(props.sword(GaiaToolMaterials.MALACHITE, 3, -3.0F)
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_KNOCKBACK, new AttributeModifier(KNOCKBACK_ID, 1.0F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                        .build()));
    }

    @Override
    @Deprecated
    public void appendHoverText(ItemStack stack, TooltipContext world, TooltipDisplay display, Consumer<Component> tooltips, TooltipFlag flags) {
        super.appendHoverText(stack, world, display, tooltips, flags);
        tooltips.accept(Component.translatable(getDescriptionId() + ".tooltip"));
    }

    @Override
    public boolean isCombineRepairable(ItemStack stack) {
        return false;
    }
}
