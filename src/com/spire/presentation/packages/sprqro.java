package com.spire.presentation.packages;

@sprtea
public class sprqro {
   private static sprujp spr_u201C_ = new sprujp();
   private long spr_u2018_;
   public static sprqro spr_u2020_ = new sprqro(0L, 0L);
   public static long spr_u2026_ = 2147483648L;
   public static long spr_u203C_ = 1L;
   private static sprbwp spr_u201D_ = new sprbwp();
   private long spr_u2031_;

   public sprqro spr_u233C__u251D_/* $VF was: spr⌼┝ */(byte i) {
      if (!spr_u201D_.spr_u2553__u2522_/* $VF was: spr╓┢ */((byte)i)) {
         return this;
      }

      long j = spr_u201D_.spr_u322D__u20DF__u2522_/* $VF was: spr㈭⃟┢ */((byte)i);
      return new sprqro(this.spr_u2031_ & 4294967295L | j & 4294967295L, this.spr_u2018_);
   }

   public byte spr_u2517__u250E_/* $VF was: spr┗┎ */() {
      return spr_u201C_.spr_u222F__u2521_/* $VF was: spr∯┡ */(this.spr_u2031_) ? spr_u201C_.spr_u251D__u251E_/* $VF was: spr┝┞ */(this.spr_u2031_) : 1;
   }

   @Override
   public int hashCode() {
      return (int)(this.spr_u2031_ & 4294967295L) * 397 ^ (int)(this.spr_u2018_ & 4294967295L);
   }

   public boolean spr_u251E__u251D_/* $VF was: spr┞┝ */(sprqro sprqro) {
      return this.spr_u2031_ == sprqro.spr_u2031_ && this.spr_u2018_ == sprqro.spr_u2018_;
   }

   static {
      spr_u253A__u251D_/* $VF was: spr┺┝ */(1L, (byte)0);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(2L, (byte)-18);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(4L, (byte)-52);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(8L, (byte)-95);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(16L, (byte)-94);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(32L, (byte)-79);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(64L, (byte)-78);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(128L, (byte)-70);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(256L, (byte)-93);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(65536L, (byte)-34);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(131072L, (byte)-128);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(262144L, (byte)-122);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(524288L, (byte)-127);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(1048576L, (byte)-120);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(2097152L, (byte)-126);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(536870912L, (byte)77);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(1073741824L, (byte)-1);
      spr_u253A__u251D_/* $VF was: spr┺┝ */(2147483648L, (byte)2);
   }

   public boolean spr_u322E__u20DE__u2524_/* $VF was: spr㈮⃞┤ */() {
      return sproup.spr_u2502__u2523_/* $VF was: spr│┣ */(this.spr_u2031_, spr_u2026_);
   }

   public long spr_u2520__u251D_/* $VF was: spr┠┝ */() {
      return this.spr_u2018_;
   }

   public sprqro(long i, long j) {
      this.spr_u2031_ = i;
      this.spr_u2018_ = j;
   }

   public sprqro(byte[] abyte, int i) {
      this.spr_u2031_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i);
      this.spr_u2018_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 4);
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return object.getClass() != this.getClass() ? false : this.spr_u251E__u251D_/* $VF was: spr┞┝ */((sprqro)object);
      }
   }

   public long spr_u2103__u2524_/* $VF was: spr℃┤ */() {
      return this.spr_u2031_;
   }

   private static void spr_u253A__u251D_(long arg0, byte arg1) {
      spr_u201C_.spr_u2545__u2521_(arg0, (byte)arg1);
      spr_u201D_.spr_u2530__u2522_((byte)arg1, arg0);
   }
}
