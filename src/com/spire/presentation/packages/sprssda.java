package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprssda extends sprcvda {
   public sprsuja spr_u2026_;
   public sprzrda spr_u203C_;
   public sprsuja spr_u201D_;
   public sprzrda spr_u2031_;

   @Override
   public void spr_u2102__u2018_/* $VF was: sprℂ‘ */() {
      float f = 0.5522848F;
      float f1 = this.spr_u201C_;
      float f2 = this.spr_u201C_ * f;
      float f3 = this.spr_u2026_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      float f4 = this.spr_u2026_.spr_u3181_();
      ((sprcvda)this).spr_u2026_.spr_u2584__u2018_/* $VF was: spr▄‘ */(f3, f4);
      ((sprcvda)this).spr_u2026_.spr_u250B__u2019_/* $VF was: spr┋’ */(f3, f4, f3 + f2, f4, f3 + f1, f4 + f1 - f2, f3 + f1, f4 + f1);
      ((sprcvda)this).spr_u2026_.spr_u250B__u2019_/* $VF was: spr┋’ */(f3 + f1, f4 + f1, f3 + f1, f4 + f1 + f2, f3 + f2, f4 + 2.0F * f1, f3, f4 + 2.0F * f1);
      ((sprcvda)this).spr_u2026_.spr_u250B__u2019_/* $VF was: spr┋’ */(f3, f4 + 2.0F * f1, f3 - f2, f4 + 2.0F * f1, f3 - f1, f4 + f1 + f2, f3 - f1, f4 + f1);
      ((sprcvda)this).spr_u2026_.spr_u250B__u2019_/* $VF was: spr┋’ */(f3 - f1, f4 + f1, f3 - f1, f4 + f1 - f2, f3 - f2, f4, f3, f4);
   }

   public sprzrda spr_u2109__u2121_/* $VF was: spr℉℡ */(Iterator<spraaea> iterator) {
      sprsuja sprsujaxxx = null;
      int i = 0;
      sprsuja sprsujax = null;

      for (sprsuja sprsujaxx = sprsujaxxx; sprsujaxx == null && iterator.hasNext(); sprsujaxx = sprsujaxxx) {
         spraaea spraaea = (spraaea)iterator.next();
         i++;
         sprsuja sprsujaxxx__local33_18 = spraaea.spr_u2521__u2121_/* $VF was: spr┡℡ */();
         sprsuja[] asprsuja;
         if (sprsujax != null
            && (asprsuja = spr_u06E9__u2121_/* $VF was: spr۩℡ */(sprsujax, sprsujaxxx__local33_18, this.spr_u201D_, this.spr_u201C_)).length > 0
            && (
               Float.isNaN((sprsujaxxx__local33_18 = asprsuja[asprsuja.length - 1]).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) || Float.isNaN(sprsujaxxx__local33_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
            )) {
            sprsujaxxx__local33_18 = null;
         }

         sprsujax = sprsujaxxx__local33_18;
      }

      return new sprzrda(sprsujaxxx, sprsujaxxx == null ? i : i - 1);
   }

      public void spr_u2327__u2121_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprcvda)(this)).spr_u201C_;
      float recoveredValue1 = recoveredValue0;
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue5 = recoveredValue4;
      float recoveredValue6 = recoveredValue3;
      float recoveredValue7 = (recoveredValue5 - recoveredValue1);
      float recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprsuja recoveredValue10 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue3), (float)(recoveredValue5));
      ((com.spire.presentation.packages.sprssda)(this)).spr_u201D_ = recoveredValue10;
      com.spire.presentation.packages.sprsuja recoveredValue12 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue6), (float)(recoveredValue8));
      ((com.spire.presentation.packages.sprssda)(this)).spr_u2026_ = recoveredValue12;
      return;
   }


      public sprssda(float arg0, com.spire.presentation.packages.sprlea arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3, com.spire.presentation.packages.sprsuja arg4, com.spire.presentation.packages.sprsuja arg5) {
      super((float)(arg0), (com.spire.presentation.packages.sprlea)(arg1), (com.spire.presentation.packages.sprsuja)(arg2), (com.spire.presentation.packages.sprsuja)(arg3), (com.spire.presentation.packages.sprsuja)(arg4), (com.spire.presentation.packages.sprsuja)(arg5));
      return;
   }


   private static /* synthetic */ sprsuja[] spr_u06E9__u2121_(sprsuja origin, sprsuja first, sprsuja second, float radius) {
      float dx1 = first.spr_u2546__uFEFF__u2014_() - origin.spr_u2546__uFEFF__u2014_();
      float dy1 = first.spr_u3181_() - origin.spr_u3181_();
      float dx2 = second.spr_u2546__uFEFF__u2014_() - origin.spr_u2546__uFEFF__u2014_();
      float dy2 = second.spr_u3181_() - origin.spr_u3181_();
      float a = dx1 * dx1 + dy1 * dy1;
      float b = dx1 * dx2 + dy1 * dy2;
      float c = dx2 * dx2 + dy2 * dy2 - radius * radius;
      float q = b / a;
      float w = c / a;
      float discriminant = q * q - w;
      if (discriminant < 0.0F) {
         return new sprsuja[0];
      }
      float root = (float)Math.sqrt((double)discriminant);
      float t1 = -q + root;
      float t2 = -q - root;
      sprsuja firstIntersection = new sprsuja(origin.spr_u2546__uFEFF__u2014_() - dx1 * t1, origin.spr_u3181_() - dy1 * t1);
      if (discriminant == 0.0F) {
         return new sprsuja[]{firstIntersection};
      }
      sprsuja secondIntersection = new sprsuja(origin.spr_u2546__uFEFF__u2014_() - dx1 * t2, origin.spr_u3181_() - dy1 * t2);
      return new sprsuja[]{firstIntersection, secondIntersection};
   }

}
