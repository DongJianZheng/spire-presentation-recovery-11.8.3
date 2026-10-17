package com.spire.presentation.packages;

public class sprhed implements sprko {
   private sprko spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      System.arraycopy(abyte1, 0, abyte, i, this.spr_u2031_);
      return this.spr_u2031_;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u201D_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append("(").append(this.spr_u2031_ * 8).append(")").toString();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprhed(sprko sprko, int i) {
      if (sprko == null) {
         throw new IllegalArgumentException(
            sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0006\u0010\u0017\u0014 \u0018\u0003\u0014\u0017\u0005D\u001c\u0011\u0002\u0010Q\n\u001e\u0010Q\u0006\u0014D\u001f\u0011\u001d\b"
            )
         );
      }

      if (i > sprko.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) {
         throw new IllegalArgumentException(
            sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0010\u0014\u0001\u00106\u001c\u0015\u0010\u0001\u0001R\u001a\u0007\u0001\u0002\u0000\u0006U\u001c\u001a\u0006U\u001e\u0014\u0000\u0012\u0017U\u0017\u001b\u001d\u0000\u0015\u001dR\u0001\u001dU\u0001\u0000\u0002\u0005\u001d\u0007\u0006U\u001e\u0010\u001c\u0012\u0006\u001d"
            )
         );
      }

      this.spr_u201D_ = sprko;
      this.spr_u2031_ = i;
   }
}
