package com.spire.presentation;

import com.spire.presentation.charts.ChartType;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.packages.sprruha;
import com.spire.presentation.packages.sprvkja;
import java.io.InputStream;
import java.util.List;

public interface IShape {
   void insertPicture(InputStream inputstream) throws Exception;

   void setHeight(float f) throws Exception;

   ActiveSlide getParent();

   TagCollection getTagsList();

   float getTop() throws Exception;

   void spr_u21C7__u00AE_/* $VF was: spr⇇® */(sprruha sprruha, String s);

   String getName();

   PlaceholderEx getPlaceholder();

   void insertSmartArt(SmartArtLayoutType smartartlayouttype) throws Exception;

   void setZOrderPosition(int i);

   void setTop(double d0) throws Exception;

   long getId();

   boolean isTextBox();

   boolean isPlaceholder();

   Presentation getPresentation();

   ActiveSlide getSlide();

   byte[] saveAsSvg() throws Exception;

   FormatThreeD getThreeD();

   ClickHyperlink getClick();

   GraphicFrame getFrame() throws Exception;

   float getRotation() throws Exception;

   void setShapeArrange(ShapeAlignmentEnum.ShapeArrange shapearrange) throws Exception;

   byte[] saveAsSvgInSlide() throws Exception;

   EffectDag getEffectDag();

   void setMouseOver(ClickHyperlink clickhyperlink);

   void dispose();

   void setFrame(GraphicFrame graphicframe);

   void insertChart(ChartType charttype) throws Exception;

   void insertTable(int i, int j) throws Exception;

   float getHeight() throws Exception;

   void addConnector(IShape ishape, IShape ishape1);

   TextLineFormat getLine();

   void setLeft(double d0);

   sprvkja spr_u322E__u20DE__u00A9_/* $VF was: spr㈮⃞© */() throws Exception;

   void setAlternativeTitle(String s);

   String getAlternativeText();

   FillFormat getFill();

   void setAlternativeText(String s);

   ClickHyperlink getMouseOver();

   void removePlaceholder();

   void setShapeAlignment(ShapeAlignmentEnum.ShapeAlignment shapealignment) throws Exception;

   void insertPicture(String s) throws Exception;

   List<CustomerData> getCustomerDataList();

   float getLeft() throws Exception;

   void setClick(ClickHyperlink clickhyperlink);

   void isHidden(boolean flag);

   int getZOrderPosition();

   void insertVideo(String s) throws Exception;

   void setWidth(float f) throws Exception;

   float getWidth() throws Exception;

   boolean isHidden();

   void setRotation(float f) throws Exception;

   String getAlternativeTitle();

   Shape getLayoutPrototype();

   void setName(String s);
}
