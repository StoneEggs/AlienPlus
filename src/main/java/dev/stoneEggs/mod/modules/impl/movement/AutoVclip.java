package dev.stoneEggs.mod.modules.impl.movement;

import dev.stoneEggs.mod.modules.Module;
import dev.stoneEggs.mod.modules.settings.impl.EnumSetting;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.BlockPos;

public class AutoVclip extends Module {

    public AutoVclip() {
        super("AutoVclip", Category.Movement);
        setChinese("自动纵向穿墙");
    }

    final EnumSetting<Mode> mode = add(new EnumSetting<>("Mode", Mode.Jump));

    private static final int COOLDOWN_MS = 1000; // 冷却时间：1 秒
    private long lastClipTime = 0; // 上次执行时间

    public enum Mode {
        Glitch,
        Teleport,
        Jump
    }

    @Override
    public void onUpdate() {
        if (!isHeadBlocked()) return;

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastClipTime < COOLDOWN_MS) return;

        switch (mode.getValue()) {
            case Teleport -> {
                mc.player.setPosition(mc.player.getX(), mc.player.getY() + 3, mc.player.getZ());
                mc.getNetworkHandler().sendPacket(
                        new PlayerMoveC2SPacket.PositionAndOnGround(
                                mc.player.getX(),
                                mc.player.getY(),
                                mc.player.getZ(),
                                true
                        )
                );
            }

            case Jump -> {
                mc.getNetworkHandler().sendPacket(
                        new PlayerMoveC2SPacket.PositionAndOnGround(
                                mc.player.getX(), mc.player.getY() + 0.4199999868869781, mc.player.getZ(), false
                        )
                );
                mc.getNetworkHandler().sendPacket(
                        new PlayerMoveC2SPacket.PositionAndOnGround(
                                mc.player.getX(), mc.player.getY() + 0.7531999805212017, mc.player.getZ(), false
                        )
                );
                mc.player.setPosition(mc.player.getX(), mc.player.getY() + 1, mc.player.getZ());
                mc.getNetworkHandler().sendPacket(
                        new PlayerMoveC2SPacket.PositionAndOnGround(
                                mc.player.getX(), mc.player.getY(), mc.player.getZ(), true
                        )
                );
            }

            case Glitch -> {
                double posX = mc.player.getX();
                double posY = Math.round(mc.player.getY());
                double posZ = mc.player.getZ();
                boolean onGround = mc.player.isOnGround();

                mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(posX, posY, posZ, onGround));

                double halfY = 2 / 400.0;
                posY -= halfY;

                mc.player.setPosition(posX, posY, posZ);
                mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(posX, posY, posZ, onGround));

                posY -= halfY * 300.0;
                mc.player.setPosition(posX, posY, posZ);
                mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(posX, posY, posZ, onGround));
            }
        }

        lastClipTime = currentTime; // 重置冷却时间
    }

    private boolean isHeadBlocked() {
        BlockPos headPos = new BlockPos(
                (int) Math.floor(mc.player.getX()),
                (int) Math.floor(mc.player.getY() + 2),
                (int) Math.floor(mc.player.getZ())
        );
        return trapped(headPos);
    }

    private boolean trapped(BlockPos pos) {
        BlockState state = mc.world.getBlockState(pos);
        return !state.isAir() &&
                state.getCollisionShape(mc.world, pos) != null &&
                !state.getCollisionShape(mc.world, pos).isEmpty();
    }
}
