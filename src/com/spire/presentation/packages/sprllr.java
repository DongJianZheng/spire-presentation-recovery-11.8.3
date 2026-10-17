package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprllr extends sprbgr {
   public static final String spr_u2026_ = "http://schemas.microsoft.com/office/drawing/2008/diagram";
   private String spr_u203C_;
   public static String spr_u2031_ = "ext";

   public sprllr() {
      this.spr_u201D_ = "ext";
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u203C_ != null) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("uri", this.spr_u203C_);
      }

      Iterator a;
      Iterator iterator1 = a = super.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         sprbgr sprbgr = (sprbgr)a.next();
         sprhfr ax = (sprhfr)sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().createElement("dsp", sprbgr.spr_u201D_, "http://schemas.microsoft.com/office/drawing/2008/diagram");
         iterator1 = a;
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
         ax.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprbgr.spr_u25A9__u253B_/* $VF was: spr▩┻ */(ax);
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws sprpvaa {
      if (sprhfr.spr_u3027__u2122_/* $VF was: spr〧™ */("uri")) {
         this.spr_u203C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("uri");
      }

      super.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }
}
