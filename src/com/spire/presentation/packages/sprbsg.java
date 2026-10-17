package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprbsg implements sprbg {
   public final javax.crypto.Cipher spr_u00B6_;
   public final byte[] spr_u201C_;
   public final int spr_u2018_;
   public final sprvah spr_u2020_;
   public final javax.crypto.SecretKey spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return new sprwrg();
   }

   public sprbsg(sprvah sprvah, Cipher cipher, SecretKey secretkey, byte[] abyte, int i, int j, int k, byte[] abyte1) {
      this.spr_u2020_ = sprvah;
      this.spr_u00B6_ = cipher;
      this.spr_u2026_ = secretkey;
      this.spr_u201C_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2018_ = j;
      this.spr_u201D_ = k;
      this.spr_u2031_ = abyte1;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u00B6_.getBlockSize();
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      try {
         return new sprbah(true, inputstream, this.spr_u00B6_, this.spr_u2026_, this.spr_u201C_, this.spr_u203C_, this.spr_u2018_, this.spr_u201D_, this.spr_u2031_);
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder()
               .insert(0, sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u001cM\u0010@\u0017\f\u0006CRC\u0002I\u001c\f\u0001X\u0000I\u0013AH\f"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
