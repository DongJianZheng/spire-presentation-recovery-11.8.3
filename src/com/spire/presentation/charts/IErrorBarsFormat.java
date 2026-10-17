package com.spire.presentation.charts;

public interface IErrorBarsFormat {
   int getErrorBarvType();

   int getErrorBarSimType();

   float getPlusVal();

   void setErrorBarvType(int i);

   float getMinusVal();

   IChartGridLine getLine() throws Exception;

   void setErrorBarNoEndCap(boolean flag);

   void setErrorBarVal(float f);

   void setErrorBarSimType(int i);

   void setPlusVal(float f);

   void setMinusVal(float f);

   boolean getErrorBarNoEndCap();

   float getErrorBarVal();
}
