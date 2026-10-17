package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Iterator;

public class sprorl implements sprtr {
   private sprnbm spr_u201D_;
   private sprug spr_u2031_;

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprorl(this.spr_u201D_, this.spr_u2031_);
   }

   public sprorl(sprnbm sprnbm, sprug sprug) {
      this.spr_u201D_ = sprnbm;
      this.spr_u2031_ = sprug;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprorl sprorlx;
      sprorl sprorlx__local23_14 = sprorlx = (sprorl)sprhx;
      this.spr_u201D_ = sprorlx__local23_14.spr_u201D_;
      this.spr_u2031_ = sprorlx__local23_14.spr_u2031_;
   }

   @Override
   public void spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl sprxwl, sprtpl sprtpl) throws spreyl {
      Collection collection;
      if ((collection = this.spr_u2031_.spr_u2159_/* $VF was: spr⅙ */(new sprjol(this))).isEmpty()) {
         throw new spreyl(
            new StringBuilder()
               .insert(0, sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */("9.6\\\u001c\u0013\b\\"))
               .append(this.spr_u201D_)
               .append(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("&ai{&iizhk"))
               .toString()
         );
      }

      Iterator iterator = collection.iterator();

      while (iterator.hasNext()) {
         if (((sprpxl)iterator.next()).spr_u215B__u21AE_/* $VF was: spr⅛↮ */(sprtpl.spr_u00AC_/* $VF was: spr¬ */()) != null) {
            throw new spreyl(
               sprpaia.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001f\u000e\u000e\u0015\u001c\u0015\u0019\u001d\u000e\u0019Z\u000e\u001f\n\u0015\u0017\u001f\u0018")
            );
         }
      }

      this.spr_u201D_ = sprtpl.spr_u2019__u203B_/* $VF was: spr’※ */();
   }

   public static com.spire.presentation.packages.sprnbm spr_u215D__u246B_(com.spire.presentation.packages.sprorl arg0) {
      com.spire.presentation.packages.sprnbm recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
