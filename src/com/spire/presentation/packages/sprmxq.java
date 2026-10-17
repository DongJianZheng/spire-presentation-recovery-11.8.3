package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprmxq extends sprivq {
   public int spr_u201D_;
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "norm";
      astring[1] = "rev";
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public String spr_uFE34__u253B_/* $VF was: spr︴┻ */() {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_);
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("dir", "http://schemas.openxmlformats.org/drawingml/2006/diagram")
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "val", "", this.spr_u201D_, 0);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u201D_ = sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", 0);
   }
}
