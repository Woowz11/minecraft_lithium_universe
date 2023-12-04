package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import org.joml.Matrix4f;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.util.Mth;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Minecraft;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;

public class RenderSkyDefaultProcedure {
	public static void execute(LevelAccessor world, PoseStack pose) {
		if (pose == null)
			return;
		double dwd = 0;
		double stars = 0;
		if (LithiumUniverseModVariables.MapVariables.get(world).DestroyedWorldDefenses && 5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD > 0) {
			dwd = (5 - LithiumUniverseModVariables.MapVariables.get(world).DayAfterDWD) / 5;
			{
				int _color = (int) ((int) ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.OVERWORLD ? (int) ((new Object() {
					public int skyColor(LevelAccessor _levelAccessor) {
						int _color = 0;
						if (_levelAccessor instanceof ClientLevel _clientLevel) {
							Minecraft _minecraft = Minecraft.getInstance();
							Vec3 _skyColor = _clientLevel.getSkyColor(_minecraft.gameRenderer.getMainCamera().getPosition(), _minecraft.getPartialTick());
							_color = 255 << 24 | (int) (_skyColor.x() * 255.0D) << 16 | (int) (_skyColor.y() * 255.0D) << 8 | (int) (_skyColor.z() * 255.0D);
						}
						return _color;
					}
				}).skyColor(world)) >>> 24 : 0) << 24 | (int) (Math.floor(255 * dwd) + Math.floor(((int) ((new Object() {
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
	}
}
