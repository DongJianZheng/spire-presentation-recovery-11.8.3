package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Iterator;

public class sprisd implements sprmn {
   private spruhe spr_u201D_;
   private spro spr_u2031_;

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprisd(this.spr_u201D_, this.spr_u2031_);
   }

   @Override
   public void spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud sprcud, sprcyd sprcyd) throws sprrrd {
      Collection collection;
      if ((collection = this.spr_u2031_.spr_u2019_/* $VF was: spr’ */(new sprnrd(this))).isEmpty()) {
         throw new sprrrd(
            new StringBuilder()
               .insert(0, sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("v$yVS\u0019GV"))
               .append(this.spr_u201D_)
               .append(sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|\ffCt\fg\rv"))
               .toString()
         );
      }

      Iterator iterator = collection.iterator();

      while (iterator.hasNext()) {
         if (((spreud)iterator.next()).spr_u215B__u21AE_/* $VF was: spr⅛↮ */(sprcyd.spr_u00AC_/* $VF was: spr¬ */()) != null) {
            throw new sprrrd(sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("5P\u0004A\u001fS\u001fV\u0017A\u0013\u0015\u0004P\u0000Z\u001dP\u0012"));
         }
      }

      this.spr_u201D_ = sprcyd.spr_u2019__u203B_/* $VF was: spr’※ */();
   }

   public sprisd(spruhe spruhe, spro spro) {
      this.spr_u201D_ = spruhe;
      this.spr_u2031_ = spro;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprisd sprisdx;
      sprisd sprisdx__local47_14 = sprisdx = (sprisd)sprrj;
      this.spr_u201D_ = sprisdx__local47_14.spr_u201D_;
      this.spr_u2031_ = sprisdx__local47_14.spr_u2031_;
   }

   public static com.spire.presentation.packages.spruhe spr_u222C__u21A0_(com.spire.presentation.packages.sprisd arg0) {
      com.spire.presentation.packages.spruhe recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
