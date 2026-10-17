package com.spire.presentation.packages;


import com.spire.presentation.packages.spravr;
import com.spire.presentation.packages.sprbbo;
import com.spire.presentation.packages.sprecia;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spruao;
@sprtea
public class sprrdo extends spruao {
   private boolean spr_u00A7_;
   private static final int spr_u2046_ = 8;
   private static final int spr_u2122_ = 1;
   private int spr_u2021_;
   private boolean spr_u2022_;
   private static final int spr_u00AE_ = 1;
   private boolean spr_u00A9_;
   private static final String spr_u2019_ = "/Colors";
   private static final String spr_u00B6_ = "/BitsPerComponent";
   private int spr_u201C_;
   private static final String spr_u2018_ = "/Predictor";
   private boolean spr_u2020_;
   private static final String spr_u2026_ = "/Columns";
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = 10;

   @sprtea
   @Override
   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("x'\r<\u0013\u000e4\u00043\u000e");
   }

   @sprtea
   public void spr_u2021__u2510_/* $VF was: spr‡┐ */(int i) {
      if (i != 8) {
         this.spr_u201D_ = i;
         this.spr_u2020_ = true;
      }
   }

   @sprtea
   public int spr_u2020__u250D_/* $VF was: spr†┍ */() {
      return this.spr_u2021_;
   }

   @sprtea
   public void spr_u203C__u250D_/* $VF was: spr‼┍ */(int i) {
      if (i != 1) {
         this.spr_u2021_ = i;
         this.spr_u2022_ = true;
      }
   }

   @sprtea
   public void spr_u2247__u2510_/* $VF was: spr≇┐ */(int i) {
      if (i != 1) {
         this.spr_u201C_ = i;
         this.spr_u203C_ = true;
      }
   }

   public void spr_u2508__u250D_/* $VF was: spr┈┍ */(boolean i) {
      this.spr_u00A7_ = (boolean)i;
      this.spr_u00A9_ = true;
   }

   public sprrdo() {
      this.spr_u2021_ = 1;
      this.spr_u201C_ = 1;
      this.spr_u201D_ = 8;
   }

   @sprtea
   @Override
   public spreen spr_uFEFF__u2014__u2510_/* $VF was: spr﻿—┐ */(spreen spreen) {
      this.spr_u2524__u2510_/* $VF was: spr┤┐ */();
      return this.spr_u2031_ == 1 ? new sprbbo(spreen) : new sprbbo(spreen, this.spr_u2031_, this.spr_u2021_, this.spr_u201C_, this.spr_u201D_);
   }

   @sprtea
   @Override
   public String spr_u2529__u2510_/* $VF was: spr┩┐ */() {
      this.spr_u2524__u2510_/* $VF was: spr┤┐ */();
      if (this.spr_u2031_ != 1) {
         StringBuilder stringbuilder = new StringBuilder();
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spravr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z"));
         String s = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010g\u0016w\u0010f\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = "/Predictor";
         aobject[1] = this.spr_u2031_;
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
         if (this.spr_u2022_) {
            s = spravr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\t;\u0019=\b;");
            aobject = new Object[2];
            flag = true;
            aobject[0] = "/Colors";
            aobject[1] = this.spr_u2021_;
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
         }

         if (this.spr_u203C_) {
            s = sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010g\u0016w\u0010f\u0016");
            aobject = new Object[2];
            flag = true;
            aobject[0] = "/Columns";
            aobject[1] = this.spr_u201C_;
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
         }

         if (this.spr_u2020_) {
            s = spravr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\t;\u0019=\b;");
            aobject = new Object[2];
            flag = true;
            aobject[0] = "/BitsPerComponent";
            aobject[1] = this.spr_u201D_;
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
         }

         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprecia.spr_u2156__u201C_/* $VF was: spr⅖“ */("iU"));
         return stringbuilder.toString();
      } else {
         return null;
      }
   }

   @sprtea
   public int spr_u233E__u250B_/* $VF was: spr⌾┋ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public int spr_u3027__u2243_/* $VF was: spr〧≃ */() {
      return this.spr_u201C_;
   }

   private /* synthetic */ void spr_u2524__u2510_() {
        if (this.spr_u00A9_ || this.spr_u2022_ || this.spr_u2020_ || this.spr_u203C_) {
            if (this.spr_u00A7_) {
                if (this.spr_u2021_ >= 3) {
                    this.spr_u2031_ = 14;
                    return;
                }
                this.spr_u2031_ = 1;
                return;
            }
            if (this.spr_u2021_ >= 3) {
                this.spr_u2031_ = 15;
                return;
            }
            this.spr_u2031_ = 1;
        }
    }
}
