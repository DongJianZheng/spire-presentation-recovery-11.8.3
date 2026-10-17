package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.ProviderException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;

public class sprajg extends sprnng {
   private Map spr_u2026_;
   private PrivateKey spr_u203C_;
   private sprvng spr_u201D_ = new sprvng(new sprrul());
   private boolean spr_u2031_;

   @Override
   public sprnfg spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm sprddm, byte[] abyte) throws spryhg {
      try {
         Key key = null;
         Cipher cipher = this.spr_u201D_.spr_u2122__u2327_/* $VF was: spr™⌧ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u2026_);
         AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u322E__u20DE__u2328_/* $VF was: spr㈮⃞⌨ */(this.spr_u250C_/* $VF was: spr┌ */());

         Key key1;
         label62: {
            try {
               Cipher cipher1;
               if (algorithmparameters != null && !this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u2019_)) {
                  cipher1 = cipher;
                  cipher.init(4, this.spr_u203C_, algorithmparameters);
               } else {
                  cipher1 = cipher;
                  cipher.init(4, this.spr_u203C_);
               }

               key = cipher1.unwrap(abyte, this.spr_u201D_.spr_u2581__u2327_/* $VF was: spr▁⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */()), 3);
               if (this.spr_u2031_) {
                  try {
                     byte[] abyte1;
                     if ((abyte1 = key.getEncoded()) == null || abyte1.length == 0) {
                        key = null;
                     }
                  } catch (Exception exception) {
                     key = null;
                  }
               }
            } catch (GeneralSecurityException generalsecurityexception) {
               key1 = key;
               break label62;
            } catch (IllegalStateException illegalstateexception) {
               key1 = key;
               break label62;
            } catch (UnsupportedOperationException unsupportedoperationexception) {
               key1 = key;
               break label62;
            } catch (ProviderException providerexception) {
            }

            key1 = key;
         }

         if (key1 == null) {
            if (algorithmparameters != null) {
               cipher.init(2, this.spr_u203C_, algorithmparameters);
            } else {
               cipher.init(2, this.spr_u203C_);
            }

            key = new SecretKeySpec(cipher.doFinal(abyte), sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }

         return new spreqg(sprddm, key);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new spryhg(
            new StringBuilder().insert(0, sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("5U'\u00107^(Q2Y:\n~")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_iZ`QdZ%TiYf]v_\u007fS?\u0016"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new spryhg(
            new StringBuilder().insert(0, sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("<Q:\u0010.Q:T7^9\n~")).append(badpaddingexception.getMessage()).toString(),
            badpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprweaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("lXsWi_a\u0016dZbYw_q^h\u0016uWwWhSqSwE?\u0016"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   public sprajg spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u2026_.put(sprlem, s);
      return this;
   }

   public sprajg spr_u25D1__u2327_/* $VF was: spr◑⌧ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   public sprajg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprvng(new sprxil(s));
      return this;
   }

   public sprajg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public sprajg(sprddm sprddm, PrivateKey privatekey) {
      super(sprddm);
      this.spr_u2026_ = new HashMap();
      this.spr_u203C_ = privatekey;
   }
}
