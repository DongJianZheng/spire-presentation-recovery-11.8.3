package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprauq;
import com.spire.presentation.packages.sprere;
import com.spire.presentation.packages.sprhse;
import com.spire.presentation.packages.sprkj;
import com.spire.presentation.packages.sprkra;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.spryee;
import com.spire.presentation.packages.spryte;
import com.spire.presentation.AppException;

public class sprtae extends sprkra implements sprkj {
   public spra spr_u2026_;
   public int spr_u203C_;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public sprtae(spryee spryee) {
      this(0, spryee);
   }

   public sprtae(int i, spra spra) {
      this.spr_u203C_ = i;
      this.spr_u2026_ = spra;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprhse(false, this.spr_u203C_, this.spr_u2026_);
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public spra spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public sprtae(spryte spryte) {
      this.spr_u203C_ = spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */();
      if (this.spr_u203C_ == 0) {
         this.spr_u2026_ = spryee.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
      } else {
         this.spr_u2026_ = sprere.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
      }
   }

   @Override
   public String toString() {
      String s = System.getProperty(sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("w$u(5>~=z?z9t?"));
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("a)V4W)G5Q)J.u/L.Q\u000eD-@z\u0005\u001b"));
      stringbuffer.append(s);
      StringBuffer stringbuffer1;
      if (this.spr_u203C_ == 0) {
         stringbuffer1 = stringbuffer;
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(stringbuffer, s, sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}8w!U,v("), this.spr_u2026_.toString());
      } else {
         this.spr_u2046__u21AE_/* $VF was: spr⁆↮ */(
            stringbuffer, s, AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */(".D-@\u0012@,D4L6@\u0014J\u0003w\fl3V5@2"), this.spr_u2026_.toString()
         );
         stringbuffer1 = stringbuffer;
      }

      stringbuffer1.append("]");
      stringbuffer.append(s);
      return stringbuffer.toString();
   }

   public static sprtae spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtae) {
         return (sprtae)object;
      } else if (object instanceof spryte) {
         return new sprtae((spryte)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u&u\"l#;\"y'~.omr#;+z.o\"i4!m")).append(object.getClass().getName()).toString()
         );
      }
   }

   public static sprtae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true));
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
