package woowz.lithiumuniverse.procedures;

import woowz.lithiumuniverse.network.LithiumUniverseModVariables;

import org.joml.Matrix4f;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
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
import com.mojang.blaze3d.platform.GlStateManager;

public class RenderSkyDefaultStarsProcedure {
	public static void execute(LevelAccessor world, PoseStack pose) {
		if (pose == null)
			return;
		double dwd = 0;
		double stars = 0;
		RenderSystem.enableBlend();
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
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
	}
}
