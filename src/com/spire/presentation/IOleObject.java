package com.spire.presentation;

import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.GraphicalNodeLocking;
import com.spire.presentation.drawing.PictureFillFormat;

public interface IOleObject {
   GraphicFrame getFrame();

   float getWidth();

   boolean isObjectLink();

   String getAlternativeText();

   float getHeight();

   void setProgId(String s);

   String getProgId();

   FillFormat getFill();

   void isHidden(boolean flag);

   int getZOrderPosition();

   PlaceholderEx getPlaceholder();

   PictureFillFormat getSubstituteImagePictureFillFormat();

   ClickHyperlink getClick();

   ClickHyperlink getMouseOver();

   String getObjectName();

   void setData(byte[] abyte);

   void setRotation(float f);

   float getLeft();

   void dispose();

   void setClick(ClickHyperlink clickhyperlink);

   void setHeight(float f);

   float getTop();

   Presentation getPresentation();

   boolean isIconVisible();

   Object getParent();

   TagCollection getTagsList();

   float getRotation();

   void setMouseOver(ClickHyperlink clickhyperlink);

   void setLeft(float f);

   boolean isHidden();

   void setWidth(float f);

   String getLinkShortFilePath();

   GraphicalNodeLocking getShapeLocking();

   EffectDag getEffectDag();

   boolean isTextBox();

   void isIconVisible(boolean flag);

   void setName(String s);

   ActiveSlide getSlide();

   void setZOrderPosition(int i);

   void setAlternativeText(String s);

   byte[] getData() throws Exception;

   FormatThreeD getThreeD();

   void removePlaceholder();

   void setObjectName(String s);

   void setTop(float f);

   TextLineFormat getLine();

   void setLinkFilePath(String s) throws Exception;

   String getName();

   void setFrame(GraphicFrame graphicframe);

   String getLinkFilePath();
}
