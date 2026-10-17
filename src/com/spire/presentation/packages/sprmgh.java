package com.spire.presentation.packages;

public class sprmgh extends sprqqe {
   private final sprhfh spr_u2026_;
   public static final sprhfh spr_u203C_ = new sprhfh(1L);
   public static final sprhfh spr_u201D_ = new sprhfh(2L);
   private final sprco spr_u2031_;

   public sprco spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   public sprmgh(sprszm sprszm) {
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() != 2) {
         throw new IllegalArgumentException(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("RSGNT_RO\u0017XRZBNYHR\u000bDBMN\u0017DQ\u000b\u0005"));
      }

      this.spr_u2026_ = sprhfh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      if (this.spr_u2026_.equals(spr_u203C_)) {
         this.spr_u2031_ = sprdhh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      } else if (this.spr_u2026_.equals(spr_u201D_)) {
         this.spr_u2031_ = sprxjh.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      } else {
         throw new IllegalArgumentException(
            sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7,~&1<~y~`\u001b<-!\n;oxlqjy\u001d:2\u001a;9+--<wh1:~z~`\u001b<-!\n;oxlqjy\u001a-2<?\u000b*$\f-/=;;*a")
         );
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2026_;
      asprco[1] = this.spr_u2031_;
      return new sprcen(asprco);
   }

   public static sprmgh spr_u2243__u2339_/* $VF was: spr≃⌹ */(sprxjh sprxjh) {
      return new sprmgh(spr_u201D_, sprxjh);
   }

   public sprmgh(sprhfh sprhfh, sprco sprco) {
      this.spr_u2026_ = sprhfh;
      if (sprhfh.spr_u2543__u2339_/* $VF was: spr╃⌹ */().intValue() != 1 && sprhfh.spr_u2543__u2339_/* $VF was: spr╃⌹ */().intValue() != 2) {
         throw new IllegalArgumentException(
            sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "BS\u000bYDC\u000b\u0006\u000b\u001fnCX^\u007fD\u001a\u0007\u0019\u000e\u001f\u0006hEGeNF^RXC\u0002\u0017DE\u000b\u0005\u000b\u001fnCX^\u007fD\u001a\u0007\u0019\u000e\u001f\u0006oRGCJt_[yRZBND_\u001e"
            )
         );
      }

      this.spr_u2031_ = sprco;
   }

   public sprhfh spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2026_;
   }

   public static sprmgh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprmgh) {
         return (sprmgh)object;
      } else {
         return object != null ? new sprmgh(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public static sprmgh spr_u252A__u2339_/* $VF was: spr┪⌹ */(sprdhh sprdhh) {
      return new sprmgh(spr_u203C_, sprdhh);
   }
}
