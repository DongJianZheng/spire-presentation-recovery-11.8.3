package com.spire.presentation.packages;

public class sprplda {
   public String spr_u203C_;
   public sprosda spr_u201D_;
   public boolean spr_u2031_;

   public String spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public void spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      int i = this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() >> 3;
      int j = this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() - (i << 3);
      byte b0 = 0;

      int k;
      for (int l = k = 0; l < i; b0 += 8) {
         this.spr_u00AC__u215E_/* $VF was: spr¬⅞ */(sprghha, 8, b0);
         l = ++k;
      }

      this.spr_u00AC__u215E_/* $VF was: spr¬⅞ */(sprghha, j, b0);
      return sprghha.toString();
   }

   @Override
   public boolean equals(Object object) {
      if (object == null) {
         return false;
      }

      sprplda sprplda = object instanceof sprplda ? (sprplda)object : null;
      if (sprplda == null) {
         return false;
      }

      if (this.spr_u2031_ != sprplda.spr_u2031_) {
         return false;
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u203C_, sprplda.spr_u203C_)) {
         return false;
      }

      if (this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() != sprplda.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */(); j = ++i) {
         if (this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i) != sprplda.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)) {
            return false;
         }
      }

      return true;
   }

   public boolean spr_u257B__u250E_/* $VF was: spr╻┎ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode();
   }

   public sprplda(sprplda sprplda) {
      if (sprplda == null) {
         throw new sprkyja("extension");
      }

      if (sprplda.spr_u2540_/* $VF was: spr╀ */() != null
         && sprplda.spr_u2540_/* $VF was: spr╀ */().spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 4
         && sprplda.spr_u2540_/* $VF was: spr╀ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1) {
         this.spr_u203C_ = sprplda.spr_u232B__u2013_/* $VF was: spr⌫– */();
         this.spr_u2031_ = sprplda.spr_u257B__u250E_/* $VF was: spr╻┎ */();
         this.spr_u201D_ = sprplda.spr_u2540_/* $VF was: spr╀ */();
         this.spr_u258C__u215D_/* $VF was: spr▌⅝ */();
      } else {
         String s = sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("_g`hz`r)N'#9/)sqblxz\u007ffx'");
         Object[] aobject = new Object[0];
         boolean flag = true;
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public sprplda(sprosda sprosda) {
      if (sprosda.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48 || sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 2) {
         String s = sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")O\u0016@\fH\u0004\u00018\u000fU\u0011Y\u0001\u0005Y\u0014D\u000eR\tN\u000e\u000f");
         Object[] aobject = new Object[0];
         boolean flag = true;
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 6) {
         String s1 = sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("_g`hz`r)N'#9/)sqblxz\u007ffx'");
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
      }

      sprplda sprplda;
      label33: {
         this.spr_u203C_ = sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         this.spr_u2031_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 1
            && (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */()[0] & 255) == 255;
         this.spr_u201D_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
         label32:
         if (this.spr_u201D_.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 4 && this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() > 0 && this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
            try {
               sprosda sprosdax = new sprosda(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
               this.spr_u201D_.spr_u25A5__u232D_/* $VF was: spr▥⌭ */(null);
               this.spr_u201D_.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdax);
            } catch (Exception exception) {
               break label32;
            }

            sprplda = this;
            break label33;
         }

         sprplda = this;
      }

      sprplda.spr_u258C__u215D_/* $VF was: spr▌⅝ */();
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      sprosda sprosda;
      (sprosda = new sprosda((byte)48)).spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprvuda.spr_u222B__u215E_/* $VF was: spr∫⅞ */(this.spr_u203C_));
      if (this.spr_u2031_) {
         byte[] abyte = new byte[1];
         boolean flag = true;
         abyte[0] = -1;
         sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)1, abyte));
      }

      this.spr_u25D0__u2510_/* $VF was: spr◐┐ */();
      sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(this.spr_u201D_);
      return sprosda;
   }

   public sprosda spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u25D0__u2510_/* $VF was: spr◐┐ */();
      }

      return this.spr_u201D_;
   }

   public void spr_u258C__u215D_/* $VF was: spr▌⅝ */() {
   }

   public sprplda() {
      this.spr_u2031_ = false;
   }

   public void spr_u251E__u2031_/* $VF was: spr┞‱ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   private void spr_u00AC__u215E_(sprghha arg0, int arg1, int arg2) {
      byte[] var4 = this.spr_u201D_.spr_u2540_();
      int var5 = arg2;

      int var6;
      for(int var10000 = var6 = 0; var10000 < 8; var10000 = var6) {
         if (var6 < arg1) {
            byte var10001 = var4[var5];
            String var10002 = sprciaa.spr_u2156__u201C_("8\u0013");
            ++var5;
            arg0.spr_u253F__u2523_(sprlyja.spr_u2026__u222E__uFEFF__u2014_(var10001, var10002, sprvfja.spr_u2042__u2243__uFEFF__u2014_()));
            arg0.spr_u253F__u2523_(" ");
         } else {
            arg0.spr_u253F__u2523_(sprnli.spr_u2156__u201C_(")6)"));
         }

         ++var6;
      }

      arg0.spr_u253F__u2523_("  ");
      var5 = arg2;
      var6 = 0;

      for(int var10 = var6; var10 < arg1; var10 = var6) {
         byte var7;
         var10 = var7 = var4[var5];
         ++var5;
         if ((var10 & 255) < 32) {
            arg0.spr_u253F__u2523_(".");
         } else {
            arg0.spr_u257D__u2523_(sprpkja.spr_u251F__u2440__uFEFF__u2014_(var7));
         }

         ++var6;
      }

      arg0.spr_u253F__u2523_(sprbcja.spr_u2026_);
   }
}
