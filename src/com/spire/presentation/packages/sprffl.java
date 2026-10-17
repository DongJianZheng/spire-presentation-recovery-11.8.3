package com.spire.presentation.packages;

public class sprffl implements sprpl {
   private sprpl spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append("(").append(this.spr_u2031_ * 8).append(")").toString();
   }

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
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprffl(sprpl sprpl, int i) {
      if (sprpl == null) {
         throw new IllegalArgumentException(
            sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u001do\u0019X\u0015{\u0019o\b<\u0011i\u000fh\\r\u0013h\\~\u0019<\u0012i\u0010p")
         );
      }

      if (i > sprpl.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) {
         throw new IllegalArgumentException(
            sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Z(^\u001fR<^(O{T.O+N/\u001b5T/\u001b7Z)\\>\u001b>U4N<S{O4\u001b(N+K4I/\u001b7^5\\/S")
         );
      }

      this.spr_u201D_ = sprpl;
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u201D_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }
}
