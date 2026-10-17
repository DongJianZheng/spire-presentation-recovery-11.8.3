package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprsez;
import com.spire.presentation.packages.sprtea;
@sprtea
public class spropp<T> {
   private static Object[] spr_u2020_;
   private Object[] spr_u2026_;
   private static Object spr_u203C_;
   private static final int spr_u201D_ = 4;
   private int spr_u2031_;

   public spropp(spropp spropp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(spropp, sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010h\u0002\u007f\b"));
      this.spr_u2031_ = spropp.spr_u2031_;
      Object[] aobject = new Object[this.spr_u2031_];
      boolean flag = true;
      this.spr_u2026_ = aobject;
      System.arraycopy(spropp.spr_u2026_, 0, this.spr_u2026_, 0, this.spr_u2031_);
   }

   public void spr_u252A__u2522_/* $VF was: spr┪┢ */(T object) {
      if (this.spr_u2031_ == this.spr_u2026_.length) {
         int i = this.spr_u2026_.length == 0 ? 4 : this.spr_u2026_.length * 2;
         Object[] aobject1 = new Object[i];
         boolean flag = true;
         Object[] aobject = aobject1;
         System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
         this.spr_u2026_ = aobject1;
      }

      this.spr_u2026_[this.spr_u2031_++] = object;
   }

   static {
      Object[] aobject = new Object[0];
      boolean flag = true;
      spr_u2020_ = aobject;
   }

   public T[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      Object[] aobject = aobject1;
      this.spr_u215C__u2505_/* $VF was: spr⅜┅ */((T[])aobject, 0);
      return (T[])aobject;
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(T object) {
      return this.spr_u2031_ == 0 ? false : sprjgga.spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(this.spr_u2026_, object, this.spr_u2031_ - 1, this.spr_u2031_) >= 0;
   }

   public spropp(T[] aobject) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(aobject, "array");
      this.spr_u2031_ = aobject.length;
      Object[] aobject1 = new Object[this.spr_u2031_];
      boolean flag = true;
      this.spr_u2026_ = aobject1;
      System.arraycopy(aobject, 0, this.spr_u2026_, 0, aobject.length);
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u2026_.length * 0.9);
      if (this.spr_u2031_ < i) {
         Object[] aobject1 = new Object[this.spr_u2031_];
         boolean flag = true;
         Object[] aobject;
         Object[] aobject2 = aobject = aobject1;
         System.arraycopy(this.spr_u2026_, 0, aobject, 0, this.spr_u2031_);
         this.spr_u2026_ = aobject2;
      }
   }

   public spropp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0007\u001c\u0007\u000f\u000f\u0018\u001f"));
      Object[] aobject = new Object[i];
      boolean flag = true;
      this.spr_u2026_ = aobject;
   }

   public T spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      Object object = this.spr_u2026_[--this.spr_u2031_];
      this.spr_u2026_[this.spr_u2031_] = spr_u203C_;
      return (T)object;
   }

   public spropp() {
      this.spr_u2026_ = spr_u2020_;
   }

   public T spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      return (T)this.spr_u2026_[this.spr_u2031_ - 1];
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprjgga.spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(this.spr_u2026_, 0, this.spr_u2031_);
      this.spr_u2031_ = 0;
   }

   public void spr_u215C__u2505_(T[] arg0, int arg1) {
      java.lang.String recoveredValue0 = "array";
      com.spire.presentation.packages.sprpop.spr_u21AE__u252B_((java.lang.Object)(arg0), (java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue1 = "}\u0011n\u0002e*r\u0007y\u001b";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprmbka.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprpop.spr_u25A9__u2523_((int)(arg1), (java.lang.String)(recoveredValue2));
      int recoveredValue3 = ((com.spire.presentation.packages.spropp)(this)).spr_u2031_;
      int recoveredValue4 = (arg1 + recoveredValue3);
      int recoveredValue5 = arg0.length;
      if (!(recoveredValue4 <= recoveredValue5)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsez.spr_u2156__u201C_((java.lang.String)(("2\u0004\u0003L\u0001\u0005\u0010\t\bL\u0007\u001e\u0014\r\u001fL\u000f\u0002\u0002\t\u001eL\u0015\u001c\u0003\u000f\u000f\n\u000f\t\u0015L\u0007\u0002F\u0005\b\u001a\u0007\u0000\u000f\bF\u0003\u0000\n\u0015\t\u0012L\n\t\b\u000b\u0012\u0004H"))))));
         throw recoveredValue9;
      }
      int recoveredValue10 = 0;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.spropp)(this)).spr_u2031_;
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            int recoveredValue15 = (recoveredValue11 + arg1);
            java.lang.Object[] recoveredValue16 = ((com.spire.presentation.packages.spropp)(this)).spr_u2026_;
            int recoveredValue17 = ((com.spire.presentation.packages.spropp)(this)).spr_u2031_;
            int recoveredValue18 = (recoveredValue17 - recoveredValue11);
            int recoveredValue19 = (recoveredValue18 - 1);
            java.lang.Object recoveredValue20 = recoveredValue16[recoveredValue19];
            int recoveredValue21 = recoveredValue11 + (1);
            ((java.lang.Object[])(arg0))[recoveredValue15] = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(recoveredValue21);
            recoveredValue11 = recoveredValue22;
            recoveredValue12 = recoveredValue23;
            continue looprecoveredValue13;
         }
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }

   private /* synthetic */ void spr_u06E9__u2522_() {
        if (this.spr_u2031_ == 0) {
            throw new IllegalStateException(sprmbka.spr_u2156__u201C_((String)"7t\u0006<\u0010h\u0002\u007f\b<\noCy\u000el\u0017eM"));
        }
    }
}
