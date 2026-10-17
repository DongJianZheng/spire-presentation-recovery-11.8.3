package com.spire.presentation.charts;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.IShape;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.Presentation;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.charts.entity.ChartData;
import com.spire.presentation.charts.entity.ChartDataTable;
import com.spire.presentation.charts.entity.ChartLegend;
import com.spire.presentation.charts.entity.ChartPlotArea;
import com.spire.presentation.charts.entity.ChartRotationThreeD;
import com.spire.presentation.charts.entity.ChartTextArea;
import com.spire.presentation.charts.entity.ChartWallsOrFloor;
import com.spire.presentation.charts.entity.IChartAxis;
import com.spire.presentation.collections.ChartCategoryCollection;
import com.spire.presentation.collections.ChartSeriesFormatCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.GraphicalNodeLocking;

public interface IChart extends IShape {
   void isDataProtect(boolean flag) throws Exception;

   void setOverLap(int i);

   DisplayBlanksAsType getDisplayBlanksAs();

   @Override
   GraphicFrame getFrame();

   @Override
   PlaceholderEx getPlaceholder();

   @Override
   void setFrame(GraphicFrame graphicframe);

   TextLineFormat getSeriesLine();

   @Override
   void setLeft(double d0);

   @Override
   void setMouseOver(ClickHyperlink clickhyperlink);

   @Override
   float getLeft();

   float getPlotAreaWidthOfCalculated();

   @Override
   String getAlternativeText();

   void setChartStyle(ChartStyle chartstyle);

   @Override
   FormatThreeD getThreeD();

   int getBubbleScale();

   IChartGridLine getGridLine();

   void setGapDepth(int i);

   boolean hasLegend();

   IChartAxis getPrimaryValueAxis();

   boolean hasDataTable();

   @Override
   void setName(String s);

   ChartStyle getChartStyle();

   ChartWallsOrFloor getBackWall();

   IChartAxis getSecondaryValueAxis();

   boolean getPlotVisibleCellsOnly();

   @Override
   TagCollection getTagsList();

   boolean hasTitle();

   @Override
   int getZOrderPosition();

   @Override
   float getTop();

   ChartLegend getChartLegend();

   boolean isDataProtect() throws Exception;

   EffectDag getEffect();

   @Override
   boolean isPlaceholder();

   void setPlotVisibleCellsOnly(boolean flag);

   ChartType getType();

   IChartAxis getPrimaryCategoryAxis();

   @Override
   void setAlternativeText(String s);

   ChartRotationThreeD getRotationThreeD();

   @Override
   void setRotation(float f);

   @Override
   float getRotation();

   @Override
   void isHidden(boolean flag);

   ChartWallsOrFloor getFloor();

   void setGapWidth(int i);

   @Override
   String getName();

   @Override
   void setZOrderPosition(int i);

   int getGapWidth();

   @Override
   float getHeight();

   void setType(ChartType charttype) throws Exception;

   ChartDataTable getChartDataTable();

   ChartPlotArea getPlotArea();

   void setBubbleScale(int i);

   @Override
   Presentation getPresentation();

   @Override
   ActiveSlide getSlide();

   @Override
   void setWidth(float f);

   boolean isBorderRoundedCorners();

   ChartWallsOrFloor getSideWall();

   @Override
   TextLineFormat getLine();

   @Override
   boolean isHidden();

   @Override
   ClickHyperlink getClick();

   ChartCategoryCollection getCategories() throws Exception;

   IChartAxis getSecondaryCategoryAxis();

   @Override
   EffectDag getEffectDag();

   int getOverLap();

   void setBorderRoundedCorners(boolean flag);

   void hasLegend(boolean flag);

   void setDisplayBlanksAs(DisplayBlanksAsType displayblanksastype);

   void hasTitle(boolean flag);

   ChartTextArea getChartTitle();

   @Override
   void removePlaceholder();

   void hasDataTable(boolean flag);

   @Override
   float getWidth();

   void setChartLegend(ChartLegend chartlegend);

   @Override
   FillFormat getFill();

   @Override
   void setClick(ClickHyperlink clickhyperlink);

   FormatThreeD getEffect3D();

   GraphicalNodeLocking getShapeLocking();

   ChartSeriesFormatCollection getSeries() throws Exception;

   @Override
   void dispose();

   @Override
   void setHeight(float f);

   @Override
   ClickHyperlink getMouseOver();

   ChartData getChartData() throws Exception;

   @Override
   void setTop(double d0);

   @Override
   ActiveSlide getParent();

   int getGapDepth();
}
