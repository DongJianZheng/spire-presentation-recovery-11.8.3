package com.spire.presentation.packages;

public class sprdwq {
   private boolean spr_u201D_;
   private spreen spr_u2031_;

   public sprdwq(spreen spreen) {
      this(spreen, true);
   }

   public void spr_u322B__u20E1__u252C_/* $VF was: spr㈫⃡┬ */(byte i) throws Exception {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public void spr_u2243__u2538_/* $VF was: spr≃┸ */(int i) throws Exception {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)((i & 65535) >> 8));
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i & 65535));
   }

   public void spr_u252E__u2526_/* $VF was: spr┮┦ */(int i) throws Exception {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)((i & 65535) >> 8));
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i & 65535));
   }

   public void spr_u2013__u2539_/* $VF was: spr–┹ */(int i, int j) throws Exception {
      int k = 0;
      int a;
      int i1 = a = i;

      while (true) {
         a--;
         if (i1 <= 0) {
            return;
         }

         i1 = a;
         this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(j >> 8 * (a + 1)));
      }
   }

   public void spr_u00A9__u2539_/* $VF was: spr©┹ */(byte i) throws Exception {
      this.spr_u2031_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public long spr_u2554__u250C_/* $VF was: spr╔┌ */() throws Exception {
      return this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public void spr_u2551__u2444_/* $VF was: spr║⑄ */(byte[] abyte) throws Exception {
      this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public void spr_u233C__u252D_/* $VF was: spr⌼┭ */(long i) throws Exception {
      this.spr_u2031_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() throws Exception {
      if (this.spr_u201D_) {
         this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public long spr_u25A6_/* $VF was: spr▦ */() throws Exception {
      return this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public sprdwq(spreen spreen, boolean i) {
      this.spr_u2031_ = spreen;
      this.spr_u201D_ = (boolean)i;
   }

   public boolean spr_u2502__u252D_/* $VF was: spr│┭ */() throws Exception {
      return this.spr_u25A6_/* $VF was: spr▦ */() > this.spr_u2554__u250C_/* $VF was: spr╔┌ */() - 1L;
   }
}
