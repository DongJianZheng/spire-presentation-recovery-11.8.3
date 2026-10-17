package com.spire.presentation.charts;

public enum AxisType {
   Auto,
   TextAxis,
   DateAxis;

   static {
      AxisType[] aaxistype = new AxisType[3];
      boolean flag = true;
      aaxistype[0] = Auto;
      aaxistype[1] = TextAxis;
      aaxistype[2] = DateAxis;
   }
}
