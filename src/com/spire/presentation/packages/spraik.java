package com.spire.presentation.packages;

public class spraik implements spruw {
   private final spruw spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2120_/* $VF was: spr℠ */(byte[] abyte) {
      this.spr_u2505__uFE3B_/* $VF was: spr┅︻ */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(byte[] abyte) {
      synchronized (this) {
         this.spr_u2031_ = 0;
         this.spr_u203C_.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte);
      }
   }

   @Override
   public void spr_u2580__uFEFF__u2014_/* $VF was: spr▀﻿— */(long i) {
      synchronized (this) {
         this.spr_u2031_ = 0;
         this.spr_u203C_.spr_u2580__uFEFF__u2014_/* $VF was: spr▀﻿— */(i);
      }
   }

   public spraik(spruw spruw, int i) {
      if (spruw == null) {
         throw new IllegalArgumentException(sprtrda.spr_u2156__u201C_/* $VF was: spr⅖“ */(")? ?<;:5<z-; 4!.n8+z /\"6"));
      }

      if (i < 2) {
         throw new IllegalArgumentException(spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZBCOB\\~BWN\rFXXY\u000bON\rJY\u000bANLXY\u000b\u001f"));
      }

      this.spr_u203C_ = spruw;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   @Override
   public void spr_u250C__uFEFF__u2014_/* $VF was: spr┌﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2505__uFE3B_/* $VF was: spr┅︻ */(abyte, i, j);
   }

   private void spr_u2505__uFE3B_(byte[] arg0, int arg1, int arg2) {
      synchronized(this) {
         int var5;
         for(int var10000 = var5 = 0; var10000 < arg2; var10000 = var5) {
            if (this.spr_u2031_ < 1) {
               this.spr_u203C_.spr_u250C__uFEFF__u2014_(this.spr_u201D_, 0, this.spr_u201D_.length);
               this.spr_u2031_ = this.spr_u201D_.length;
            }

            int var10001 = arg1 + var5;
            ++var5;
            arg0[var10001] = this.spr_u201D_[--this.spr_u2031_];
         }

      }
   }
}
