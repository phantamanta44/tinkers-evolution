package xyz.phanta.tconevo.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.entity.EntityMagicMissile;

@SuppressWarnings("NotNullFieldNotInitialized")
public class SPacketMagicMissileExplosion implements IMessage {

    private static final SoundCategory[] SOUND_CATEGORIES = SoundCategory.values();

    private double x, y, z;
    private byte r, g, b;
    private SoundCategory soundCategory;

    public SPacketMagicMissileExplosion(final double x, final double y, final double z,
                                        final byte r, final byte g, final byte b,
                                        final SoundCategory soundCategory) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.r = r;
        this.g = g;
        this.b = b;
        this.soundCategory = soundCategory;
    }

    public SPacketMagicMissileExplosion() {}

    @Override
    public void toBytes(final ByteBuf buf) {
        buf.writeDouble(x).writeDouble(y).writeDouble(z)
                .writeByte(r).writeByte(g).writeByte(b)
                .writeByte(soundCategory.ordinal());
    }

    @Override
    public void fromBytes(final ByteBuf buf) {
        x = buf.readDouble();
        y = buf.readDouble();
        z = buf.readDouble();
        r = buf.readByte();
        g = buf.readByte();
        b = buf.readByte();
        soundCategory = SOUND_CATEGORIES[buf.readByte() % SOUND_CATEGORIES.length];
    }

    public static class Handler implements IMessageHandler<SPacketMagicMissileExplosion, IMessage> {
        @Nullable
        @Override
        public IMessage onMessage(final SPacketMagicMissileExplosion message, final MessageContext ctx) {
            final Minecraft mc = Minecraft.getMinecraft();
            //noinspection Convert2Lambda
            mc.addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    if (mc.world != null) {
                        EntityMagicMissile.playHitEffect(mc.world,
                                message.x, message.y, message.z,
                                Byte.toUnsignedInt(message.r) / 255F,
                                Byte.toUnsignedInt(message.g) / 255F,
                                Byte.toUnsignedInt(message.b) / 255F,
                                message.soundCategory);
                    }
                }
            });
            return null;
        }
    }

}
