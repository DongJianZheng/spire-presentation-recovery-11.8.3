package com.spire.presentation;

import com.spire.presentation.collections.ShapeAdjustCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PictureFillFormat;

public interface IEmbedImage extends IShape {
   PictureFillFormat getPictureFill();

   @Override
   void setZOrderPosition(int i);

   ShapeStyleEx getShapeStyle();

   @Override
   Presentation getPresentation();

   @Override
   String getName();

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   @Override
   float getWidth();

   @Override
   FormatThreeD getThreeD();

   @Override
   void setFrame(GraphicFrame graphicframe);

   @Override
   ClickHyperlink getClick();

   @Override
   void isHidden(boolean flag);

   ShapeAdjustCollection getAdjustments();

   ShapeType getShapeType();

   @Override
   TextLineFormat getLine();

   @Override
   float getHeight();

   @Override
   float getLeft();

   @Override
   String getAlternativeText();

   @Override
   ActiveSlide getSlide();

   void setShapeType(ShapeType shapetype);

   @Override
   void setLeft(double d0);

   @Override
   boolean isHidden();

   @Override
   boolean isPlaceholder();

   @Override
   PlaceholderEx getPlaceholder();

   @Override
   int getZOrderPosition();

   @Override
   void setHeight(float f);

   @Override
   GraphicFrame getFrame();

   @Override
   FillFormat getFill();

   @Override
   float getRotation();

   @Override
   EffectDag getEffectDag();

   @Override
   TagCollection getTagsList();

   @Override
   void removePlaceholder();

   @Override
   void dispose();

   @Override
   ClickHyperlink getMouseOver();

   @Override
   ActiveSlide getParent();

   @Override
   void setAlternativeText(String s);

   @Override
   float getTop();

   @Override
   void setName(String s);

   @Override
   void setWidth(float f);

   PictureFrameLockEx getShapeLocking();

   @Override
   void setTop(double d0);

   @Override
   void setRotation(float f);
}
