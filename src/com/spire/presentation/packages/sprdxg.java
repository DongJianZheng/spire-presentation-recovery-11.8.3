package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprdxg implements sprbg {
   public final int spr_u00B6_;
   public final javax.crypto.Cipher spr_u201C_;
   public final int spr_u2018_;
   public final javax.crypto.SecretKey spr_u2020_;
   public final byte[] spr_u2026_;
   public final int spr_u203C_;
   public final sprvah spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return new sprwrg();
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      try {
         return new sprbah(false, inputstream, this.spr_u201C_, this.spr_u2020_, this.spr_u2031_, this.spr_u203C_, this.spr_u2018_, this.spr_u00B6_, this.spr_u2026_);
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder()
               .insert(0, sprvfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("G1S=^:\u0012+]\u007f]/W1\u0012,F-W>_e\u0012"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprdxg(sprvah sprvah, Cipher cipher, SecretKey secretkey, byte[] abyte, int i, int j, int k, byte[] abyte1) {
      this.spr_u201D_ = sprvah;
      this.spr_u201C_ = cipher;
      this.spr_u2020_ = secretkey;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2018_ = j;
      this.spr_u00B6_ = k;
      this.spr_u2026_ = abyte1;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201C_.getBlockSize();
   }
}
