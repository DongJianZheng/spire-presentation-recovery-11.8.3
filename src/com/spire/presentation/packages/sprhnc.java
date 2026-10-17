package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprcre;
import com.spire.presentation.packages.sprdg;
import com.spire.presentation.packages.sprdh;
import com.spire.presentation.packages.sprdrc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprqhe;
import com.spire.presentation.packages.sprtk;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.spryk;
import com.spire.presentation.packages.spryrh;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;

public class sprhnc {
   private static final sprcre spr_u2031_ = sprume.spr_u201D_;

   public static void spr_u203B__u2031_/* $VF was: spr※‱ */(Signature signature, spra spra) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      if (spra != null && !spr_u2031_.equals(spra)) {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());

         try {
            algorithmparameters.init(spra.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new SignatureException(
               new StringBuilder()
                  .insert(
                     0,
                     sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u001d *\u00067\u0015&\f=\u000br\u00017\u0006=\u0001;\u000b5E\"\u0004 \u0004?\u0000&\u0000 \u0016hE")
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         if (signature.getAlgorithm().endsWith(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("=16G"))) {
            try {
               signature.setParameter(algorithmparameters.getParameterSpec(PSSParameterSpec.class));
               return;
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new SignatureException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(" *\u00067\u0015&\f=\u000br\u0000*\u0011 \u00041\u0011;\u000b5E\"\u0004 \u0004?\u0000&\u0000 \u0016hE")
                     )
                     .append(generalsecurityexception.getMessage())
                     .toString()
               );
            }
         }
      }
   }

   public static String spr_u2529__u2042_/* $VF was: spr┩⁂ */(sprije sprije) {
      spra spra;
      if ((spra = sprije.spr_u25D1_/* $VF was: spr◑ */()) != null && !spr_u2031_.equals(spra)) {
         if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprm.spr_u2247_)) {
            sprqhe sprqhe = com.spire.presentation.packages.sprqhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);
            return new StringBuilder()
               .insert(0, spr_u224C__u2030_/* $VF was: spr≌‰ */(sprqhe.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()))
               .append(spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u001f\u0004\u001e\"%1\u0017\u001e\u0012=16G"))
               .toString();
         }

         if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprtk.spr_u2122_)) {
            sprbne sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);
            return spr_u224C__u2030_/* $VF was: spr≌‰ */((sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)) + sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012;\u0011: \u0011!\u0001$");
         }
      }

      return sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   private static /* synthetic */ String spr_u224C__u2030_(sprtzd arg0) {
        if (sprm.spr_u2022_.equals((Object)arg0)) {
            return "MD5";
        }
        if (sprdh.spr_u00A9_.equals((Object)arg0)) {
            return "SHA1";
        }
        if (sprdg.spr_uFE34_.equals((Object)arg0)) {
            return spryrh.spr_u2156__u201C_((String)"#>1DBB");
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
            return sprdrc.spr_u2156__u201C_((String)"7\u001b5\u0017(\u0016T`]");
        }
        if (spryk.spr_u2018_.equals((Object)arg0)) {
            return "RIPEMD160";
        }
        if (spryk.spr_u201D_.equals((Object)arg0)) {
            return spryrh.spr_u2156__u201C_((String)"$9&5;4DE@");
        }
        if (sprji.spr_u2023_.equals((Object)arg0)) {
            return sprdrc.spr_u2156__u201C_((String)"\u0015*\u00011aQcT");
        }
        return arg0.spr_u2539__u2018_();
    }
}
