package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcmm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdmp;
import com.spire.presentation.packages.sprgkm;
import com.spire.presentation.packages.sprjkm;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlm;
import com.spire.presentation.packages.sprlsm;
import com.spire.presentation.packages.sprnlm;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprpwz;
import com.spire.presentation.packages.sprqqe;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
public class sprbpm extends sprqqe implements sprlm {
   public sprco spr_u2031_;

   public sprbpm(sprcmm sprcmm) {
      this.spr_u2031_ = new sprycn(false, 3, sprcmm);
   }

   public sprco spr_u2154__uFE3B_/* $VF was: spr⅔︻ */() {
      if (!(this.spr_u2031_ instanceof sprnvm)) {
         return sprlsm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
      }

      sprnvm sprnvm;
      switch ((sprnvm = (sprnvm)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 1:

            return sprnlm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
         case 2:
            return this.spr_u25A0__u2500_/* $VF was: spr■─ */(sprnvm);
         case 3:
            return sprcmm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
         case 4:
            return sprjkm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
         default:
            throw new IllegalStateException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%m;m?t>#$b7"));
      }
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      if (!(this.spr_u2031_ instanceof sprnvm)) {
         return sprlsm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_).spr_u201D_/* $VF was: spr” */();
      }

      sprnvm sprnvm;
      switch ((sprnvm = (sprnvm)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 1:

            return sprnlm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false).spr_u201D_/* $VF was: spr” */();
         case 2:
            return this.spr_u25A0__u2500_/* $VF was: spr■─ */(sprnvm).spr_u201D_/* $VF was: spr” */();
         case 3:
            return sprcmm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false).spr_u201D_/* $VF was: spr” */();
         case 4:
            return new sprktm(0L);
         default:
            throw new IllegalStateException(sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00163\b3\f*\r}\u0017<\u0004"));
      }
   }

   public boolean spr_u322B__u20E1__u222B_/* $VF was: spr㈫⃡∫ */() {
      return this.spr_u2031_ instanceof sprnvm;
   }

   public sprbpm(sprlsm sprlsm) {
      this.spr_u2031_ = sprlsm;
   }

   public sprbpm(sprnlm sprnlm) {
      this.spr_u2031_ = new sprycn(false, 1, sprnlm);
   }

   public sprbpm(sprjkm sprjkm) {
      this.spr_u2031_ = new sprycn(false, 4, sprjkm);
   }

   public sprbpm(sprxgf sprxgf) {
      this.spr_u2031_ = sprxgf;
   }

   public static sprbpm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprbpm) {
         return (sprbpm)object;
      } else if (object instanceof sprszm) {
         return new sprbpm((sprszm)object);
      } else if (object instanceof sprnvm) {
         return new sprbpm((sprnvm)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%m;m?t>#?a:f3wpj>#6b3w?q)9p")).append(object.getClass().getName()).toString()
         );
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprbpm(sprgkm sprgkm) {
      this.spr_u2031_ = new sprycn(false, 2, sprgkm);
   }

   private /* synthetic */ sprgkm spr_u25A0__u2500_(sprnvm arg0) {
        if (arg0.spr_u2546__u222B_()) {
            return sprgkm.spr_u250B__u222D_((sprnvm)arg0, (boolean)true);
        }
        return sprgkm.spr_u250B__u222D_((sprnvm)arg0, (boolean)false);
    }
}
