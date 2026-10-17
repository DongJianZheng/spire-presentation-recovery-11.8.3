package com.spire.presentation.printing;

import com.spire.presentation.packages.sprbjq;
import com.spire.presentation.packages.sprljq;

public class PageSettings extends sprljq {
   public void setPaperSize(PaperSize papersize) {
      sprbjq a = new sprbjq();
      a.setWidth(papersize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      a.setHeight(papersize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      super.spr_u25CD__u252F_/* $VF was: spr◍┯ */(a);
   }

   @Override
   public boolean getLandscape() {
      return super.getLandscape();
   }

   @Override
   public void setLandscape(boolean i) {
      super.setLandscape((boolean)i);
   }
}
