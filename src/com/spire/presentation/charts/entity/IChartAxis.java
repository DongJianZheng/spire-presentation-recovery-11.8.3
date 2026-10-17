package com.spire.presentation.charts.entity;

import com.spire.presentation.AppException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.charts.AxisPositionType;
import com.spire.presentation.charts.AxisType;
import com.spire.presentation.charts.ChartBaseUnitType;
import com.spire.presentation.charts.ChartCrossesType;
import com.spire.presentation.charts.ChartDisplayUnitType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.TickLabelPositionType;
import com.spire.presentation.charts.TickMarkType;

public interface IChartAxis {
   void isBinningByCategory(boolean flag);

   void isAutoMajor(boolean flag);

   void setPosition(AxisPositionType axispositiontype);

   String getNumberFormat();

   int getLogScale();

   boolean isAutoMax();

   int getLabelsDistance();

   void setDisplayUnit(ChartDisplayUnitType chartdisplayunittype);

   void isMergeSameLabel(boolean flag);

   void hasDataSource(boolean flag);

   void setBinWidth(double d0);

   void isAutomaticTickLabelSpacing(boolean flag);

   int getNumberOfBins();

   void setChartCrossType(ChartCrossesType chartcrossestype);

   ChartDisplayUnitType getDisplayUnit();

   void isLogScale(boolean flag);

   AxisType getAxisType();

   ChartCrossesType getChartCrossType();

   void dispose();

   void setOverflowBinValue(double d0);

   TickMarkType getMinorTickMark();

   boolean isVisible();

   void setMajorTickMark(TickMarkType tickmarktype);

   void setBaseUnitScale(ChartBaseUnitType chartbaseunittype);

   void setTickMarkSpacing(int i) throws AppException;

   float getMajorUnit();

   boolean isAutomaticTickMarkSpacing();

   IChartGridLine getMajorGridTextLines();

   ITextFrameProperties getTextProperties();

   void isReversed(boolean flag);

   boolean hasDataSource();

   boolean isHasAutomaticBins();

   void setGapWidth(int i);

   TickLabelPositionType getTickLabelPosition();

   int getGapWidth();

   boolean isAutoMajor();

   float getMinorUnit();

   int getTickMarkSpacing();

   void setMinValue(float f);

   int getCrossBetweenType();

   boolean isLogScale();

   IChartGridLine getMinorGridLines();

   void isAutomaticTickMarkSpacing(boolean flag);

   void setUnderflowBinValue(double d0);

   void isVisible(boolean flag);

   AxisPositionType getPosition();

   void setMinorTickMark(TickMarkType tickmarktype);

   boolean isAutomaticTickLabelSpacing();

   boolean isCrossCategories();

   void setMajorUnit(float f);

   long getTickLabelSpacing();

   void isAutoMax(boolean flag);

   double getBinWidth();

   float getTextRotationAngle();

   void isHasAutomaticBins(boolean flag);

   boolean isBinningByCategory();

   void setNumberOfBins(int i);

   TickMarkType getMajorTickMark();

   double getOverflowBinValue();

   void setMajorUnitScale(ChartBaseUnitType chartbaseunittype);

   void setMaxValue(float f);

   void setLogScale(int i);

   ChartTextArea getTitle();

   boolean isAutoMinor();

   float getCrossAt();

   void setMinorUnit(float f);

   void hasTitle(boolean flag);

   void setMinorUnitScale(ChartBaseUnitType chartbaseunittype);

   void setLabelsDistance(int i);

   double getUnderflowBinValue();

   boolean isReversed();

   IChartEffectFormat getChartEffectFormat();

   void setCrossBetweenType(int i);

   float getMinValue();

   void setTickLabelSpacing(long i);

   ChartBaseUnitType getMajorUnitScale();

   float getMaxValue();

   void setTickLabelPosition(TickLabelPositionType ticklabelpositiontype);

   void setAxisType(AxisType axistype);

   void setCrossAt(float f);

   void isAutoMin(boolean flag);

   ChartBaseUnitType getBaseUnitScale();

   boolean isMergeSameLabel();

   void isCrossCategories(boolean flag);

   void setNumberFormat(String s);

   boolean hasTitle();

   void hasMultiLvlLbl(boolean flag);

   boolean isAutoMin();

   void setTextRotationAngle(float f);

   Object getParent();

   ChartBaseUnitType getMinorUnitScale();

   void isAutoMinor(boolean flag);

   boolean hasMultiLvlLbl();
}
