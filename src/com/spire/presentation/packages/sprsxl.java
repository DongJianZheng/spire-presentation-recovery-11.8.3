package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprsxl implements sprep {
   private int spr_u203C_;
   private sprgf spr_u201D_ = new sprwil();
   private SecureRandom spr_u2031_;

   public sprsxl(int i, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u2031_ = securerandom;
   }

   @Override
   public byte[] spr_u2545_/* $VF was: spr╅ */(byte[] abyte) {
      byte[] abyte6 = new byte[this.spr_u203C_];
      boolean flag2 = true;
      byte[] abyte1 = abyte6;
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte2 = abyte5;
      byte[] abyte4 = new byte[this.spr_u203C_ - this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new SecureRandom();
      }

      this.spr_u2031_.nextBytes(abyte2);
      sprgal sprgal = new sprgal(this.spr_u201D_);
      sprgal.spr_u2590__u2013_/* $VF was: spr▐– */(new sprjhk(abyte2));
      sprgal.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte3, 0, abyte3.length);
      System.arraycopy(abyte2, 0, abyte1, 0, abyte2.length);
      System.arraycopy(abyte, 0, abyte1, abyte2.length, abyte.length);

      int i;
      for (int i1 = i = abyte2.length + abyte.length + 1; i1 != abyte1.length; i1 = i) {
         int k = i;
         byte b0 = (byte)(1 + this.spr_u2031_.nextInt(255));
         i++;
         abyte1[k] = b0;
      }

      for (int j = i = 0; j != abyte3.length; j = i) {
         int l = i + abyte2.length;
         byte b1 = (byte)(abyte1[i + abyte2.length] ^ abyte3[i]);
         i++;
         abyte1[l] = b1;
      }

      return abyte1;
   }

   @Override
   public byte[] spr_u25A7__uFEFF__u2014_/* $VF was: spr▧﻿— */(byte[] abyte) {
      int i1;
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      byte[] abyte4 = new byte[this.spr_u203C_ - this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      byte b0 = 1;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      sprgal sprgal = new sprgal(this.spr_u201D_);
      sprgal.spr_u2590__u2013_/* $VF was: spr▐– */(new sprjhk(abyte1));
      sprgal.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte2, 0, abyte2.length);
      int i = 0;

      for (int k = i; k != abyte2.length; k = i) {
         int j1 = i + abyte1.length;
         b0 = (byte)(abyte[i + abyte1.length] ^ abyte2[i]);
         i++;
         abyte[j1] = b0;
      }

      i = 0;
      int j;
      int l = j = abyte.length - 1;

      while (true) {
         if (l == abyte1.length) {
            i1 = i;
            break;
         }

         if (abyte[j] == 0) {
            i1 = i = j;
            break;
         }

         l = --j;
      }

      if (i1 == 0) {
         throw new IllegalStateException(
            sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010Q\u0016\u0010\u0002Q\u0016T\u001b^\u0015\u0010\u001b^RU\u001cS\u001dT\u001b^\u0015")
         );
      }

      abyte4 = new byte[i - abyte1.length];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte, abyte1.length, abyte3, 0, abyte3.length);
      return abyte3;
   }

   public sprsxl(int i) {
      this(i, null);
   }
}
