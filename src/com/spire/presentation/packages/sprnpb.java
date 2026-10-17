package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprcre;
import com.spire.presentation.packages.sprdg;
import com.spire.presentation.packages.sprdh;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprqhe;
import com.spire.presentation.packages.sprsnl;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spryk;
import com.spire.presentation.packages.sprzos;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;

public class sprnpb {
   private static final sprcre spr_u2031_ = sprume.spr_u201D_;

   public static String spr_u2529__u2042_/* $VF was: spr┩⁂ */(sprije sprije) {
      spra spra;
      if ((spra = sprije.spr_u25D1_/* $VF was: spr◑ */()) != null && !spr_u2031_.equals(spra)) {
         if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprm.spr_u2247_)) {
            sprqhe sprqhe = com.spire.presentation.packages.sprqhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);
            return new StringBuilder()
               .insert(0, spr_u224C__u2030_/* $VF was: spr≌‰ */(sprqhe.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()))
               .append(sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */(".M-L\u000bw\u0018E7@\u0014c\u001f\u0015"))
               .toString();
         }

         if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprtk.spr_u2122_)) {
            sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);
            return new StringBuilder()
               .insert(0, spr_u224C__u2030_/* $VF was: spr≌‰ */(sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0))))
               .append(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d \u001e!/\n.\u001a+"))
               .toString();
         }
      }

      return sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public static void spr_u203B__u2031_/* $VF was: spr※‱ */(Signature signature, spra spra) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      if (spra != null && !spr_u2031_.equals(spra)) {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());

         try {
            algorithmparameters.init(spra.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new SignatureException(
               new StringBuilder()
                  .insert(0, sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0016a!G<T-M6Jy@<G6@0J>\u0004)E+E4A-A+Wc\u0004"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         if (signature.getAlgorithm().endsWith(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004-\u000f["))) {
            try {
               signature.setParameter(algorithmparameters.getParameterSpec(PSSParameterSpec.class));
               return;
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new SignatureException(
                  new StringBuilder()
                     .insert(0, sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!G<T-M6JyA!P+E:P0J>\u0004)E+E4A-A+Wc\u0004"))
                     .append(generalsecurityexception.getMessage())
                     .toString()
               );
            }
         }
      }
   }

   private static /* synthetic */ String spr_u224C__u2030_(sprtzd arg0) {
        if (sprm.spr_u2022_.equals((Object)arg0)) {
            return "MD5";
        }
        if (sprdh.spr_u00A9_.equals((Object)arg0)) {
            return "SHA1";
        }
        if (sprdg.spr_uFE34_.equals((Object)arg0)) {
            return sprsnl.spr_u2156__u201C_((String)"\nl\u0018\u0016k\u0010");
        }
        if (sprdg.spr_u201C_.equals((Object)arg0)) {
            return "SHA256";
        }
        if (sprdg.spr_u00B6_.equals((Object)arg0)) {
            return "SHA384";
        }
        if (sprdg.spr_u2122_.equals((Object)arg0)) {
            return "SHA512";
        }
        if (spryk.spr_u2030_.equals((Object)arg0)) {
            return sprzos.spr_u2156__u201C_((String)"8\u0000:\f'\r[{R");
        }
        if (spryk.spr_u2018_.equals((Object)arg0)) {
            return "RIPEMD160";
        }
        if (spryk.spr_u201D_.equals((Object)arg0)) {
            return sprsnl.spr_u2156__u201C_((String)"v\u0010t\u001ci\u001d\u0016l\u0012");
        }
        if (sprji.spr_u2023_.equals((Object)arg0)) {
            return sprzos.spr_u2156__u201C_((String)"\u000e%\u001a>z^x[");
        }
        return arg0.spr_u2539__u2018_();
    }
}
