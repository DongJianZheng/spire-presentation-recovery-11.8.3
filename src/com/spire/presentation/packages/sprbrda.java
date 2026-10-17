package com.spire.presentation.packages;

public class sprbrda {
   private String spr_u201D_;
   private sprosda spr_u2031_;

   public void spr_u21AE__u215E_/* $VF was: spr↮⅞ */(sprosda sprosda) {
      this.spr_u2031_ = sprosda;
   }

   public String spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }

   public sprbrda() {
      this.spr_u2031_ = new sprosda((byte)-96);
   }

   public sprbrda(byte[] abyte) {
      this(new sprosda(abyte));
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public void spr_u233C__u251A_/* $VF was: spr⌼┚ */(String s) {
      this.spr_u201D_ = s;
   }

   public sprosda spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      sprosda sprosda;
      (sprosda = new sprosda((byte)48)).spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprvuda.spr_u222B__u215E_/* $VF was: spr∫⅞ */(this.spr_u201D_));
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(this.spr_u2031_);
      }

      return sprosda;
   }

   public sprosda spr_u250F__u215E_/* $VF was: spr┏⅞ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */();
   }

   public sprbrda(sprosda sprosda) {
      if (sprosda.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 48 && (sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() >= 1 || sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 2)) {
         if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 6) {
            throw new sprquha(sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0007r\bh\u0000`Ig\u0006j\u001da\u0007p=}\u0019a"));
         }

         this.spr_u201D_ = sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         if (sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 1) {
            if ((sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) != 160) {
               throw new sprquha(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("fJYECMK\u0004LKAPJJ["));
            }

            this.spr_u2031_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1);
         }
      } else {
         throw new sprquha(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("mARNHF@\u000fe|j\u001e"));
      }
   }

   public sprbrda(String s) {
      this();
      this.spr_u201D_ = s;
   }
}
