package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprjng implements sprxg {
   public final sprmng spr_u201D_;
   public final char[] spr_u2031_;

   @Override
   public sprfj spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      try {
         Cipher cipher;
         if (sprmgg.spr_u244A__u2326_/* $VF was: spr⑊⌦ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
            spritm spritm = com.spire.presentation.packages.spritm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            sprwpm sprwpm = spritm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */();
            sprbqm sprbqm = spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */();
            spryrm spryrmx;
            spryrm spryrmx__local22_20 = spryrmx = (spryrm)sprwpm.spr_u25D1_/* $VF was: spr◑ */();
            int i = spryrmx__local22_20.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue();
            byte[] abyte = spryrmx__local22_20.spr_u2501__u2031_/* $VF was: spr━‱ */();
            String s = sprbqm.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
            SecretKey secretkey;
            sprjng sprjng;
            if (sprmgg.spr_u25CF__u2326_/* $VF was: spr●⌦ */(spryrmx__local22_20.spr_u2243__u2022_/* $VF was: spr≃• */())) {
               sprrr sprrr = sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(this.spr_u201D_);
               sprjng = this;
               secretkey = sprmgg.spr_u253E__u2326_/* $VF was: spr┾⌦ */(sprrr, s, this.spr_u2031_, abyte, i);
            } else {
               sprjng = this;
               secretkey = sprmgg.spr_u252B__u2326_/* $VF was: spr┫⌦ */(
                  sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(this.spr_u201D_), s, this.spr_u2031_, abyte, i, spryrmx__local22_20.spr_u2243__u2022_/* $VF was: spr≃• */()
               );
            }

            cipher = sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(sprjng.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(sprmgg.spr_u2524__u232B_/* $VF was: spr┤⌫ */(sprbqm.spr_u250F_/* $VF was: spr┏ */()));
            AlgorithmParameters algorithmparameters = sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(this.spr_u201D_).spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
            algorithmparameters.init(sprbqm.spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
            cipher.init(2, secretkey, algorithmparameters);
         } else if (sprmgg.spr_u2589__u2327_/* $VF was: spr▉⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
            sprqrm sprqrm = com.spire.presentation.packages.sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            Cipher cipher1 = cipher = sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(this.spr_u201D_)
               .spr_u2121_/* $VF was: spr℡ */(sprmgg.spr_u2524__u232B_/* $VF was: spr┤⌫ */(sprddm.spr_u250F_/* $VF was: spr┏ */()));
            byte b0 = 2;
            cipher1.init(2, new sprcwj(this.spr_u2031_, sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue()));
         } else {
            if (!sprmgg.spr_u25A8__u2326_/* $VF was: spr▨⌦ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
               throw new spragg(
                  new StringBuilder()
                     .insert(0, sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018G&G\"^#\t,E*F?@9A \u0013m"))
                     .append(sprddm.spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }

            sprinm sprinm = com.spire.presentation.packages.sprinm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            (cipher = sprmng.spr_u2156__u2326_/* $VF was: spr⅖⌦ */(this.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(sprmgg.spr_u2524__u232B_/* $VF was: spr┤⌫ */(sprddm.spr_u250F_/* $VF was: spr┏ */())))
               .init(2, new sprsxj(this.spr_u2031_, new sprlmg(this), sprinm.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprinm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue()));
         }

         return new spriog(this, sprddm, cipher);
      } catch (IOException ioexception) {
         throw new sprhjg(sprddm.spr_u250F_/* $VF was: spr┏ */() + sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pA?[pN&N9C1M<Jj\u000f") + ioexception.getMessage(), ioexception);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            sprddm.spr_u250F_/* $VF was: spr┏ */() + sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t#F9\t,_,@!H/E(\u0013m") + generalsecurityexception.getMessage(),
            generalsecurityexception
         );
      }
   }

   public sprjng(sprmng sprmng, char[] achar) {
      this.spr_u201D_ = sprmng;
      this.spr_u2031_ = achar;
   }
}
