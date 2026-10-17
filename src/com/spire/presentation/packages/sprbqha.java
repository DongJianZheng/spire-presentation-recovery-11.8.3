package com.spire.presentation.packages;

import java.security.SecureRandom;

public final class sprbqha extends sprhaia {
   private SecureRandom spr_u2031_;

   @Override
   public void spr_u2550__u222D__uFEFF__u2014_/* $VF was: spr═∭﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("data");
      }

      byte[] abyte2 = new byte[abyte.length * 2];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int i = 0;

      while (i < abyte.length) {
         int k = 0;
         this.spr_u2031_.nextBytes(abyte1);
         this.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();

         for (int j = 0; k < abyte1.length && i != abyte.length; k = ++j) {
            if (abyte1[j] != 0) {
               abyte[i++] = abyte1[j];
            }
         }
      }
   }

   public sprbqha(String s) {
      sprbqha sprbqha;
      if (s == null) {
         sprbqha = this;
         this.spr_u2031_ = new SecureRandom();
      } else {
         sprbqha = this;
         this.spr_u2031_ = new SecureRandom(sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
      }

      sprbqha.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();
   }

   public sprbqha() {
      this.spr_u2031_ = new SecureRandom();
      this.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();
   }

   public sprbqha(sprzdia sprzdia) {
      this.spr_u2031_ = new SecureRandom();
      this.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();
   }

   @Override
   public void spr_u2503__u222D__uFEFF__u2014_/* $VF was: spr┃∭﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("data");
      }

      this.spr_u2031_.nextBytes(abyte);
      this.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();
   }

   public sprbqha(byte[] abyte) {
      sprbqha sprbqha;
      if (abyte == null) {
         sprbqha = this;
         this.spr_u2031_ = new SecureRandom();
      } else {
         sprbqha = this;
         this.spr_u2031_ = new SecureRandom(abyte);
      }

      sprbqha.spr_u2449__u25A5_/* $VF was: spr⑉▥ */();
   }

   private void spr_u2449__u25A5_() {
   }
}
