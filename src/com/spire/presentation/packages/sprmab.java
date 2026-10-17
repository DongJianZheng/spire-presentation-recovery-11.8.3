package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;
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

public class sprmab extends sprlza {
   private static Hashtable spr_u201D_ = new Hashtable();
   private sprhn spr_u2031_ = new sprkvd();

   static {
      spr_u201D_.put(sprm.spr_u2523_, "RSA");
      spr_u201D_.put(sprtk.spr_u2327_, "DSA");
   }

   public sprmab(byte[] abyte) throws IOException {
      super(abyte);
   }

   public sprmab(sprlza sprlza) {
      super(sprlza.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public sprmab spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprrwd(s);
      return this;
   }

   public sprmab(sprwjb sprwjb) {
      super(sprwjb);
   }

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() throws InvalidKeyException, NoSuchAlgorithmException {
      try {
         sprdce sprdce = this.spr_u2503__u203B_/* $VF was: spr┃※ */();
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprdce.spr_u2018_/* $VF was: spr‘ */());

         KeyFactory keyfactory;
         try {
            keyfactory = this.spr_u2031_.spr_u2158_/* $VF was: spr⅘ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (spr_u201D_.get(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()) != null) {
               String s = (String)spr_u201D_.get(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */());
               return this.spr_u2031_.spr_u2158_/* $VF was: spr⅘ */(s).generatePublic(x509encodedkeyspec);
            }

            throw nosuchalgorithmexception;
         }

         return keyfactory.generatePublic(x509encodedkeyspec);
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new InvalidKeyException(SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b7\u001c*\u001ce\n \r*\n,\u0000\"N5\u001b'\u0002,\re\u0005 \u0017"));
      } catch (IOException ioexception) {
         throw new InvalidKeyException(
            sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0017\u001c\n\u001cE\u000b\u001d\u001a\u0017\u000f\u0006\u001a\f\u0000\u0002N\u000e\u000b\u001cN\u0000\u0000\u0006\u0001\u0001\u0007\u000b\t"
            )
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, SaveToPdfOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u000f+\u0000*\u001ae\b,\u0000!N5\u001c*\u0018,\n \u001c\u007fN"))
               .append(nosuchproviderexception.getMessage())
               .toString()
         );
      }
   }

   public sprmab spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new spritd(provider);
      return this;
   }
}
