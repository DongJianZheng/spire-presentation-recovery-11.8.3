package com.spire.presentation.packages;

import java.io.IOException;

public class sprpel implements sprts {
   private byte[] spr_u2026_;
   private sprts spr_u203C_;
   private sprlem spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      sprwhl sprwhlx;
      sprwhl sprwhlx__local14_14 = sprwhlx = (sprwhl)sprut;
      this.spr_u201D_ = sprwhlx__local14_14.spr_u250F_/* $VF was: spr┏ */();
      this.spr_u2031_ = sprwhlx__local14_14.spr_u251B__u2022_/* $VF was: spr┛• */();
      this.spr_u2026_ = sprwhlx__local14_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
   }

   public sprpel(sprgf sprgf) {
      this.spr_u203C_ = new sprduk(sprgf);
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (i + j > abyte.length) {
         throw new sprddl(sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("K,P)Q-\u0004;Q?B<VyP6KyW4E5H"));
      }

      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprddm(this.spr_u201D_, sprpen.spr_u2031_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, new sprfvg(sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(this.spr_u2031_))));

      try {
         this.spr_u203C_.spr_u2590__u2013_/* $VF was: spr▐– */(new sprook(this.spr_u2026_, new sprcen(sprrvm).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprrrd.spr_u2156__u201C_/* $VF was: spr⅖“ */("6$\"(//c>,j*$*>*+/#0/c!',yj")).append(ioexception.getMessage()).toString()
         );
      }

      return this.spr_u203C_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte, i, j);
   }

   @Override
   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_.spr_u2525_/* $VF was: spr┥ */();
   }
}
