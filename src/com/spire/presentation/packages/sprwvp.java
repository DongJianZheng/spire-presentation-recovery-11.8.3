package com.spire.presentation.packages;


import com.spire.presentation.packages.spriwp;
import com.spire.presentation.packages.sprmtp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprstp;
import com.spire.presentation.packages.sprtbq;
import com.spire.presentation.packages.spruqr;
import com.spire.presentation.packages.sprvrp;
import com.spire.presentation.packages.sprvtp;
import com.spire.presentation.packages.sprvwp;
import java.util.zip.Inflater;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class sprwvp {
   private final sprsia spr_u203C_;
   private final spriwp spr_u201D_;
   private int spr_u2031_;

   public List<sprstp> spr_u251A__u2536_/* $VF was: spr┚┶ */(int i) throws IOException {
      this.spr_u2031_ += i;
      int j;
      if ((j = this.spr_u203C_.spr_u2519__u00AC_/* $VF was: spr┙¬ */()) < 0) {
         throw new IOException(
            new StringBuilder().insert(0, spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u007f\u001ch\u0014x>l!k\u0018x\u0002*M*A0Q")).append(j).toString()
         );
      }

      if (j > 1024) {
         throw new IOException(new StringBuilder().insert(0, sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")j*}\"m\by\u0017~.m4?y?v/u+}?")).append(j).toString());
      }

      ArrayList arraylist = new ArrayList(j);

      int k;
      for (int l = k = 0; l < j; l = k) {
         sprvrp sprvrpx = this.spr_u2554__u00AC_/* $VF was: spr╔¬ */().spr_u21A1__u2536_/* $VF was: spr↡┶ */();
         sprvrp sprvrpx__local30_17 = this.spr_u2554__u00AC_/* $VF was: spr╔¬ */();
         if (sprvrpx__local30_17.spr_u2339_/* $VF was: spr⌹ */() == 0) {
            throw new IOException(spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0010g\u0014$\u0002c\u000boQ7L*A"));
         }

         k++;
         arraylist.add(new sprstp(sprvrpx__local30_17, sprvrpx__local30_17));
      }

      this.spr_u25D0__u2536_/* $VF was: spr◐┶ */();
      return arraylist;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u203C_.close();
   }

   public sprwvp(sprsia sprsia) {
      sprmtp sprmtp = new sprmtp(this, sprsia);
      sprvtp sprvtp = new sprvtp(this);
      this.spr_u201D_ = new spriwp(sprmtp, sprvtp);
      this.spr_u203C_ = sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(this.spr_u201D_);
   }

   private /* synthetic */ sprvrp spr_u2554__u00AC_() throws IOException {
        sprwvp sprwvp2 = this;
        int n = sprwvp2.spr_u203C_.spr_u2519__u00AC_();
        return sprwvp2.spr_u203C_.spr_u232E__u00A9_((long)n);
    }

   public static /* synthetic */ int spr_u222D__u2536_(sprwvp arg0) {
        return arg0.spr_u2031_;
    }

   public static int spr_u2533__u2536_(com.spire.presentation.packages.sprwvp arg0, long arg1) {
      int recoveredValue0 = arg0.spr_u2031_;
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (recoveredValue1 - arg1);
      int recoveredValue3 = (int)(recoveredValue2);
      arg0.spr_u2031_ = recoveredValue3;
      return (int)(recoveredValue3);
   }

   private void spr_u25D0__u2536_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvp)(this)).spr_u2031_;
      if (recoveredValue0 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.spriwp recoveredValue1 = ((com.spire.presentation.packages.sprwvp)(this)).spr_u201D_;
         boolean recoveredValue2 = ((com.spire.presentation.packages.spriwp)(recoveredValue1)).spr_u2327__u2536_();
         int recoveredValue3 = ((com.spire.presentation.packages.sprwvp)(this)).spr_u2031_;
         if (!(recoveredValue3 == 0)) {
            java.io.IOException recoveredValue13 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtbq.spr_u2156__u201C_((java.lang.String)(("|(r7m\"l4z#S.r.kg!g/}?"))))))))).append((int)((((com.spire.presentation.packages.sprwvp)(this)).spr_u2031_)))))).toString())));
            throw recoveredValue13;
         }
         return;
      }
   }
}
