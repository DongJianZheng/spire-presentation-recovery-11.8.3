package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class sproul {
   private static final Map spr_u2020_ = new HashMap();
   private static final Set spr_u2026_ = new HashSet();
   private static final Set spr_u203C_ = new HashSet();
   private static final Set spr_u201D_ = new HashSet();
   private static Map<sprlem, String> spr_u2031_ = new HashMap<>();

   public static void spr_u3027__u233C_/* $VF was: spr〧⌼ */(AlgorithmParameters algorithmparameters, sprco sprco) throws sprlyl {
      try {
         sprnbi.spr_u3027__u233C_/* $VF was: spr〧⌼ */(algorithmparameters, sprco);
      } catch (IOException ioexception) {
         throw new sprlyl(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("7' : u7;1:6<<2r4>2=';!:8r%3'387!7'!{"), ioexception);
      }
   }

   public static String spr_u3004__u246B_/* $VF was: spr〄⑫ */(sprlem sprlem) {
      return spr_u2031_.get(sprlem);
   }

   public static boolean spr_u222E__u246B_/* $VF was: spr∮⑫ */(sprlem sprlem) {
      return spr_u201D_.contains(sprlem);
   }

   public static boolean spr_u258C__u246B_/* $VF was: spr▌⑫ */(sprlem sprlem) {
      return spr_u2026_.contains(sprlem);
   }

   public static sprdul spr_u215C__u21A1_/* $VF was: spr⅜↡ */(String s) {
      return s != null ? new sprdul(new sprpfl(s)) : new sprdul(new sprjrl());
   }

   public static Cipher spr_u2592__u244A_/* $VF was: spr▒⑊ */(sprrr sprrr, sprlem sprlem, Map map) throws sprhjg {
      try {
         String s = null;
         if (!map.isEmpty()) {
            s = (String)map.get(sprlem);
         }

         if (s == null) {
            s = (String)spr_u2020_.get(sprlem);
         }

         if (s != null) {
            try {
               return sprrr.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception1) {
               if (s.equals(sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(">7-K)'.K<//7]4\r\u0000\b\r\u0002\u0003"))) {
                  try {
                     return sprrr.spr_u2121_/* $VF was: spr℡ */(
                        sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0001\u0014}\u001b\u001d\u001b\u0017z\u0002\u001e\u0011\u0006c\u0005316<<2")
                     );
                  } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
                  }
               }
            }
         }

         return sprrr.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0005\u0002\n\u0003\u0010L\u0007\u001e\u0001\r\u0010\tD\u000f\r\u001c\f\t\u0016VD"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public static boolean spr_u257A__u246B_/* $VF was: spr╺⑫ */(sprlem sprlem) {
      return sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u252E__uFEFF__u2014_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2529_);
   }

   public static sprdsm spr_u232E__u21A0_/* $VF was: spr⌮↠ */(X509Certificate x509certificate) throws CertificateEncodingException {
      sprndm sprndm = com.spire.presentation.packages.sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getEncoded());
      return new sprdsm(sprndm.spr_u2022_/* $VF was: spr• */(), x509certificate.getSerialNumber());
   }

   public static boolean spr_u3181__u2327_/* $VF was: sprㆁ⌧ */(sprlem sprlem) {
      return spr_u203C_.contains(sprlem);
   }

   public static int spr_u322E__u20DE__u244A_/* $VF was: spr㈮⃞⑊ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u250C_)) {
         return 32;
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u250A_)) {
         return 16;
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_uFE3C_)) {
         return 24;
      } else {
         throw new IllegalArgumentException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("';9;=\"<u%'3%r4>2=';!:8"));
      }
   }

   static {
      spr_u2031_.put(sprpsl.spr_u250A_, sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%)7;6-4"));
      spr_u2031_.put(sprpsl.spr_uFE3C_, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0017\u0006\u0005\u0007\u0013\u0005"));
      spr_u2031_.put(sprpsl.spr_u250C_, sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%)7;6-4"));
      spr_u2026_.add(sprbr.spr_uFE3B_);
      spr_u2026_.add(sprhr.spr_uFE3B_);
      spr_u2026_.add(sprhr.spr_u21A1_);
      spr_u2026_.add(sprhr.spr_u21A0_);
      spr_u2026_.add(sprhr.spr_u21C6_);
      spr_u201D_.add(sprbr.spr_u00A7_);
      spr_u201D_.add(sprbr.spr_u222F_);
      spr_u201D_.add(sprhr.spr_u2023_);
      spr_u201D_.add(sprhr.spr_u233A_);
      spr_u201D_.add(sprhr.spr_u233B_);
      spr_u201D_.add(sprhr.spr_u00A9_);
      spr_u201D_.add(sprhr.spr_u201C_);
      spr_u201D_.add(sprhr.spr_u222B_);
      spr_u201D_.add(sprhr.spr_u2030_);
      spr_u201D_.add(sprhr.spr_u2328_);
      spr_u203C_.add(sprqo.spr_u2042_);
      spr_u203C_.add(sprqo.spr_u00AE_);
      spr_u203C_.add(sprdt.spr_u2046_);
      spr_u203C_.add(sprdt.spr_u00AE_);
      spr_u203C_.add(sprdt.spr_uFE3B_);
      spr_u203C_.add(sprdt.spr_u2018_);
      spr_u2020_.put(sprdl.spr_u252A_, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0006\u0013z\u0017\u0016\u0010z\u0002\u001e\u0011\u0006c\u0005316<<2"));
      spr_u2020_.put(sprgt.spr_u2019_, sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\b\u000b\u0005\u0001\u0005\u0000K)'.K<//7]4\r\u0000\b\r\u0002\u0003"));
      spr_u2020_.put(sprdl.spr_u2504__uFEFF__u2014_, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0001\u0014}\u0010\u0011\u0017}\u001a\u0013\u0010\u0002\u0005316<<2"));
      spr_u2020_.put(sprqo.spr_u00AE_, "ECGOST3410");
      spr_u2020_.put(sprip.spr_u00B6_, sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?%A/87A/))A/;7"));
   }

   public static sprco spr_u25A2__u2031_/* $VF was: spr▢‱ */(AlgorithmParameters algorithmparameters) throws sprlyl {
      try {
         return sprnbi.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder().insert(0, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("63;<:&u7-&'36&u\"4 4?0&0 &hu")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }

   public static byte[] spr_u2530__u21A1_/* $VF was: spr┰↡ */(X509Certificate x509certificate) {
      byte[] abyte;
      return (abyte = x509certificate.getExtensionValue(sprrdm.spr_u2030_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
         ? sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         : null;
   }

   public static sprdul spr_u2326__u21A0_/* $VF was: spr⌦↠ */(Provider provider) {
      return provider != null ? new sprdul(new sprdhl(provider)) : new sprdul(new sprjrl());
   }

   public static PrivateKey spr_u2550__u244A_/* $VF was: spr═⑊ */(PrivateKey privatekey) {
      return privatekey instanceof sprhzh ? spr_u2550__u244A_/* $VF was: spr═⑊ */(((sprhzh)privatekey).spr_u2447_/* $VF was: spr⑇ */()) : privatekey;
   }

   public static Key spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg sprnfg) {
      if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof Key) {
         return (Key)sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */();
      } else if (sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */() instanceof byte[]) {
         return new SecretKeySpec((byte[])sprnfg.spr_u2046__u203B_/* $VF was: spr⁆※ */(), sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\"'"));
      } else {
         throw new IllegalArgumentException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("';9;=\"<u50<0 <1u90+u&,\"0"));
      }
   }
}
