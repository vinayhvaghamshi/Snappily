package com.rd.veuisdk.ui;

import android.net.Uri;
import android.text.TextUtils;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;

public class casee {
    public static void This(SimpleDraweeView var0, String var1) {
        This(var0, var1, false, 150, 150);
    }

    public static void This(SimpleDraweeView var0, int var1) {
        Uri var2 = Uri.parse("res://" + var0.getContext().getPackageName() + "/" + var1);
        AbstractDraweeController var3 = Fresco.newDraweeControllerBuilder().setUri(var2).build();
        var0.setController(var3);
    }

    public static void This(SimpleDraweeView var0, String var1, boolean var2, int var3, int var4) {
        if (!TextUtils.isEmpty(var1)) {
            ResizeOptions var6 = null;
            if (!var1.endsWith(".webp") && var3 > 0 && var4 > 0) {
                var6 = new ResizeOptions(var3, var4);
            }

            ImageRequest var5;
            if (var2) {
                var5 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(var1)).setRotationOptions(RotationOptions.autoRotate()).setLocalThumbnailPreviewsEnabled(true).setImageDecodeOptions(ImageDecodeOptions.newBuilder().build()).setPostprocessor(new IterativeBoxBlurPostProcessor(5, 5)).setResizeOptions(var6).build();
            } else {
                String var7 = var1;
                if (var1.startsWith("/")) {
                    var7 = "file://" + var1;
                }

                var5 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(var7)).setRotationOptions(RotationOptions.autoRotate()).setLocalThumbnailPreviewsEnabled(true).setImageDecodeOptions(ImageDecodeOptions.newBuilder().build()).setResizeOptions(var6).build();
            }

            AbstractDraweeController var8 = ((PipelineDraweeControllerBuilder) ((PipelineDraweeControllerBuilder) ((PipelineDraweeControllerBuilder) Fresco.newDraweeControllerBuilder().setOldController(var0.getController())).setImageRequest(var5)).setAutoPlayAnimations(false)).build();
            var0.setController(var8);
        } else {
            var0.setImageURI((String) null);
        }

    }
}
