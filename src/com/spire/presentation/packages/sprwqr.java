package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwqr extends sprljr {
   private float spr_u00A9_;
   private int spr_u2019_ = 0;
   private float spr_u00B6_;
   private float spr_u201C_;
   private float spr_u2018_;
   private boolean spr_u2020_;
   private float spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_ = 360;

   public boolean spr_uFE34__u253D_/* $VF was: spr︴┽ */() {
      return this.spr_u203C_;
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u2018_ = f;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u2512__u253D_/* $VF was: spr┒┽ */() {
      return this.spr_u2020_;
   }

   public float spr_u2444__u253D_/* $VF was: spr⑄┽ */() {
      return this.spr_u2026_;
   }

   public void spr_u257F__u253C_/* $VF was: spr╿┼ */(int i) {
      this.spr_u2019_ = i;
   }

   public void spr_u251A__u253D_/* $VF was: spr┚┽ */(float f) {
      this.spr_u00B6_ = f;
   }

   public sprwqr(sprcir sprcir) {
      this.spr_u201C_ = 100.0F;
      this.spr_u2018_ = 100.0F;
      this.spr_u00A9_ = 0.0F;
      this.spr_u00B6_ = 0.0F;
      this.spr_u2026_ = 0.0F;
      this.spr_u2031_ = 360;
      this.spr_u2592__u253C_/* $VF was: spr▒┼ */(sprwir.spr_u2018_);
      this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(sprior.spr_u203C_);
      Iterator iterator = sprcir.spr_u25D1_/* $VF was: spr◑ */().iterator();

      while (iterator.hasNext()) {
         sprhlr a;
         if ((a = (sprhlr)iterator.next()).spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u232D_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2020_ = sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000M\u000eO\u0006q\u0000U\t").equals(a.spr_u2540_/* $VF was: spr╀ */());
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u2510_.spr_u2540_/* $VF was: spr╀ */()) {
            try {
               double ax;
               if ((ax = Double.parseDouble(a.spr_u2540_/* $VF was: spr╀ */())) >= -32768.0 && ax <= 32767.0) {
                  this.spr_u2019_ = sprpkja.spr_u253B__u2444__uFEFF__u2014_/* $VF was: spr┻⑄﻿— */(Math.round(ax)) % 360;
               }
            } catch (Exception exception) {
            }
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */()) {
            try {
               double d1;
               if ((d1 = Double.parseDouble(a.spr_u2540_/* $VF was: spr╀ */())) >= -32768.0 && d1 <= 32767.0) {
                  this.spr_u2031_ = sprpkja.spr_u253B__u2444__uFEFF__u2014_/* $VF was: spr┻⑄﻿— */(Math.round(d1)) % 360;
               }
            } catch (Exception exception1) {
            }
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u21A1_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u201D_ = sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Z\u0016F\u0004").equals(a.spr_u2540_/* $VF was: spr╀ */());
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u233A_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u203C_ = sprxjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007o\u000eE\u0004").equals(a.spr_u2540_/* $VF was: spr╀ */());
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u232B_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(this.spr_uFE3B__u253C_/* $VF was: spr︻┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         }

         if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u203B_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2592__u253C_/* $VF was: spr▒┼ */(this.spr_u2509__u253C_/* $VF was: spr┉┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         }
      }
   }

   public float spr_u232B__u253D_/* $VF was: spr⌫┽ */() {
      return this.spr_u00A9_;
   }

   public boolean spr_u2042__u253D_/* $VF was: spr⁂┽ */() {
      return this.spr_u201D_;
   }

   public void spr_u2020__u253C_/* $VF was: spr†┼ */(float f) {
      this.spr_u00A9_ = f;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u201C_ = f;
   }

   public int spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u2019_;
   }

   public float spr_u2023__u253C_/* $VF was: spr‣┼ */() {
      return this.spr_u00B6_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u2538__u253C_/* $VF was: spr┸┼ */(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u2528__u253C_/* $VF was: spr┨┼ */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u224B__u253C_/* $VF was: spr≋┼ */() {
      return this.spr_u2031_;
   }
}
