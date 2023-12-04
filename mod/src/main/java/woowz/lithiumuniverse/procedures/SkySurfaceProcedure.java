package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import org.joml.Matrix4f;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

public class SkySurfaceProcedure {
	public static void execute(LevelAccessor world, PoseStack pose) {
		if (pose == null)
			return;
		double dwd = 0;
		double stars = 0;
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
		RenderSkyDefaultProcedure.execute(world, pose);
		RenderSkyDefaultStarsProcedure.execute(world, pose);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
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
