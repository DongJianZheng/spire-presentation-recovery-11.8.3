package com.spire.presentation.packages;

public class sprsxk implements sprmr {
   private final int spr_u203C_;
   private boolean spr_u201D_;
   public static final int spr_u2031_ = 1;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public sprsxk(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("~{\\b");
   }

   public sprsxk() {
      this(1);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201D_ = true;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(sprucaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0010X\t\u0014\u0000Z\u0002]\u000bQEZ\n@E]\u000b]\u0011]\u0004X\fG\u0000P"));
      }

      if (i + this.spr_u203C_ > abyte.length) {
         throw new sprddl(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y`@{D.R{VhU|\u0010z_a\u0010}XaBz"));
      }

      if (j + this.spr_u203C_ > abyte1.length) {
         throw new sprwjl(sprucaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0010@\u0015A\u0011\u0014\u0007A\u0003R\u0000FE@\n[EG\r[\u0017@"));
      }

      int k;
      for (int l = k = 0; l < this.spr_u203C_; l = k) {
         int i1 = j + k;
         byte b0 = abyte[i + k];
         k++;
         abyte1[i1] = b0;
      }

      return this.spr_u203C_;
   }
}
