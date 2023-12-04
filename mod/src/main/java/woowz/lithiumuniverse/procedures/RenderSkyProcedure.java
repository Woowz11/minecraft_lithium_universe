package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import org.joml.Matrix4f;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;

import javax.annotation.Nullable;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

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
				execute(null, clientLevel, clientLevel.dimension(), poseStack);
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

	public static void execute(LevelAccessor world, ResourceKey<Level> dimension, PoseStack pose) {
		execute(null, world, dimension, pose);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, ResourceKey<Level> dimension, PoseStack pose) {
		if (dimension == null || pose == null)
			return;
		double dwd = 0;
		double stars = 0;
		if (dimension == Level.OVERWORLD) {
			RenderSystem.clear(16640, Minecraft.ON_OSX);
			RenderSystem.enableBlend();
			RenderSystem.defaultBlendFunc();
			{
				int _color = (int) ((new Object() {
					public int skyColor(LevelAccessor _levelAccessor) {
						int _color = 0;
						if (_levelAccessor instanceof ClientLevel _clientLevel) {
							Minecraft _minecraft = Minecraft.getInstance();
							Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
							_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
						}
						return _color;
					}
				}).skyColor(world));
				float _red = (_color >> 16 & 255) / 255.0F;
				float _green = (_color >> 8 & 255) / 255.0F;
				float _blue = (_color & 255) / 255.0F;
				float _alpha = (_color >>> 24) / 255.0F;
				RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
			}
			if (LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses && 5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 0) {
				dwd = (5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD) / 5;
				{
					int _color = (int) ((int) ((int) ((new Object() {
						public int skyColor(LevelAccessor _levelAccessor) {
							int _color = 0;
							if (_levelAccessor instanceof ClientLevel _clientLevel) {
								Minecraft _minecraft = Minecraft.getInstance();
								Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
								_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
							}
							return _color;
						}
					}).skyColor(world)) >>> 24) << 24 | (int) (Math.floor(255 * dwd) + Math.floor(((int) ((new Object() {
						public int skyColor(LevelAccessor _levelAccessor) {
							int _color = 0;
							if (_levelAccessor instanceof ClientLevel _clientLevel) {
								Minecraft _minecraft = Minecraft.getInstance();
								Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
								_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
							}
							return _color;
						}
					}).skyColor(world)) >> 16 & 255) * (1 - dwd))) << 16 | (int) (Math.floor(5 * dwd) + Math.floor(((int) ((new Object() {
						public int skyColor(LevelAccessor _levelAccessor) {
							int _color = 0;
							if (_levelAccessor instanceof ClientLevel _clientLevel) {
								Minecraft _minecraft = Minecraft.getInstance();
								Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
								_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
							}
							return _color;
						}
					}).skyColor(world)) >> 8 & 255) * (1 - dwd))) << 8 | (int) (Math.floor(225 * dwd) + Math.floor(((int) ((new Object() {
						public int skyColor(LevelAccessor _levelAccessor) {
							int _color = 0;
							if (_levelAccessor instanceof ClientLevel _clientLevel) {
								Minecraft _minecraft = Minecraft.getInstance();
								Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
								_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
							}
							return _color;
						}
					}).skyColor(world)) & 255) * (1 - dwd))));
					float _red = (_color >> 16 & 255) / 255.0F;
					float _green = (_color >> 8 & 255) / 255.0F;
					float _blue = (_color & 255) / 255.0F;
					float _alpha = (_color >>> 24) / 255.0F;
					RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
				}
			}
			{
				RenderSystem.setShader(GameRenderer::getPositionShader);
				BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
				_bufferBuilder.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION);
				pose.popPose();
				pose.pushPose();
				Matrix4f _matrix4f = pose.last().pose();
				int _vertex = 8;
				float _f0 = 360.0F / _vertex;
				_bufferBuilder.vertex(_matrix4f, 0.0F, 16.0F, 0.0F).endVertex();
				for (int _i = 0; _i <= _vertex; ++_i) {
					_bufferBuilder.vertex(_matrix4f, 512.0F * Mth.cos(_f0 * _i * (Mth.PI / 180.F)), 16.0F, 512.0F * Mth.sin(_f0 * _i * (Mth.PI / 180.0F))).endVertex();
				}
				BufferUploader.drawWithShader(_bufferBuilder.end());
				pose.popPose();
				pose.pushPose();
			}
			{
				int _color = (int) ((new Object() {
					public int sunlightColor(LevelAccessor _levelAccessor) {
						int _color = 0;
						if (_levelAccessor instanceof ClientLevel _clientLevel) {
							float _partialTick = Minecraft.getInstance().getPartialTick();
							float[] _sunlightColor = _clientLevel.effects().getSunriseColor(_clientLevel.getTimeOfDay(_partialTick), _partialTick);
							if (_sunlightColor != null) {
								_color = (int) (_sunlightColor[3] * 255.0F) << 24 | (int) (_sunlightColor[0] * 255.0F) << 16 | (int) (_sunlightColor[1] * 255.0F) << 8 | (int) (_sunlightColor[2] * 255.0F);
							}
						}
						return _color;
					}
				}).sunlightColor(world));
				float _red = (_color >> 16 & 255) / 255.0F;
				float _green = (_color >> 8 & 255) / 255.0F;
				float _blue = (_color & 255) / 255.0F;
				float _alpha = (_color >>> 24) / 255.0F;
				RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
			}
			if (world instanceof ClientLevel _clientLevel) {
				float _partialTick = Minecraft.getInstance().getPartialTick();
				float[] _sunlightColor = _clientLevel.effects().getSunriseColor(_clientLevel.getTimeOfDay(_partialTick), _partialTick);
				if (_sunlightColor != null) {
					RenderSystem.setShader(GameRenderer::getPositionColorShader);
					BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
					_bufferBuilder.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
					float _angle = 0.0F;
					if (Mth.sin(_clientLevel.getSunAngle(_partialTick)) < 0.0F) {
						_angle = 180.0F;
					}
					pose.popPose();
					pose.pushPose();
					pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
					pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F + _angle));
					Matrix4f _matrix4f = pose.last().pose();
					_bufferBuilder.vertex(_matrix4f, 0.0F, 100.0F, 0.0F).color(255, 255, 255, (int) (_sunlightColor[3] * 255.0F)).endVertex();
					for (int _j = 0; _j <= 16; ++_j) {
						float _rad0 = _j * Mth.TWO_PI / 16.0F;
						float _sin0 = Mth.sin(_rad0);
						float _cos0 = Mth.cos(_rad0);
						_bufferBuilder.vertex(_matrix4f, _sin0 * 120.0F, _cos0 * 120.0F, -_cos0 * 40.0F * _sunlightColor[3]).color(255, 255, 255, 0).endVertex();
					}
					BufferUploader.drawWithShader(_bufferBuilder.end());
					pose.popPose();
					pose.pushPose();
				}
			}
			RenderSystem.enableBlend();
			RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
			{
				int _color = (int) (255 << 24 | 255 << 16 | 255 << 8 | 255);
				float _red = (_color >> 16 & 255) / 255.0F;
				float _green = (_color >> 8 & 255) / 255.0F;
				float _blue = (_color & 255) / 255.0F;
				float _alpha = (_color >>> 24) / 255.0F;
				RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
			}
			RenderSystem.setShaderTexture(0, new ResourceLocation(("minecraft" + ":textures/" + "environment/sun" + ".png")));
			if (world instanceof ClientLevel _clientLevel) {
				RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
				BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
				_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
				float _partialTick = Minecraft.getInstance().getPartialTick();
				pose.popPose();
				pose.pushPose();
				pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
				pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
				Matrix4f _matrix4f = pose.last().pose();
				float _size = 30.0F;
				int _alpha = 255;
				_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
				_bufferBuilder.vertex(_matrix4f, -_size, 100.0F, -_size).uv(0.0F, 0.0F).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, _size, 100.0F, -_size).uv(1.0F, 0.0F).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, _size, 100.0F, _size).uv(1.0F, 1.0F).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, -_size, 100.0F, _size).uv(0.0F, 1.0F).color(255, 255, 255, _alpha).endVertex();
				BufferUploader.drawWithShader(_bufferBuilder.end());
				pose.popPose();
				pose.pushPose();
			}
			RenderSystem.setShaderTexture(0, new ResourceLocation(("minecraft" + ":textures/" + "environment/moon_phases" + ".png")));
			if (LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses) {
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 10) {
					RenderSystem.setShaderTexture(0, new ResourceLocation(("lithium_universe" + ":textures/" + "moon_phases1" + ".png")));
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 25) {
					RenderSystem.setShaderTexture(0, new ResourceLocation(("lithium_universe" + ":textures/" + "moon_phases2" + ".png")));
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 40) {
					RenderSystem.setShaderTexture(0, new ResourceLocation(("lithium_universe" + ":textures/" + "moon_phases3" + ".png")));
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 65) {
					RenderSystem.setShaderTexture(0, new ResourceLocation(("lithium_universe" + ":textures/" + "moon_phases4" + ".png")));
				}
			}
			if (world instanceof ClientLevel _clientLevel) {
				RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
				BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
				_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
				float _partialTick = Minecraft.getInstance().getPartialTick();
				pose.popPose();
				pose.pushPose();
				pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
				pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
				Matrix4f _matrix4f = pose.last().pose();
				float _size = 20.0F;
				int _i0 = world.getMoonPhase();
				int _i1 = _i0 % 4;
				int _i2 = _i0 / 4 % 2;
				float _u0 = (_i1 + 1) / 4.0F;
				float _v0 = (_i2 + 1) / 2.0F;
				float _u1 = (_i1 + 0) / 4.0F;
				float _v1 = (_i2 + 0) / 2.0F;
				int _alpha = 255;
				_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
				_bufferBuilder.vertex(_matrix4f, -_size, -100.0F, _size).uv(_u0, _v0).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, _size, -100.0F, _size).uv(_u1, _v0).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, _size, -100.0F, -_size).uv(_u1, _v1).color(255, 255, 255, _alpha).endVertex();
				_bufferBuilder.vertex(_matrix4f, -_size, -100.0F, -_size).uv(_u0, _v1).color(255, 255, 255, _alpha).endVertex();
				BufferUploader.drawWithShader(_bufferBuilder.end());
				pose.popPose();
				pose.pushPose();
			}
			stars = 1500;
			if (LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses) {
				stars = 0;
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD < 5) {
					{
						int _color = (int) (40 << 24 | 255 << 16 | 5 << 8 | 225);
						float _red = (_color >> 16 & 255) / 255.0F;
						float _green = (_color >> 8 & 255) / 255.0F;
						float _blue = (_color & 255) / 255.0F;
						float _alpha = (_color >>> 24) / 255.0F;
						RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
					}
					if (world instanceof ClientLevel _clientLevel) {
						RenderSystem.setShader(GameRenderer::getPositionColorShader);
						BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
						_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
						float _partialTick = Minecraft.getInstance().getPartialTick();
						pose.popPose();
						pose.pushPose();
						pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
						pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
						Matrix4f _matrix4f = pose.last().pose();
						RandomSource _randomSource = RandomSource.create((long) (int) Math.round(Math.random() * 10000));
						int _amount = (int) (10000 * ((5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD) / 5));
						int _alpha = 255;
						for (int _i = 0; _i < _amount; ++_i) {
							float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
							float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
							if (0.01F < _sqr0 && _sqr0 < 1.0F) {
								float _rot0 = 1.0F / Mth.sqrt(_sqr0);
								_ox0 *= _rot0;
								_oy0 *= _rot0;
								_oz0 *= _rot0;
								float _ox1 = _ox0 * 100.0F;
								float _oy1 = _oy0 * 100.0F;
								float _oz1 = _oz0 * 100.0F;
								float _atn0 = (float) Math.atan2(_ox0, _oz0);
								float _sin0 = Mth.sin(_atn0);
								float _cos0 = Mth.cos(_atn0);
								float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
								float _sin1 = Mth.sin(_atn1);
								float _cos1 = Mth.cos(_atn1);
								float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
								float _sin2 = Mth.sin(_rdm1);
								float _cos2 = Mth.cos(_rdm1);
								for (int _j = 0; _j < 4; ++_j) {
									float _f0 = ((_j & 2) - 1) * _rdm0;
									float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
									float _f2 = _f0 * _cos2 - _f1 * _sin2;
									float _f3 = _f1 * _cos2 + _f0 * _sin2;
									float _f4 = _f2 * _sin1;
									float _f5 = _f2 * -_cos1;
									float _f6 = _f5 * _sin0 - _f3 * _cos0;
									float _f7 = _f3 * _sin0 + _f5 * _cos0;
									_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
								}
							}
						}
						BufferUploader.drawWithShader(_bufferBuilder.end());
						pose.popPose();
						pose.pushPose();
					}
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 4) {
					stars = 100;
					{
						int _color = (int) (80 << 24 | 255 << 16 | 0 << 8 | 0);
						float _red = (_color >> 16 & 255) / 255.0F;
						float _green = (_color >> 8 & 255) / 255.0F;
						float _blue = (_color & 255) / 255.0F;
						float _alpha = (_color >>> 24) / 255.0F;
						RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
					}
					if (world instanceof ClientLevel _clientLevel) {
						RenderSystem.setShader(GameRenderer::getPositionColorShader);
						BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
						_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
						float _partialTick = Minecraft.getInstance().getPartialTick();
						pose.popPose();
						pose.pushPose();
						pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
						pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
						Matrix4f _matrix4f = pose.last().pose();
						RandomSource _randomSource = RandomSource.create((long) 15162);
						int _amount = 50;
						int _alpha = 255;
						_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
						for (int _i = 0; _i < _amount; ++_i) {
							float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
							float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
							if (0.01F < _sqr0 && _sqr0 < 1.0F) {
								float _rot0 = 1.0F / Mth.sqrt(_sqr0);
								_ox0 *= _rot0;
								_oy0 *= _rot0;
								_oz0 *= _rot0;
								float _ox1 = _ox0 * 100.0F;
								float _oy1 = _oy0 * 100.0F;
								float _oz1 = _oz0 * 100.0F;
								float _atn0 = (float) Math.atan2(_ox0, _oz0);
								float _sin0 = Mth.sin(_atn0);
								float _cos0 = Mth.cos(_atn0);
								float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
								float _sin1 = Mth.sin(_atn1);
								float _cos1 = Mth.cos(_atn1);
								float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
								float _sin2 = Mth.sin(_rdm1);
								float _cos2 = Mth.cos(_rdm1);
								for (int _j = 0; _j < 4; ++_j) {
									float _f0 = ((_j & 2) - 1) * _rdm0;
									float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
									float _f2 = _f0 * _cos2 - _f1 * _sin2;
									float _f3 = _f1 * _cos2 + _f0 * _sin2;
									float _f4 = _f2 * _sin1;
									float _f5 = _f2 * -_cos1;
									float _f6 = _f5 * _sin0 - _f3 * _cos0;
									float _f7 = _f3 * _sin0 + _f5 * _cos0;
									_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
								}
							}
						}
						BufferUploader.drawWithShader(_bufferBuilder.end());
						pose.popPose();
						pose.pushPose();
					}
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 10) {
					{
						int _color = (int) (128 << 24 | 255 << 16 | 208 << 8 | 81);
						float _red = (_color >> 16 & 255) / 255.0F;
						float _green = (_color >> 8 & 255) / 255.0F;
						float _blue = (_color & 255) / 255.0F;
						float _alpha = (_color >>> 24) / 255.0F;
						RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
					}
					if (world instanceof ClientLevel _clientLevel) {
						RenderSystem.setShader(GameRenderer::getPositionColorShader);
						BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
						_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
						float _partialTick = Minecraft.getInstance().getPartialTick();
						pose.popPose();
						pose.pushPose();
						pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
						pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
						Matrix4f _matrix4f = pose.last().pose();
						RandomSource _randomSource = RandomSource.create((long) 63723);
						int _amount = 500;
						int _alpha = 255;
						_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
						for (int _i = 0; _i < _amount; ++_i) {
							float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
							float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
							if (0.01F < _sqr0 && _sqr0 < 1.0F) {
								float _rot0 = 1.0F / Mth.sqrt(_sqr0);
								_ox0 *= _rot0;
								_oy0 *= _rot0;
								_oz0 *= _rot0;
								float _ox1 = _ox0 * 100.0F;
								float _oy1 = _oy0 * 100.0F;
								float _oz1 = _oz0 * 100.0F;
								float _atn0 = (float) Math.atan2(_ox0, _oz0);
								float _sin0 = Mth.sin(_atn0);
								float _cos0 = Mth.cos(_atn0);
								float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
								float _sin1 = Mth.sin(_atn1);
								float _cos1 = Mth.cos(_atn1);
								float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
								float _sin2 = Mth.sin(_rdm1);
								float _cos2 = Mth.cos(_rdm1);
								for (int _j = 0; _j < 4; ++_j) {
									float _f0 = ((_j & 2) - 1) * _rdm0;
									float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
									float _f2 = _f0 * _cos2 - _f1 * _sin2;
									float _f3 = _f1 * _cos2 + _f0 * _sin2;
									float _f4 = _f2 * _sin1;
									float _f5 = _f2 * -_cos1;
									float _f6 = _f5 * _sin0 - _f3 * _cos0;
									float _f7 = _f3 * _sin0 + _f5 * _cos0;
									_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
								}
							}
						}
						BufferUploader.drawWithShader(_bufferBuilder.end());
						pose.popPose();
						pose.pushPose();
					}
					stars = 500;
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 21) {
					{
						int _color = (int) (80 << 24 | 79 << 16 | 213 << 8 | 255);
						float _red = (_color >> 16 & 255) / 255.0F;
						float _green = (_color >> 8 & 255) / 255.0F;
						float _blue = (_color & 255) / 255.0F;
						float _alpha = (_color >>> 24) / 255.0F;
						RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
					}
					if (world instanceof ClientLevel _clientLevel) {
						RenderSystem.setShader(GameRenderer::getPositionColorShader);
						BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
						_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
						float _partialTick = Minecraft.getInstance().getPartialTick();
						pose.popPose();
						pose.pushPose();
						pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
						pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
						Matrix4f _matrix4f = pose.last().pose();
						RandomSource _randomSource = RandomSource.create((long) 7548);
						int _amount = 500;
						int _alpha = 255;
						_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
						for (int _i = 0; _i < _amount; ++_i) {
							float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
							float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
							if (0.01F < _sqr0 && _sqr0 < 1.0F) {
								float _rot0 = 1.0F / Mth.sqrt(_sqr0);
								_ox0 *= _rot0;
								_oy0 *= _rot0;
								_oz0 *= _rot0;
								float _ox1 = _ox0 * 100.0F;
								float _oy1 = _oy0 * 100.0F;
								float _oz1 = _oz0 * 100.0F;
								float _atn0 = (float) Math.atan2(_ox0, _oz0);
								float _sin0 = Mth.sin(_atn0);
								float _cos0 = Mth.cos(_atn0);
								float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
								float _sin1 = Mth.sin(_atn1);
								float _cos1 = Mth.cos(_atn1);
								float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
								float _sin2 = Mth.sin(_rdm1);
								float _cos2 = Mth.cos(_rdm1);
								for (int _j = 0; _j < 4; ++_j) {
									float _f0 = ((_j & 2) - 1) * _rdm0;
									float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
									float _f2 = _f0 * _cos2 - _f1 * _sin2;
									float _f3 = _f1 * _cos2 + _f0 * _sin2;
									float _f4 = _f2 * _sin1;
									float _f5 = _f2 * -_cos1;
									float _f6 = _f5 * _sin0 - _f3 * _cos0;
									float _f7 = _f3 * _sin0 + _f5 * _cos0;
									_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
								}
							}
						}
						BufferUploader.drawWithShader(_bufferBuilder.end());
						pose.popPose();
						pose.pushPose();
					}
					stars = 1000;
				}
				if (LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 38) {
					{
						int _color = (int) (128 << 24 | 32 << 16 | 255 << 8 | 20);
						float _red = (_color >> 16 & 255) / 255.0F;
						float _green = (_color >> 8 & 255) / 255.0F;
						float _blue = (_color & 255) / 255.0F;
						float _alpha = (_color >>> 24) / 255.0F;
						RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
					}
					if (world instanceof ClientLevel _clientLevel) {
						RenderSystem.setShader(GameRenderer::getPositionColorShader);
						BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
						_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
						float _partialTick = Minecraft.getInstance().getPartialTick();
						pose.popPose();
						pose.pushPose();
						pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
						pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
						Matrix4f _matrix4f = pose.last().pose();
						RandomSource _randomSource = RandomSource.create((long) (int) LithiumUniverseModVariables.MapVariables.get(world).RandomSeedDay1);
						int _amount = 100;
						int _alpha = 255;
						_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
						for (int _i = 0; _i < _amount; ++_i) {
							float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
							float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
							float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
							if (0.01F < _sqr0 && _sqr0 < 1.0F) {
								float _rot0 = 1.0F / Mth.sqrt(_sqr0);
								_ox0 *= _rot0;
								_oy0 *= _rot0;
								_oz0 *= _rot0;
								float _ox1 = _ox0 * 100.0F;
								float _oy1 = _oy0 * 100.0F;
								float _oz1 = _oz0 * 100.0F;
								float _atn0 = (float) Math.atan2(_ox0, _oz0);
								float _sin0 = Mth.sin(_atn0);
								float _cos0 = Mth.cos(_atn0);
								float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
								float _sin1 = Mth.sin(_atn1);
								float _cos1 = Mth.cos(_atn1);
								float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
								float _sin2 = Mth.sin(_rdm1);
								float _cos2 = Mth.cos(_rdm1);
								for (int _j = 0; _j < 4; ++_j) {
									float _f0 = ((_j & 2) - 1) * _rdm0;
									float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
									float _f2 = _f0 * _cos2 - _f1 * _sin2;
									float _f3 = _f1 * _cos2 + _f0 * _sin2;
									float _f4 = _f2 * _sin1;
									float _f5 = _f2 * -_cos1;
									float _f6 = _f5 * _sin0 - _f3 * _cos0;
									float _f7 = _f3 * _sin0 + _f5 * _cos0;
									_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
								}
							}
						}
						BufferUploader.drawWithShader(_bufferBuilder.end());
						pose.popPose();
						pose.pushPose();
					}
				}
			}
			{
				int _color = (int) ((new Object() {
					public int starColor(LevelAccessor _levelAccessor) {
						int _color = 0;
						if (_levelAccessor instanceof ClientLevel _clientLevel) {
							int _starColor = (int) (_clientLevel.getStarBrightness(Minecraft.getInstance().getPartialTick()) * 255.0F);
							_color = _starColor << 24 | _starColor << 16 | _starColor << 8 | _starColor;
						}
						return _color;
					}
				}).starColor(world));
				float _red = (_color >> 16 & 255) / 255.0F;
				float _green = (_color >> 8 & 255) / 255.0F;
				float _blue = (_color & 255) / 255.0F;
				float _alpha = (_color >>> 24) / 255.0F;
				RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
			}
			if (world instanceof ClientLevel _clientLevel) {
				RenderSystem.setShader(GameRenderer::getPositionColorShader);
				BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
				_bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
				float _partialTick = Minecraft.getInstance().getPartialTick();
				pose.popPose();
				pose.pushPose();
				pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
				pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(_clientLevel.getTimeOfDay(_partialTick) * 360.0F));
				Matrix4f _matrix4f = pose.last().pose();
				RandomSource _randomSource = RandomSource.create((long) 10842);
				int _amount = (int) stars;
				int _alpha = 255;
				_alpha = (int) (_alpha * (1.0F - _clientLevel.getRainLevel(_partialTick)));
				for (int _i = 0; _i < _amount; ++_i) {
					float _ox0 = _randomSource.nextFloat() * 2.0F - 1.0F;
					float _oy0 = _randomSource.nextFloat() * 2.0F - 1.0F;
					float _oz0 = _randomSource.nextFloat() * 2.0F - 1.0F;
					float _rdm0 = 0.15F + _randomSource.nextFloat() * 0.1F;
					float _sqr0 = _ox0 * _ox0 + _oy0 * _oy0 + _oz0 * _oz0;
					if (0.01F < _sqr0 && _sqr0 < 1.0F) {
						float _rot0 = 1.0F / Mth.sqrt(_sqr0);
						_ox0 *= _rot0;
						_oy0 *= _rot0;
						_oz0 *= _rot0;
						float _ox1 = _ox0 * 100.0F;
						float _oy1 = _oy0 * 100.0F;
						float _oz1 = _oz0 * 100.0F;
						float _atn0 = (float) Math.atan2(_ox0, _oz0);
						float _sin0 = Mth.sin(_atn0);
						float _cos0 = Mth.cos(_atn0);
						float _atn1 = (float) Math.atan2(Mth.sqrt(_ox0 * _ox0 + _oz0 * _oz0), _oy0);
						float _sin1 = Mth.sin(_atn1);
						float _cos1 = Mth.cos(_atn1);
						float _rdm1 = (float) _randomSource.nextDouble() * Mth.PI * 2.0F;
						float _sin2 = Mth.sin(_rdm1);
						float _cos2 = Mth.cos(_rdm1);
						for (int _j = 0; _j < 4; ++_j) {
							float _f0 = ((_j & 2) - 1) * _rdm0;
							float _f1 = ((_j + 1 & 2) - 1) * _rdm0;
							float _f2 = _f0 * _cos2 - _f1 * _sin2;
							float _f3 = _f1 * _cos2 + _f0 * _sin2;
							float _f4 = _f2 * _sin1;
							float _f5 = _f2 * -_cos1;
							float _f6 = _f5 * _sin0 - _f3 * _cos0;
							float _f7 = _f3 * _sin0 + _f5 * _cos0;
							_bufferBuilder.vertex(_matrix4f, _ox1 + _f6, _oy1 + _f4, _oz1 + _f7).color(255, 255, 255, _alpha).endVertex();
						}
					}
				}
				BufferUploader.drawWithShader(_bufferBuilder.end());
				pose.popPose();
				pose.pushPose();
			}
			RenderSystem.enableBlend();
			RenderSystem.defaultBlendFunc();
			{
				int _color = (int) (255 << 24 | 0 << 16 | 0 << 8 | 0);
				float _red = (_color >> 16 & 255) / 255.0F;
				float _green = (_color >> 8 & 255) / 255.0F;
				float _blue = (_color & 255) / 255.0F;
				float _alpha = (_color >>> 24) / 255.0F;
				RenderSystem.setShaderColor(_red, _green, _blue, _alpha);
			}
			if (world instanceof ClientLevel _clientLevel) {
				Minecraft _minecraft = Minecraft.getInstance();
				boolean _renderable = true;
				_renderable = _minecraft.player.getEyePosition(_minecraft.getPartialTick()).y() - _clientLevel.getLevelData().getHorizonHeight(_clientLevel) < 0.0D;
				if (_renderable) {
					RenderSystem.setShader(GameRenderer::getPositionShader);
					BufferBuilder _bufferBuilder = Tesselator.getInstance().getBuilder();
					_bufferBuilder.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION);
					int _vertex = 8;
					double _d0 = 360.0D / _vertex;
					_bufferBuilder.vertex(0.0D, -16.0D, 0.0D).endVertex();
					for (int _i = 0; _i <= _vertex; ++_i) {
						_bufferBuilder.vertex(-512.0D * Math.cos(_d0 * _i * (Math.PI / 180.0D)), -16.0D, 512.0D * Math.sin(_d0 * _i * (Math.PI / 180.0D))).endVertex();
					}
					VertexBuffer _vertexBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
					_vertexBuffer.bind();
					_vertexBuffer.upload(_bufferBuilder.end());
					pose.popPose();
					pose.pushPose();
					pose.translate(0.0F, 12.0F, 0.0F);
					_vertexBuffer.drawWithShader(pose.last().pose(), RenderSystem.getProjectionMatrix(), RenderSystem.getShader());
					_vertexBuffer.close();
					pose.popPose();
					pose.pushPose();
				}
			}
		}
	}
}
