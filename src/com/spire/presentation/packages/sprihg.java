package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprihg extends sprkng {
   private SecureRandom spr_u203C_;
   private sprvng spr_u201D_ = new sprvng(new sprrul());
   private SecretKey spr_u2031_;

   public sprihg(SecretKey secretkey) {
      super(spr_u2554__u203B_/* $VF was: spr╔※ */(secretkey));
      this.spr_u2031_ = secretkey;
   }

   public static sprddm spr_u2513__u2327_/* $VF was: spr┓⌧ */(String s, int i) {
      if (s.startsWith("DES") || s.startsWith("TripleDES")) {
         return new sprddm(sprdl.spr_u2019_, sprpen.spr_u2031_);
      }

      if (s.startsWith("RC2")) {
         return new sprddm(
            new sprlem(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001:\u00010\u001b8\u00019\u001e;\u001a<\u0016&\u001e&\u0016&\u001e>\u0001;\u0001?")),
            new sprktm(58L)
         );
      }

      if (!s.startsWith(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("{>i")) && !s.startsWith(sprwr.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         if (s.startsWith(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u007f>~"))) {
            return new sprddm(sprgp.spr_u201D_);
         }

         if (s.startsWith(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("liBmCdFi"))) {
            sprlem sprlem;
            if (i == 128) {
               sprlem = sprsx.spr_u2018_;
            } else if (i == 192) {
               sprlem = sprsx.spr_u2020_;
            } else {
               if (i != 256) {
                  throw new IllegalArgumentException(
                     sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0017V\u001e]\u001aV[Q\u001eC\bS\u0001_[S\u0015\u001a8[\u0016_\u0017V\u0012[")
                  );
               }

               sprlem = sprsx.spr_u201D_;
            }

            return new sprddm(sprlem);
         } else {
            throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}AcAgXf\u000fiCo@zF|Ge"));
         }
      } else {
         sprlem sprlemx;
         if (i == 128) {
            sprlemx = sprwr.spr_u250B_;
         } else if (i == 192) {
            sprlemx = sprwr.spr_u224C_;
         } else {
            if (i != 256) {
               throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("FdCmHiC(DmV{FrJ(Ff\u000fIj["));
            }

            sprlemx = sprwr.spr_u201D_;
         }

         return new sprddm(sprlemx);
      }
   }

   public sprihg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprvng(new sprxil(s));
      return this;
   }

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      Key key = spruig.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg);
      Cipher cipher = this.spr_u201D_.spr_u322E__u20DE__u2327_/* $VF was: spr㈮⃞⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */());

      try {
         cipher.init(3, this.spr_u2031_, this.spr_u203C_);
         return cipher.wrap(key);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u001aT\u0015U\u000f\u001a\fH\u001aJ[Q\u001eCA\u001a"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprihg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sprihg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprvng(new sprkhi(provider));
      return this;
   }

   private static com.spire.presentation.packages.sprddm spr_u2554__u203B_(javax.crypto.SecretKey arg0) {
      java.lang.String recoveredValue0 = ((javax.crypto.SecretKey)(arg0)).getAlgorithm();
      byte[] recoveredValue1 = ((javax.crypto.SecretKey)(arg0)).getEncoded();
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 * 8);
      com.spire.presentation.packages.sprddm recoveredValue4 = com.spire.presentation.packages.sprihg.spr_u2513__u2327_((java.lang.String)(recoveredValue0), (int)(recoveredValue3));
      return (com.spire.presentation.packages.sprddm)(recoveredValue4);
   }
}
