package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprtng implements sprxg {
   public final sproig spr_u2026_;
   public final char[] spr_u201D_;

   private Cipher spr_u203C_;
   private sprddm spr_u2031_;

   public sprtng(sproig sproig, char[] achar) {
      this.spr_u2026_ = sproig;
      this.spr_u201D_ = achar;
   }

   @Override
   public sprfj spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      sprlem sprlem = sprddm.spr_u250F_/* $VF was: spr┏ */();

      try {
         if (sprlem.spr_u251D__u2500_/* $VF was: spr┝─ */(sprdl.spr_u2530__uFEFF__u2014_)) {
            sprqrm sprqrm = com.spire.presentation.packages.sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            this.spr_u203C_ = sproig.spr_u2446__u2327_/* $VF was: spr⑆⌧ */(this.spr_u2026_).spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            byte b0 = 2;
            this.spr_u203C_
               .init(
                  2,
                  new sprcwj(
                     this.spr_u201D_, sproig.spr_u2533__u2327_/* $VF was: spr┳⌧ */(this.spr_u2026_), sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue()
                  )
               );
            this.spr_u2031_ = sprddm;
         } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u00B6_)) {
            spritm spritm = com.spire.presentation.packages.spritm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            SecretKey secretkey;
            sprtng sprtng;
            if (sprow.spr_u2243_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spritm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
               sprqom sprqom = com.spire.presentation.packages.sprqom.spr_u2531__u201C_/* $VF was: spr┱“ */(spritm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u25D1_/* $VF was: spr◑ */());
               sprddm sprddmx = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */());
               sprtng = this;
               secretkey = sproig.spr_u2446__u2327_/* $VF was: spr⑆⌧ */(this.spr_u2026_)
                  .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007L\u0006V\u0004["))
                  .generateSecret(
                     new sprxfi(
                        this.spr_u201D_,
                        sprqom.spr_u2501__u2031_/* $VF was: spr━‱ */(),
                        sprqom.spr_u2591__u233C_/* $VF was: spr░⌼ */().intValue(),
                        sprqom.spr_u257C_/* $VF was: spr╼ */().intValue(),
                        sprqom.spr_u252C__u233E_/* $VF was: spr┬⌾ */().intValue(),
                        sproig.spr_u322D__u20DF__u2328_/* $VF was: spr㈭⃟⌨ */(this.spr_u2026_).spr_u258A__u2013_/* $VF was: spr▊– */(sprddmx)
                     )
                  );
            } else {
               SecretKeyFactory secretkeyfactory = sproig.spr_u2446__u2327_/* $VF was: spr⑆⌧ */(this.spr_u2026_)
                  .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(spritm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
               spryrm spryrm = com.spire.presentation.packages.spryrm.spr_u2531__u201C_/* $VF was: spr┱“ */(spritm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u25D1_/* $VF was: spr◑ */());
               sprddm sprddmx = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */());
               if (spryrm.spr_u2122__u21C6_/* $VF was: spr™⇆ */()) {
                  secretkey = secretkeyfactory.generateSecret(
                     new PBEKeySpec(
                        this.spr_u201D_,
                        spryrm.spr_u2501__u2031_/* $VF was: spr━‱ */(),
                        spryrm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue(),
                        sproig.spr_u322D__u20DF__u2328_/* $VF was: spr㈭⃟⌨ */(this.spr_u2026_).spr_u258A__u2013_/* $VF was: spr▊– */(sprddmx)
                     )
                  );
                  sprtng = this;
               } else {
                  secretkey = secretkeyfactory.generateSecret(
                     new sprfdi(
                        this.spr_u201D_,
                        spryrm.spr_u2501__u2031_/* $VF was: spr━‱ */(),
                        spryrm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue(),
                        sproig.spr_u322D__u20DF__u2328_/* $VF was: spr㈭⃟⌨ */(this.spr_u2026_).spr_u258A__u2013_/* $VF was: spr▊– */(sprddmx),
                        spryrm.spr_u2243__u2022_/* $VF was: spr≃• */()
                     )
                  );
                  sprtng = this;
               }
            }

            sprtng.spr_u203C_ = sproig.spr_u2446__u2327_/* $VF was: spr⑆⌧ */(this.spr_u2026_)
               .spr_u2121_/* $VF was: spr℡ */(spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            this.spr_u2031_ = sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */());
            sprco sprco;
            if ((sprco = spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */().spr_u25D1_/* $VF was: spr◑ */()) instanceof sproug) {
               this.spr_u203C_.init(2, secretkey, new IvParameterSpec(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
            } else if (sprco instanceof sprszm && sproig.spr_uFE34__u2326_/* $VF was: spr︴⌦ */(this.spr_u2026_, spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */())) {
               AlgorithmParameters algorithmparameters;
               (algorithmparameters = AlgorithmParameters.getInstance(spritm.spr_u258F__u21C7_/* $VF was: spr▏⇇ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()))
                  .init(((sprszm)sprco).spr_u2018_/* $VF was: spr‘ */());
               this.spr_u203C_.init(2, secretkey, algorithmparameters);
            } else if (sprco == null) {
               this.spr_u203C_.init(2, secretkey);
            } else {
               sprvom sprvom = com.spire.presentation.packages.sprvom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
               this.spr_u203C_.init(2, secretkey, new sprprh(sprvom.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */(), sprvom.spr_u252A_/* $VF was: spr┪ */()));
            }
         } else {
            if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2525__uFEFF__u2014_) && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2500_)) {
               throw new sprhjg(
                  new StringBuilder()
                     .insert(
                        0,
                        sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "0\u001b$\u0017)\u0010e\u0001*U&\u0007 \u00141\u0010e<+\u00050\u0001\u0001\u0010&\u0007<\u00051\u001a7Oe\u0014)\u0012*\u0007,\u0001-\u0018e"
                        )
                     )
                     .append(sprlem)
                     .append(sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/!a?a;x:!"))
                     .toString()
               );
            }

            sprinm sprinm = com.spire.presentation.packages.sprinm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            this.spr_u203C_ = sproig.spr_u2446__u2327_/* $VF was: spr⑆⌧ */(this.spr_u2026_).spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            this.spr_u203C_
               .init(
                  2,
                  new sproak(this.spr_u201D_, sprhhl.spr_u201D_),
                  new PBEParameterSpec(sprinm.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprinm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue())
               );
         }
      } catch (Exception exception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(
                  0,
                  sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001b$\u0017)\u0010e\u0001*U&\u0007 \u00141\u0010e<+\u00050\u0001\u0001\u0010&\u0007<\u00051\u001a7Oe")
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return new spryjg(this);
   }

   public static com.spire.presentation.packages.sprddm spr_u203B__u2327_(com.spire.presentation.packages.sprtng arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static javax.crypto.Cipher spr_u257C__u2327_(com.spire.presentation.packages.sprtng arg0) {
      javax.crypto.Cipher recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
