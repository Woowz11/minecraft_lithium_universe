package woowz.lithiumuniverse.procedures;

import net.minecraftforge.eventbus.api.Event;

import javax.annotation.Nullable;


@Mod.EventBusSubscriber(value = {Dist.CLIENT})
public class RenderSkyProcedure {
@SubscribeEvent
public static void renderSky(RenderLevelStageEvent event) {
try {
if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_SKY) {
Minecraft minecraft = Minecraft.getInstance();
ClientLevel clientLevel = minecraft.level;
PoseStack poseStack = event.getPoseStack();
Camera camera = event.getCamera();
Entity entity = camera.getEntity();
Vec3 cameraPos = camera.getPosition();
Vec3 entityPos = entity.getPosition(minecraft.getPartialTick());
RenderSystem.depthMask(false);
RenderSystem.enableBlend();
RenderSystem.defaultBlendFunc();
RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
RenderSystem.setShaderTexture(0, new ResourceLocation("minecraft", "textures/block/grass_block_side.png"));
poseStack.pushPose();
execute(null, clientLevel,clientLevel.dimension(),poseStack);
poseStack.popPose();
RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
RenderSystem.disableBlend();
RenderSystem.enableCull();
RenderSystem.enableDepthTest();
RenderSystem.depthMask(true);
}
} catch (Exception e) {
}
}
public static void execute(
LevelAccessor world,
ResourceKey<Level> dimension,
PoseStack pose
) {
execute(null,world,dimension,pose);
}
private static void execute(
@Nullable Event event,
LevelAccessor world,
ResourceKey<Level> dimension,
PoseStack pose
) {
if(
dimension == null ||
pose == null
) return ;
double dwd = 0;double stars = 0;
if (dimension == Level.OVERWORLD
) {
SkySurfaceProcedure.execute(world,pose)
;
}if (dimension == (ResourceKey.create(Registries.DIMENSION, new ResourceLocation("lithium_universe:moon")))
) {
SkyMoonProcedure.execute(world,pose)
;
}
}
}
