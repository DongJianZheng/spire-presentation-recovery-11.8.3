package com.spire.presentation.packages;

public class sprqvk {
   private static final int spr_u00AC_ = 3;
   public static final int spr_uFE3B_ = 1;
   private final int spr_u203B_;
   private static final int spr_u00A7_ = 12;
   private final int spr_u2046_;
   private static final int spr_u2122_ = 1;
   public static final int spr_u2021_ = 0;
   public static final int spr_u2022_ = 19;
   private static final int spr_u00AE_ = 1;
   private final sprgn spr_u00A9_;
   public static final int spr_u2019_ = 16;
   private final int spr_u00B6_;
   private final byte[] spr_u201C_;
   private final int spr_u2018_;
   private final byte[] spr_u2020_;
   private static final int spr_u2026_ = 19;
   public static final int spr_u203C_ = 2;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public int spr_uFEFF__u2014__u2447_/* $VF was: spr﻿—⑇ */() {
      return this.spr_u201D_;
   }

   public int spr_u257C__u2447_/* $VF was: spr╼⑇ */() {
      return this.spr_u2046_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2 ^ 5;
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 4 << 4 ^ 1;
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

   public byte[] spr_u2519__u2013_/* $VF was: spr┙– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201C_);
   }

   public int spr_u2243__u21C6_/* $VF was: spr≃⇆ */() {
      return this.spr_u203B_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2018_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2031_);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u201C_);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2020_);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u00B6_;
   }

   public sprgn spr_u25D1__u2447_/* $VF was: spr◑⑇ */() {
      return this.spr_u00A9_;
   }

   public byte[] spr_u2515__u2447_/* $VF was: spr┕⑇ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   private sprqvk(int arg0, byte[] arg1, byte[] arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7, com.spire.presentation.packages.sprgn arg8) {
      super();
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u2031_ = recoveredValue0;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u201C_ = recoveredValue1;
      byte[] recoveredValue2 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg3));
      this.spr_u2020_ = recoveredValue2;
      this.spr_u203B_ = arg4;
      this.spr_u201D_ = arg5;
      this.spr_u2046_ = arg6;
      this.spr_u2018_ = arg7;
      this.spr_u00B6_ = arg0;
      this.spr_u00A9_ = arg8;
   }

   public sprqvk(int arg0, byte[] arg1, byte[] arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7, com.spire.presentation.packages.sprgn arg8, com.spire.presentation.packages.sprnsk arg9) {
      this((int)(arg0), (byte[])(arg1), (byte[])(arg2), (byte[])(arg3), (int)(arg4), (int)(arg5), (int)(arg6), (int)(arg7), (com.spire.presentation.packages.sprgn)(arg8));
   }
}
