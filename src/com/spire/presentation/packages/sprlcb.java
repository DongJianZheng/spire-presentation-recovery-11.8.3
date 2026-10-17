package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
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

public class sprlcb extends sprbgb {
   private Map spr_u203C_;
   private sprlxa spr_u201D_ = new sprlxa(new sprkvd());
   private PrivateKey spr_u2031_;

   public sprlcb(sprije sprije, PrivateKey privatekey) {
      super(sprije);
      this.spr_u203C_ = new HashMap();
      this.spr_u2031_ = privatekey;
   }

   @Override
   public spreya spr_u251C_/* $VF was: spr├ */(sprije sprije, byte[] abyte) throws sprmfb {
      try {
         Key key = null;
         Cipher cipher = this.spr_u201D_.spr_u215B__u2042_/* $VF was: spr⅛⁂ */(this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u203C_);
         AlgorithmParameters algorithmparameters = this.spr_u201D_.spr_u2545__u2042_/* $VF was: spr╅⁂ */(this.spr_u250C_/* $VF was: spr┌ */());

         Key key1;
         label37: {
            try {
               Cipher cipher1;
               if (algorithmparameters != null) {
                  cipher1 = cipher;
                  cipher.init(4, this.spr_u2031_, algorithmparameters);
               } else {
                  cipher1 = cipher;
                  cipher.init(4, this.spr_u2031_);
               }

               key = cipher1.unwrap(abyte, this.spr_u201D_.spr_u2534__u203B_/* $VF was: spr┴※ */(sprije.spr_u250F_/* $VF was: spr┏ */()), 3);
            } catch (GeneralSecurityException generalsecurityexception) {
               key1 = key;
               break label37;
            } catch (IllegalStateException illegalstateexception) {
               key1 = key;
               break label37;
            } catch (UnsupportedOperationException unsupportedoperationexception) {
               key1 = key;
               break label37;
            } catch (ProviderException providerexception) {
               key1 = key;
               break label37;
            }

            key1 = key;
         }

         if (key1 == null) {
            cipher.init(2, this.spr_u2031_);
            key = new SecretKeySpec(cipher.doFinal(abyte), sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }

         return new sprgib(sprije, key);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprmfb(
            new StringBuilder().insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ol*|dckycq05")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprmfb(
            new StringBuilder()
               .insert(0, sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("G-B$I BaL-A\"E2G;K{\u000e"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprmfb(
            new StringBuilder().insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("wkq*ekqn|dr05")).append(badpaddingexception.getMessage()).toString(),
            badpaddingexception
         );
      }
   }

   public sprlcb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public sprlcb spr_u2588__u2042_/* $VF was: spr█⁂ */(sprtzd sprtzd, String s) {
      this.spr_u203C_.put(sprtzd, s);
      return this;
   }

   public sprlcb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprlxa(new spritd(provider));
      return this;
   }
}
