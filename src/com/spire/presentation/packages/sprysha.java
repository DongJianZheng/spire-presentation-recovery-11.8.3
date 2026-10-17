package com.spire.presentation.packages;

public final class sprysha {
   private spravha spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprysha(spravha spravha) {
      this.spr_u203C_ = spravha;
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public void spr_u2528__u222E__uFEFF__u2014_/* $VF was: spr┨∮﻿— */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public void spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(spravha spravha) {
      this.spr_u203C_ = spravha;
   }

   public byte[] spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public void spr_u233B__u222E__uFEFF__u2014_/* $VF was: spr⌻∮﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 5;
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public spravha spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u203C_;
   }

   public sprysha(spravha spravha, int i) {
      this.spr_u203C_ = spravha;
      this.spr_u201D_ = i;
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public int spr_u2513__u21C7_/* $VF was: spr┓⇇ */() {
      return this.spr_u201D_;
   }

   public sprysha() {
      this.spr_u203C_ = new spravha("1.2.840.113549.3.7", "3des");
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }
}
