package com.spire.presentation;

import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.drawing.FormatThreeD;
import java.awt.Color;
import java.awt.geom.Point2D;

public interface ITextFrameProperties {
   boolean isCentered();

   Object getParent();

   Presentation getPresentation() throws Exception;

   boolean getRightToLeftColumns();

   ParagraphCollection getParagraphs();

   void isCentered(boolean flag);

   TextStyle getTextStyle();

   void setRightToLeftColumns(boolean flag);

   double getMarginLeft();

   void setMarginBottom(double d0) throws AppException;

   void setVerticalTextType(VerticalTextType verticaltexttype);

   float getRotationAngle();

   void setText(String s) throws DocumentEditException;

   void setAnchoringType(TextAnchorType textanchortype);

   void dispose();

   void setTextShapeType(TextShapeType textshapetype);

   void setMarginTop(double d0) throws AppException;

   void setColumnCount(int i);

   Point2D getTextLocation();

   TextAnchorType getAnchoringType();

   ActiveSlide getSlide() throws Exception;

   void highLightText(String s, Color color, TextHighLightingOptions texthighlightingoptions);

   double getMarginRight();

   float getMaxWidth();

   double getMarginTop();

   PortionEx getTextRange();

   void setAutofitType(TextAutofitType textautofittype);

   FormatThreeD getTextThreeD();

   String getText();

   Point2D getStartLocationAtMaxWidth();

   int getColumnCount();

   void setWordWrap(boolean flag);

   void setMarginLeft(double d0) throws AppException;

   double getMarginBottom();

   TextShapeType getTextShapeType();

   TextAutofitType getAutofitType();

   boolean getWordWrap();

   TextParagraphProperties[] getTextStyleCache() throws Exception;

   void setMarginRight(double d0) throws AppException;

   void setRotationAngle(float f);

   VerticalTextType getVerticalTextType() throws Exception;
}
