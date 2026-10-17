package com.spire.presentation.packages;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprzjg implements sprxg {
   public final byte[] spr_u2026_;
   public final sprxjg spr_u201D_;

   private Cipher spr_u203C_;
   private sprddm spr_u2031_;

   @Override
   public sprfj spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      sprlem sprlem = (this.spr_u2031_ = sprddm).spr_u250F_/* $VF was: spr┏ */();

      try {
         this.spr_u203C_ = sprxjg.spr_u2020__u2327_/* $VF was: spr†⌧ */(this.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         SecretKeySpec secretkeyspec = new SecretKeySpec(this.spr_u2026_, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         sprco sprco;
         if ((sprco = sprddm.spr_u25D1_/* $VF was: spr◑ */()) instanceof sproug) {
            this.spr_u203C_.init(2, secretkeyspec, new IvParameterSpec(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
         } else {
            sprvom sprvom = com.spire.presentation.packages.sprvom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            this.spr_u203C_.init(2, secretkeyspec, new sprprh(sprvom.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */(), sprvom.spr_u252A_/* $VF was: spr┪ */()));
         }
      } catch (Exception exception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("W9C5N2\u0002#MwA%G6V2\u0002\u001eL'W#f2A%['V8Pm\u0002"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return new sprdfg(this);
   }

   public sprzjg(sprxjg sprxjg, byte[] abyte) {
      this.spr_u201D_ = sprxjg;
      this.spr_u2026_ = abyte;
   }

   public static com.spire.presentation.packages.sprddm spr_u2543__u2327_(com.spire.presentation.packages.sprzjg arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static javax.crypto.Cipher spr_u25A6__u2327_(com.spire.presentation.packages.sprzjg arg0) {
      javax.crypto.Cipher recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
