package com.spire.presentation;

import com.spire.presentation.collections.ShapeAdjustCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.IImageData;
import com.spire.presentation.drawing.PictureFillFormat;

public interface IVideo extends IShape {
   @Override
   void setWidth(float f);

   @Override
   String getName();

   void setEmbedImage(IImageData iimagedata) throws DocumentEditException;

   @Override
   void setName(String s);

   @Override
   ClickHyperlink getMouseOver();

   ShapeType getShapeType();

   @Override
   TagCollection getTagsList();

   void setLinkPathLong(String s) throws Exception;

   @Override
   boolean isHidden();

   PictureFrameLockEx getShapeLocking();

   void setEmbeddedVideoData(VideoData videodata) throws DocumentEditException;

   void setPlayMode(VideoPlayMode videoplaymode) throws Exception;

   @Override
   ClickHyperlink getClick();

   @Override
   void setFrame(GraphicFrame graphicframe);

   @Override
   float getTop();

   @Override
   void dispose();

   AudioVolumeType getVolume();

   @Override
   float getLeft();

   @Override
   void isHidden(boolean flag);

   @Override
   void setHeight(float f);

   void setHideAtShowing(boolean flag);

   VideoPlayMode getPlayMode();

   boolean getPlayLoopMode();

   @Override
   ActiveSlide getParent();

   @Override
   float getHeight();

   void setFullScreenMode(boolean flag);

   @Override
   boolean isPlaceholder();

   void setRewindVideo(boolean flag);

   @Override
   ActiveSlide getSlide();

   @Override
   void setZOrderPosition(int i);

   @Override
   Presentation getPresentation();

   boolean getHideAtShowing();

   IImageData getEmbedImage();

   @Override
   float getRotation();

   @Override
   FillFormat getFill();

   @Override
   void setTop(double d0);

   void setVolume(AudioVolumeType audiovolumetype);

   @Override
   String getAlternativeText();

   @Override
   TextLineFormat getLine();

   ShapeStyleEx getShapeStyle();

   PictureFillFormat getPictureFill();

   @Override
   GraphicFrame getFrame();

   @Override
   EffectDag getEffectDag();

   void setPlayLoopMode(boolean flag);

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   ShapeAdjustCollection getAdjustments();

   @Override
   void setAlternativeText(String s);

   boolean getRewindVideo();

   @Override
   PlaceholderEx getPlaceholder();

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   VideoData getEmbeddedVideoData();

   @Override
   void setLeft(double d0);

   boolean getFullScreenMode();

   @Override
   void removePlaceholder();

   @Override
   float getWidth();

   @Override
   void setRotation(float f);

   @Override
   int getZOrderPosition();

   @Override
   FormatThreeD getThreeD();

   void setShapeType(ShapeType shapetype);

   String getLinkPathLong();
}
