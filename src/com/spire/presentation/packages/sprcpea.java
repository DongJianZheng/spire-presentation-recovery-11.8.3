package com.spire.presentation.packages;

public class sprcpea {
   private int spr_u2026_;
   private final sprmnfa spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

      private sprcpea(byte arg0, byte arg1, int arg2, com.spire.presentation.packages.sprmnfa arg3) {
      super();
      com.spire.presentation.packages.sprmnfa recoveredValue1 = new com.spire.presentation.packages.sprmnfa();
      this.spr_u203C_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2026_ = arg2;
      com.spire.presentation.packages.sprmnfa recoveredValue2 = ((com.spire.presentation.packages.sprcpea)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprmnfa)(arg3)).spr_u224B__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprmnfa)(recoveredValue2));
      return;
   }


   public static sprcpea spr_u2536__u2122__uFEFF__u2014_/* $VF was: spr┶™﻿— */(String s) {
      sprmnfa sprmnfa = new sprmnfa();
      sprmnfa.spr_u201D_ = s;
      sprmnfa.spr_u203C_ = false;
      return new sprcpea((byte)0, (byte)0, 0, sprmnfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public void spr_u2584__u2122__uFEFF__u2014_/* $VF was: spr▄™﻿— */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   public sprmnfa spr_u25D0__u2122__uFEFF__u2014_/* $VF was: spr◐™﻿— */() {
      return this.spr_u203C_;
   }

   public static sprcpea spr_u2153__u00AE__uFEFF__u2014_/* $VF was: spr⅓®﻿— */(int[] aint, int i) {
      int j = i * 3;
      byte b0 = (byte)aint[j];
      byte b1 = (byte)aint[j + 1];
      int k = aint[j + 2];
      sprmnfa sprmnfa;
      (sprmnfa = new sprmnfa()).spr_u203C_ = true;
      return new sprcpea(b0, b1, k, sprmnfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public int spr_u2103__u00AE__uFEFF__u2014_/* $VF was: spr℃®﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u3027__u2122__uFEFF__u2014_/* $VF was: spr〧™﻿— */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u3180__u00AE__uFEFF__u2014_/* $VF was: sprㆀ®﻿— */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public static sprcpea spr_u2526__u2122__uFEFF__u2014_/* $VF was: spr┦™﻿— */() {
      sprmnfa sprmnfa = new sprmnfa();
      sprmnfa.spr_u203C_ = true;
      sprmnfa.spr_u201D_ = null;
      return new sprcpea((byte)12, (byte)0, 0, sprmnfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   @Override
   public String toString() {
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprleja.spr_u322F__u20E0__u232D__uFEFF__u2014_/* $VF was: spr㈯⃠⌭﻿— */(sprcvea.class, this.spr_u2031_);
      aobject[1] = this.spr_u2026_;
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
   }

   public byte spr_u2153__u2122__uFEFF__u2014_/* $VF was: spr⅓™﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2586__u2122__uFEFF__u2014_/* $VF was: spr▆™﻿— */() {
      return this.spr_u2031_;
   }
}
