package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprzeb implements sprua {
   public final sprycb spr_u201D_;
   public final char[] spr_u2031_;

   public sprzeb(sprycb sprycb, char[] achar) {
      this.spr_u201D_ = sprycb;
      this.spr_u2031_ = achar;
   }

   @Override
   public sprfa spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      try {
         Cipher cipher;
         if (sprgza.spr_u2584__u2042_/* $VF was: spr▄⁂ */(sprije.spr_u250F_/* $VF was: spr┏ */())) {
            sprgbe sprgbe = com.spire.presentation.packages.sprgbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
            sprzje sprzje = sprgbe.spr_u2540__u21C7_/* $VF was: spr╀⇇ */();
            sprlfe sprlfe = sprgbe.spr_u258F__u21C7_/* $VF was: spr▏⇇ */();
            sprkee sprkee = (sprkee)sprzje.spr_u25D1_/* $VF was: spr◑ */();
            int i = sprkee.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue();
            byte[] abyte = sprkee.spr_u2501__u2031_/* $VF was: spr━‱ */();
            String s;
            SecretKey secretkey = sprgza.spr_u322E__u20DE__u2042_/* $VF was: spr㈮⃞⁂ */(s = sprlfe.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), this.spr_u2031_, abyte, i);
            cipher = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(s);
            AlgorithmParameters algorithmparameters = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_).spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
            algorithmparameters.init(sprlfe.spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
            cipher.init(2, secretkey, algorithmparameters);
         } else if (sprgza.spr_u203B__u203B_/* $VF was: spr※※ */(sprije.spr_u250F_/* $VF was: spr┏ */())) {
            sprfbe sprfbe = com.spire.presentation.packages.sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
            PBEKeySpec pbekeyspec = new PBEKeySpec(this.spr_u2031_);
            SecretKeyFactory secretkeyfactory = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_)
               .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
            (cipher = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()))
               .init(2, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
         } else {
            if (!sprgza.spr_u2026__u203B_/* $VF was: spr…※ */(sprije.spr_u250F_/* $VF was: spr┏ */())) {
               throw new sprkza(
                  new StringBuilder()
                     .insert(0, sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h5V5R,S{\\7Z4O2I3Pa\u001d"))
                     .append(sprije.spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }

            sprvde sprvde = com.spire.presentation.packages.sprvde.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
            PBEKeySpec pbekeyspec1 = new PBEKeySpec(this.spr_u2031_);
            SecretKeyFactory secretkeyfactory1 = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_)
               .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            PBEParameterSpec pbeparameterspec1 = new PBEParameterSpec(sprvde.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprvde.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
            (cipher = sprycb.spr_u2509__u2042_/* $VF was: spr┉⁂ */(this.spr_u201D_).spr_u2121_/* $VF was: spr℡ */(sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()))
               .init(2, secretkeyfactory1.generateSecret(pbekeyspec1), pbeparameterspec1);
         }

         return new sprcab(this, sprije, cipher);
      } catch (IOException ioexception) {
         throw new sprfya(
            sprije.spr_u250F_/* $VF was: spr┏ */() + sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K1\u0004+K>\u001d>\u00023\n=\u0007:Q\u007f") + ioexception.getMessage(),
            ioexception
         );
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            sprije.spr_u250F_/* $VF was: spr┏ */() + sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("{S4I{\\-\\2Q:_7Xa\u001d") + generalsecurityexception.getMessage(),
            generalsecurityexception
         );
      }
   }
}
