package com.spire.presentation.packages;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprgjh extends FilterOutputStream {
   public int spr_u203C_ = -1;
   private final boolean spr_u201D_;
   public static byte[] spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.write(abyte, 0, abyte.length);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      int k;
      for (int l = k = i; l != i + j; l = k) {
         this.write(abyte[k++]);
      }
   }

   public sprgjh(sprtih sprtih, sprfhh sprfhh, OutputStream outputstream) {
      super(outputstream);
      if (sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() == null) {
         this.spr_u201D_ = sprtih.spr_u25A6__u2013_/* $VF was: spr▦– */().equals("7bit");
      } else {
         this.spr_u201D_ = sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() != null && !sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals("binary");
      }
   }

   @Override
   public void write(int i) throws IOException {
      sprgjh sprgjh;
      label23: {
         if (this.spr_u201D_) {
            if (i == 13) {
               sprgjh = this;
               this.out.write(spr_u2031_);
               break label23;
            }

            if (i != 10) {
               sprgjh = this;
               this.out.write(i);
               break label23;
            }

            if (this.spr_u203C_ != 13) {
               sprgjh = this;
               this.out.write(spr_u2031_);
               break label23;
            }
         } else {
            this.out.write(i);
         }

         sprgjh = this;
      }

      sprgjh.spr_u203C_ = i;
   }

   public void spr_u257E__u233A_/* $VF was: spr╾⌺ */() throws IOException {
      super.out.write(spr_u2031_);
   }

   static {
      byte[] abyte = new byte[2];
      boolean flag = true;
      spr_u2031_ = abyte;
      spr_u2031_[0] = 13;
      spr_u2031_[1] = 10;
   }
}
