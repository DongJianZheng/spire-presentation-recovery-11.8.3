package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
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

public class sprlxa {
   private static final Map spr_u2020_ = new HashMap();
   private sprhn spr_u2026_;
   private static final Map spr_u203C_ = new HashMap();
   private static final Map spr_u201D_ = new HashMap();
   private static final Map spr_u2031_ = new HashMap();

   public Signature spr_u2551__u203B_/* $VF was: spr║※ */(sprije sprije) {
      try {
         String s = spr_u2529__u2042_/* $VF was: spr┩⁂ */(sprije);
         s = new StringBuilder()
            .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004/\u0004%"))
            .append(s.substring(s.indexOf(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0015\u0006\u0014"))))
            .toString();
         Signature signature = this.spr_u2026_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(s);
         if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprm.spr_u2247_)) {
            AlgorithmParameters algorithmparameters = this.spr_u2026_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
            sproib.spr_u203C__u2022_/* $VF was: spr‼• */(algorithmparameters, sprije.spr_u25D1_/* $VF was: spr◑ */());
            PSSParameterSpec pssparameterspec = algorithmparameters.getParameterSpec(PSSParameterSpec.class);
            signature.setParameter(pssparameterspec);
         }

         return signature;
      } catch (Exception exception) {
         return null;
      }
   }

   public Cipher spr_u2524__u203B_/* $VF was: spr┤※ */(sprtzd sprtzd) throws sprfya {
      try {
         String s;
         if ((s = (String)spr_u201D_.get(sprtzd)) != null) {
            try {
               return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            }
         }

         return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0001$\u000e%\u0014j\u00038\u0005+\u0014/@)\t:\b/\u0012p@"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public PublicKey spr_u2593__u2042_/* $VF was: spr▓⁂ */(sprdce sprdce) throws sprfya {
      try {
         KeyFactory keyfactory = this.spr_u2026_.spr_u2158_/* $VF was: spr⅘ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprdce.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=<2=(r;7(r9<?=878r:=.?|=:r77%h|")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003+\u000e$\u000f>@)\u0012/\u0001>\u0005j\u000b/\u0019j\u0006+\u0003>\u000f8\u0019p@"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=<2=(r:;26|4=1(=.+|\".=*;87.h|"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeySpecException invalidkeyspecexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003+\u000e$\u000f>@)\u0012/\u0001>\u0005j\u000b/\u0019j\u0006+\u0003>\u000f8\u0019p@"))
               .append(invalidkeyspecexception.getMessage())
               .toString(),
            invalidkeyspecexception
         );
      }
   }

   public AlgorithmParameters spr_u2545__u2042_/* $VF was: spr╅⁂ */(sprije sprije) throws sprfya {
      if (sprije.spr_u250F_/* $VF was: spr┏ */().equals(sprm.spr_u2523_)) {
         return null;
      }

      AlgorithmParameters algorithmparameters;
      try {
         algorithmparameters = this.spr_u2026_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprije.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         return null;
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=<2=(r? 93(7|3053 5&4?|\"= =?9&9 /h|"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      }

      AlgorithmParameters algorithmparameters1 = algorithmparameters;

      try {
         algorithmparameters1.init(sprije.spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         return algorithmparameters;
      } catch (IOException ioexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0001$\u000e%\u0014j\t$\t>\t+\f#\u0013/@+\f-\u000f8\t>\b'@:\u00018\u0001'\u0005>\u00058\u0013p@"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   static {
      spr_u2020_.put(new sprtzd(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("cr`rjhbrcmaife|m|m|i")), sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!{7\u00034\u00022\u0019!"));
      spr_u2020_.put(sprm.spr_u2326_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001d`nf\u000b\u001b\b\u001a\u000e\u0001\u001d"));
      spr_u2020_.put(sprm.spr_u2506_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!xU|7\u00034\u00022\u0019!"));
      spr_u2020_.put(sprm.spr_u2506__uFEFF__u2014_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dadf\u000b\u001b\b\u001a\u000e\u0001\u001d"));
      spr_u2020_.put(sprm.spr_u2122_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!\u007fQx7\u00034\u00022\u0019!"));
      spr_u2020_.put(sprji.spr_uFE3C_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0013\u0001\bahcm\u0005\u0015\u0006\u0014\u0015\u0013\u0001\bahcl"));
      spr_u2020_.put(sprji.spr_u00A7_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r/\u00194yT{Q\u001d)\u001e(\u000f#\r/\u00194yT{P"));
      spr_u2020_.put(
         sprbm.spr_u203C_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dc\u000b\u001b\b\u001a\f\u001e\u001d\u001b\u0012\u007f\u0019\u0011\u0018\u0001\u001d")
      );
      spr_u2020_.put(sprbm.spr_u2031_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!xR~7\u00034\u00020\u0006!\u0003.g%\t$\u0019!"));
      spr_u2020_.put(
         sprbm.spr_u2018_,
         sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001d`id\u000b\u001b\b\u001a\f\u001e\u001d\u001b\u0012\u007f\u0019\u0011\u0018\u0001\u001d")
      );
      spr_u2020_.put(sprbm.spr_u201D_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!yX~7\u00034\u00020\u0006!\u0003.g%\t$\u0019!"));
      spr_u2020_.put(
         sprbm.spr_u201C_,
         sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dgm`\u000b\u001b\b\u001a\f\u001e\u001d\u001b\u0012\u007f\u0019\u0011\u0018\u0001\u001d")
      );
      spr_u2020_.put(sprbm.spr_u2026_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018)\u001a%\u0007${Vz7\u00034\u00020\u0006!\u0003.g%\t$\u0019!"));
      spr_u2020_.put(sprmg.spr_uFE3C_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dc\u000b\u001b\b\u001a\u001f\u0004\u001f\u007f\u0019\u0011\u0018\u0001\u001d"));
      spr_u2020_.put(sprmg.spr_u2013_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!xR~7\u00034\u0002#\u001c#g%\t$\u0019!"));
      spr_u2020_.put(sprmg.spr_u2026_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001d`id\u000b\u001b\b\u001a\u001f\u0004\u001f\u007f\u0019\u0011\u0018\u0001\u001d"));
      spr_u2020_.put(sprmg.spr_u00AE_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!yX~7\u00034\u0002#\u001c#g%\t$\u0019!"));
      spr_u2020_.put(sprmg.spr_u00AC_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dgm`\u000b\u001b\b\u001a\u001f\u0004\u001f\u007f\u0019\u0011\u0018\u0001\u001d"));
      spr_u2020_.put(
         new sprtzd(sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("{NxNrTzN{QyU~YdQdQdT")),
         sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0018g\u000b\u001b\b\u001a\u000e\u0001\u001d")
      );
      spr_u2020_.put(
         new sprtzd(sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("{NxNrTzN{QyU~YdQdQdR")),
         sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0018`\u000b\u001b\b\u001a\u000e\u0001\u001d")
      );
      spr_u2020_.put(
         new sprtzd(sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("QdRdX~PdQzP~PdTdS")),
         sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dc\u000b\u001b\b\u001a\u0018\u0001\u001d")
      );
      spr_u2020_.put(sprtk.spr_u2031_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!{7\u00034\u0002%\t$\u0019!"));
      spr_u2020_.put(sprtk.spr_u2242_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001d`nf\u000b\u001b\b\u001a\u0019\u0011\u0018\u0001\u001d"));
      spr_u2020_.put(sprtk.spr_u2018_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!xU|7\u00034\u0002%\t$\u0019!"));
      spr_u2020_.put(sprtk.spr_u21C6_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dadf\u000b\u001b\b\u001a\u0019\u0011\u0018\u0001\u001d"));
      spr_u2020_.put(sprtk.spr_u250B_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!\u007fQx7\u00034\u0002%\t$\u0019!"));
      spr_u2020_.put(sprdh.spr_u00B6_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001dc\u000b\u001b\b\u001a\u000e\u0001\u001d"));
      spr_u2020_.put(sprdh.spr_u2026_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!{7\u00034\u0002$\u0019!"));
      spr_u2020_.put(sprdg.spr_u2031_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001a\u001d`nf\u000b\u001b\b\u001a\u0018\u0001\u001d"));
      spr_u2020_.put(sprdg.spr_u2026_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0002!xU|7\u00034\u0002$\u0019!"));
      spr_u2020_.put(sprdh.spr_u00A9_, "SHA-1");
      spr_u2020_.put(sprdg.spr_uFE34_, "SHA-224");
      spr_u2020_.put(sprdg.spr_u201C_, "SHA-256");
      spr_u2020_.put(sprdg.spr_u00B6_, "SHA-384");
      spr_u2020_.put(sprdg.spr_u2122_, "SHA-512");
      spr_u2020_.put(spryk.spr_u2030_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u001b\f\u0017\u0011\u0016m`d"));
      spr_u2020_.put(spryk.spr_u2018_, "RIPEMD160");
      spr_u2020_.put(spryk.spr_u201D_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u00030\u000f-\u000eR\u007fV"));
      spr_u203C_.put(sprm.spr_u2523_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u000f\u0013s\u0017\u001f\u0010s\u0002\u0017\u0011\u000fc\f3865<;"));
      spr_u201D_.put(sprm.spr_u2444_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e%\u0019%\u000e%\u001d\u0012+\u0010"));
      spr_u201D_.put(sprm.spr_u2515_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0011n\u0005.3,"));
      spr_u201D_.put(sprdg.spr_u224B_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f3\u001d\u0012+\u0010"));
      spr_u201D_.put(sprdg.spr_u201D_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0017\u000f\u0005.3,"));
      spr_u201D_.put(sprdg.spr_u2018_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f3\u001d\u0012+\u0010"));
      spr_u201D_.put(sprae.spr_u2031_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011=?9>0;=\u0005.3,"));
      spr_u201D_.put(sprae.spr_u2020_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0001'\u0005&\f#\u0001\u001d\u0012+\u0010"));
      spr_u201D_.put(sprae.spr_u2018_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011=?9>0;=\u0005.3,"));
      spr_u201D_.put(sprdn.spr_u2026_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019%\u000f$\u001d\u0012+\u0010"));
      spr_u201D_.put(sprm.spr_u246B_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0019\u0001969"));
      spr_u2031_.put(sprdg.spr_uFEFF__u2014_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f3"));
      spr_u2031_.put(sprdg.spr_u224C_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0017\u000f"));
      spr_u2031_.put(sprdg.spr_u2019_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u000f3"));
      spr_u2031_.put(sprdg.spr_u2022_, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0017\u000f"));
      spr_u2031_.put(sprm.spr_u246B_, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e%\u0019\u0005.\u0005"));
      spr_u2031_.put(sprm.spr_u2519_, "RC2");
   }

   public sprlxa(sprhn sprhn) {
      this.spr_u2026_ = sprhn;
   }

   public String spr_u2534__u203B_/* $VF was: spr┴※ */(sprtzd sprtzd) {
      String s;
      return (s = (String)spr_u2031_.get(sprtzd)) != null ? s : sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public Signature spr_u2557__u203B_/* $VF was: spr╗※ */(sprije sprije) throws GeneralSecurityException {
      try {
         return this.spr_u2026_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(spr_u2529__u2042_/* $VF was: spr┩⁂ */(sprije));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         if (spr_u2020_.get(sprije.spr_u250F_/* $VF was: spr┏ */()) != null) {
            String s = (String)spr_u2020_.get(sprije.spr_u250F_/* $VF was: spr┏ */());
            return this.spr_u2026_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(s);
         } else {
            throw nosuchalgorithmexception;
         }
      }
   }

   public X509Certificate spr_u2522__u2042_/* $VF was: spr┢⁂ */(sprcyd sprcyd) throws CertificateException {
      try {
         CertificateFactory certificatefactory = this.spr_u2026_.spr_u2587_/* $VF was: spr▇ */(sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("8dUzY"));
         return (X509Certificate)certificatefactory.generateCertificate(new ByteArrayInputStream(sprcyd.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprpza(
            new StringBuilder()
               .insert(0, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=<2=(r;7(r9<?=878r:=.?|=:r?7.&5451=&9h|"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprpza(
            new StringBuilder()
               .insert(
                  0,
                  sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0003+\u000e$\u000f>@)\u0012/\u0001>\u0005j\u0003/\u0012>\t,\t)\u0001>\u0005j\u0006+\u0003>\u000f8\u0019p@"
                  )
               )
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprpza(
            new StringBuilder()
               .insert(0, sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("1=<2=(r:;26|4=1(=.+|\".=*;87.h|"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      }
   }

   public Cipher spr_u215B__u2042_/* $VF was: spr⅛⁂ */(sprtzd sprtzd, Map map) throws sprfya {
      try {
         String s = null;
         if (!map.isEmpty()) {
            s = (String)map.get(sprtzd);
         }

         if (s == null) {
            s = (String)spr_u203C_.get(sprtzd);
         }

         if (s != null) {
            try {
               return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(s);
            } catch (NoSuchAlgorithmException nosuchalgorithmexception1) {
               if (s.equals(sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00183\u000bO\u000f#\bO\u001a+\t3{0+\u0004.\t$\u0007"))) {
                  try {
                     return this.spr_u2026_
                        .spr_u2121_/* $VF was: spr℡ */(
                           sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0001\u001d}\u0012\u001d\u0012\u0017s\u0002\u0017\u0011\u000fc\f3865<;")
                        );
                  } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
                  }
               }
            }
         }

         return this.spr_u2026_.spr_u2121_/* $VF was: spr℡ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprspx.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0001$\u000e%\u0014j\u00038\u0005+\u0014/@)\t:\b/\u0012p@"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public MessageDigest spr_u2595__u2042_/* $VF was: spr▕⁂ */(sprije sprije) throws GeneralSecurityException {
      try {
         return this.spr_u2026_.spr_u250B__uFEFF__u2014_/* $VF was: spr┋﻿— */(sproib.spr_u224C__u2030_/* $VF was: spr≌‰ */(sprije.spr_u250F_/* $VF was: spr┏ */()));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         if (spr_u2020_.get(sprije.spr_u250F_/* $VF was: spr┏ */()) != null) {
            String s = (String)spr_u2020_.get(sprije.spr_u250F_/* $VF was: spr┏ */());
            return this.spr_u2026_.spr_u250B__uFEFF__u2014_/* $VF was: spr┋﻿— */(s);
         } else {
            throw nosuchalgorithmexception;
         }
      }
   }

   private static String spr_u2529__u2042_(sprije arg0) {
      spra var1;
      if ((var1 = arg0.spr_u25D1_()) != null && !sprume.spr_u201D_.equals(var1) && arg0.spr_u250F_().equals(sprm.spr_u2247_)) {
         sprqhe var2 = sprqhe.spr_u2531__u201C_(var1);
         return (new StringBuilder()).insert(0, sproib.spr_u224C__u2030_(var2.spr_u2541__u2013_().spr_u250F_())).append(sprzmg.spr_u2156__u201C_("\u0005\u0015\u0006\u0014\u0000\u000f\u0013\u001d\u001c\u0018\u001f\u001b\u0014m")).toString();
      } else {
         return spr_u2020_.containsKey(arg0.spr_u250F_()) ? (String)spr_u2020_.get(arg0.spr_u250F_()) : arg0.spr_u250F_().spr_u2539__u2018_();
      }
   }
}
