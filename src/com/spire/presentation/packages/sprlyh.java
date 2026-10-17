package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprbz;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.spream;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfzl;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprgum;
import com.spire.presentation.packages.sprhfp;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.spriu;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprjr;
import com.spire.presentation.packages.sprke;
import com.spire.presentation.packages.sprkrh;
import com.spire.presentation.packages.sprks;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlom;
import com.spire.presentation.packages.sprluh;
import com.spire.presentation.packages.sprmdi;
import com.spire.presentation.packages.sprml;
import com.spire.presentation.packages.sprmom;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpdm;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrsm;
import com.spire.presentation.packages.sprrum;
import com.spire.presentation.packages.sprssm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtsn;
import com.spire.presentation.packages.spruam;
import com.spire.presentation.packages.sprufm;
import com.spire.presentation.packages.spruu;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvqm;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.sprwzj;
import com.spire.presentation.packages.sprxbi;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxsm;
import com.spire.presentation.packages.sprzmm;
import com.spire.presentation.packages.sprzoh;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import sun.security.x509.Extension;

public class sprlyh implements sprke {
   private final sprzoh spr_u2022_;
   private static final int spr_u00AE_ = 15000;
   private String spr_u00A9_;
   private boolean spr_u2019_;
   private static final Map spr_u00B6_ = new HashMap();
   private final sprrr spr_u201C_;
   private List<Extension> spr_u2018_;
   private sprwzj spr_u2020_;
   private URI spr_u2026_;
   private Map<X509Certificate, byte[]> spr_u203C_ = Collections.emptyMap();
   private static final int spr_u201D_ = 32768;
   private X509Certificate spr_u2031_;

   @Override
   public void spr_u2522__u2013_/* $VF was: spr┢– */(sprwzj sprwzj) {
      this.spr_u2020_ = sprwzj;
      this.spr_u2019_ = sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[&G5\u001a Z$V)Q"));
      this.spr_u00A9_ = sprjcf.spr_u2535__u222C_/* $VF was: spr┵∬ */(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("uTiG4E\u007fDjXtS\u007fEOeV"));
   }

   public sprlyh(sprzoh sprzoh, sprrr sprrr) {
      this.spr_u2018_ = Collections.emptyList();
      this.spr_u2022_ = sprzoh;
      this.spr_u201C_ = sprrr;
   }

   @Override
   public void check(Certificate certificate) throws CertPathValidatorException {
      X509Certificate x509certificate = (X509Certificate)certificate;
      HashMap hashmap = new HashMap(this.spr_u203C_.size());

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u203C_.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         hashmap.put(entry.getKey(), ((byte[])entry.getValue()).clone());
      }

