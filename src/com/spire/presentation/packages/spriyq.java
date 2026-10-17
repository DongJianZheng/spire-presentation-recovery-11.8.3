package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class spriyq extends sprivq {
   public sprmrr spr_u201D_ = sprmrr.spr_u2020_;
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("OHIN");
      astring[1] = sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001bU\u0001");
      astring[2] = "l";
      astring[3] = "r";
      astring[4] = spriko.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZSM");
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u201D_ = sprmrr.spr_u3027__u253F_/* $VF was: spr〧┿ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", 4));
   }

   @Override
   public String spr_uFE34__u253B_/* $VF was: spr︴┻ */() {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("hierBranch", "http://schemas.openxmlformats.org/drawingml/2006/diagram")
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "val", "", this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */(), 4);
   }
}
