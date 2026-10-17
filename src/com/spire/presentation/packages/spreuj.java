package com.spire.presentation.packages;

public class spreuj implements sprwj {
   public final sprluj spr_u201D_;
   public final int spr_u2031_;

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   public spreuj(sprluj sprluj, int i) {
      this.spr_u201D_ = sprluj;
      this.spr_u2031_ = i;
   }

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      synchronized (this) {
         byte[] abyte1 = new byte[(this.spr_u2031_ + 7) / 8];
         boolean flag = true;
         byte[] abyte = abyte1;
         sprztj.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte);
         return abyte;
      }
   }
}
