package com.spire.presentation.packages;

@sprtea
public class sprpko extends sprmgo implements sprkq {
   private Double spr_u2026_;
   private Double spr_u203C_ = 0.0;
   private Double spr_u201D_;
   private Double spr_u2031_;

   @sprtea
   public sprpko spr_u253D__u2512_/* $VF was: spr┽┒ */(Double d0) {
      this.spr_u2031_ = d0;
      return this;
   }

   @sprtea
   public Double spr_u2539__u2512_/* $VF was: spr┹┒ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprpko(Object... aobject) {
      this.spr_u2026_ = 0.0;
      this.spr_u201D_ = 0.0;
      this.spr_u2031_ = 0.0;
      if (aobject == null) {
         throw new IllegalArgumentException(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("厣敳乬胾乛穹"));
      }

      if (aobject.length != 4) {
         throw new IllegalArgumentException(sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0016]Y忠頂兦絙丏攉筬M"));
      }

      this.spr_u203C_ = spr_u2502__u2512_/* $VF was: spr│┒ */(aobject[0].toString());
      this.spr_u2026_ = spr_u2502__u2512_/* $VF was: spr│┒ */(aobject[1].toString());
      this.spr_u201D_ = spr_u2502__u2512_/* $VF was: spr│┒ */(aobject[2].toString());
      if (this.spr_u201D_ <= 0.0) {
         throw new IllegalArgumentException(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016j\u0005w\t#廵夤仯3"));
      }

      this.spr_u2031_ = spr_u2502__u2512_/* $VF was: spr│┒ */(aobject[3].toString());
      if (this.spr_u2031_ <= 0.0) {
         throw new IllegalArgumentException(sprvxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011@\u0010B\u0011QY庱奞享I"));
      }
   }

   @sprtea
   public static sprpko spr_u2544__u201C_/* $VF was: spr╄“ */(String s) {
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         String[] astring;
         return (astring = sprqio.spr_u2512__u2513_/* $VF was: spr┒┓ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s), " ", true)).length != 4
            ? null
            : new sprpko(
               spr_u2502__u2512_/* $VF was: spr│┒ */(astring[0]),
               spr_u2502__u2512_/* $VF was: spr│┒ */(astring[1]),
               spr_u2502__u2512_/* $VF was: spr│┒ */(astring[2]),
               spr_u2502__u2512_/* $VF was: spr│┒ */(astring[3])
            );
      } else {
         return null;
      }
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u203C_))
         .append(" ")
         .append(spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u2026_))
         .append(" ")
         .append(spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u201D_))
         .append(" ")
         .append(spr_u222D__u250F_/* $VF was: spr∭┏ */(this.spr_u2031_))
         .toString();
   }

   @sprtea
   public Double spr_u2520__u250F_/* $VF was: spr┠┏ */() {
      return this.spr_u2026_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprpko(this.spr_u203C_, this.spr_u2026_, this.spr_u201D_, this.spr_u2031_);
   }

   @sprtea
   public Double spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   @sprtea
   public Double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprpko spr_u2524__u2512_/* $VF was: spr┤┒ */(Double d0) {
      this.spr_u2026_ = d0;
      return this;
   }

   @sprtea
   public sprpko spr_uFE34__u250F_/* $VF was: spr︴┏ */(Double d0) {
      this.spr_u203C_ = d0;
      return this;
   }

   @sprtea
   public sprpko(double d0, double d1, double d2, double d3) {
      this.spr_u2026_ = 0.0;
      this.spr_u201D_ = 0.0;
      this.spr_u2031_ = 0.0;
      this.spr_u203C_ = d0;
      this.spr_u2026_ = d1;
      this.spr_u201D_ = d2;
      this.spr_u2031_ = d3;
   }

   @sprtea
   public sprpko spr_u251D__u250F_/* $VF was: spr┝┏ */(Double d0) {
      this.spr_u201D_ = d0;
      return this;
   }

   @sprtea
   public sprsfo spr_u21AE__u250F_/* $VF was: spr↮┏ */() {
      return new sprsfo(this.spr_u203C_, this.spr_u2026_);
   }
}
