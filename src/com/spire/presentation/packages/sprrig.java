package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Hashtable;

public class sprrig extends sprmqg {
   private sprrr spr_u201D_ = new sprrul();
   private static Hashtable spr_u2031_ = new Hashtable();

   public sprrig(sprmzh sprmzh) {
      super(sprmzh);
   }

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() throws InvalidKeyException, NoSuchAlgorithmException {
      try {
         sprvhm sprvhm = this.spr_u2503__u203B_/* $VF was: spr┃※ */();
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprvhm.spr_u2018_/* $VF was: spr‘ */());

         KeyFactory keyfactory;
         try {
            keyfactory = this.spr_u201D_.spr_u2158_/* $VF was: spr⅘ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (spr_u2031_.get(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()) != null) {
               String s = (String)spr_u2031_.get(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */());
               return this.spr_u201D_.spr_u2158_/* $VF was: spr⅘ */(s).generatePublic(x509encodedkeyspec);
            }

            throw nosuchalgorithmexception;
         }

         return keyfactory.generatePublic(x509encodedkeyspec);
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new InvalidKeyException(
            sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018P\u000fM\u000f\u0002\u0019G\u001eM\u0019K\u0013E]R\b@\u0011K\u001e\u0002\u0016G\u0004")
         );
      } catch (IOException ioexception) {
         throw new InvalidKeyException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q'F:FuQ-@'U6@<Z2\u0014>Q,\u00140Z6[1];S"));
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001cL\u0013M\t\u0002\u001bK\u0013F]R\u000fM\u000bK\u0019G\u000f\u0018]"))
               .append(nosuchproviderexception.getMessage())
               .toString()
         );
      }
   }

   static {
      spr_u2031_.put(sprdl.spr_u252A_, "RSA");
      spr_u2031_.put(sprbr.spr_u2339_, "DSA");
   }

   public sprrig spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprkhi(provider);
      return this;
   }

   public sprrig(byte[] abyte) throws IOException {
      super(abyte);
   }

   public sprrig spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprxil(s);
      return this;
   }

   public sprrig(sprmqg sprmqg) {
      super(sprmqg.spr_u2509__u201D_/* $VF was: spr┉” */());
   }
}
