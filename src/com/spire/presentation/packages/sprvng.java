package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

public class sprvng {
   private static final Map spr_u201C_ = new HashMap();
   private static final Map spr_u2018_ = new HashMap();
   private sprrr spr_u2020_;
   private static final Map spr_u2026_ = new HashMap();
   private static final Map spr_u203C_ = new HashMap();
   private static sprqhg spr_u201D_ = new sprqhg();
   private static final Map spr_u2031_ = new HashMap();

   public Cipher spr_u2122__u2327_/* $VF was: spr™⌧ */(sprlem sprlem, Map map) throws sprhjg {
      try {
         String s = null;
         if (!map.isEmpty()) {
            s = (String)map.get(sprlem);
         }

         if (s == null) {
            s = (String)spr_u2018_.get(sprlem);
         }

         if (s != null) {
            try {
               return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception1) {
               if (s.equals(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0005MyI\u0015Ny\\\u001dO\u0005=\u0006m2h?b1"))) {
                  try {
                     return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0018\"d-\u0004-\u000eL\u001b(\b0z3*\u0007/\n%\u0004"));
                  } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
                  }
               }
            }
         }

         return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("o7b8c\",5~3m\"ivo?|>i$6v"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public Cipher spr_u322E__u20DE__u2327_/* $VF was: spr㈮⃞⌧ */(sprlem sprlem) throws sprhjg {
      try {
         String s;
         if ((s = (String)spr_u201C_.get(sprlem)) != null) {
            try {
               return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0002%\r$\u0017k\u00009\u0006*\u0017.C(\n;\u000b.\u0011qC"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public PublicKey spr_u21A1__u2326_/* $VF was: spr↡⌦ */(sprvhm sprvhm) throws sprhjg {
      try {
         KeyFactory keyfactory = this.spr_u2020_.spr_u2158_/* $VF was: spr⅘ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprvhm.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprhjg(
            new StringBuilder().insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("o7b8c\",1i\",3b5c2i2,0c$avc0,=i/6v")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000*\r%\f?C(\u0011.\u0002?\u0006k\b.\u001ak\u0005*\u0000?\f9\u001aqC"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("o7b8c\",0e8hvj7o\"c$uv|$c e2i$6v"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000*\r%\f?C(\u0011.\u0002?\u0006k\b.\u001ak\u0005*\u0000?\f9\u001aqC"))
               .append(invalidkeyspecexception.getMessage())
               .toString(),
            invalidkeyspecexception
         );
      }
   }

   static {
      spr_u2026_.put(sprgt.spr_u2020_, "SHA1");
      spr_u2026_.put(sprwr.spr_u2243_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001eMd>b"));
      spr_u2026_.put(sprwr.spr_u233B_, "SHA256");
      spr_u2026_.put(sprwr.spr_u00B6_, "SHA384");
      spr_u2026_.put(sprwr.spr_u2013_, "SHA512");
      spr_u2026_.put(spris.spr_u2018_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u00023\u000e.\u000fRy["));
      spr_u2026_.put(spris.spr_u2013_, "RIPEMD160");
      spr_u2026_.put(spris.spr_u2022_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004E\u0006I\u001bHd9`"));
      spr_u2018_.put(sprdl.spr_u252A_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00190\nL\u000e \tL\u001b(\b0z3*\u0007/\n%\u0004"));
      spr_u2018_.put(sprgt.spr_u2019_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("I:k7a7`yI\u0015Ny\\\u001dO\u0005=\u0006m2h?b1"));
      spr_u2018_.put(sprdl.spr_u2504__uFEFF__u2014_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0018\"d&\b!d,\n&\u001b3*\u0007/\n%\u0004"));
      spr_u2018_.put(sprqo.spr_u00AE_, "ECGOST3410");
      spr_u201C_.put(sprdl.spr_u2019_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0013_\u0013H\u0013[$m&"));
      spr_u201C_.put(sprdl.spr_u2519_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\bQ\u001c\u0011*\u0013"));
      spr_u201C_.put(sprwr.spr_u250B_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017I\u0005[$m&"));
      spr_u201C_.put(sprwr.spr_u224C_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u000e0\u001c\u0011*\u0013"));
      spr_u201C_.put(sprwr.spr_u201D_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017I\u0005[$m&"));
      spr_u201C_.put(sprsx.spr_u2018_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0002&\u0006'\u000f\"\u0002\u001c\u0011*\u0013"));
      spr_u201C_.put(sprsx.spr_u2020_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("O7a3`:e7[$m&"));
      spr_u201C_.put(sprsx.spr_u201D_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0002&\u0006'\u000f\"\u0002\u001c\u0011*\u0013"));
      spr_u201C_.put(sprgp.spr_u201D_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0013I\u0012[$m&"));
      spr_u201C_.put(sprdl.spr_u252F_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f&\u0018\u0006/\u0006"));
      spr_u203C_.put(sprdl.spr_u2019_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprwr.spr_u250B_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprwr.spr_u224C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprwr.spr_u201D_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u203C_.put(sprsx.spr_u2018_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprsx.spr_u2020_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprsx.spr_u201D_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u203C_.put(sprgp.spr_u201D_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprdl.spr_u252F_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put(sprwr.spr_u2018_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017I\u0005"));
      spr_u2031_.put(sprwr.spr_uFE3C_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u000e0"));
      spr_u2031_.put(sprwr.spr_u2503_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017I\u0005"));
      spr_u2031_.put(sprwr.spr_u232D_, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u000e0"));
      spr_u2031_.put(sprdl.spr_u252F_, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0013_3h3"));
      spr_u2031_.put(sprdl.spr_u251F_, "RC2");
   }

   public Cipher spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem sprlem) throws sprhjg {
      try {
         return this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0002%\r$\u0017k\u00009\u0006*\u0017.C(\n;\u000b.\u0011qC"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public String spr_u2581__u2327_/* $VF was: spr▁⌧ */(sprlem sprlem) {
      String s;
      return (s = (String)spr_u2031_.get(sprlem)) != null ? s : sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprvng(sprrr sprrr) {
      this.spr_u2020_ = sprrr;
   }

   public int spr_u222B__u2326_/* $VF was: spr∫⌦ */(sprlem sprlem) {
      return (Integer)spr_u203C_.get(sprlem);
   }

   public Signature spr_u21AE__u2327_/* $VF was: spr↮⌧ */(sprddm sprddm) {
      try {
         String s = spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprddm);
         s = new StringBuilder()
            .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0019B\u0013"))
            .append(s.substring(s.indexOf(sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c*\u001f+"))))
            .toString();
         Signature signature = this.spr_u2020_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(s);
         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)) {
            AlgorithmParameters algorithmparameters = this.spr_u2020_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
            sprnbi.spr_u3027__u233C_/* $VF was: spr〧⌼ */(algorithmparameters, sprddm.spr_u25D1_/* $VF was: spr◑ */());
            PSSParameterSpec pssparameterspec = algorithmparameters.getParameterSpec(PSSParameterSpec.class);
            signature.setParameter(pssparameterspec);
         }

         return signature;
      } catch (Exception exception) {
         return null;
      }
   }

   public String spr_u25CD__u2327_/* $VF was: spr◍⌧ */(sprlem sprlem) {
      return (String)spr_u201C_.get(sprlem);
   }

   public MessageDigest spr_u2247__u2327_/* $VF was: spr≇⌧ */(sprddm sprddm) throws GeneralSecurityException {
      try {
         MessageDigest messagedigest;
         if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u203C_)) {
            messagedigest = this.spr_u2020_
               .spr_u25A8__u2013_/* $VF was: spr▨– */(
                  new StringBuilder()
                     .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005D\u0017G\u0013>c:{"))
                     .append(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */()).spr_u2540_/* $VF was: spr╀ */())
                     .toString()
               );
         } else if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2327_)) {
            messagedigest = this.spr_u2020_
               .spr_u25A8__u2013_/* $VF was: spr▨– */(
                  new StringBuilder()
                     .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0003\"\u0000&zQsN"))
                     .append(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */()).spr_u2540_/* $VF was: spr╀ */())
                     .toString()
               );
         } else {
            messagedigest = this.spr_u2020_.spr_u25A8__u2013_/* $VF was: spr▨– */(sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(sprddm.spr_u250F_/* $VF was: spr┏ */()));
         }

         return messagedigest;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         if (spr_u2026_.get(sprddm.spr_u250F_/* $VF was: spr┏ */()) != null) {
            String s = (String)spr_u2026_.get(sprddm.spr_u250F_/* $VF was: spr┏ */());
            return this.spr_u2020_.spr_u25A8__u2013_/* $VF was: spr▨– */(s);
         } else {
            throw nosuchalgorithmexception;
         }
      }
   }

   public KeyAgreement spr_u2554__u2327_/* $VF was: spr╔⌧ */(sprlem sprlem) throws sprhjg {
      try {
         Object object = null;
         if (null != null) {
            try {
               return this.spr_u2020_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */((String)object);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2020_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m8b9xvo$i7x3,=i/,7k$i3a3b\"6v"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public KeyPairGenerator spr_u2579__u2327_/* $VF was: spr╹⌧ */(sprlem sprlem) throws sprlyl {
      try {
         Object object = null;
         if (null != null) {
            try {
               return this.spr_u2020_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */((String)object);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2020_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000*\r%\f?C(\u0011.\u0002?\u0006k\b.\u001ak\u0002,\u0011.\u0006&\u0006%\u0017qC"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public X509Certificate spr_u257F__u2327_/* $VF was: spr╿⌧ */(sprtpl sprtpl) throws CertificateException {
      try {
         CertificateFactory certificatefactory = this.spr_u2020_.spr_u2587_/* $VF was: spr▇ */(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\"c<o"));
         return (X509Certificate)certificatefactory.generateCertificate(new ByteArrayInputStream(sprtpl.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new spruog(
            new StringBuilder()
               .insert(
                  0,
                  sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "(\u0002%\r$\u0017k\u0004.\u0017k\u0006%\u0000$\u0007.\u0007k\u0005$\u0011&C$\u0005k\u0000.\u0011?\n-\n(\u0002?\u0006qC"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new spruog(
            new StringBuilder()
               .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("o7b8c\",0e8hvj7o\"c$uv|$c e2i$6v"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      }
   }

   public Signature spr_u2502__u2327_/* $VF was: spr│⌧ */(sprddm sprddm) throws GeneralSecurityException {
      String s = spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprddm);

      Signature signature;
      sprddm sprddmx;
      label31: {
         try {
            signature = this.spr_u2020_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(s);
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            if (s.endsWith(sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c*\u001f+\u00190\n\"\u0005'\u0006$\rR"))) {
               String s1 = new StringBuilder()
                  .insert(0, s.substring(0, s.indexOf(87)))
                  .append(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001fX\u001e^\u0005M\u0005_\u0017!\u0006_\u0005"))
                  .toString();
               signature = this.spr_u2020_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(s1);
               sprddmx = sprddm;
               break label31;
            }

            throw nosuchalgorithmexception;
         }

         sprddmx = sprddm;
      }

      if (sprddmx.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2545_)) {
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
         if (this.spr_u00A7__u2327_/* $VF was: spr§⌧ */(sprszm)) {
            try {
               AlgorithmParameters algorithmparameters = this.spr_u2020_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u00180"));
               algorithmparameters.init(sprszm.spr_u2018_/* $VF was: spr‘ */());
               signature.setParameter(algorithmparameters.getParameterSpec(PSSParameterSpec.class));
               return signature;
            } catch (IOException ioexception) {
               throw new GeneralSecurityException(
                  new StringBuilder()
                     .insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("y8m4`3,\"cv|$c5i%\u007fv\\\u0005_v|7~7a3x3~%6v"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }
      }

      return signature;
   }

   public static String spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem sprlem) {
      String s;
      int i;
      return (i = (s = sprmdi.spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem)).indexOf(45)) > 0 && !s.startsWith(sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018+\nP"))
         ? new StringBuilder().insert(0, s.substring(0, i)).append(s.substring(i + 1)).toString()
         : s;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public java.security.AlgorithmParameters spr_u322E__u20DE__u2328_(com.spire.presentation.packages.sprddm arg0) throws com.spire.presentation.packages.sprhjg {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprdl.spr_u252A_;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprlem)(recoveredValue1)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         return (java.security.AlgorithmParameters)(null);
      }
      com.spire.presentation.packages.sprlem recoveredValue4 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue5 = com.spire.presentation.packages.sprdl.spr_u2504__uFEFF__u2014_;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprlem)(recoveredValue4)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) == 0) {
         if (recoveredValue0 != null) {
            try {
               com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprxgf recoveredValue8 = ((com.spire.presentation.packages.sprco)(recoveredValue7)).spr_u201C_();
               byte[] recoveredValue9 = ((com.spire.presentation.packages.sprxgf)(recoveredValue8)).spr_u2018_();
               ((java.security.AlgorithmParameters)(recoveredValue0)).init((byte[])(recoveredValue9));
               return (java.security.AlgorithmParameters)((java.security.AlgorithmParameters)(recoveredValue0));
            } catch (java.io.IOException recoveredValue10) {
               com.spire.presentation.packages.sprhjg recoveredValue20 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue10)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue10));
               throw recoveredValue20;
            }
         } else {
            java.security.AlgorithmParameters recoveredValue40;
            tryExitrecoveredValue21: {
      try {
               com.spire.presentation.packages.sprrr recoveredValue22 = ((com.spire.presentation.packages.sprvng)(this)).spr_u2020_;
               com.spire.presentation.packages.sprlem recoveredValue23 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
               java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprlem)(recoveredValue23)).spr_u2539__u2018_();
               java.security.AlgorithmParameters recoveredValue25 = ((com.spire.presentation.packages.sprrr)(recoveredValue22)).spr_u258F__uFEFF__u2014_((java.lang.String)(recoveredValue24));
               java.security.AlgorithmParameters recoveredValue26 = recoveredValue25;
               recoveredValue40 = (java.security.AlgorithmParameters)(recoveredValue26);
               break tryExitrecoveredValue21;
            } catch (java.security.NoSuchAlgorithmException recoveredValue28) {
               return (java.security.AlgorithmParameters)(null);
            } catch (java.security.NoSuchProviderException recoveredValue29) {
               com.spire.presentation.packages.sprhjg recoveredValue39 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprayca.spr_u2156__u201C_((java.lang.String)(("o7b8c\",5~3m\"ivm:k9~?x>av|7~7a3x3~%6v"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue29)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue29));
               throw recoveredValue39;
            }
            }
            try {
               com.spire.presentation.packages.sprco recoveredValue41 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprxgf recoveredValue42 = ((com.spire.presentation.packages.sprco)(recoveredValue41)).spr_u201C_();
               byte[] recoveredValue43 = ((com.spire.presentation.packages.sprxgf)(recoveredValue42)).spr_u2018_();
               ((java.security.AlgorithmParameters)(recoveredValue40)).init((byte[])(recoveredValue43));
               return (java.security.AlgorithmParameters)(recoveredValue40);
            } catch (java.io.IOException recoveredValue44) {
               com.spire.presentation.packages.sprhjg recoveredValue54 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue44)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue44));
               throw recoveredValue54;
            }
         }
      } else {
         java.lang.Object recoveredValue55 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
         java.security.AlgorithmParameters recoveredValue124;
         tryExitrecoveredValue56: {
   try {
            com.spire.presentation.packages.sprrr recoveredValue57 = ((com.spire.presentation.packages.sprvng)(this)).spr_u2020_;
            java.lang.String recoveredValue58 = "C\u0017I\u0006";
            java.lang.String recoveredValue59 = com.spire.presentation.packages.sprayca.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
            java.security.AlgorithmParameters recoveredValue60 = ((com.spire.presentation.packages.sprrr)(recoveredValue57)).spr_u258F__uFEFF__u2014_((java.lang.String)(recoveredValue59));
            java.security.AlgorithmParameters recoveredValue61 = recoveredValue60;
            recoveredValue55 = (java.lang.Object)(recoveredValue61);
            recoveredValue124 = (java.security.AlgorithmParameters)(recoveredValue61);
            break tryExitrecoveredValue56;
         } catch (java.security.NoSuchAlgorithmException recoveredValue63) {
            java.lang.Object recoveredValue64 = recoveredValue55;
            if (recoveredValue64 != null) {
               try {
                  com.spire.presentation.packages.sprco recoveredValue65 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
                  com.spire.presentation.packages.sprxgf recoveredValue66 = ((com.spire.presentation.packages.sprco)(recoveredValue65)).spr_u201C_();
                  byte[] recoveredValue67 = ((com.spire.presentation.packages.sprxgf)(recoveredValue66)).spr_u2018_();
                  ((java.security.AlgorithmParameters)(recoveredValue64)).init((byte[])(recoveredValue67));
                  return (java.security.AlgorithmParameters)((java.security.AlgorithmParameters)(recoveredValue64));
               } catch (java.io.IOException recoveredValue68) {
                  com.spire.presentation.packages.sprhjg recoveredValue78 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue68)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue68));
                  throw recoveredValue78;
               }
            } else {
               java.security.AlgorithmParameters recoveredValue98;
               tryExitrecoveredValue79: {
         try {
                  com.spire.presentation.packages.sprrr recoveredValue80 = ((com.spire.presentation.packages.sprvng)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprlem recoveredValue81 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
                  java.lang.String recoveredValue82 = ((com.spire.presentation.packages.sprlem)(recoveredValue81)).spr_u2539__u2018_();
                  java.security.AlgorithmParameters recoveredValue83 = ((com.spire.presentation.packages.sprrr)(recoveredValue80)).spr_u258F__uFEFF__u2014_((java.lang.String)(recoveredValue82));
                  java.security.AlgorithmParameters recoveredValue84 = recoveredValue83;
                  recoveredValue98 = (java.security.AlgorithmParameters)(recoveredValue84);
                  break tryExitrecoveredValue79;
               } catch (java.security.NoSuchAlgorithmException recoveredValue86) {
                  return (java.security.AlgorithmParameters)(null);
               } catch (java.security.NoSuchProviderException recoveredValue87) {
                  com.spire.presentation.packages.sprhjg recoveredValue97 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprayca.spr_u2156__u201C_((java.lang.String)(("o7b8c\",5~3m\"ivm:k9~?x>av|7~7a3x3~%6v"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue87)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue87));
                  throw recoveredValue97;
               }
               }
               try {
                  com.spire.presentation.packages.sprco recoveredValue99 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
                  com.spire.presentation.packages.sprxgf recoveredValue100 = ((com.spire.presentation.packages.sprco)(recoveredValue99)).spr_u201C_();
                  byte[] recoveredValue101 = ((com.spire.presentation.packages.sprxgf)(recoveredValue100)).spr_u2018_();
                  ((java.security.AlgorithmParameters)(recoveredValue98)).init((byte[])(recoveredValue101));
                  return (java.security.AlgorithmParameters)(recoveredValue98);
               } catch (java.io.IOException recoveredValue102) {
                  com.spire.presentation.packages.sprhjg recoveredValue112 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue102)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue102));
                  throw recoveredValue112;
               }
            }
         } catch (java.security.NoSuchProviderException recoveredValue113) {
            com.spire.presentation.packages.sprhjg recoveredValue123 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\u00009\u0006*\u0017.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue113)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue113));
            throw recoveredValue123;
         }
         }
         if (recoveredValue124 != null) {
            try {
               com.spire.presentation.packages.sprco recoveredValue125 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprxgf recoveredValue126 = ((com.spire.presentation.packages.sprco)(recoveredValue125)).spr_u201C_();
               byte[] recoveredValue127 = ((com.spire.presentation.packages.sprxgf)(recoveredValue126)).spr_u2018_();
               ((java.security.AlgorithmParameters)(recoveredValue124)).init((byte[])(recoveredValue127));
               return (java.security.AlgorithmParameters)(recoveredValue124);
            } catch (java.io.IOException recoveredValue128) {
               com.spire.presentation.packages.sprhjg recoveredValue138 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue128)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue128));
               throw recoveredValue138;
            }
         } else {
            java.security.AlgorithmParameters recoveredValue158;
            tryExitrecoveredValue139: {
      try {
               com.spire.presentation.packages.sprrr recoveredValue140 = ((com.spire.presentation.packages.sprvng)(this)).spr_u2020_;
               com.spire.presentation.packages.sprlem recoveredValue141 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
               java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprlem)(recoveredValue141)).spr_u2539__u2018_();
               java.security.AlgorithmParameters recoveredValue143 = ((com.spire.presentation.packages.sprrr)(recoveredValue140)).spr_u258F__uFEFF__u2014_((java.lang.String)(recoveredValue142));
               java.security.AlgorithmParameters recoveredValue144 = recoveredValue143;
               recoveredValue158 = (java.security.AlgorithmParameters)(recoveredValue144);
               break tryExitrecoveredValue139;
            } catch (java.security.NoSuchAlgorithmException recoveredValue146) {
               return (java.security.AlgorithmParameters)(null);
            } catch (java.security.NoSuchProviderException recoveredValue147) {
               com.spire.presentation.packages.sprhjg recoveredValue157 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprayca.spr_u2156__u201C_((java.lang.String)(("o7b8c\",5~3m\"ivm:k9~?x>av|7~7a3x3~%6v"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue147)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue147));
               throw recoveredValue157;
            }
            }
            try {
               com.spire.presentation.packages.sprco recoveredValue159 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprxgf recoveredValue160 = ((com.spire.presentation.packages.sprco)(recoveredValue159)).spr_u201C_();
               byte[] recoveredValue161 = ((com.spire.presentation.packages.sprxgf)(recoveredValue160)).spr_u2018_();
               ((java.security.AlgorithmParameters)(recoveredValue158)).init((byte[])(recoveredValue161));
               return (java.security.AlgorithmParameters)(recoveredValue158);
            } catch (java.io.IOException recoveredValue162) {
               com.spire.presentation.packages.sprhjg recoveredValue172 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnez.spr_u2156__u201C_((java.lang.String)(("(\u0002%\r$\u0017k\n%\n?\n*\u000f\"\u0010.C*\u000f,\f9\n?\u000b&C;\u00029\u0002&\u0006?\u00069\u0010qC"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue162)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue162));
               throw recoveredValue172;
            }
         }
      }
   }

   private static String spr_u2528__u2327_(sprddm arg0) {
      return spr_u201D_.spr_u2449__u2013_(arg0);
   }

   private boolean spr_u00A7__u2327_(com.spire.presentation.packages.sprszm arg0) throws java.security.GeneralSecurityException {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue0 != 0) {
            com.spire.presentation.packages.sprrsm recoveredValue1 = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprrsm recoveredValue2 = recoveredValue1;
            com.spire.presentation.packages.sprddm recoveredValue3 = ((com.spire.presentation.packages.sprrsm)(recoveredValue1)).spr_u2046__u21C6_();
            com.spire.presentation.packages.sprlem recoveredValue4 = ((com.spire.presentation.packages.sprddm)(recoveredValue3)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue5 = com.spire.presentation.packages.sprdl.spr_u21C6_;
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprlem)(recoveredValue4)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue5));
            if ((recoveredValue6 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprddm recoveredValue7 = ((com.spire.presentation.packages.sprrsm)(recoveredValue2)).spr_u2541__u2013_();
               com.spire.presentation.packages.sprddm recoveredValue8 = ((com.spire.presentation.packages.sprrsm)(recoveredValue2)).spr_u2046__u21C6_();
               com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprddm)(recoveredValue8)).spr_u25D1_();
               com.spire.presentation.packages.sprddm recoveredValue10 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprddm)(recoveredValue7)).equals((java.lang.Object)(recoveredValue10));
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprddm recoveredValue12 = ((com.spire.presentation.packages.sprrsm)(recoveredValue2)).spr_u2541__u2013_();
                  java.security.MessageDigest recoveredValue13 = ((com.spire.presentation.packages.sprvng)(this)).spr_u2247__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue12));
                  java.security.MessageDigest recoveredValue14 = recoveredValue13;
                  java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprrsm)(recoveredValue2)).spr_u233E__u21C7_();
                  int recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).intValue();
                  int recoveredValue17 = ((java.security.MessageDigest)(recoveredValue14)).getDigestLength();
                  if (recoveredValue16 == recoveredValue17) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
