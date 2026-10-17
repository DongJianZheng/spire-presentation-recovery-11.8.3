package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.RC2ParameterSpec;

public class sprsud {
   public static final Map spr_u2018_ = new HashMap();
   public static final Map spr_u2020_ = new HashMap();
   public static final Map spr_u2026_ = new HashMap();
   public static final Map spr_u203C_ = new HashMap();
   private sprhn spr_u201D_;
   public static final Map spr_u2031_ = new HashMap();

   public Cipher spr_u222E__u21A0_/* $VF was: spr∮↠ */(Key key, sprije sprije) throws sprzod {
      return (Cipher)spr_u2515__u21AE_/* $VF was: spr┕↮ */(new sprbyd(this, sprije, key));
   }

   public MessageDigest spr_u322E__u20DE__u21AE_/* $VF was: spr㈮⃞↮ */(sprtzd sprtzd) throws sprzod {
      try {
         String s;
         if ((s = (String)spr_u2018_.get(sprtzd)) != null) {
            try {
               return this.spr_u201D_.spr_u250B__uFEFF__u2014_/* $VF was: spr┋﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u201D_.spr_u250B__uFEFF__u2014_/* $VF was: spr┋﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("mB`MaW.@|FoWk\u0003mJ~KkQ4\u0003"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public static Object spr_u2515__u21AE_/* $VF was: spr┕↮ */(sprfh sprfh) throws sprzod {
      try {
         return sprfh.spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprzod(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("w!zg``r)z$4!x'{2}4|-:"), nosuchalgorithmexception);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprzod(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HkZ.J`UoOgG.J`\u0003cF}PoDk\r"), invalidkeyexception);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprzod(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#u.344&}.p`d2{6}$q2:"), nosuchproviderexception);
      } catch (NoSuchPaddingException nosuchpaddingexception) {
         throw new sprzod(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("QkR{J|Fj\u0003~BjGgMi\u0003`Lz\u0003}V~SaQzFj\r"), nosuchpaddingexception);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprzod(sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u,s/f)`(y`d!f!y%`%f34)z6u,}$:"), invalidalgorithmparameterexception);
      } catch (InvalidParameterSpecException invalidparameterspecexception) {
         throw new sprzod(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("nO`.BbDaQgWfN.SoQoNkWkQ.P~Fm\u0003gMxBbJj\r"), invalidparameterspecexception);
      }
   }

   public Cipher spr_u25CF__u21A1_/* $VF was: spr●↡ */(sprtzd sprtzd) throws sprzod {
      try {
         String s;
         if ((s = (String)spr_u2026_.get(sprtzd)) != null) {
            try {
               return this.spr_u201D_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u201D_.spr_u2121_/* $VF was: spr℡ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder().insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#u.z/``w2q!`%4#}0|%fz4")).append(generalsecurityexception.getMessage()).toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameterGenerator spr_u2553__u21A1_/* $VF was: spr╓↡ */(sprtzd sprtzd) throws GeneralSecurityException {
      String s;
      if ((s = (String)spr_u203C_.get(sprtzd)) != null) {
         try {
            return this.spr_u201D_.spr_u2122_/* $VF was: spr™ */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u201D_.spr_u2122_/* $VF was: spr™ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public KeyGenerator spr_u251E__u21A0_/* $VF was: spr┞↠ */(sprtzd sprtzd) throws sprzod {
      try {
         String s;
         if ((s = (String)spr_u203C_.get(sprtzd)) != null) {
            try {
               return this.spr_u201D_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u201D_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@oM`Lz\u0003mQkBzF.HkZ.DkMkQoWaQ4\u0003"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public KeyFactory spr_u00A7__u21A0_/* $VF was: spr§↠ */(sprtzd sprtzd) throws sprzod {
      try {
         String s;
         if ((s = (String)spr_u2031_.get(sprtzd)) != null) {
            try {
               return this.spr_u201D_.spr_u2158_/* $VF was: spr⅘ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u201D_.spr_u2158_/* $VF was: spr⅘ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder().insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#u.z/``w2q!`%4#}0|%fz4")).append(generalsecurityexception.getMessage()).toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u253C__u21A0_/* $VF was: spr┼↠ */(sprtzd sprtzd) throws NoSuchAlgorithmException, NoSuchProviderException {
      String s;
      if ((s = (String)spr_u203C_.get(sprtzd)) != null) {
         try {
            return this.spr_u201D_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u201D_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public Mac spr_u258A__u21A1_/* $VF was: spr▊↡ */(sprtzd sprtzd) throws sprzod {
      try {
         String s;
         if ((s = (String)spr_u2020_.get(sprtzd)) != null) {
            try {
               return this.spr_u201D_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u201D_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@oM`Lz\u0003mQkBzF.No@4\u0003"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprije spr_u2544__u2042_/* $VF was: spr╄⁂ */(sprtzd sprtzd, AlgorithmParameters algorithmparameters) throws sprzod {
      spra spra;
      if (algorithmparameters != null) {
         try {
            spra = sproib.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
         } catch (IOException ioexception) {
            throw new sprzod(
               new StringBuilder().insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("#u.z/``q.w/p%40u2u-q4q2gz4")).append(ioexception.getMessage()).toString(),
               ioexception
            );
         }
      } else {
         spra = sprume.spr_u201D_;
      }

      return new sprije(sprtzd, spra);
   }

   public PublicKey spr_u25D0__u21AE_/* $VF was: spr◐↮ */(sprdce sprdce) throws sprzod {
      try {
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprdce.spr_u2018_/* $VF was: spr‘ */());
         sprije sprije = sprdce.spr_u250F_/* $VF was: spr┏ */();
         return this.spr_u00A7__u21A0_/* $VF was: spr§↠ */(sprije.spr_u250F_/* $VF was: spr┏ */()).generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new sprzod(
            new StringBuilder().insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("J`UoOgG.HkZ4\u0003")).append(exception.getMessage()).toString(), exception
         );
      }
   }

   static {
      spr_u203C_.put(sprm.spr_u246B_, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004Q\u0013Q\u0004Q"));
      spr_u203C_.put(sprdg.spr_u224C_, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("bKp"));
      spr_u203C_.put(sprdg.spr_u2019_, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0005G"));
      spr_u203C_.put(sprdg.spr_u2022_, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("bKp"));
      spr_u2026_.put(spripd.spr_uFEFF__u2014_, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0005G\u0005P\u0005;\u0003V\u0003;\u0010_\u0003GuD!p$}.s"));
      spr_u2026_.put(spripd.spr_uFE34_, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Of]\fMaM\f^hMp;soGjJ`D"));
      spr_u2026_.put(spripd.spr_uFE3C_, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001Q\u0013;\u0003V\u0003;\u0010_\u0003GuD!p$}.s"));
      spr_u2026_.put(spripd.spr_u203B_, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Of]\fMaM\f^hMp;soGjJ`D"));
      spr_u2026_.put(new sprtzd(sprm.spr_u2523_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012G\u0001;\u0005W\u0002;\u0010_\u0003GqD!p$}.s"));
      spr_u2018_.put(sprdh.spr_u00A9_, "SHA1");
      spr_u2018_.put(sprdg.spr_uFE34_, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]kO\u0011<\u0017"));
      spr_u2018_.put(sprdg.spr_u201C_, "SHA256");
      spr_u2018_.put(sprdg.spr_u00B6_, "SHA384");
      spr_u2018_.put(sprdg.spr_u2122_, "SHA512");
      spr_u2020_.put(sprnd.spr_u2020_, "HMACSHA1");
      spr_u2020_.put(sprm.spr_u2449__uFEFF__u2014_, "HMACSHA1");
      spr_u2020_.put(sprm.spr_u2449_, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bY\u0001W\u0013\\\u0001&r "));
      spr_u2020_.put(sprm.spr_u250F_, "HMACSHA256");
      spr_u2020_.put(sprm.spr_u2522_, "HMACSHA384");
      spr_u2020_.put(sprm.spr_u252B__uFEFF__u2014_, "HMACSHA512");
      spr_u2031_.put(sprm.spr_u2523_, "RSA");
      spr_u2031_.put(sprtk.spr_u2327_, "DSA");
   }

   public AlgorithmParameters spr_u2502__u21A0_/* $VF was: spr│↠ */(sprtzd sprtzd, SecretKey secretkey, SecureRandom securerandom) throws sprzod {
      try {
         AlgorithmParameterGenerator algorithmparametergenerator = this.spr_u2553__u21A1_/* $VF was: spr╓↡ */(sprtzd);
         AlgorithmParameterGenerator algorithmparametergenerator1;
         if (sprtzd.equals(spripd.spr_u203C_)) {
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            byte[] abyte = abyte1;
            securerandom.nextBytes(abyte);

            try {
               algorithmparametergenerator.init(new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte), securerandom);
            } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
               throw new sprzod(
                  new StringBuilder()
                     .insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("SoQoNkWkQ}\u0003iF`F|BzJaM.F|QaQ4\u0003"))
                     .append(invalidalgorithmparameterexception)
                     .toString(),
                  invalidalgorithmparameterexception
               );
            }

            algorithmparametergenerator1 = algorithmparametergenerator;
         } else {
            algorithmparametergenerator1 = algorithmparametergenerator;
         }

         return algorithmparametergenerator1.generateParameters();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         return null;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%l#q0`){.4#f%u4}.s`u,s/f)`(y`d!f!y%`%f`s%z%f!`/fz4"))
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprsud(sprhn sprhn) {
      this.spr_u201D_ = sprhn;
   }
}
