package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdsm;
import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrql;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprvhm;
import java.math.BigInteger;

public class sprcyl implements sprhd {
   private BigInteger spr_u203C_;
   private byte[] spr_u201D_;
   private sprnbm spr_u2031_;

   public sprcyl(sprnbm sprnbm, BigInteger biginteger) {
      this(sprnbm, biginteger, null);
   }

   public sprcyl(sprnbm sprnbm, BigInteger biginteger, byte[] abyte) {
      this.spr_u2031_ = sprnbm;
      this.spr_u203C_ = biginteger;
      this.spr_u201D_ = abyte;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object instanceof sprtpl) {
         sprtpl sprtpl = (sprtpl)object;
         if (this.spr_u00AC_/* $VF was: spr¬ */() != null) {
            sprdsm sprdsm;
            if ((sprdsm = new sprdsm(sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */())).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u2031_)
               && sprdsm.spr_u00AC_/* $VF was: spr¬ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(this.spr_u203C_)) {
               return true;
            }

            return false;
         }

         if (this.spr_u201D_ != null) {
            sprrdm sprrdm;
            if ((sprrdm = sprtpl.spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u2030_)) == null) {
               return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprrql.spr_u322D__u20DF__u2476_/* $VF was: spr㈭⃟⑶ */(sprtpl.spr_u2503__u203B_/* $VF was: spr┃※ */()));
            }

            byte[] abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, abyte);
         }
      } else if (object instanceof byte[]) {
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, (byte[])object);
      }

      return false;
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u203C_;
   }

   public sprnbm spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   public sprcyl(byte[] abyte) {
      this(null, null, abyte);
   }

   @Override
   public int hashCode() {
      int i = sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
      if (this.spr_u203C_ != null) {
         i ^= this.spr_u203C_.hashCode();
      }

      if (this.spr_u2031_ != null) {
         i ^= this.spr_u2031_.hashCode();
      }

      return i;
   }

   @Override
   public Object clone() {
      return new sprcyl(this.spr_u2031_, this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprcyl)) {
         return false;
      }

      sprcyl sprcyl = (sprcyl)object;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprcyl.spr_u201D_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u203C_, sprcyl.spr_u203C_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u2031_, sprcyl.spr_u2031_);
   }

   private /* synthetic */ boolean spr_u2579__u21A0_(Object arg0, Object arg1) {
        if (arg0 != null) {
            return arg0.equals(arg1);
        }
        return arg1 == null;
    }
}
