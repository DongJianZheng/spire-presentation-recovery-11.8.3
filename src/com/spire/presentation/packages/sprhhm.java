package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlm;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprppr;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprwob;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
public class sprhhm extends sprqqe implements sprlm {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public sprco spr_u201D_;
   public int spr_u2031_;

   public sprhhm(int i, sprco sprco) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprco;
   }

   public sprhhm(sprnvm sprnvm) {
      this.spr_u2031_ = sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */();
      if (this.spr_u2031_ == 0) {
         this.spr_u201D_ = spraem.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
      } else {
         this.spr_u201D_ = spridn.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   public static sprhhm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true));
   }

   @Override
   public String toString() {
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(
         sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001e\u0014\u0003\u0015\u001e\u0005\u0002\u0013\u001e\b\u00197\u0018\u000e\u0019\u00139\u0006\u001a\u0002MG,")
      );
      stringbuffer.append(s);
      StringBuffer stringbuffer1;
      if (this.spr_u2031_ == 0) {
         stringbuffer1 = stringbuffer;
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("&C,Z\u000eW-S"), this.spr_u201D_.toString());
      } else {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(
            stringbuffer,
            s,
            sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0006\u001a\u0002%\u0002\u001b\u0006\u0003\u000e\u0001\u0002#\b45;.\u0004\u0014\u0002\u0002\u0005"),
            this.spr_u201D_.toString()
         );
         stringbuffer1 = stringbuffer;
      }

      stringbuffer1.append("]");
      stringbuffer.append(s);
      return stringbuffer.toString();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u2031_, this.spr_u201D_);
   }

   public sprco spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static sprhhm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprhhm) {
         return (sprhhm)object;
      } else if (object instanceof sprnvm) {
         return new sprhhm((sprnvm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("C.].Y7X`Y\"\\%U4\u0016)X`P!U4Y2Oz\u0016"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprhhm(spraem spraem) {
      this(0, spraem);
   }

   private /* synthetic */ void spr_u2046__u21AE_(StringBuffer arg0, String arg1, String arg2, String arg3) {
        String string = "    ";
        arg0.append(string);
        arg0.append(arg2);
        arg0.append(":");
        arg0.append(arg1);
        arg0.append(string);
        arg0.append(string);
        arg0.append(arg3);
        arg0.append(arg1);
    }
}
