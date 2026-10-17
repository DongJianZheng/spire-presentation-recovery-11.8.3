package com.spire.presentation.packages;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprbab implements sprua {
   public final char[] spr_u2020_;
   public final sprwza spr_u203C_;

   private sprije spr_u2026_;
   private Cipher spr_u201D_;
   private SecretKey spr_u2031_;

   @Override
   public sprfa spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      sprtzd sprtzd = sprije.spr_u250F_/* $VF was: spr┏ */();

      try {
         if (sprtzd.spr_uFE3B__u21C7_/* $VF was: spr︻⇇ */(sprm.spr_u2525_)) {
            sprfbe sprfbe = com.spire.presentation.packages.sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
            PBEKeySpec pbekeyspec = new PBEKeySpec(this.spr_u2020_);
            SecretKeyFactory secretkeyfactory = sprwza.spr_u250D__u203B_/* $VF was: spr┍※ */(this.spr_u203C_).spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
            this.spr_u2031_ = secretkeyfactory.generateSecret(pbekeyspec);
            if (this.spr_u2031_ instanceof sprmpb) {
               ((sprmpb)this.spr_u2031_).spr_u250C__u203B_/* $VF was: spr┌※ */(sprwza.spr_u2154__u2042_/* $VF was: spr⅔⁂ */(this.spr_u203C_));
            }

            this.spr_u201D_ = sprwza.spr_u250D__u203B_/* $VF was: spr┍※ */(this.spr_u203C_).spr_u2121_/* $VF was: spr℡ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            this.spr_u201D_.init(2, this.spr_u2031_, pbeparameterspec);
            this.spr_u2026_ = sprije;
         } else if (sprtzd.equals(sprm.spr_u2524_)) {
            sprgbe sprgbex;
            sprgbe sprgbex__local38_20 = sprgbex = sprgbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
            sprkee sprkee = com.spire.presentation.packages.sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgbex__local38_20.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u25D1_/* $VF was: spr◑ */());
            sprije sprijex = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgbex__local38_20.spr_u258F__u21C7_/* $VF was: spr▏⇇ */());
            SecretKeyFactory secretkeyfactory1 = sprwza.spr_u250D__u203B_/* $VF was: spr┍※ */(this.spr_u203C_)
               .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprgbex__local38_20.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            sprbab sprbab;
            if (sprkee.spr_u2122__u21C6_/* $VF was: spr™⇆ */()) {
               sprbab = this;
               this.spr_u2031_ = secretkeyfactory1.generateSecret(
                  new PBEKeySpec(
                     this.spr_u2020_,
                     sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */(),
                     sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue(),
                     sprwza.spr_u3028__u2042_/* $VF was: spr〨⁂ */(this.spr_u203C_).spr_u250E_/* $VF was: spr┎ */(sprijex)
                  )
               );
            } else {
               sprbab = this;
               this.spr_u2031_ = secretkeyfactory1.generateSecret(
                  new sprylb(
                     this.spr_u2020_,
                     sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */(),
                     sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue(),
                     sprwza.spr_u3028__u2042_/* $VF was: spr〨⁂ */(this.spr_u203C_).spr_u250E_/* $VF was: spr┎ */(sprijex),
                     sprkee.spr_u2243__u2022_/* $VF was: spr≃• */()
                  )
               );
            }

            sprbab.spr_u201D_ = sprwza.spr_u250D__u203B_/* $VF was: spr┍※ */(this.spr_u203C_)
               .spr_u2121_/* $VF was: spr℡ */(sprgbex__local38_20.spr_u258F__u21C7_/* $VF was: spr▏⇇ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            this.spr_u2026_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgbex__local38_20.spr_u258F__u21C7_/* $VF was: spr▏⇇ */());
            spra spra;
            if ((spra = sprgbex__local38_20.spr_u258F__u21C7_/* $VF was: spr▏⇇ */().spr_u25D1_/* $VF was: spr◑ */()) instanceof sprxue) {
               this.spr_u201D_.init(2, this.spr_u2031_, new IvParameterSpec(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(spra).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
            } else {
               sprxle sprxle = com.spire.presentation.packages.sprxle.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);
               this.spr_u201D_.init(2, this.spr_u2031_, new sprdob(sprxle.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */(), sprxle.spr_u252A_/* $VF was: spr┪ */()));
            }
         }
      } catch (Exception exception) {
         throw new sprfya(
            new StringBuilder()
               .insert(
                  0, sprtmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0018-\u0014 \u0013l\u0002#V/\u0004)\u00178\u0013l?\"\u00069\u0002\b\u0013/\u00045\u00068\u0019>Ll")
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return new sprzxa(this);
   }

   public sprbab(sprwza sprwza, char[] achar) {
      this.spr_u203C_ = sprwza;
      this.spr_u2020_ = achar;
   }

   public static com.spire.presentation.packages.sprije spr_u251C__u2042_(com.spire.presentation.packages.sprbab arg0) {
      com.spire.presentation.packages.sprije recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static javax.crypto.Cipher spr_u251D__u2042_(com.spire.presentation.packages.sprbab arg0) {
      javax.crypto.Cipher recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
