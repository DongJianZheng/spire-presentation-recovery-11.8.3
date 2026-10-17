package com.spire.presentation;

import com.spire.presentation.collections.ShapeAdjustCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public interface IAutoShape extends IShape {
   ShapeStyleEx getShapeStyle();

   @Override
   boolean isHidden();

   @Override
   float getRotation();

   @Override
   ActiveSlide getSlide();

   void setShapeType(ShapeType shapetype);

   void setUseBackgroundFill(boolean flag);

   @Override
   Presentation getPresentation();

   @Override
   void setRotation(float f);

   @Override
   String getAlternativeText();

   @Override
   void setZOrderPosition(int i);

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   @Override
   void dispose();

   @Override
   void setTop(double d0);

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   @Override
   void isHidden(boolean flag);

   FillFormat getDisplayFill();

   ArrayList<Point2D> getPoints();

   @Override
   float getTop();

   @Override
   String getName();

   ShapeType getShapeType();

   @Override
   ClickHyperlink getClick();

   boolean isContainMathEquation();

   @Override
   EffectDag getEffectDag();

   @Override
   PlaceholderEx getPlaceholder();

   @Override
   void setName(String s);

   @Override
   float getWidth();

   @Override
   TextLineFormat getLine();

   @Override
   float getLeft();

   @Override
   void setWidth(float f);

   void appendTextFrame(String s) throws DocumentEditException;

   @Override
   int getZOrderPosition();

   @Override
   float getHeight();

   @Override
   void removePlaceholder();

   ITextFrameProperties getTextFrame();

   boolean getUseBackgroundFill();

   @Override
   ClickHyperlink getMouseOver();

   @Override
   void setFrame(GraphicFrame graphicframe);

   void setRoundRadius(float f);

   @Override
   void setHeight(float f);

   @Override
   FormatThreeD getThreeD();

   @Override
   boolean isPlaceholder();

   @Override
   void setAlternativeText(String s);

   @Override
   void setLeft(double d0);

   ShapeAdjustCollection getAdjustments();

   @Override
   FillFormat getFill();

   @Override
   GraphicFrame getFrame();

   @Override
   ActiveSlide getParent();

   @Override
   TagCollection getTagsList();

   ShapeLocking getLocking();

   @Override
   boolean isTextBox();
}
