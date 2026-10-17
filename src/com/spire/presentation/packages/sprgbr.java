package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprgbr extends sprivq {
   public int spr_u201D_ = spramr.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
   private static sprvqz spr_u2031_;

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("animLvl", "http://schemas.openxmlformats.org/drawingml/2006/diagram")
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "val", "", this.spr_u201D_, 2);
   }

   @Override
   public String spr_uFE34__u253B_/* $VF was: spr︴┻ */() {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ctr";
      astring[1] = "lvl";
      astring[2] = "none";
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u201D_ = sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", 2);
   }
}
