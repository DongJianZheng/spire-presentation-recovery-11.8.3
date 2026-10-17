package com.spire.presentation.packages;

@sprtea
public class sprbkp extends spravo {
   private byte[] spr_u2026_;
   public static final String spr_u203C_ = "CPAL";
   private int[] spr_u201D_;
   private int spr_u2031_;

   public int spr_u246B__u251E_/* $VF was: spr⑫┞ */() {
      return this.spr_u2031_;
   }

   public void spr_u2154__u2525_/* $VF was: spr⅔┥ */(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      byte[] abyte4 = this.spr_u2026_;
      int j = i * 4;
      abyte2[0] = abyte4[j];
      abyte1[0] = abyte4[j + 1];
      abyte[0] = abyte4[j + 2];
      abyte3[0] = abyte4[j + 3];
   }

   public int[] spr_u2326__u251E_/* $VF was: spr⌦┞ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A5__u2525_/* $VF was: spr▥┥ */(sprujo sprujo) {
      long i = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      int j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      int k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      int l = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      this.spr_u2449__u2525_/* $VF was: spr⑉┥ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
      long i1 = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u2556__u2525_/* $VF was: spr╖┥ */(sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, l & 65535));
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i + (i1 & 4294967295L), 0);
      this.spr_u2026_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(4 * (this.spr_u246B__u251E_/* $VF was: spr⑫┞ */() & 65535));
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "CPAL";
   }

   private void spr_u2449__u2525_(int arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   private void spr_u2556__u2525_(int[] arg0) {
      this.spr_u201D_ = arg0;
      return;
   }
}
