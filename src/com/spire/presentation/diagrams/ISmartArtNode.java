package com.spire.presentation.diagrams;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.drawing.FillFormat;

public interface ISmartArtNode {
   void setNodeY(int i);

   boolean isAssistant();

   int getNodeY();

   int getNodeX();

   int getLevel();

   boolean getCustomText();

   int getNodeWidth();

   void setTextFrame(ITextFrameProperties itextframeproperties);

   FillFormat getFillFormat();

   ITextFrameProperties getTextFrame();

   ClickHyperlink getClick();

   void setNodeX(int i);

   int getNodeHeight();

   void setCustomText(boolean flag);

   void isAssistant(boolean flag);

   int getPosition();

   void setFillFormat(FillFormat fillformat);

   int setPosition(int i);

   void setNodeHeight(int i);

   TextLineFormat getLine();

   void setClick(ClickHyperlink clickhyperlink);

   void setNodeWidth(int i);

   ISmartArtNodeCollection getChildNodes();

   TextLineFormat getLinkLine();
}