      HashMap hashmap1 = hashmap;
      URI uri = this.spr_u2026_;
      label88:
      if (this.spr_u2026_ != null) {
         byte[] abyte = null;
         boolean flag = false;
         if (hashmap1.get(x509certificate) == null && uri != null) {
            if (this.spr_u00A9_ == null && this.spr_u2026_ == null && !this.spr_u2019_) {
               throw new sprluh(
                  sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("xYdJ\u0017~^iVx[\u007fS:Uc\u00178XyDj\u0019\u007fY{UvR8\u0017iRnCsY}"),
                  null,
                  this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                  this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
               );
            }

            sprndm sprndm = this.spr_u203B__u233E_/* $VF was: spr※⌾ */();
            sprmom sprmom = sprkrh.spr_u2515__u233E_/* $VF was: spr┕⌾ */(
               this.spr_u2538__u233E_/* $VF was: spr┸⌾ */(new sprddm(sprgt.spr_u2020_), sprndm, new sprktm(x509certificate.getSerialNumber())),
               this.spr_u2020_,
               uri,
               this.spr_u2031_,
               Collections.unmodifiableList(this.spr_u2018_),
               this.spr_u201C_
            );

            try {
               hashmap1.put(x509certificate, sprmom.spr_u2018_/* $VF was: spr‘ */());
               flag = true;
            } catch (IOException ioexception) {
               throw new CertPathValidatorException(
                  sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0Z$V)Qe@*\u0014 Z&[!Qe{\u0006g\u0015\u00147Q6D*Z6Q"),
                  ioexception,
                  this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                  this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
               );
            }
         } else {
            List list = Collections.unmodifiableList(this.spr_u2018_);

            int i;
            for (int k = i = 0; k != list.size(); k = ++i) {
               Extension extension;
               byte[] abyte1 = (extension = (Extension)list.get(i)).getExtensionValue();
               if (spriu.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */().equals(extension.getExtensionId())) {
                  abyte = abyte1;
               }
            }
         }

         if (hashmap1.isEmpty()) {
            throw new sprluh(
               sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+[e{\u0006g\u0015\u00147Q6D*Z6QeR*A+PeR*FeU+MeW F1]#]&U1Q"),
               null,
               this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
               this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
            );
         }

         sprmom sprmomx = sprmom.spr_u2531__u201C_/* $VF was: spr┱“ */(hashmap1.get(x509certificate));
         sprktm sprktm = new sprktm(x509certificate.getSerialNumber());
         if (sprmomx != null) {
            if (0 != sprmomx.spr_u2529__u21C6_/* $VF was: spr┩⇆ */().spr_u25A9__u2500_/* $VF was: spr▩─ */()) {
               throw new CertPathValidatorException(
                  new StringBuilder()
                     .insert(0, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nw\u0016deF G5[+G \u0014#U,X P\u007f\u0014"))
                     .append(sprmomx.spr_u2529__u21C6_/* $VF was: spr┩⇆ */().spr_u2540_/* $VF was: spr╀ */())
                     .toString(),
                  null,
                  this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                  this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
               );
            }

            sprlom sprlom;
            if ((sprlom = com.spire.presentation.packages.sprlom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmomx.spr_u252C__u21C7_/* $VF was: spr┬⇇ */()))
               .spr_u2595__u21C7_/* $VF was: spr▕⇇ */()
               .spr_u2327__u222E_/* $VF was: spr⌧∮ */(spriu.spr_u00B6_)) {
               try {
                  sprzmm sprzmm = com.spire.presentation.packages.sprzmm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlom.spr_u2502__uFE34_/* $VF was: spr│︴ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
                  if (flag || spr_u253A__u233E_/* $VF was: spr┺⌾ */(sprzmm, this.spr_u2020_, abyte, this.spr_u2031_, this.spr_u201C_)) {
                     sprszm sprszm = sprxsm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */()).spr_u251E__u21A1_/* $VF was: spr┞↡ */();
                     sprssm sprssm = null;

                     for (int j = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j++) {
                        sprvqm sprvqm = com.spire.presentation.packages.sprvqm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(j));
                        if (sprktm.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprvqm.spr_u258E__u21A1_/* $VF was: spr▎↡ */().spr_u00AC_/* $VF was: spr¬ */())) {
                           sprjfn sprjfn;
                           if ((sprjfn = sprvqm.spr_u250B__u21A0_/* $VF was: spr┋↠ */()) != null
                              && this.spr_u2020_.spr_u232D__u2444_/* $VF was: spr⌭⑄ */().after(sprjfn.spr_u2557__u2031_/* $VF was: spr╗‱ */())) {
                              throw new sprxbi(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("UtIg:E\u007fDjXtD\u007f\u0017\u007fOj^hR~"));
                           }

                           if (sprssm == null || !sprssm.spr_u2541__u2013_/* $VF was: spr╁– */().equals(sprvqm.spr_u258E__u21A1_/* $VF was: spr▎↡ */().spr_u2541__u2013_/* $VF was: spr╁– */())) {
                              sprndm sprndmx = this.spr_u203B__u233E_/* $VF was: spr※⌾ */();
                              sprssm = this.spr_u2156__u233E_/* $VF was: spr⅖⌾ */(sprvqm.spr_u258E__u21A1_/* $VF was: spr▎↡ */(), sprndmx, sprktm);
                           }

                           if (sprssm.equals(sprvqm.spr_u258E__u21A1_/* $VF was: spr▎↡ */())) {
                              if (sprvqm.spr_u250C__u2030_/* $VF was: spr┌‰ */().spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
                                 return;
                              }

                              if (sprvqm.spr_u250C__u2030_/* $VF was: spr┌‰ */().spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1) {
                                 sprrum sprrum;
                                 sprfzl sprfzl = (sprrum = com.spire.presentation.packages.sprrum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvqm.spr_u250C__u2030_/* $VF was: spr┌‰ */().spr_u2591__u201D_/* $VF was: spr░” */()))
                                    .spr_u203B__u21A0_/* $VF was: spr※↠ */();
                                 throw new CertPathValidatorException(
                                    new StringBuilder()
                                       .insert(0, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W F1]#]&U1QeF B*_ Pi\u00147Q$G*Zx\u001c"))
                                       .append(sprfzl)
                                       .append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e6\u0017~VnR'"))
                                       .append(sprrum.spr_u2540__u21A0_/* $VF was: spr╀↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */())
                                       .toString(),
                                    null,
                                    this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                                    this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
                                 );
                              }

                              throw new CertPathValidatorException(
                                 sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q7@,R,W$@ \u00147Q3[.Q!\u0018eP @$])GeA+_+[2Z"),
                                 null,
                                 this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                                 this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
                              );
                           }
                        }
                     }
                  }
               } catch (CertPathValidatorException certpathvalidatorexception) {
                  throw certpathvalidatorexception;
               } catch (Exception exception) {
                  throw new CertPathValidatorException(
                     sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("oY{UvR:Cu\u0017jEuT\u007fDi\u0017UtIg:E\u007fDjXtD\u007f"),
                     exception,
                     this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                     this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
                  );
               }
            }
         } else {
            throw new sprluh(
               sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yu\u0017UtIg:E\u007fDjXtD\u007f\u0017|XoY~\u0017|Xh\u0017yRhCsQsT{C\u007f"),
               null,
               this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
               this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
            );
         }
      } else if (this.spr_u00A9_ != null) {
         try {
            uri = new URI(this.spr_u00A9_);
            break label88;
         } catch (URISyntaxException urisyntaxexception) {
            throw new CertPathValidatorException(
               new StringBuilder()
                  .insert(0, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W*Z#]\"A7U1]*ZeQ7F*F\u007f\u0014"))
                  .append(urisyntaxexception.getMessage())
                  .toString(),
               urisyntaxexception,
               this.spr_u2020_.spr_u3027__u2019_/* $VF was: spr〧’ */(),
               this.spr_u2020_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
            );
         }
      } else {
         uri = spr_u257F__u233E_/* $VF was: spr╿⌾ */(x509certificate);
         break label88;
      }
   }

   public List<CertPathValidatorException> spr_u25CD__u233E_/* $VF was: spr◍⌾ */() {
      return null;
   }

   public static URI spr_u257F__u233E_/* $VF was: spr╿⌾ */(X509Certificate x509certificate) {
      byte[] abyte;
      if ((abyte = x509certificate.getExtensionValue(sprrdm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) == null) {
         return null;
      }

      sprufm[] asprufm = spream.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u222F__u21C6_/* $VF was: spr∯⇆ */();

      int i;
      for (int j = i = 0; j != asprufm.length; j = ++i) {
         sprufm sprufm = asprufm[i];
         sprigm sprigm;
         if (sprufm.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprufm.spr_u2506__u21C6_/* $VF was: spr┆⇆ */())
            && (sprigm = sprufm.spr_u233B__u21C7_/* $VF was: spr⌻⇇ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 6) {
            try {
               return new URI(((sprml)sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            } catch (URISyntaxException urisyntaxexception) {
            }
         }
      }

      return null;
   }

   public void spr_u2504__u233E_/* $VF was: spr┄⌾ */(boolean i) throws CertPathValidatorException {
      if (i) {
         throw new CertPathValidatorException(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("QuEmVhS:TrRy\\sY}\u0017tXn\u0017iBjGuEnR~"));
      }

      this.spr_u2020_ = null;
      this.spr_u2019_ = sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[&G5\u001a Z$V)Q"));
      this.spr_u00A9_ = sprjcf.spr_u2535__u222C_/* $VF was: spr┵∬ */(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("uTiG4E\u007fDjXtS\u007fEOeV"));
   }

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
   }

   public boolean spr_u25A9__u233E_/* $VF was: spr▩⌾ */() {
      return false;
   }

   public static boolean spr_u253A__u233E_/* $VF was: spr┺⌾ */(sprzmm sprzmm, sprwzj sprwzj, byte[] abyte, X509Certificate x509certificate, sprrr sprrr) throws CertPathValidatorException {
      try {
         sprszm sprszm = sprzmm.spr_u2529__u2031_/* $VF was: spr┩‱ */();
         Signature signature = sprrr.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprzmm.spr_u2518__u203B_/* $VF was: spr┘※ */()));
         X509Certificate x509certificate1;
         if ((x509certificate1 = spr_u2122__u233E_/* $VF was: spr™⌾ */(sprzmm, sprwzj.spr_u2120__u2440_/* $VF was: spr℠⑀ */(), x509certificate, sprrr)) == null && sprszm == null) {
            throw new CertPathValidatorException(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("xYdJ\u0017hRiGuY~Rh\u0017yRhCsQsT{C\u007f\u0017tXn\u0017|XoY~"));
         }

         Signature signature1;
         if (x509certificate1 != null) {
            signature1 = signature;
            signature.initVerify(x509certificate1.getPublicKey());
         } else {
            CertificateFactory certificatefactory = sprrr.spr_u2587_/* $VF was: spr▇ */(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("lk\u0001u\r"));
            X509Certificate x509certificate2 = (X509Certificate)certificatefactory.generateCertificate(
               new ByteArrayInputStream(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0).spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */())
            );
            x509certificate2.verify(sprwzj.spr_u2120__u2440_/* $VF was: spr℠⑀ */().getPublicKey());
            x509certificate2.checkValidity(sprwzj.spr_u232D__u2444_/* $VF was: spr⌭⑄ */());
            if (!spr_u2525__u233E_/* $VF was: spr┥⌾ */(sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u322E__u20DE__u21C7_/* $VF was: spr㈮⃞⇇ */(), x509certificate2, sprrr)) {
               throw new CertPathValidatorException(
                  sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u007fDjXtS\u007fE:T\u007fEn^|^yVnR:SuRi\u0017tXn\u0017wVnTr\u0017hRiGuY~Rh~^"),
                  null,
                  sprwzj.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                  sprwzj.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
               );
            }

            List list;
            if ((list = x509certificate2.getExtendedKeyUsage()) == null || !list.contains(sprpdm.spr_u222E_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
               throw new CertPathValidatorException(
                  sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7Q6D*Z!Q7\u0014&Q7@,R,W$@ \u0014+[1\u00143U)]!\u0014#[7\u00146]\"Z,Z\"\u0014\nw\u0016deF G5[+G G"),
                  null,
                  sprwzj.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                  sprwzj.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
               );
            }

            signature1 = signature;
            signature.initVerify(x509certificate2);
         }

         signature1.update(sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         if (signature.verify(sprzmm.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */())) {
            if (abyte != null) {
               sprrdm sprrdm = sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2530__u21AE_/* $VF was: spr┰↮ */().spr_u2550__u222D_/* $VF was: spr═∭ */(spriu.spr_u2031_);
               if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */())) {
                  throw new CertPathValidatorException(
                     sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("tXtT\u007f\u0017w^iZ{Cy_:^t\u0017UtIg:E\u007fDjXtD\u007f"),
                     null,
                     sprwzj.spr_u3027__u2019_/* $VF was: spr〧’ */(),
                     sprwzj.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
                  );
               }
            }

            return true;
         } else {
            return false;
         }
      } catch (CertPathValidatorException certpathvalidatorexception) {
         throw certpathvalidatorexception;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new CertPathValidatorException(
            new StringBuilder()
               .insert(0, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0006g\u0015\u00147Q6D*Z6QeR$])A7Q\u007f\u0014"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception,
            sprwzj.spr_u3027__u2019_/* $VF was: spr〧’ */(),
            sprwzj.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
         );
      } catch (IOException ioexception) {
         throw new CertPathValidatorException(
            new StringBuilder()
               .insert(0, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("UtIg:E\u007fDjXtD\u007f\u0017|Vs[oE\u007f\r:"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception,
            sprwzj.spr_u3027__u2019_/* $VF was: spr〧’ */(),
            sprwzj.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()
         );
      }
   }

   static {
      spr_u00B6_.put(
         new sprlem(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u001aw\u001a}\u0000u\u001at\u0005v\u0001q\rk\u0005k\u0005k\u0001")),
         sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0006M~N\u007fHd[")
      );
      spr_u00B6_.put(sprdl.spr_u246B_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruw\u0006qc\f`\rf\u0016u"));
      spr_u00B6_.put(sprdl.spr_u2522_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0005/\u0001M~N\u007fHd["));
      spr_u00B6_.put(sprdl.spr_u2516_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruv\fqc\f`\rf\u0016u"));
      spr_u00B6_.put(sprdl.spr_u2339_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0002+\u0005M~N\u007fHd["));
      spr_u00B6_.put(sprqo.spr_u2122_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002{\u0016`v\u0000t\u0005\u0012}\u0011|\u0002{\u0016`v\u0000t\u0004"));
      spr_u00B6_.put(sprqo.spr_uFE3B_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("pUdN\u0004.\u0006+`ScRrYpUdN\u0004.\u0006*"));
      spr_u00B6_.put(
         sprdt.spr_u2026_,
         sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0002{\u0016`v\u0000t\u0005h\u0006u\u0005w\u0019w\u0001sc\f`\rq\u0006s\ng\u0011\u0007q\u0005u\u0019w\u0004t\u0006h\u0006p\u0002"
         )
      );
      spr_u00B6_.put(
         sprdt.spr_u2122_,
         sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("pUdN\u0004.\u0006+\u001a(\u0007+\u00057\u0002+\u0005M~N\u007f_t]xIc)\u0003+\u00077\u0005*\u0006(\u001a/\u0006(")
      );
      spr_u00B6_.put(sprjr.spr_u00AC_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rutc\f`\rd\tu\fzhq\u0006p\u0016u"));
      spr_u00B6_.put(sprjr.spr_uFE3B_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0005(\u0003M~N\u007fJ{[~T\u001a_t^d["));
      spr_u00B6_.put(sprjr.spr_u2030_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruw\u0001sc\f`\rd\tu\fzhq\u0006p\u0016u"));
      spr_u00B6_.put(sprjr.spr_u203B_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0004\"\u0003M~N\u007fJ{[~T\u001a_t^d["));
      spr_u00B6_.put(sprjr.spr_u203C_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rup\u0005wc\f`\rd\tu\fzhq\u0006p\u0016u"));
      spr_u00B6_.put(sprjr.spr_u2022_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("eSg_z^\u0006,\u0007M~N\u007fJ{[~T\u001a_t^d["));
      spr_u00B6_.put(sprks.spr_uFE3B_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rutc\f`\rw\u0013whq\u0006p\u0016u"));
      spr_u00B6_.put(sprks.spr_u201C_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0005(\u0003M~N\u007fYaY\u001a_t^d["));
      spr_u00B6_.put(sprks.spr_u203B_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruw\u0001sc\f`\rw\u0013whq\u0006p\u0016u"));
      spr_u00B6_.put(sprks.spr_u2019_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0004\"\u0003M~N\u007fYaY\u001a_t^d["));
      spr_u00B6_.put(sprks.spr_u2030_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rup\u0005wc\f`\rw\u0013whq\u0006p\u0016u"));
      spr_u00B6_.put(sprbz.spr_u201D_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("oWdI"));
      spr_u00B6_.put(sprbz.spr_u2031_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dy\u0016g\b`"));
      spr_u00B6_.put(
         new sprlem(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00064\u00054\u000f.\u00074\u0006+\u0004/\u0003#\u0019+\u0019+\u0019.")),
         sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bppc\f`\rf\u0016u")
      );
      spr_u00B6_.put(
         new sprlem(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00064\u00054\u000f.\u00074\u0006+\u0004/\u0003#\u0019+\u0019+\u0019(")),
         sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bpwc\f`\rf\u0016u")
      );
      spr_u00B6_.put(
         new sprlem(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0019(\u0019\"\u0003*\u0019+\u0007*\u0003*\u0019.\u0019)")),
         sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rutc\f`\rp\u0016u")
      );
      spr_u00B6_.put(sprbr.spr_u21A1_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0006M~N\u007f_t^d["));
      spr_u00B6_.put(sprbr.spr_u2506_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruw\u0006qc\f`\rq\u0006p\u0016u"));
      spr_u00B6_.put(sprbr.spr_u2046_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0005/\u0001M~N\u007f_t^d["));
      spr_u00B6_.put(sprbr.spr_u2122_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruv\fqc\f`\rq\u0006p\u0016u"));
      spr_u00B6_.put(sprbr.spr_u232D_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0002+\u0005M~N\u007f_t^d["));
      spr_u00B6_.put(sprgt.spr_u2031_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\rutc\f`\rf\u0016u"));
      spr_u00B6_.put(sprgt.spr_u00AE_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0006M~N\u007f^d["));
      spr_u00B6_.put(sprwr.spr_u2046_, sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\ruw\u0006qc\f`\rp\u0016u"));
      spr_u00B6_.put(sprwr.spr_u2042_, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u007f[\u0005/\u0001M~N\u007f^d["));
   }

   public Set<String> spr_u2511__u201D_/* $VF was: spr┑” */() {
      return null;
   }

   private /* synthetic */ sprndm spr_u203B__u233E_() throws CertPathValidatorException {
        try {
            return sprndm.spr_u2531__u201C_((Object)this.spr_u2020_.spr_u2120__u2440_().getEncoded());
        }
        catch (Exception exception) {
            throw new CertPathValidatorException(new StringBuilder().insert(0, sprhfp.spr_u2156__u201C_((String)"W$Z+[1\u00145F*W G6\u00146]\"Z,Z\"\u0014&Q7@\u007f\u0014")).append(exception.getMessage()).toString(), (Throwable)exception, this.spr_u2020_.spr_u3027__u2019_(), this.spr_u2020_.spr_u250D__uFEFF__u2014_());
        }
    }

   private com.spire.presentation.packages.sprssm spr_u2156__u233E_(com.spire.presentation.packages.sprssm arg0, com.spire.presentation.packages.sprndm arg1, com.spire.presentation.packages.sprktm arg2) throws java.security.cert.CertPathValidatorException {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.sprssm)(arg0)).spr_u2541__u2013_();
      com.spire.presentation.packages.sprssm recoveredValue1 = this.spr_u2538__u233E_((com.spire.presentation.packages.sprddm)(recoveredValue0), (com.spire.presentation.packages.sprndm)(arg1), (com.spire.presentation.packages.sprktm)(arg2));
      return recoveredValue1;
   }

   private static java.security.cert.X509Certificate spr_u2122__u233E_(com.spire.presentation.packages.sprzmm arg0, java.security.cert.X509Certificate arg1, java.security.cert.X509Certificate arg2, com.spire.presentation.packages.sprrr arg3) throws java.security.NoSuchProviderException, java.security.NoSuchAlgorithmException {
      com.spire.presentation.packages.sprxsm recoveredValue0 = ((com.spire.presentation.packages.sprzmm)(arg0)).spr_u2446__u21C6_();
      com.spire.presentation.packages.sprgum recoveredValue1 = ((com.spire.presentation.packages.sprxsm)(recoveredValue0)).spr_u322E__u20DE__u21C7_();
      com.spire.presentation.packages.sprgum recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprgum)(recoveredValue1)).spr_u215C__u21C7_();
      byte[] recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         com.spire.presentation.packages.spruu recoveredValue5 = com.spire.presentation.packages.spruam.spr_u06E9_;
         com.spire.presentation.packages.sprnbm recoveredValue6 = ((com.spire.presentation.packages.sprgum)(recoveredValue2)).spr_u232D__uFEFF__u2014_();
         com.spire.presentation.packages.sprnbm recoveredValue7 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue5), (java.lang.Object)(recoveredValue6));
         com.spire.presentation.packages.sprnbm recoveredValue8 = recoveredValue7;
         java.security.cert.X509Certificate recoveredValue9 = arg2;
         if (arg2 == null) {
            java.security.cert.X509Certificate recoveredValue10 = arg1;
            if (arg1 == null) {
               return (java.security.cert.X509Certificate)(null);
            } else {
               com.spire.presentation.packages.spruu recoveredValue11 = com.spire.presentation.packages.spruam.spr_u06E9_;
               javax.security.auth.x500.X500Principal recoveredValue12 = ((java.security.cert.X509Certificate)(recoveredValue10)).getSubjectX500Principal();
               byte[] recoveredValue13 = ((javax.security.auth.x500.X500Principal)(recoveredValue12)).getEncoded();
               com.spire.presentation.packages.sprnbm recoveredValue14 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue11), (java.lang.Object)(recoveredValue13));
               boolean recoveredValue15 = ((com.spire.presentation.packages.sprnbm)(recoveredValue8)).equals((java.lang.Object)(recoveredValue14));
               if (!((recoveredValue15 ? 1 : 0) == 0)) {
                  return (java.security.cert.X509Certificate)(recoveredValue10);
               }
               return (java.security.cert.X509Certificate)(null);
            }
         } else {
            com.spire.presentation.packages.spruu recoveredValue16 = com.spire.presentation.packages.spruam.spr_u06E9_;
            javax.security.auth.x500.X500Principal recoveredValue17 = ((java.security.cert.X509Certificate)(recoveredValue9)).getSubjectX500Principal();
            byte[] recoveredValue18 = ((javax.security.auth.x500.X500Principal)(recoveredValue17)).getEncoded();
            com.spire.presentation.packages.sprnbm recoveredValue19 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue16), (java.lang.Object)(recoveredValue18));
            boolean recoveredValue20 = ((com.spire.presentation.packages.sprnbm)(recoveredValue8)).equals((java.lang.Object)(recoveredValue19));
            if (!((recoveredValue20 ? 1 : 0) == 0)) {
               return (java.security.cert.X509Certificate)(recoveredValue9);
            }
            java.security.cert.X509Certificate recoveredValue21 = arg1;
            if (arg1 == null) {
               return (java.security.cert.X509Certificate)(null);
            } else {
               com.spire.presentation.packages.spruu recoveredValue22 = com.spire.presentation.packages.spruam.spr_u06E9_;
               javax.security.auth.x500.X500Principal recoveredValue23 = ((java.security.cert.X509Certificate)(recoveredValue21)).getSubjectX500Principal();
               byte[] recoveredValue24 = ((javax.security.auth.x500.X500Principal)(recoveredValue23)).getEncoded();
               com.spire.presentation.packages.sprnbm recoveredValue25 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue22), (java.lang.Object)(recoveredValue24));
               boolean recoveredValue26 = ((com.spire.presentation.packages.sprnbm)(recoveredValue8)).equals((java.lang.Object)(recoveredValue25));
               if (!((recoveredValue26 ? 1 : 0) == 0)) {
                  return (java.security.cert.X509Certificate)(recoveredValue21);
               }
               return (java.security.cert.X509Certificate)(null);
            }
         }
      } else {
         java.lang.String recoveredValue27 = "SHA1";
         java.security.MessageDigest recoveredValue28 = ((com.spire.presentation.packages.sprrr)(arg3)).spr_u25A8__u2013_((java.lang.String)(recoveredValue27));
         java.security.MessageDigest recoveredValue29 = recoveredValue28;
         java.security.cert.X509Certificate recoveredValue30 = arg2;
         if (arg2 == null) {
            java.security.cert.X509Certificate recoveredValue31 = arg1;
            if (arg1 == null) {
               return (java.security.cert.X509Certificate)(null);
            } else {
               java.security.PublicKey recoveredValue32 = ((java.security.cert.X509Certificate)(recoveredValue31)).getPublicKey();
               byte[] recoveredValue33 = com.spire.presentation.packages.sprlyh.spr_u25CD__u233C_((java.security.MessageDigest)(recoveredValue29), (java.security.PublicKey)(recoveredValue32));
               boolean recoveredValue34 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue4), (byte[])(recoveredValue33));
               if (!((recoveredValue34 ? 1 : 0) == 0)) {
                  return (java.security.cert.X509Certificate)(recoveredValue31);
               }
               return (java.security.cert.X509Certificate)(null);
            }
         } else {
            java.security.PublicKey recoveredValue35 = ((java.security.cert.X509Certificate)(recoveredValue30)).getPublicKey();
            byte[] recoveredValue36 = com.spire.presentation.packages.sprlyh.spr_u25CD__u233C_((java.security.MessageDigest)(recoveredValue29), (java.security.PublicKey)(recoveredValue35));
            boolean recoveredValue37 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue4), (byte[])(recoveredValue36));
            if (!((recoveredValue37 ? 1 : 0) == 0)) {
               return (java.security.cert.X509Certificate)(recoveredValue30);
            }
            java.security.cert.X509Certificate recoveredValue38 = arg1;
            if (arg1 == null) {
               return (java.security.cert.X509Certificate)(null);
            } else {
               java.security.PublicKey recoveredValue39 = ((java.security.cert.X509Certificate)(recoveredValue38)).getPublicKey();
               byte[] recoveredValue40 = com.spire.presentation.packages.sprlyh.spr_u25CD__u233C_((java.security.MessageDigest)(recoveredValue29), (java.security.PublicKey)(recoveredValue39));
               boolean recoveredValue41 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue4), (byte[])(recoveredValue40));
               if (!((recoveredValue41 ? 1 : 0) == 0)) {
                  return (java.security.cert.X509Certificate)(recoveredValue38);
               }
               return (java.security.cert.X509Certificate)(null);
            }
         }
      }
   }

   private static java.lang.String spr_u2528__u2327_(com.spire.presentation.packages.sprddm arg0) {
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
      com.spire.presentation.packages.sprco recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         java.util.Map recoveredValue2 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
         com.spire.presentation.packages.sprlem recoveredValue3 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
         boolean recoveredValue4 = ((java.util.Map)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            java.util.Map recoveredValue5 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
            com.spire.presentation.packages.sprlem recoveredValue6 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            java.lang.Object recoveredValue7 = ((java.util.Map)(recoveredValue5)).get((java.lang.Object)(recoveredValue6));
            java.lang.String recoveredValue8 = (java.lang.String)((java.lang.Object)(recoveredValue7));
            return (java.lang.String)(recoveredValue8);
         }
         com.spire.presentation.packages.sprlem recoveredValue9 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprlem)(recoveredValue9)).spr_u2539__u2018_();
         return (java.lang.String)(recoveredValue10);
      } else {
         com.spire.presentation.packages.sprpen recoveredValue11 = com.spire.presentation.packages.sprpen.spr_u2031_;
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprpen)(recoveredValue11)).spr_u2594__u222E_((com.spire.presentation.packages.sprco)(recoveredValue1));
         if ((recoveredValue12 ? 1 : 0) != 0) {
            java.util.Map recoveredValue13 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
            com.spire.presentation.packages.sprlem recoveredValue14 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            boolean recoveredValue15 = ((java.util.Map)(recoveredValue13)).containsKey((java.lang.Object)(recoveredValue14));
            if (!((recoveredValue15 ? 1 : 0) == 0)) {
               java.util.Map recoveredValue16 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
               com.spire.presentation.packages.sprlem recoveredValue17 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
               java.lang.Object recoveredValue18 = ((java.util.Map)(recoveredValue16)).get((java.lang.Object)(recoveredValue17));
               java.lang.String recoveredValue19 = (java.lang.String)((java.lang.Object)(recoveredValue18));
               return (java.lang.String)(recoveredValue19);
            }
            com.spire.presentation.packages.sprlem recoveredValue20 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprlem)(recoveredValue20)).spr_u2539__u2018_();
            return (java.lang.String)(recoveredValue21);
         } else {
            com.spire.presentation.packages.sprlem recoveredValue22 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue23 = com.spire.presentation.packages.sprdl.spr_u2545_;
            boolean recoveredValue24 = ((com.spire.presentation.packages.sprlem)(recoveredValue22)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue23));
            if (!((recoveredValue24 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprrsm recoveredValue25 = com.spire.presentation.packages.sprrsm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
               com.spire.presentation.packages.sprrsm recoveredValue26 = recoveredValue25;
               java.lang.StringBuilder recoveredValue28 = new java.lang.StringBuilder();
               com.spire.presentation.packages.sprddm recoveredValue29 = ((com.spire.presentation.packages.sprrsm)(recoveredValue26)).spr_u2541__u2013_();
               com.spire.presentation.packages.sprlem recoveredValue30 = ((com.spire.presentation.packages.sprddm)(recoveredValue29)).spr_u250F_();
               java.lang.String recoveredValue31 = com.spire.presentation.packages.sprlyh.spr_u2524__u222F_((com.spire.presentation.packages.sprlem)(recoveredValue30));
               java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue28)).insert((int)(0), (java.lang.String)(recoveredValue31));
               java.lang.String recoveredValue33 = "\u0012}\u0011|\u0017g\u0004u\u000bp\bs\u0003\u0005";
               java.lang.String recoveredValue34 = com.spire.presentation.packages.sprhfp.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
               java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue34));
               java.lang.String recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue35)).toString();
               return (java.lang.String)(recoveredValue36);
            }
            java.util.Map recoveredValue37 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
            com.spire.presentation.packages.sprlem recoveredValue38 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            boolean recoveredValue39 = ((java.util.Map)(recoveredValue37)).containsKey((java.lang.Object)(recoveredValue38));
            if (!((recoveredValue39 ? 1 : 0) == 0)) {
               java.util.Map recoveredValue40 = com.spire.presentation.packages.sprlyh.spr_u00B6_;
               com.spire.presentation.packages.sprlem recoveredValue41 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
               java.lang.Object recoveredValue42 = ((java.util.Map)(recoveredValue40)).get((java.lang.Object)(recoveredValue41));
               java.lang.String recoveredValue43 = (java.lang.String)((java.lang.Object)(recoveredValue42));
               return (java.lang.String)(recoveredValue43);
            }
            com.spire.presentation.packages.sprlem recoveredValue44 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
            java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprlem)(recoveredValue44)).spr_u2539__u2018_();
            return (java.lang.String)(recoveredValue45);
         }
      }
   }

   private static boolean spr_u2525__u233E_(com.spire.presentation.packages.sprgum arg0, java.security.cert.X509Certificate arg1, com.spire.presentation.packages.sprrr arg2) throws java.security.NoSuchProviderException, java.security.NoSuchAlgorithmException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprgum)(arg0)).spr_u215C__u21C7_();
      byte[] recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 == null)) {
         java.lang.String recoveredValue2 = "SHA1";
         java.security.MessageDigest recoveredValue3 = ((com.spire.presentation.packages.sprrr)(arg2)).spr_u25A8__u2013_((java.lang.String)(recoveredValue2));
         java.security.MessageDigest recoveredValue4 = recoveredValue3;
         java.security.PublicKey recoveredValue5 = ((java.security.cert.X509Certificate)(arg1)).getPublicKey();
         byte[] recoveredValue6 = com.spire.presentation.packages.sprlyh.spr_u25CD__u233C_((java.security.MessageDigest)(recoveredValue4), (java.security.PublicKey)(recoveredValue5));
         boolean recoveredValue7 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue1), (byte[])(recoveredValue6));
         return recoveredValue7;
      }
      com.spire.presentation.packages.spruu recoveredValue8 = com.spire.presentation.packages.spruam.spr_u06E9_;
      com.spire.presentation.packages.sprnbm recoveredValue9 = ((com.spire.presentation.packages.sprgum)(arg0)).spr_u232D__uFEFF__u2014_();
      com.spire.presentation.packages.sprnbm recoveredValue10 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue8), (java.lang.Object)(recoveredValue9));
      com.spire.presentation.packages.sprnbm recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.spruu recoveredValue12 = com.spire.presentation.packages.spruam.spr_u06E9_;
      javax.security.auth.x500.X500Principal recoveredValue13 = ((java.security.cert.X509Certificate)(arg1)).getSubjectX500Principal();
      byte[] recoveredValue14 = ((javax.security.auth.x500.X500Principal)(recoveredValue13)).getEncoded();
      com.spire.presentation.packages.sprnbm recoveredValue15 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue12), (java.lang.Object)(recoveredValue14));
      boolean recoveredValue16 = ((com.spire.presentation.packages.sprnbm)(recoveredValue10)).equals((java.lang.Object)(recoveredValue15));
      return recoveredValue16;
   }

   private static java.lang.String spr_u2524__u222F_(com.spire.presentation.packages.sprlem arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprmdi.spr_u2524__u222F_((com.spire.presentation.packages.sprlem)(arg0));
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.lang.String)(recoveredValue0)).indexOf((int)(45));
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 <= 0) {
         return (java.lang.String)(recoveredValue1);
      } else {
         java.lang.String recoveredValue4 = "dRv)";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprtsn.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue1)).startsWith((java.lang.String)(recoveredValue5));
         if (!((recoveredValue6 ? 1 : 0) != 0)) {
            java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder();
            java.lang.String recoveredValue9 = ((java.lang.String)(recoveredValue1)).substring((int)(0), (int)(recoveredValue3));
            java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue8)).insert((int)(0), (java.lang.String)(recoveredValue9));
            int recoveredValue11 = (recoveredValue3 + 1);
            java.lang.String recoveredValue12 = ((java.lang.String)(recoveredValue1)).substring((int)(recoveredValue11));
            java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue10)).append((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).toString();
            return (java.lang.String)(recoveredValue14);
         }
         return (java.lang.String)(recoveredValue1);
      }
   }

   private static byte[] spr_u25CD__u233C_(java.security.MessageDigest arg0, java.security.PublicKey arg1) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg1)).getEncoded();
      com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprvhm recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgbf recoveredValue3 = ((com.spire.presentation.packages.sprvhm)(recoveredValue2)).spr_u2153__u21A0_();
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprgbf)(recoveredValue3)).spr_u00A7__u00AC_();
      byte[] recoveredValue5 = ((java.security.MessageDigest)(arg0)).digest((byte[])(recoveredValue4));
      return (byte[])(recoveredValue5);
   }

   private com.spire.presentation.packages.sprssm spr_u2538__u233E_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprndm arg1, com.spire.presentation.packages.sprktm arg2) throws java.security.cert.CertPathValidatorException {
      try {
         com.spire.presentation.packages.sprrr recoveredValue0 = ((com.spire.presentation.packages.sprlyh)(this)).spr_u201C_;
         com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprmdi.spr_u2524__u222F_((com.spire.presentation.packages.sprlem)(recoveredValue1));
         java.security.MessageDigest recoveredValue3 = ((com.spire.presentation.packages.sprrr)(recoveredValue0)).spr_u25A8__u2013_((java.lang.String)(recoveredValue2));
         java.security.MessageDigest recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprfvg recoveredValue10 = new com.spire.presentation.packages.sprfvg((byte[])((((java.security.MessageDigest)(recoveredValue4)).digest((byte[])((((com.spire.presentation.packages.sprnbm)((((com.spire.presentation.packages.sprndm)(arg1)).spr_u2019__u203B_()))).spr_u2339__u201C_((java.lang.String)(("DER")))))))));
         com.spire.presentation.packages.sprfvg recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprfvg recoveredValue17 = new com.spire.presentation.packages.sprfvg((byte[])((((java.security.MessageDigest)(recoveredValue4)).digest((byte[])((((com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprvhm)((((com.spire.presentation.packages.sprndm)(arg1)).spr_u2503__u203B_()))).spr_u2153__u21A0_()))).spr_u00A7__u00AC_()))))));
         com.spire.presentation.packages.sprfvg recoveredValue18 = recoveredValue17;
         com.spire.presentation.packages.sprssm recoveredValue20 = new com.spire.presentation.packages.sprssm((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sproug)(recoveredValue11), (com.spire.presentation.packages.sproug)(recoveredValue18), (com.spire.presentation.packages.sprktm)(arg2));
         return (com.spire.presentation.packages.sprssm)(recoveredValue20);
      } catch (java.lang.Exception recoveredValue21) {
         java.security.cert.CertPathValidatorException recoveredValue30 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfp.spr_u2156__u201C_((java.lang.String)(("D7['X YeW7Q$@,Z\"\u0014\fp\u007f\u0014"))))))))).append((java.lang.Object)(recoveredValue21))))).toString())), (java.lang.Throwable)(recoveredValue21));
         throw recoveredValue30;
      }
   }
}
