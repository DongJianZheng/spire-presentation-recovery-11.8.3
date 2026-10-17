package com.spire.presentation.packages;

import java.math.BigInteger;
import java.io.IOException;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;

public class spraok {
   private sprehk spr_u2031_ = new sprlkk();

   public sprzo spr_u322B__u20E1__u2444_/* $VF was: spr㈫⃡⑄ */(sprlem sprlem, PublicKey publickey) throws sprhjg {
      Signature signature;
      try {
         (signature = this.spr_u2031_.spr_u2122__u2444_/* $VF was: spr™⑄ */(sprlem)).initVerify(publickey);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprxbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016/\u0002#\u000f$C5\fa\u0005(\r%C \u000f&\f3\n5\u000b,Ya"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u001c`\u0010m\u0017!\u0006nRg\u001bo\u0016!\u0002s\u001dw\u001be\u0017sH!"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprhjg(
            new StringBuilder().insert(0, sprxbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\r7\u0002-\n%C*\u00068Ya")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      }

      sprbik sprbik = new sprbik(signature);
      return new sprfik(this, sprlem, sprbik);
   }

   public spraok spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprxkk(provider);
      return this;
   }

   public spraok spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprihk(s);
      return this;
   }


    public static  byte[] spr_u2446__u2022_(byte[] arg0) throws IOException {
        return spraok.spr_u2519__u2022_(arg0);
    }


    private static  byte[] spr_u2519__u2022_(byte[] arg0) throws IOException {
        sprrvm sprrvm2;
        int n = arg0.length / 2;
        byte[] byArray = new byte[n];
        byte[] byArray2 = new byte[n];
        System.arraycopy(arg0, 0, byArray, 0, n);
        System.arraycopy(arg0, n, byArray2, 0, n);
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_(new sprktm(new BigInteger(1, byArray)));
        sprrvm3.spr_u2153__u2502_(new sprktm(new BigInteger(1, byArray2)));
        return new sprcen(sprrvm2).spr_u2018_();
    }
}
