package com.spire.presentation;

import com.spire.presentation.collections.ColumnCollection;
import com.spire.presentation.collections.TableRowCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.GraphicalNodeLocking;
import com.spire.presentation.packages.sprmqja;
import java.awt.Color;

public interface ITable extends IShape {
   TableStylePreset getStylePreset();

   boolean getVerticalBanding();

   @Override
   void setHeight(float f);

   @Override
   ActiveSlide getParent();

   @Override
   void setWidth(float f);

   @Override
   FillFormat getFill();

   @Override
   void dispose();

   void setFirstRow(boolean flag);

   boolean getFirstCol();

   void setVerticalBanding(boolean flag);

   @Override
   FormatThreeD getThreeD();

   ColumnCollection getColumnsList();

   @Override
   float getLeft();

   @Override
   TagCollection getTagsList();

   @Override
   int getZOrderPosition();

   @Override
   float getHeight();

   void mergeCells(Cell cell, Cell cell1, boolean flag) throws DocumentEditException;

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   boolean getHorizontalBanding();

   @Override
   boolean isHidden();

   @Override
   void setAlternativeText(String s);

   void setStylePreset(TableStylePreset tablestylepreset);

   @Override
   void removePlaceholder();

   void distributeColumns(int i, int j) throws Exception;

   @Override
   String getName();

   @Override
   ClickHyperlink getMouseOver();

   boolean getLastRow();

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   @Override
   void setName(String s);

   @Override
   float getTop();

   @Override
   PlaceholderEx getPlaceholder();

   void setRightToLeft(boolean flag);

   @Override
   void setFrame(GraphicFrame graphicframe);

   @Override
   float getRotation();

   GraphicalNodeLocking getShapeLocking();

   void spr_u2018__u2018_/* $VF was: spr‘‘ */(TableBorderType tablebordertype, double d0, sprmqja sprmqja);

   boolean getRightToLeft();

   @Override
   void isHidden(boolean flag);

   void spr_u252C__u2026_/* $VF was: spr┬… */(boolean flag);

   @Override
   EffectDag getEffectDag();

   @Override
   ActiveSlide getSlide();

   @Override
   void setRotation(float f);

   boolean getFirstRow();

   void setLastCol(boolean flag);

   @Override
   Presentation getPresentation();

   @Override
   ClickHyperlink getClick();

   @Override
   String getAlternativeText();

   void setLastRow(boolean flag);

   void setHorizontalBanding(boolean flag);

   @Override
   void setTop(double d0);

   @Override
   boolean isPlaceholder();

   void setTableBorder(TableBorderType tablebordertype, double d0, Color color);

   boolean getLastCol();

   @Override
   void setLeft(double d0);

   Cell get(int i, int j);

   @Override
   TextLineFormat getLine();

   @Override
   float getWidth();

   TableRowCollection getTableRows();

   @Override
   GraphicFrame getFrame();

   @Override
   void setZOrderPosition(int i);

   void distributeRows(int i, int j) throws Exception;
}
