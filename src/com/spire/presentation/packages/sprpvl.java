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

public class sprpvl {
   private sprrr spr_u2018_;
   public static final Map spr_u2020_ = new HashMap();
   public static final Map spr_u2026_ = new HashMap();
   public static final Map spr_u203C_ = new HashMap();
   public static final Map spr_u201D_ = new HashMap();
   public static final Map spr_u2031_ = new HashMap();

   public Cipher spr_u2553__u246B_/* $VF was: spr╓⑫ */(Key key, sprddm sprddm) throws sprcsl {
      return (Cipher)spr_u2242__u2476_/* $VF was: spr≂⑶ */(new sprarl(this, sprddm, key));
   }

   public MessageDigest spr_u2157__u224B_/* $VF was: spr⅗≋ */(sprlem sprlem) throws sprcsl {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprlem)) != null) {
            try {
               return this.spr_u2018_.spr_u25A8__u2013_/* $VF was: spr▨– */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2018_.spr_u25A8__u2013_/* $VF was: spr▨– */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("CnNaO{\u0000lRjA{E/CfPgE}\u001a/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Mac spr_u2582__u246B_/* $VF was: spr▂⑫ */(sprlem sprlem) throws sprcsl {
      try {
         String s;
         if ((s = (String)spr_u2031_.get(sprlem)) != null) {
            try {
               return this.spr_u2018_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2018_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder().insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("vk{dz~5igot~p*xkv05")).append(generalsecurityexception.getMessage()).toString(),
            generalsecurityexception
         );
      }
   }

   public KeyFactory spr_u2158__u246B_/* $VF was: spr⅘⑫ */(sprlem sprlem) throws sprcsl {
      try {
         String s;
         if ((s = (String)spr_u203C_.get(sprlem)) != null) {
            try {
               return this.spr_u2018_.spr_u2158_/* $VF was: spr⅘ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2018_.spr_u2158_/* $VF was: spr⅘ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("CnNaO{\u0000lRjA{E/CfPgE}\u001a/"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public AlgorithmParameters spr_u2545__u246B_/* $VF was: spr╅⑫ */(sprlem sprlem) throws NoSuchAlgorithmException, NoSuchProviderException {
      String s;
      if ((s = (String)spr_u2020_.get(sprlem)) != null) {
         try {
            return this.spr_u2018_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u2018_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   static {
      spr_u2020_.put(sprdl.spr_u252F_, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("NPYPNP"));
      spr_u2020_.put(sprwr.spr_uFE3C_, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ne\\"));
      spr_u2020_.put(sprwr.spr_u2503_, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("TOF"));
      spr_u2020_.put(sprwr.spr_u232D_, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ne\\"));
      spr_u2026_.put(sprpsl.spr_u250D_, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("QOFOQO:IWI:Z^IF?Ekqn|dr"));
      spr_u2026_.put(sprpsl.spr_u2013_, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("aJs cMc pDc\\\u0015_AkDfNh"));
      spr_u2026_.put(sprpsl.spr_u21A0_, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("KPY:IWI:Z^IF?Ekqn|dr"));
      spr_u2026_.put(sprpsl.spr_u2022_, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("aJs cMc pDc\\\u0015_AkDfNh"));
      spr_u2026_.put(new sprlem(sprdl.spr_u252A_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("XFK:OVH:Z^IF;Ekqn|dr"));
      spr_u201D_.put(sprgt.spr_u2020_, "SHA1");
      spr_u201D_.put(sprwr.spr_u2243_, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("sGa=\u0012;"));
      spr_u201D_.put(sprwr.spr_u233B_, "SHA256");
      spr_u201D_.put(sprwr.spr_u00B6_, "SHA384");
      spr_u201D_.put(sprwr.spr_u2013_, "SHA512");
      spr_u2031_.put(sprns.spr_u2031_, "HMACSHA1");
      spr_u2031_.put(sprdl.spr_u2526_, "HMACSHA1");
      spr_u2031_.put(sprdl.spr_u250C__uFEFF__u2014_, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("BXKVY]K'8!"));
      spr_u2031_.put(sprdl.spr_u2247_, "HMACSHA256");
      spr_u2031_.put(sprdl.spr_u2503_, "HMACSHA384");
      spr_u2031_.put(sprdl.spr_u2585_, "HMACSHA512");
      spr_u203C_.put(sprdl.spr_u252A_, "RSA");
      spr_u203C_.put(sprbr.spr_u2339_, "DSA");
   }

   public static Object spr_u2242__u2476_/* $VF was: spr≂⑶ */(spryu spryu) throws sprcsl {
      try {
         return spryu.spr_u2586__uFEFF__u2014_/* $VF was: spr▆﻿— */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprcsl(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("lAa\u0007{\u0000iIaD/AcG`RfTgM!"), nosuchalgorithmexception);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprcsl(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("~ol*|dckycq*|d5gpyfkro;"), invalidkeyexception);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprcsl(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("CnN(T/FfNk\u0000\u007fR`VfDjR!"), nosuchproviderexception);
      } catch (NoSuchPaddingException nosuchpaddingexception) {
         throw new sprcsl(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("god\u007f|xpn5ztnqc{m5dz~5y`zeeg~pn;"), nosuchpaddingexception);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprcsl(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("nLhO}I{Hb\u0000\u007fA}AbE{E}S/IaVnLfD!"), invalidalgorithmparameterexception);
      } catch (InvalidParameterSpecException invalidparameterspecexception) {
         throw new sprcsl(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("XKV*tfregcabx*ekgkxoaog*fzpi5c{|tf|n;"), invalidparameterspecexception);
      }
   }

   public AlgorithmParameterGenerator spr_u2502__u246B_/* $VF was: spr│⑫ */(sprlem sprlem) throws GeneralSecurityException {
      String s;
      if ((s = (String)spr_u2020_.get(sprlem)) != null) {
         try {
            return this.spr_u2018_.spr_u2122_/* $VF was: spr™ */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         }
      }

      return this.spr_u2018_.spr_u2122_/* $VF was: spr™ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public sprddm spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem sprlem, AlgorithmParameters algorithmparameters) throws sprcsl {
      sprco sprco;
      if (algorithmparameters != null) {
         try {
            sprco = sprnbi.spr_u25A2__u2031_/* $VF was: spr▢‱ */(algorithmparameters);
         } catch (IOException ioexception) {
            throw new sprcsl(
               new StringBuilder()
                  .insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("CnNaO{\u0000jNlOkE/PnRnMjTjR|\u001a/"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      } else {
         sprco = sprpen.spr_u2031_;
      }

      return new sprddm(sprlem, sprco);
   }

   public sprpvl(sprrr sprrr) {
      this.spr_u2018_ = sprrr;
   }

   public AlgorithmParameters spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem sprlem, SecretKey secretkey, SecureRandom securerandom) throws sprcsl {
      try {
         AlgorithmParameterGenerator algorithmparametergenerator = this.spr_u2502__u246B_/* $VF was: spr│⑫ */(sprlem);
         AlgorithmParameterGenerator algorithmparametergenerator1;
         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpsl.spr_u201D_)) {
            byte[] abyte1 = new byte[8];
            boolean flag = true;
            byte[] abyte = abyte1;
            securerandom.nextBytes(abyte);

            try {
               algorithmparametergenerator.init(new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte), securerandom);
            } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
               throw new sprcsl(
                  new StringBuilder()
                     .insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("ekgkxoaogy5mpdpxt~|e{*pxgeg05"))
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
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("EwCjP{I`N/C}EnTfNh\u0000nLhO}I{Hb\u0000\u007fA}AbE{E}\u0000hEaE}A{O}\u001a/"))
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }
   }

   public KeyGenerator spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem sprlem) throws sprcsl {
      try {
         String s;
         if ((s = (String)spr_u2020_.get(sprlem)) != null) {
            try {
               return this.spr_u2018_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2018_.spr_u3181__uFEFF__u2014_/* $VF was: sprㆁ﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("vk{dz~5igot~p*~ol*ro{ogkaeg05"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public PublicKey spr_u215E__u2476_/* $VF was: spr⅞⑶ */(sprvhm sprvhm) throws sprcsl {
      try {
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprvhm.spr_u2018_/* $VF was: spr‘ */());
         sprddm sprddm = sprvhm.spr_u250F_/* $VF was: spr┏ */();
         return this.spr_u2158__u246B_/* $VF was: spr⅘⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */()).generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new sprcsl(
            new StringBuilder().insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("fNyAcIk\u0000dEv\u001a/")).append(exception.getMessage()).toString(), exception
         );
      }
   }

   public Cipher spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem sprlem) throws sprcsl {
      try {
         String s;
         if ((s = (String)spr_u2026_.get(sprlem)) != null) {
            try {
               return this.spr_u2018_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2018_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder().insert(0, sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("itd{ea*vxpkao5i|z}og05")).append(generalsecurityexception.getMessage()).toString(),
            generalsecurityexception
         );
      }
   }
}
