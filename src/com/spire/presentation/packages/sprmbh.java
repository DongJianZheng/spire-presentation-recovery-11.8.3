package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprmbh implements sprvl {
   private final sprirk spr_u2031_;
   public final com.spire.presentation.packages.sprtah spr_u201D_;

   public sprmbh(sprtah sprtah, byte[] abyte) throws sprtqg {
      super();
      sprtah sprtahx = sprtah;
      this.spr_u201D_ = sprtah;
      sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(sprtah.spr_u215B__u2326_/* $VF was: spr⅛⌦ */(sprtahx));

      try {
         this.spr_u2031_ = sprrxg.spr_u2026__u232B_/* $VF was: spr…⌫ */(true, sprmr, sprtah.spr_u2520__u232B_/* $VF was: spr┠⌫ */(sprtah), abyte);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u001a3\u0015)\u001d!T5\u00157\u0015(\u00111\u00117\u0007\u007fT"))
               .append(illegalargumentexception.getMessage())
               .toString(),
            illegalargumentexception
         );
      }
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return sprtah.spr_u2520__u232B_/* $VF was: spr┠⌫ */(this.spr_u201D_) ? new sprzvg() : null;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprxvk(outputstream, this.spr_u2031_);
   }
}
