package com.spire.presentation.charts;

public enum TreeMapLabelOption {
   none,
   banner,
   overlapping;

   static {
      TreeMapLabelOption[] atreemaplabeloption = new TreeMapLabelOption[3];
      boolean flag = true;
      atreemaplabeloption[0] = none;
      atreemaplabeloption[1] = banner;
      atreemaplabeloption[2] = overlapping;
   }
}
