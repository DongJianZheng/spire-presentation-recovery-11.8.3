package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprgjk implements sprge {
   public final sprlok spr_u201D_;
   public final java.io.OutputStream spr_u2031_;
   public final com.spire.presentation.packages.sprunk spr_u203C_;
   public final byte[] spr_u2026_;
   public final com.spire.presentation.packages.sprgf spr_u2020_;
   public final byte[] spr_u2018_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      byte[] abyte3 = new byte[this.spr_u2020_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprunk.spr_u00A7__u2444_/* $VF was: spr§⑄ */(this.spr_u203C_));
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprgjk sprgjk;
      if (this.spr_u2026_ != null && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u2026_)) {
         byte[] abyte4 = new byte[this.spr_u2020_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag1 = true;
         byte[] abyte2 = abyte4;
         this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprgjk = this;
      } else {
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2018_, 0, this.spr_u2018_.length);
         sprgjk = this;
      }

      return sprgjk.spr_u201D_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   public sprgjk(sprunk sprunk, OutputStream outputstream, sprgf sprgf, byte[] abyte, byte[] abyte1) throws sprhjg {
      this.spr_u203C_ = sprunk;
      this.spr_u2031_ = outputstream;
      this.spr_u2020_ = sprgf;
      this.spr_u2026_ = abyte;
      this.spr_u2018_ = abyte1;
      this.spr_u201D_ = new sprlok(new sprplk(), sprifg.spr_u201D_.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprunk.spr_u25A2__u2440_/* $VF was: spr▢⑀ */(this.spr_u203C_)));
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return null;
   }
}
