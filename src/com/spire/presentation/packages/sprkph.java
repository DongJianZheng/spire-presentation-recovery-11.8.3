package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprgnz;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.spris;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmzn;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprrsm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;

public class sprkph {
   private static final sprfan spr_u2031_ = sprpen.spr_u2031_;

   public static void spr_u21C6__u233C_/* $VF was: spr⇆⌼ */(Signature signature, sprco sprco) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      if (sprco != null && !spr_u2031_.spr_u2594__u222E_/* $VF was: spr▔∮ */(sprco)) {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());

         try {
            algorithmparameters.init(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new SignatureException(
               new StringBuilder()
                  .insert(
                     0,
                     sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "559\u0002\u001f\u001f\f\u000e\u0015\u0015\u0012Z\u0018\u001f\u001f\u0015\u0018\u0013\u0012\u001d\\\n\u001d\b\u001d\u0017\u0019\u000e\u0019\b\u000f@\\"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         if (signature.getAlgorithm().endsWith(sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */(" K+="))) {
            try {
               signature.setParameter(algorithmparameters.getParameterSpec(PSSParameterSpec.class));
               return;
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new SignatureException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "9\u0002\u001f\u001f\f\u000e\u0015\u0015\u0012Z\u0019\u0002\b\b\u001d\u0019\b\u0013\u0012\u001d\\\n\u001d\b\u001d\u0017\u0019\u000e\u0019\b\u000f@\\"
                        )
                     )
                     .append(generalsecurityexception.getMessage())
                     .toString()
               );
            }
         }
      }
   }

   public static String spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprddm sprddm) {
      sprco sprco;
      if ((sprco = sprddm.spr_u25D1_/* $VF was: spr◑ */()) != null && !spr_u2031_.spr_u2594__u222E_/* $VF was: spr▔∮ */(sprco)) {
         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)) {
            sprrsm sprrsm = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            return new StringBuilder()
               .insert(0, spr_u215E__u233B_/* $VF was: spr⅞⌻ */(sprrsm.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()))
               .append(sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ae\u0019d?_,m\u0003h K+="))
               .toString();
         }

         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2026_)) {
            sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            return new StringBuilder()
               .insert(0, spr_u215E__u233B_/* $VF was: spr⅞⌻ */(sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0))))
               .append(sprgnz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0013\b\u0012998)="))
               .toString();
         }
      }

      return sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   private static /* synthetic */ String spr_u215E__u233B_(sprlem arg0) {
        if (sprdl.spr_u258F__uFEFF__u2014_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "MD5";
        }
        if (sprgt.spr_u2020_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "SHA1";
        }
        if (sprwr.spr_u2243_.spr_u2327__u222E_((sprxgf)arg0)) {
            return sprmzn.spr_u2156__u201C_((String)">D,>_8");
        }
        if (sprwr.spr_u233B_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "SHA256";
        }
        if (sprwr.spr_u00B6_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "SHA384";
        }
        if (sprwr.spr_u2013_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "SHA512";
        }
        if (spris.spr_u2018_.spr_u2327__u222E_((sprxgf)arg0)) {
            return sprgnz.spr_u2156__u201C_((String)".3,?1>MHD");
        }
        if (spris.spr_u2013_.spr_u2327__u222E_((sprxgf)arg0)) {
            return "RIPEMD160";
        }
        if (spris.spr_u2022_.spr_u2327__u222E_((sprxgf)arg0)) {
            return sprmzn.spr_u2156__u201C_((String)"^$\\(A)>X:");
        }
        if (sprqo.spr_u00B6_.spr_u2327__u222E_((sprxgf)arg0)) {
            return sprgnz.spr_u2156__u201C_((String)"=3)(IHKM");
        }
        return arg0.spr_u2539__u2018_();
    }
}
