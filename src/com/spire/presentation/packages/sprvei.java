package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprvei implements AlgorithmParameterSpec {
   private final String spr_u2020_;
   private final sprddm spr_u2026_;
   private byte[] spr_u203C_;
   private final AlgorithmParameterSpec spr_u201D_;
   private final int spr_u2031_;

   public String spr_u2593__u233C_/* $VF was: spr▓⌼ */() {
      return this.spr_u2020_;
   }

   public sprddm spr_u2587__u233E_/* $VF was: spr▇⌾ */() {
      return this.spr_u2026_;
   }

   public sprvei(String s, int i, AlgorithmParameterSpec algorithmparameterspec, sprddm sprddm, byte[] abyte) {
      this.spr_u2020_ = s;
      this.spr_u2031_ = i;
      this.spr_u201D_ = algorithmparameterspec;
      this.spr_u2026_ = sprddm;
      this.spr_u203C_ = abyte;
   }

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u2031_;
   }

   public AlgorithmParameterSpec spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u25A2__u233E_/* $VF was: spr▢⌾ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 5 << 4 ^ 3;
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
}
