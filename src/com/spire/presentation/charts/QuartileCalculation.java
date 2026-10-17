package com.spire.presentation.charts;

public enum QuartileCalculation {
   InclusiveMedian,
   ExclusiveMedian;

   static {
      QuartileCalculation[] aquartilecalculation = new QuartileCalculation[2];
      boolean flag = true;
      aquartilecalculation[0] = InclusiveMedian;
      aquartilecalculation[1] = ExclusiveMedian;
   }
}
