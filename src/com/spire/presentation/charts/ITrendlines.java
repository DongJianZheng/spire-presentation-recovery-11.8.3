package com.spire.presentation.charts;

import com.spire.presentation.TextLineFormat;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.packages.sprkba;

public interface ITrendlines {
   TextLineFormat getLine();

   int getpolynomialTrendlineOrder();

   float getforward();

   void settype(TrendlineSimpleType trendlinesimpletype);

   EffectDag getEffect();

   String getName();

   int getperiod();

   void setdisplayRSquaredValue(boolean flag);

   boolean getdisplayEquation();

   void setintercept(float f);

   void setpolynomialTrendlineOrder(int i);

   void setbackward(float f);

   void setforward(float f);

   float getbackward();

   void setdisplayEquation(boolean flag);

   boolean getdisplayRSquaredValue();

   sprkba spr_u201D__u2026_/* $VF was: spr”… */();

   TrendlineSimpleType gettype();

   void setperiod(int i);

   float getintercept();

   void setName(String s);
}
