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

public class sprneb {
   private sprhn spr_u201D_ = new sprkvd();
   private static final Map spr_u2031_ = new HashMap();

   public sprneb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprrwd(s);
      return this;
   }

   static {
      spr_u2031_.put(sprtk.spr_u00A7_, sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rL\f\\\t"));
      spr_u2031_.put(sprm.spr_u2523_, "RSA");
      spr_u2031_.put(sprtk.spr_u2327_, "DSA");
   }

   public PublicKey spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce sprdce) throws sprkza {
      try {
         KeyFactory keyfactory = this.spr_u2544__u203B_/* $VF was: spr╄※ */(sprdce.spr_u250F_/* $VF was: spr┏ */());
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprdce.spr_u2018_/* $VF was: spr‘ */()));
      } catch (Exception exception) {
         throw new sprkza(
            new StringBuilder().insert(0, sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("zznvcq/``4l{abjf{4dqv4\u007fuff54")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   public PrivateKey spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke sprmke) throws sprkza {
      try {
         KeyFactory keyfactory = this.spr_u2544__u203B_/* $VF was: spr╄※ */(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */());
         return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprmke.spr_u2018_/* $VF was: spr‘ */()));
      } catch (Exception exception) {
         throw new sprkza(
            new StringBuilder().insert(0, sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("z&n*c-/<`hl'a>j:{hd-vh\u007f)f:5h")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   public KeyPair spr_u2547__u2042_/* $VF was: spr╇⁂ */(sprmgb sprmgb) throws sprkza {
      try {
         KeyFactory keyfactory = this.spr_u2544__u203B_/* $VF was: spr╄※ */(sprmgb.spr_u2508__u203B_/* $VF was: spr┈※ */().spr_u25D1__u21C7_/* $VF was: spr◑⇇ */());
         return new KeyPair(
            keyfactory.generatePublic(new X509EncodedKeySpec(sprmgb.spr_u2512__u2042_/* $VF was: spr┒⁂ */().spr_u2018_/* $VF was: spr‘ */())),
            keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprmgb.spr_u2508__u203B_/* $VF was: spr┈※ */().spr_u2018_/* $VF was: spr‘ */()))
         );
      } catch (Exception exception) {
         throw new sprkza(
            new StringBuilder().insert(0, sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("zznvcq/``4l{abjf{4dqv4\u007fuff54")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   public sprneb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new spritd(provider);
      return this;
   }

   private KeyFactory spr_u2544__u203B_(sprije arg0) throws NoSuchAlgorithmException, NoSuchProviderException {
      sprtzd var2 = arg0.spr_u250F_();
      String var3;
      if ((var3 = (String)spr_u2031_.get(var2)) == null) {
         var3 = var2.spr_u2539__u2018_();
      }

      return this.spr_u201D_.spr_u2158_(var3);
   }
}
