package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprhwl implements sprhd {
   public final sprco spr_u2031_;

   public sprhwl(sprnbm sprnbm) {
      this.spr_u2031_ = new sprhem(new spraem(new sprigm(sprnbm)));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprhwl(sprtgm sprtgm) {
      this.spr_u2031_ = sprtgm.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public Object clone() {
      return new sprhwl(sprtgm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_));
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sprtpl)) {
         return false;
      }

      sprtpl sprtpl = (sprtpl)object;
      if (this.spr_u2031_ instanceof sprhem) {
         sprhem sprhem;
         if ((sprhem = (sprhem)this.spr_u2031_).spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null) {
            if (sprhem.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(sprtpl.spr_u00AC_/* $VF was: spr¬ */())
               && this.spr_u2509__u2500_/* $VF was: spr┉─ */(sprtpl.spr_u2022_/* $VF was: spr• */(), sprhem.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */())) {
               return true;
            }

            return false;
         }

         spraem spraemx = sprhem.spr_u2121__u21AE_/* $VF was: spr℡↮ */();
         if (this.spr_u2509__u2500_/* $VF was: spr┉─ */(sprtpl.spr_u2019__u203B_/* $VF was: spr’※ */(), spraemx)) {
            return true;
         }
      } else {
         spraem spraem = (spraem)this.spr_u2031_;
         if (this.spr_u2509__u2500_/* $VF was: spr┉─ */(sprtpl.spr_u2019__u203B_/* $VF was: spr’※ */(), spraem)) {
            return true;
         }
      }

      return false;
   }

   public sprnbm[] spr_u2542__u2019_/* $VF was: spr╂’ */() {
      spraem spraem;
      sprigm[] asprigm = (this.spr_u2031_ instanceof sprhem ? ((sprhem)this.spr_u2031_).spr_u2121__u21AE_/* $VF was: spr℡↮ */() : (spraem = (spraem)this.spr_u2031_))
         .spr_u2542__u2019_/* $VF was: spr╂’ */();
      ArrayList arraylist = new ArrayList(asprigm.length);

      int i;
      for (int j = i = 0; j != asprigm.length; j = ++i) {
         if (asprigm[i].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 4) {
            arraylist.add(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprigm[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
         }
      }

      sprnbm[] asprnbm = new sprnbm[arraylist.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.sprnbm[])arraylist.toArray(asprnbm);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprhwl)) {
         return false;
      }

      sprhwl sprhwl = (sprhwl)object;
      return this.spr_u2031_.equals(sprhwl.spr_u2031_);
   }

   private boolean spr_u2509__u2500_(sprnbm arg0, spraem arg1) {
      sprigm[] var3 = arg1.spr_u2542__u2019_();

      int var4;
      for(int var10000 = var4 = 0; var10000 != var3.length; var10000 = var4) {
         sprigm var5;
         if ((var5 = var3[var4]).spr_u2502__uFEFF__u2014_() == 4 && sprnbm.spr_u2531__u201C_(var5.spr_u232D__uFEFF__u2014_()).equals(arg0)) {
            return true;
         }

         ++var4;
      }

      return false;
   }
}
