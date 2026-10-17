package com.spire.presentation.packages;


import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprlpd;
import com.spire.presentation.packages.sprtie;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.sprvre;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.sprzra;
import java.math.BigInteger;

public class sprntd implements sprb {
   private byte[] spr_u203C_;
   private spruhe spr_u201D_;
   private BigInteger spr_u2031_;

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public sprntd(spruhe spruhe, BigInteger biginteger) {
      this(spruhe, biginteger, null);
   }

   public sprntd(byte[] abyte) {
      this(null, null, abyte);
   }

   @Override
   public int hashCode() {
      int i = sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         i ^= this.spr_u2031_.hashCode();
      }

      if (this.spr_u201D_ != null) {
         i ^= this.spr_u201D_.hashCode();
      }

      return i;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object instanceof sprcyd) {
         sprcyd sprcyd = (sprcyd)object;
         if (this.spr_u00AC_/* $VF was: spr¬ */() != null) {
            sprvre sprvre;
            if ((sprvre = new sprvre(sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */())).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u201D_)
               && sprvre.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */().equals(this.spr_u2031_)) {
               return true;
            }

            return false;
         }

         if (this.spr_u203C_ != null) {
            sprtie sprtie;
            if ((sprtie = sprcyd.spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u00AE_)) == null) {
               return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprlpd.spr_u2551__u21A0_/* $VF was: spr║↠ */(sprcyd.spr_u2503__u203B_/* $VF was: spr┃※ */()));
            }

            byte[] abyte = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, abyte);
         }
      } else if (object instanceof byte[]) {
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, (byte[])object);
      }

      return false;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprntd)) {
         return false;
      }

      sprntd sprntd = (sprntd)object;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprntd.spr_u203C_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u2031_, sprntd.spr_u2031_)
         && this.spr_u2579__u21A0_/* $VF was: spr╹↠ */(this.spr_u201D_, sprntd.spr_u201D_);
   }

   @Override
   public Object clone() {
      return new sprntd(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_);
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprntd(spruhe spruhe, BigInteger biginteger, byte[] abyte) {
      this.spr_u201D_ = spruhe;
      this.spr_u2031_ = biginteger;
      this.spr_u203C_ = abyte;
   }

   private /* synthetic */ boolean spr_u2579__u21A0_(Object arg0, Object arg1) {
        if (arg0 != null) {
            return arg0.equals(arg1);
        }
        return arg1 == null;
    }
}
