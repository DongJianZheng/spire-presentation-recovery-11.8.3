package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;

public class sprukg {
   private static final Map spr_u201D_ = new HashMap();
   private sprrr spr_u2031_ = new sprrul();

   public PublicKey spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm sprvhm) throws spragg {
      try {
         KeyFactory keyfactory = this.spr_u2578__u2326_/* $VF was: spr╸⌦ */(sprvhm.spr_u250F_/* $VF was: spr┏ */());
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprvhm.spr_u2018_/* $VF was: spr‘ */()));
      } catch (Exception exception) {
         throw new spragg(
            new StringBuilder()
               .insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("aNuBxE4T{\u0000wOzVqR`\u0000\u007fEm\u0000dA}R.\u0000"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public KeyPair spr_u2540__u2326_/* $VF was: spr╀⌦ */(sprirg sprirg) throws spragg {
      try {
         KeyFactory keyfactory = this.spr_u2578__u2326_/* $VF was: spr╸⌦ */(sprirg.spr_u2508__u203B_/* $VF was: spr┈※ */().spr_u25D1__u21C7_/* $VF was: spr◑⇇ */());
         return new KeyPair(
            keyfactory.generatePublic(new X509EncodedKeySpec(sprirg.spr_u2512__u2042_/* $VF was: spr┒⁂ */().spr_u2018_/* $VF was: spr‘ */())),
            keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprirg.spr_u2508__u203B_/* $VF was: spr┈※ */().spr_u2018_/* $VF was: spr‘ */()))
         );
      } catch (Exception exception) {
         throw new spragg(
            new StringBuilder()
               .insert(
                  0,
                  sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0010\u0000\u0004\f\t\u000bE\u001a\nN\u0006\u0001\u000b\u0018\u0000\u001c\u0011N\u000e\u000b\u001cN\u0015\u000f\f\u001c_N"
                  )
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   static {
      spr_u201D_.put(sprbr.spr_u21C6_, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("eWdGa"));
      spr_u201D_.put(sprdl.spr_u252A_, "RSA");
      spr_u201D_.put(sprbr.spr_u2339_, "DSA");
   }

   public sprukg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprxil(s);
      return this;
   }

   public PrivateKey spr_u2590__u222F_/* $VF was: spr▐∯ */(sprcom sprcom) throws spragg {
      try {
         KeyFactory keyfactory = this.spr_u2578__u2326_/* $VF was: spr╸⌦ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */());
         return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprcom.spr_u2018_/* $VF was: spr‘ */()));
      } catch (Exception exception) {
         throw new spragg(
            new StringBuilder()
               .insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("aNuBxE4T{\u0000wOzVqR`\u0000\u007fEm\u0000dA}R.\u0000"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprukg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprkhi(provider);
      return this;
   }

   private KeyFactory spr_u2578__u2326_(sprddm arg0) throws NoSuchAlgorithmException, NoSuchProviderException {
      sprlem var2 = arg0.spr_u250F_();
      String var3;
      if ((var3 = (String)spr_u201D_.get(var2)) == null) {
         var3 = var2.spr_u2539__u2018_();
      }

      try {
         return this.spr_u2031_.spr_u2158_(var3);
      } catch (NoSuchAlgorithmException var5) {
         if (var3.equals(sprfiz.spr_u2156__u201C_("+&*6/"))) {
            return this.spr_u2031_.spr_u2158_("EC");
         } else {
            throw var5;
         }
      }
   }
}
