package com.spire.presentation.packages;

@sprrsa
public class sprvtfa extends spryhea {
   private float spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private static final sprvtfa spr_u2031_ = new sprvtfa();

   public void spr_u2546__u201C__uFEFF__u2014_/* $VF was: spr╆“﻿— */(float f) {
      float f1 = f - this.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      this.spr_u203C_ += f1;
   }

   public void spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(float f, float f1) {
      this.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f);
      this.spr_u2514__u253F_/* $VF was: spr└┿ */(this.spr_u3181_() + f1);
   }

   public sprjqfa spr_u252F__u2013_/* $VF was: spr┯– */() {
      return new sprjqfa(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2578__u2019__uFEFF__u2014_/* $VF was: spr╸’﻿— */(float f, float f1) {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() <= f
         && f < this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         && this.spr_u3181_() <= f1
         && f1 < this.spr_u3181_() + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public void spr_u252C__u201C__uFEFF__u2014_/* $VF was: spr┬“﻿— */(sprvtfa sprvtfa) {
      sprvtfa.spr_u2020_ = this.spr_u2020_;
      sprvtfa.spr_u203C_ = this.spr_u203C_;
      sprvtfa.spr_u2026_ = this.spr_u2026_;
      sprvtfa.spr_u201D_ = this.spr_u201D_;
   }

   public void spr_u25A4__u2019__uFEFF__u2014_/* $VF was: spr▤’﻿— */(sprvtfa sprvtfa) {
      sprvtfa sprvtfax;
      sprvtfa sprvtfaxx = sprvtfax = spr_u2544__u2019__uFEFF__u2014_/* $VF was: spr╄’﻿— */(sprvtfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), this.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
         .spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      this.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprvtfax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u2514__u253F_/* $VF was: spr└┿ */(sprvtfax.spr_u3181_());
      this.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprvtfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprvtfaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u2020_ = f;
   }

   public void spr_u2556__u201C__uFEFF__u2014_/* $VF was: spr╖“﻿— */(sprjqfa sprjqfa) {
      this.spr_u252D__u2019__uFEFF__u2014_/* $VF was: spr┭’﻿— */(sprjqfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprjqfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      if (this.spr_u203C_ < 0.0F) {
         this.spr_u2026_ = this.spr_u2026_ + this.spr_u203C_;
         this.spr_u203C_ = -this.spr_u203C_;
      }

      if (this.spr_u2020_ < 0.0F) {
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u2020_;
         this.spr_u2020_ = -this.spr_u2020_;
      }
   }

   @Override
   public boolean equals(Object object) {
      sprvtfa sprvtfa;
      return !(object instanceof sprvtfa)
         ? false
         : (sprvtfa = ((sprvtfa)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() == this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
            && sprvtfa.spr_u3181_() == this.spr_u3181_()
            && sprvtfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
            && sprvtfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public float spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u3181_();
   }

   public static sprvtfa spr_u2518__u25A0_/* $VF was: spr┘■ */() {
      return spr_u2031_;
   }

   public void spr_u2583__u201C__uFEFF__u2014_/* $VF was: spr▃“﻿— */(float f) {
      float f1 = f - this.spr_u2026_;
      this.spr_u2026_ = f;
      this.spr_u203C_ -= f1;
   }

   public sprvtfa spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprvtfa sprvtfa = new sprvtfa();
      this.spr_u252C__u201C__uFEFF__u2014_/* $VF was: spr┬“﻿— */(sprvtfa);
      return sprvtfa;
   }

   public sprkofa spr_u2528__u2502_/* $VF was: spr┨│ */() {
      return new sprkofa(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u3181_());
   }

      public static com.spire.presentation.packages.sprvtfa spr_uFE34__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprvtfa arg0, com.spire.presentation.packages.sprvtfa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u222B__u00AC_();
      float recoveredValue6 = (recoveredValue4 + recoveredValue5);
      float recoveredValue7 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u222B__u00AC_();
      float recoveredValue9 = (recoveredValue7 + recoveredValue8);
      float recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue6), (float)(recoveredValue9));
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u3181_();
      float recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue12), (float)(recoveredValue13));
      float recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u3181_();
      float recoveredValue17 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue18 = (recoveredValue16 + recoveredValue17);
      float recoveredValue19 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u3181_();
      float recoveredValue20 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2525__uFEFF__u2014_();
      float recoveredValue21 = (recoveredValue19 + recoveredValue20);
      float recoveredValue22 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue18), (float)(recoveredValue21));
      float recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprvtfa recoveredValue27 = new com.spire.presentation.packages.sprvtfa((float)(recoveredValue3), (float)(recoveredValue15), (float)(((recoveredValue11 - recoveredValue3))), (float)(((recoveredValue23 - recoveredValue15))));
      return (com.spire.presentation.packages.sprvtfa)(recoveredValue27);
   }


   public sprvtfa(float f, float f1, float f2, float f3) {
      this.spr_u2026_ = f;
      this.spr_u201D_ = f1;
      this.spr_u203C_ = f2;
      this.spr_u2020_ = f3;
   }

   public void spr_u2031__u201C__uFEFF__u2014_/* $VF was: spr‱“﻿— */(float f) {
      float f1 = f - this.spr_u2518__u250A_/* $VF was: spr┘┊ */();
      this.spr_u2020_ += f1;
   }

   public boolean spr_u2542__u201C__uFEFF__u2014_/* $VF was: spr╂“﻿— */(sprvtfa sprvtfa) {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() <= sprvtfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
         && sprvtfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprvtfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
            <= this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         && this.spr_u3181_() <= sprvtfa.spr_u3181_()
         && sprvtfa.spr_u3181_() + sprvtfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() <= this.spr_u3181_() + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0.0F ? this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() <= 0.0F : true;
   }

   @Override
   public int hashCode() {
      return (int)(
         (long)this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
            ^ ((long)this.spr_u3181_() << 13 & 4294967295L | (long)this.spr_u3181_() >> 19)
            ^ ((long)this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() << 26 & 4294967295L | (long)this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() >> 6)
            ^ ((long)this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() << 7 & 4294967295L | (long)this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() >> 25)
      );
   }

   public float spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u203C_ = f;
   }

   public boolean spr_u2586__u201C__uFEFF__u2014_/* $VF was: spr▆“﻿— */(sprkofa sprkofa) {
      return this.spr_u2578__u2019__uFEFF__u2014_/* $VF was: spr╸’﻿— */(sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprkofa.spr_u3181_());
   }

   public void spr_u2153__u2019__uFEFF__u2014_/* $VF was: spr⅓’﻿— */(sprjqfa sprjqfa) {
      this.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprjqfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      this.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprjqfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

      public static boolean spr_u2156__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprvtfa arg0, com.spire.presentation.packages.sprvtfa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u3181_();
         float recoveredValue4 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u3181_();
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (recoveredValue5 != 0) {
            return ((0 & 1) != 0);
         } else {
            float recoveredValue6 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u222B__u00AC_();
            float recoveredValue7 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u222B__u00AC_();
            int recoveredValue8 = (recoveredValue6 > recoveredValue7 ? 1 : recoveredValue6 == recoveredValue7 ? 0 : -1);
            if (recoveredValue8 != 0) {
               return ((0 & 1) != 0);
            } else {
               float recoveredValue9 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2525__uFEFF__u2014_();
               float recoveredValue10 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2525__uFEFF__u2014_();
               int recoveredValue11 = (recoveredValue9 > recoveredValue10 ? 1 : recoveredValue9 == recoveredValue10 ? 0 : -1);
               if (!(recoveredValue11 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
   }


   @Override
   public String toString() {
      sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = this.spr_u2026_;
      aobject[1] = this.spr_u201D_;
      aobject[2] = this.spr_u203C_;
      aobject[3] = this.spr_u2020_;
      return sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, "{{X={0}, Y={1}, Width={2}, Height={3}}}", aobject);
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u203C_;
   }

   public static sprvtfa spr_u257F__u2019__uFEFF__u2014_/* $VF was: spr╿’﻿— */(float f, float f1, float f2, float f3) {
      return new sprvtfa(f, f1, f2 - f, f3 - f1);
   }

   public float spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u3181_() + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

      public static boolean spr_u25A0__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprvtfa arg0, com.spire.presentation.packages.sprvtfa arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprvtfa)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public float spr_u3181_() {
      return this.spr_u201D_;
   }

   public void spr_u252D__u2019__uFEFF__u2014_/* $VF was: spr┭’﻿— */(float f, float f1) {
      this.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f);
      this.spr_u2514__u253F_/* $VF was: spr└┿ */(this.spr_u3181_() - f1);
      this.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F * f);
      this.spr_u2581__u2539_/* $VF was: spr▁┹ */(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F * f1);
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

      public static com.spire.presentation.packages.sprvtfa spr_u2544__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprvtfa arg0, com.spire.presentation.packages.sprvtfa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u222B__u00AC_();
      float recoveredValue6 = (recoveredValue4 + recoveredValue5);
      float recoveredValue7 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u222B__u00AC_();
      float recoveredValue9 = (recoveredValue7 + recoveredValue8);
      float recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue6), (float)(recoveredValue9));
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u3181_();
      float recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue12), (float)(recoveredValue13));
      float recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u3181_();
      float recoveredValue17 = ((com.spire.presentation.packages.sprvtfa)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue18 = (recoveredValue16 + recoveredValue17);
      float recoveredValue19 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u3181_();
      float recoveredValue20 = ((com.spire.presentation.packages.sprvtfa)(arg1)).spr_u2525__uFEFF__u2014_();
      float recoveredValue21 = (recoveredValue19 + recoveredValue20);
      float recoveredValue22 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue18), (float)(recoveredValue21));
      float recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue11 > recoveredValue3 ? 1 : recoveredValue11 == recoveredValue3 ? 0 : -1);
      if (recoveredValue24 < 0) {
         com.spire.presentation.packages.sprvtfa recoveredValue25 = com.spire.presentation.packages.sprvtfa.spr_u2031_;
         return (com.spire.presentation.packages.sprvtfa)(recoveredValue25);
      } else {
         int recoveredValue26 = (recoveredValue23 > recoveredValue15 ? 1 : recoveredValue23 == recoveredValue15 ? 0 : -1);
         if (!(recoveredValue26 < 0)) {
            com.spire.presentation.packages.sprvtfa recoveredValue30 = new com.spire.presentation.packages.sprvtfa((float)(recoveredValue3), (float)(recoveredValue15), (float)(((recoveredValue11 - recoveredValue3))), (float)(((recoveredValue23 - recoveredValue15))));
            return (com.spire.presentation.packages.sprvtfa)(recoveredValue30);
         }
         com.spire.presentation.packages.sprvtfa recoveredValue31 = com.spire.presentation.packages.sprvtfa.spr_u2031_;
         return (com.spire.presentation.packages.sprvtfa)(recoveredValue31);
      }
   }


   public void spr_u203C__u201C__uFEFF__u2014_/* $VF was: spr‼“﻿— */(float f) {
      float f1 = f - this.spr_u201D_;
      this.spr_u201D_ = f;
      this.spr_u2020_ -= f1;
   }

   public float spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
   }

      public static com.spire.presentation.packages.sprvtfa spr_u2247__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue6 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue4), (float)(recoveredValue5));
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
      float recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue8), (float)(recoveredValue9));
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
      float recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue12), (float)(recoveredValue13));
      float recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprvtfa recoveredValue16 = com.spire.presentation.packages.sprvtfa.spr_u257F__u2019__uFEFF__u2014_((float)(recoveredValue3), (float)(recoveredValue11), (float)(recoveredValue7), (float)(recoveredValue15));
      return (com.spire.presentation.packages.sprvtfa)(recoveredValue16);
   }


   public boolean spr_u232C__u201C__uFEFF__u2014_/* $VF was: spr⌬“﻿— */(sprvtfa sprvtfa) {
      return sprvtfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         && this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < sprvtfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprvtfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         && sprvtfa.spr_u3181_() < this.spr_u3181_() + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         && this.spr_u3181_() < sprvtfa.spr_u3181_() + sprvtfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public void spr_u2444__u201C__uFEFF__u2014_/* $VF was: spr⑄“﻿— */(sprkofa sprkofa) {
      this.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      this.spr_u2514__u253F_/* $VF was: spr└┿ */(sprkofa.spr_u3181_());
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u250D__u201C__uFEFF__u2014_/* $VF was: spr┍“﻿— */(sprkofa sprkofa) {
      this.spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprkofa.spr_u3181_());
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u201D_ = f;
   }

   public sprvtfa() {
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2020_;
   }

   public static sprvtfa spr_u25A6__u2019__uFEFF__u2014_/* $VF was: spr▦’﻿— */(sprvtfa sprvtfa, float f, float f1) {
      sprvtfa sprvtfax = sprvtfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      sprvtfax.spr_u252D__u2019__uFEFF__u2014_/* $VF was: spr┭’﻿— */(f, f1);
      return sprvtfax;
   }

   public sprvtfa(sprkofa sprkofa, sprjqfa sprjqfa) {
      this.spr_u2026_ = sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = sprkofa.spr_u3181_();
      this.spr_u203C_ = sprjqfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2020_ = sprjqfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

      public static boolean spr_u2122__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprvtfa arg0, com.spire.presentation.packages.sprvtfa arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprvtfa.spr_u2156__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprvtfa)(arg0), (com.spire.presentation.packages.sprvtfa)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprvtfa spr_u2509__u201C__uFEFF__u2014_/* $VF was: spr┉“﻿— */(sprcrfa sprcrfa) {
      return new sprvtfa(sprcrfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprcrfa.spr_u3181_(), sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprvtfa recoveredValue0 = (com.spire.presentation.packages.sprvtfa)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprvtfa)(this)).spr_u252C__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvtfa)(recoveredValue0));
      return;
   }

}
