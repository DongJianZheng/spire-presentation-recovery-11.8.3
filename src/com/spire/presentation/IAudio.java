package com.spire.presentation;

import com.spire.presentation.collections.ShapeAdjustCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PictureFillFormat;
import java.lang.reflect.InvocationTargetException;

public interface IAudio extends IShape {
   void setTrimFromEnd(float f);

   @Override
   void setZOrderPosition(int i);

   float getTrimFromEnd();

   @Override
   ClickHyperlink getClick();

   @Override
   float getTop();

   @Override
   float getLeft();

   @Override
   FormatThreeD getThreeD();

   void setVolume(AudioVolumeType audiovolumetype);

   AudioVolumeType getVolume();

   @Override
   boolean isHidden();

   AudioCD getAudioCd();

   void spr_u2593__u2026_/* $VF was: spr▓… */(boolean flag);

   @Override
   void setHeight(float f);

   @Override
   void setWidth(float f);

   IAudioData getData();

   @Override
   TagCollection getTagsList();

   void setData(IAudioData iaudiodata) throws DocumentEditException;

   void setFileName(String s) throws Exception;

   boolean spr_u2581__u2026_/* $VF was: spr▁… */();

   @Override
   Presentation getPresentation();

   @Override
   ActiveSlide getParent();

   void setTrimFromStart(float f);

   @Override
   boolean isPlaceholder();

   @Override
   ClickHyperlink getMouseOver();

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   ShapeStyleEx getShapeStyle();

   float getTrimFromStart();

   @Override
   ActiveSlide getSlide();

   boolean isEmbedded();

   @Override
   int getZOrderPosition();

   @Override
   void setFrame(GraphicFrame graphicframe);

   AudioPlayMode getPlayMode();

   @Override
   void setAlternativeText(String s);

   @Override
   GraphicFrame getFrame();

   void isPlayInBackground(boolean flag);

   ShapeType getShapeType();

   @Override
   String getAlternativeText();

   @Override
   EffectDag getEffectDag();

   boolean isPlayInBackground();

   @Override
   float getRotation();

   boolean isLoop();

   String getFileName();

   @Override
   FillFormat getFill();

   @Override
   void setTop(double d0);

   @Override
   void dispose();

   float getFadeOutDuration();

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   @Override
   String getName();

   @Override
   float getWidth();

   void isLoop(boolean flag);

   @Override
   void removePlaceholder();

   @Override
   float getHeight();

   PictureFillFormat getPictureFill();

   void setFadeOutDuration(float f);

   void setFadeInDuration(float f);

   @Override
   PlaceholderEx getPlaceholder();

   float getFadeInDuration();

   @Override
   void setName(String s);

   PictureFrameLockEx getShapeLocking();

   @Override
   void isHidden(boolean flag);

   void setPlayMode(AudioPlayMode audioplaymode) throws InvocationTargetException, AppException, InstantiationException, IllegalAccessException;

   @Override
   void setLeft(double d0);

   @Override
   void setRotation(float f);

   ShapeAdjustCollection getAdjustments();

   @Override
   TextLineFormat getLine();

   void setShapeType(ShapeType shapetype);
}
