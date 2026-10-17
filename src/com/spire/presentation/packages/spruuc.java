package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Hashtable;

public final class spruuc {
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private sprbbd spr_u203C_;
   private int spr_u201D_;
   private short spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int spr_u2579__uFE34_/* $VF was: spr╹︴ */() {
      return this.spr_u201D_;
   }

   public sprbbd spr_u2109__uFE34_/* $VF was: spr℉︴ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u215E__uFE34_/* $VF was: spr⅞︴ */() {
      return this.spr_u2020_;
   }

   public Hashtable spr_u253A__uFE3B_/* $VF was: spr┺︻ */() throws IOException {
      return this.spr_u2026_ == null ? null : sprkxc.spr_u2031__uFE34_/* $VF was: spr‱︴ */(new ByteArrayInputStream(this.spr_u2026_));
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2020_ != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2020_, (byte)0);
      }
   }

   public short spr_u25A6__uFE34_/* $VF was: spr▦︴ */() {
      return this.spr_u2031_;
   }

   public spruuc spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new spruuc(this.spr_u201D_, this.spr_u2031_, this.spr_u2020_, this.spr_u203C_, this.spr_u2026_);
   }

   public spruuc(int arg0, short arg1, byte[] arg2, com.spire.presentation.packages.sprbbd arg3, byte[] arg4, com.spire.presentation.packages.sprjwc arg5) {
      this((int)(arg0), (short)(arg1), (byte[])(arg2), (com.spire.presentation.packages.sprbbd)(arg3), (byte[])(arg4));
   }

   private spruuc(int arg0, short arg1, byte[] arg2, com.spire.presentation.packages.sprbbd arg3, byte[] arg4) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      byte[] recoveredValue0 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u2020_ = recoveredValue0;
      this.spr_u203C_ = arg3;
      this.spr_u2026_ = arg4;
   }
}
