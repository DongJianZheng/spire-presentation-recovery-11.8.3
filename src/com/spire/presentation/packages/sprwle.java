package com.spire.presentation.packages;

public class sprwle implements sprmm {
   private String spr_u2026_;
   private Throwable spr_u203C_;
   private boolean spr_u201D_;
   private static final String spr_u2031_ = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   @Override
   public boolean spr_u2545__uFEFF__u2014_/* $VF was: spr╅﻿— */() {
      return this.spr_u201D_;
   }

   public static sprmm spr_u25A1__u222C_/* $VF was: spr□∬ */(sprom sprom, String s) {
      boolean flag = true;
      return new sprwle(true, sprom.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() + ": " + s);
   }

   public static sprmm spr_u2531__u222C_/* $VF was: spr┱∬ */(sprom sprom, String s) {
      boolean flag = false;
      return new sprwle(false, sprom.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() + ": " + s);
   }

   public sprwle(boolean i, String s) {
      this.spr_u201D_ = (boolean)i;
      this.spr_u2026_ = s;
   }

   public sprwle(boolean i, String s, Throwable throwable) {
      this.spr_u201D_ = (boolean)i;
      this.spr_u2026_ = s;
      this.spr_u203C_ = throwable;
   }

   public static String spr_u2518__u222D_/* $VF was: spr┘∭ */(String s, String s1, String s2, String s3) {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer(s)).append(sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001d\u0013\u0012\u001e\u0012\u001c\u001cR")).append(s1);
      stringbuffer.append(spr_u2031_).append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bQ\u000bQN\t[\u0014H\u0005N\u0015\u0011Q")).append(s2);
      stringbuffer.append(spr_u2031_).append(sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[R[R\u001c\u001d\u000fR[R[RAR")).append(s3);
      return stringbuffer.toString();
   }

   public static sprmm spr_u2532__u222C_/* $VF was: spr┲∬ */(sprom sprom, String s, Object object, Object object1) {
      return spr_u2531__u222C_/* $VF was: spr┱∬ */(
         sprom,
         s
            + spr_u2031_
            + sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\t[\u0014H\u0005N\u0015\u0011Q")
            + object
            + spr_u2031_
            + sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001d\u000e\u001c\u001fR[RAR")
            + object1
      );
   }

   public static sprmm spr_u2156__u222C_/* $VF was: spr⅖∬ */(sprom sprom, String s, Throwable throwable) {
      boolean flag = false;
      return new sprwle(false, sprom.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() + ": " + s, throwable);
   }

   @Override
   public Throwable spr_u2533__uFEFF__u2014_/* $VF was: spr┳﻿— */() {
      return this.spr_u203C_;
   }
}
