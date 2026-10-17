package com.spire.presentation.packages;

import java.io.IOException;

public class sprqgd implements sprnk {
   private int spr_u2026_;
   private sprnk spr_u203C_;
   private byte[] spr_u201D_;
   private sprtzd spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprije(this.spr_u2031_, sprume.spr_u201D_));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, new sprlqe(sprtsa.spr_u2046__u2021_/* $VF was: spr⁆‡ */(this.spr_u2026_))));

      try {
         this.spr_u203C_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(new sprxed(this.spr_u201D_, new sprpse(sprlre).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("iu}yp~<os;uuuouzpro~<px}&;")).append(ioexception.getMessage()).toString()
         );
      }

      return this.spr_u203C_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte, i, j);
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      sprrmd sprrmdx;
      sprrmd sprrmdx__local31_14 = sprrmdx = (sprrmd)sprel;
      this.spr_u2031_ = sprrmdx__local31_14.spr_u250F_/* $VF was: spr┏ */();
      this.spr_u2026_ = sprrmdx__local31_14.spr_u251B__u2022_/* $VF was: spr┛• */();
      this.spr_u201D_ = sprrmdx__local31_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
   }

   @Override
   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_.spr_u2525_/* $VF was: spr┥ */();
   }

   public sprqgd(sprlc sprlc) {
      this.spr_u203C_ = new sprhgd(sprlc);
   }
}
