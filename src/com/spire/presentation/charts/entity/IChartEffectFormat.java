package com.spire.presentation.charts.entity;

import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;

public interface IChartEffectFormat {
   FormatThreeD getEffect3D();

   FillFormat getFill();

   void dispose();

   Object getParent();

   IChartGridLine getLine();

   EffectDag getEffect();
}
