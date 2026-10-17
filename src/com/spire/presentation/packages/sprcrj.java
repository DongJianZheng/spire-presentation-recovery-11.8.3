package com.spire.presentation.packages;


import com.spire.presentation.packages.spraxz;
import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmdi;
import com.spire.presentation.packages.sproeb;
import com.spire.presentation.packages.sprow;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprrsm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprxgf;
import java.security.Provider;
import java.security.Security;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprcrj {
   private static final sprfan spr_u201D_ = sprpen.spr_u2031_;
   private static final Map<sprlem, String> spr_u2031_ = new HashMap<>();

   public static boolean spr_u3181__u233C_/* $VF was: sprㆁ⌼ */(sprddm sprddm) {
      return sprow.spr_u2013_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
   }

   public static String spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprddm sprddm) {
      sprco sprco;
      if ((sprco = sprddm.spr_u25D1_/* $VF was: spr◑ */()) != null && !spr_u201D_.spr_u2594__u222E_/* $VF was: spr▔∮ */(sprco)) {
         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)) {
            sprrsm sprrsm = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            return new StringBuilder()
               .insert(0, spr_u215E__u233B_/* $VF was: spr⅞⌻ */(sprrsm.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */()))
               .append(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("N>M?k\u0004x6W3t\u0010\u007ff"))
               .toString();
         }

         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2026_)) {
            sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco);
            return spr_u215E__u233B_/* $VF was: spr⅞⌻ */((sprlem)sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)) + sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("h/k.Z\u0005[\u0015^");
         }
      }

      String s;
      return (s = spr_u2031_.get(sprddm.spr_u250F_/* $VF was: spr┏ */())) != null ? s : spr_u251D__u233E_/* $VF was: spr┝⌾ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
   }

   public static void spr_u215E__u233C_/* $VF was: spr⅞⌼ */(byte[] abyte, StringBuffer stringbuffer, String s) {
      if (abyte.length > 20) {
         stringbuffer.append(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019\u0004P0W6M\"K2\u0003w"))
            .append(sprfqe.spr_u2510__u201D_/* $VF was: spr┐” */(abyte, 0, 20))
            .append(s);
         byte b0 = 20;

         for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
            if (b0 < abyte.length - 20) {
               stringbuffer.append(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("?f?f?f?f?f?f?f?f?f?f?f?"))
                  .append(sprfqe.spr_u2510__u201D_/* $VF was: spr┐” */(abyte, b0, 20))
                  .append(s);
            } else {
               stringbuffer.append(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w\u0019w"))
                  .append(sprfqe.spr_u2510__u201D_/* $VF was: spr┐” */(abyte, b0, abyte.length - b0))
                  .append(s);
            }

            b0 += 20;
         }
      } else {
         stringbuffer.append(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("?f?f?f?f?f?fL/x(~2j4z|?")).append(sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(abyte)).append(s);
      }
   }

   public static void spr_u21C6__u233C_/* $VF was: spr⇆⌼ */(Signature signature, sprco sprco) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      if (sprco != null && !spr_u201D_.spr_u2594__u222E_/* $VF was: spr▔∮ */(sprco)) {
         AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());

         try {
            algorithmparameters.init(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new SignatureException(
               new StringBuilder()
                  .insert(0, spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ev\u0012A4\\'M>V9\u00193\\4V3P9^wI6K6T2M2K$\u0003w"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         if (signature.getAlgorithm().endsWith(sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bX\u0000."))) {
            try {
               signature.setParameter(algorithmparameters.getParameterSpec(PSSParameterSpec.class));
               return;
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new SignatureException(
                  new StringBuilder()
                     .insert(0, spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012A4\\'M>V9\u00192A#K6Z#P9^wI6K6T2M2K$\u0003w"))
                     .append(generalsecurityexception.getMessage())
                     .toString()
               );
            }
         }
      }
   }

   static {
      spr_u2031_.put(sprtu.spr_u2020_, "Ed25519");
      spr_u2031_.put(sprtu.spr_u203C_, "Ed448");
      spr_u2031_.put(sprgt.spr_u00AE_, sproeb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000e^wh/k.[\u0015^"));
      spr_u2031_.put(sprbr.spr_u250C_, spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004q\u0016\b P#Q\u0013j\u0016"));
   }

   private static /* synthetic */ String spr_u215E__u233B_(sprlem arg0) {
        String string = sprmdi.spr_u2524__u222F_((sprlem)arg0);
        int n = string.indexOf(45);
        if (n > 0 && !string.startsWith(sproeb.spr_u2156__u201C_((String)"\u0015W\u0007,"))) {
            return new StringBuilder().insert(0, string.substring(0, n)).append(string.substring(n + 1)).toString();
        }
        return string;
    }


   private static String spr_u251D__u233E_(sprlem algorithm) {
      Provider provider = Security.getProvider("BC");
      String value;
      if (provider != null && (value = spr_u232C__u233E_(provider, algorithm)) != null) {
         return value;
      }
      for (Provider candidate : Security.getProviders()) {
         if (candidate != provider && (value = spr_u232C__u233E_(candidate, algorithm)) != null) {
            return value;
         }
      }
      return algorithm.spr_u2539__u2018_();
   }

   private static String spr_u232C__u233E_(Provider provider, sprlem algorithm) {
      String name = algorithm.spr_u2539__u2018_();
      String value = provider.getProperty(sproeb.spr_u2156__u201C_("\u0007s!1\u0007s/~51\u0015v!q'k3m#1") + name);
      if (value != null) return value;
      return provider.getProperty(new StringBuilder()
         .append(spraxz.spr_u2156__u201C_("x;^yx;P6Jyj>^9X#L%\\yv\u001e}y"))
         .append(name).toString());
   }
}
