package androsa.gaiadimension.item;

import androsa.gaiadimension.GaiaDimensionMod;
import androsa.gaiadimension.block.blockentity.magnetism.MagnetInput;
import androsa.gaiadimension.block.blockentity.magnetism.MagnetOutput;
import androsa.gaiadimension.block.blockentity.magnetism.MagneticBlockEntity;
import androsa.gaiadimension.registry.registration.ModDataComponents;
import androsa.gaiadimension.registry.registration.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class TuningForkItem extends Item {
    public TuningForkItem(Properties props) {
        super(props.stacksTo(1));
    }

    @Override
    @Deprecated
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);

        if (itemStack.has(ModDataComponents.MAGNET_INPUT)) {
            builder.accept(tooltip("output_tip").withStyle(ChatFormatting.GRAY));
            builder.accept(tooltip("input_position").withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(itemStack.get(ModDataComponents.MAGNET_INPUT).toShortString()).withStyle(ChatFormatting.BLUE)));
            builder.accept(tooltip("clearing_tip").withStyle(ChatFormatting.RED));
        } else {
            builder.accept(tooltip("input_tip").withStyle(ChatFormatting.GRAY));
            builder.accept(tooltip("disconnect_tip").withStyle(ChatFormatting.RED));
        }
    }

    private MutableComponent tooltip(String key) {
        return Component.translatable(this.getDescriptionId() + "." + key);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clicked = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (player != null && player.isShiftKeyDown()) {
            if (!(level.getBlockEntity(clicked) instanceof MagneticBlockEntity magnet)) {
                if (stack.has(ModDataComponents.MAGNET_INPUT)) {
                    stack.remove(ModDataComponents.MAGNET_INPUT);
                    player.sendOverlayMessage(Component.translatable(this.getDescriptionId() + ".message.input_cleared"));
                    return InteractionResult.PASS;
                }
            } else {
                magnet.clearConnections();
                player.sendOverlayMessage(Component.translatable(this.getDescriptionId() + ".message.connections_cleared", Component.translatable(level.getBlockState(clicked).getBlock().getDescriptionId())));
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.CONSUME;
        }
        if (stack.has(ModDataComponents.MAGNET_INPUT)) {
            // We check if we can complete the connection
            BlockPos inputpos = stack.get(ModDataComponents.MAGNET_INPUT);
            BlockPos outputpos = clicked;

            // But first, do we still have a valid output?
            if (level.getBlockEntity(inputpos) instanceof MagnetOutput input) {
                //Make sure we aren't trying to double-up
                if (inputpos.equals(outputpos)) {
                    level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_FAIL.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                    this.sendMessage(player, "self_connection");
                    return InteractionResult.FAIL;
                }

                //And can we be sure the output is also valid?
                if (level.getBlockEntity(outputpos) instanceof MagnetInput output) {
                    //Ok, let's try to establish a connection
                    boolean connectIn = output.connectInput(inputpos);
                    boolean connectOut = input.connectOutput(outputpos);

                    if (connectIn && connectOut) {
                        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_USE.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        this.sendMessage(player, "success");
                        stack.remove(ModDataComponents.MAGNET_INPUT);
                        return InteractionResult.SUCCESS;
                    } else {
                        //Which one failed? If one worked, we have to disconnect it.
                        if (connectIn) {
                            GaiaDimensionMod.LOGGER.debug("Attempted to connect " + outputpos.toShortString() + ", but failed!");
                            output.disconnectInput(inputpos);
                        }
                        if (connectOut) {
                            GaiaDimensionMod.LOGGER.debug("Attempted to connect " + inputpos.toShortString() + ", but failed!");
                            input.disconnectOutput(outputpos);
                        }
                        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_FAIL.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        this.sendMessage(player, "fail");
                        stack.remove(ModDataComponents.MAGNET_INPUT);
                        return InteractionResult.FAIL;
                    }
                } else {
                    if (level.getBlockEntity(outputpos) instanceof MagnetOutput) {
                        //Special case for invalid magnetic blocks
                        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_FAIL.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                        this.sendMessage(player, "not_an_input");
                    }
                    //then just fail it. This is silent for non-magnet blocks
                    return InteractionResult.FAIL;
                }

            } else {
                //We can't establish a connection if the input isn't valid
                level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_FAIL.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                this.sendMessage(player, "invalid_input");
                stack.remove(ModDataComponents.MAGNET_INPUT);
                return InteractionResult.FAIL;
            }
        } else {
            //Check if we can take a valid input
            if (level.getBlockEntity(clicked) instanceof MagnetOutput) {
                stack.set(ModDataComponents.MAGNET_INPUT, clicked);
                if (player != null) {
                    level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.TUNING_FORK_USE.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                }
                return InteractionResult.SUCCESS;
            }

            if (level.getBlockEntity(clicked) instanceof MagnetInput) {
                //We have checked that the block can make an output. This just makes sure if it can only get an input.
                this.sendMessage(player, "not_an_output");
                return InteractionResult.FAIL;
            }
        }

        return InteractionResult.FAIL;
    }

    private void sendMessage(Player player, String key) {
        if (player != null) {
            player.sendOverlayMessage(Component.translatable(this.getDescriptionId() + ".message." + key));
        }
    }
}
