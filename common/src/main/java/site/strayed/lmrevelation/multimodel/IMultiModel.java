package site.strayed.lmrevelation.multimodel;

import net.minecraft.util.math.MathHelper;
import site.strayed.lmrevelation.maidmodels.IModelCaps;
import site.strayed.lmrevelation.multimodel.layer.MMMatrixStack;
import site.strayed.lmrevelation.multimodel.layer.MMRenderContext;

public interface IMultiModel {
    void setupTransform(IModelCaps caps, MMMatrixStack matrices, float animationProgress, float bodyYaw, float tickDelta);

    void animateModel(IModelCaps caps, float limbAngle, float limbDistance, float tickDelta);

    void setAngles(IModelCaps caps, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch);

    void render(MMRenderContext context);

    void adjustHandItem(MMMatrixStack matrices, boolean isLeft);

    int getTextureWidth();
    int getTextureHeight();

    float getInnerArmorSize();
    float getOuterArmorSize();

    float getWidth();
    float getHeight();

    float getEyeHeight();

    float getYOffset();

    float getMountedYOffset();

    float getLeashOffset();

    void showAllParts();

    /**
     * @param parts 3: head, 2: body, 1: legs, 0: feet
     * @param index 0: inner, 1: outer
     */
    int showArmorParts(int parts, int index);

    void renderItems(IModelCaps pEntityCaps);

    void renderFirstPersonHand(IModelCaps pEntityCaps);

    static float sin(float value) { return MathHelper.sin(value); }
    static float cos(float value) { return MathHelper.cos(value); }
    static float sqrt(float value) { return MathHelper.sqrt(value); }
    static float floor(float value) { return MathHelper.floor(value); }
    static float ceil(float value) { return MathHelper.ceil(value); }
    static float abs(float value) { return Math.abs(value); }
    static float clamp(float value, float min, float max) { return Math.max(min, Math.min(max, value)); }
    static float lerp(float delta, float start, float end) { return start + (end - start) * delta; }
}
