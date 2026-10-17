package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprbd;
import com.spire.presentation.packages.sprbjm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddk;
import com.spire.presentation.packages.sprefi;
import com.spire.presentation.packages.sprexj;
import com.spire.presentation.packages.sprfzk;
import com.spire.presentation.packages.sprgai;
import com.spire.presentation.packages.sprgak;
import com.spire.presentation.packages.sprgth;
import com.spire.presentation.packages.sprhhm;
import com.spire.presentation.packages.sprhve;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.spritj;
import com.spire.presentation.packages.sprjgm;
import com.spire.presentation.packages.sprjjaa;
import com.spire.presentation.packages.sprkl;
import com.spire.presentation.packages.sprlhi;
import com.spire.presentation.packages.sprluh;
import com.spire.presentation.packages.sprmbm;
import com.spire.presentation.packages.sprmdk;
import com.spire.presentation.packages.sprmuh;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprooh;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprvcm;
import com.spire.presentation.packages.sprwzj;
import com.spire.presentation.packages.sprxbi;
import com.spire.presentation.packages.sprzqe;
import java.security.PublicKey;
import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.X509CRL;
import java.security.cert.X509Extension;
import java.util.Collection;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprirh {
   private static final String spr_u2026_ = sprrdm.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u203C_ = sprrdm.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u201D_ = sprrdm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u2031_ = sprrdm.spr_u2046_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static void spr_u21AE__u233C_/* $VF was: spr↮⌼ */(sprbd sprbd, Set set, Set set1) throws CertPathValidatorException {
      for (Object __recoveredObject73 : set) { String s = (String)__recoveredObject73;
         if (sprbd.spr_u00B6_/* $VF was: spr¶ */(s) != null) {
            throw new CertPathValidatorException(
               new StringBuilder()
                  .insert(
                     0,
                     sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "$=\u0011;\f+\u0010=\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i\u0006&\u000b=\u0004 \u000b:E9\u0017&\r \u0007 \u0011,\u0001i\u0004=\u0011;\f+\u0010=\u0000sE"
                     )
                  )
                  .append(s)
                  .append(".")
                  .toString()
            );
         }
      }

      for (Object __recoveredObject90 : set1) { String s1 = (String)__recoveredObject90;
         if (sprbd.spr_u00B6_/* $VF was: spr¶ */(s1) == null) {
            throw new CertPathValidatorException(
               new StringBuilder()
                  .insert(
                     0,
                     sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "<\u001e\t\u0018\u0014\b\b\u001e\u0018J\u001e\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0018J\u0019\u0005\u0018\u0019]\u0004\u0012\u001e]\t\u0012\u0004\t\u000b\u0014\u0004]\u0004\u0018\t\u0018\u0019\u000e\u000b\u000f\u0013]\u000b\t\u001e\u000f\u0003\u001f\u001f\t\u000fGJ"
                     )
                  )
                  .append(s1)
                  .append(".")
                  .toString()
            );
         }
      }
   }

   public static CertPath spr_u232E__u233C_/* $VF was: spr⌮⌼ */(sprbd sprbd, sprgak sprgak) throws CertPathValidatorException {
      CertPathBuilderResult certpathbuilderresult = null;
      LinkedHashSet linkedhashset = new LinkedHashSet();
      if (sprbd.spr_u00AE_/* $VF was: spr® */().spr_u2022_/* $VF was: spr• */() != null) {
         X509CertSelector x509certselector;
         (x509certselector = new X509CertSelector()).setSerialNumber(sprbd.spr_u00AE_/* $VF was: spr® */().spr_u00AC_/* $VF was: spr¬ */());
         Principal[] aprincipal = sprbd.spr_u00AE_/* $VF was: spr® */().spr_u2022_/* $VF was: spr• */();

         int i;
         for (int l = i = 0; l < aprincipal.length; l = ++i) {
            try {
               if (aprincipal[i] instanceof X500Principal) {
                  x509certselector.setIssuer(((X500Principal)aprincipal[i]).getEncoded());
               }

               sprexj sprexj = new sprddk(x509certselector).spr_u2535__u2013_/* $VF was: spr┵– */();
               sprgai.spr_u2500__u2327_/* $VF was: spr─⌧ */(linkedhashset, sprexj, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */());
            } catch (sprlhi sprlhi) {
               throw new sprxbi(
                  sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0019\u0010+\t \u0006i\u000e,\u001ci\u0006,\u0017=\f/\f*\u0004=\u0000i\u0003&\u0017i\u0004=\u0011;\f+\u0010=\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i\u0006(\u000b'\n=E+\u0000i\u0016,\u0004;\u0006!\u0000-K"
                  ),
                  sprlhi
               );
            } catch (IOException ioexception1) {
               throw new sprxbi(
                  sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "(\u0004\u001c\b\u0011\u000f]\u001e\u0012J\u0018\u0004\u001e\u0005\u0019\u000f]2HZMJ\r\u0018\u0014\u0004\u001e\u0003\r\u000b\u0011D"
                  ),
                  ioexception1
               );
            }
         }

         if (linkedhashset.isEmpty()) {
            throw new CertPathValidatorException(
               sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0019\u0010+\t \u0006i\u000e,\u001ci\u0006,\u0017=\f/\f*\u0004=\u0000i\u00169\u0000*\f/\f,\u0001i\f'E+\u0004:\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i,\rE/\n;E(\u0011=\u0017 \u0007<\u0011,E*\u0000;\u0011 \u0003 \u0006(\u0011,E*\u0004'\u000b&\u0011i\u0007,E/\n<\u000b-K"
               )
            );
         }
      }

      if (sprbd.spr_u00AE_/* $VF was: spr® */().spr_u2529__u201D_/* $VF was: spr┩” */() != null) {
         sprhve sprhvex = new sprhve();
         Principal[] aprincipal1 = sprbd.spr_u00AE_/* $VF was: spr® */().spr_u2529__u201D_/* $VF was: spr┩” */();

         int j;
         for (int k = j = 0; k < aprincipal1.length; k = ++j) {
            try {
               if (aprincipal1[j] instanceof X500Principal) {
                  sprhvex.setIssuer(((X500Principal)aprincipal1[j]).getEncoded());
               }

               sprexj sprexjx = new sprddk(sprhvex).spr_u2535__u2013_/* $VF was: spr┵– */();
               sprgai.spr_u2500__u2327_/* $VF was: spr─⌧ */(linkedhashset, sprexjx, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */());
            } catch (sprlhi sprlhix) {
               throw new sprxbi(
                  sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "-\u001f\u001f\u0006\u0014\t]\u0001\u0018\u0013]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\f\u0012\u0018]\u000b\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\t\u001c\u0004\u0013\u0005\tJ\u001f\u000f]\u0019\u0018\u000b\u000f\t\u0015\u000f\u0019D"
                  ),
                  sprlhix
               );
            } catch (IOException ioexception) {
               throw new sprxbi(
                  sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u000b(\u0007%\u0000i\u0011&E,\u000b*\n-\u0000i=|UyE9\u0017 \u000b*\f9\u0004%K"), ioexception
               );
            }
         }

         if (linkedhashset.isEmpty()) {
            throw new CertPathValidatorException(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "-\u001f\u001f\u0006\u0014\t]\u0001\u0018\u0013]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\u0019\r\u000f\u001e\u0003\u001b\u0003\u0018\u000e]\u0003\u0013J\u0018\u0004\t\u0003\t\u0013]\u0004\u001c\u0007\u0018J\u001b\u0005\u000fJ\u001c\u001e\t\u0018\u0014\b\b\u001e\u0018J\u001e\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0018J\u001e\u000b\u0013\u0004\u0012\u001e]\b\u0018J\u001b\u0005\b\u0004\u0019D"
               )
            );
         }
      }

      sprmdk sprmdk = new sprmdk(sprgak);
      sprxbi sprxbi = null;
      Iterator iterator = linkedhashset.iterator();

      while (iterator.hasNext()) {
         sprhve sprhve;
         (sprhve = new sprhve()).setCertificate((X509Certificate)iterator.next());
         sprmdk.spr_u322B__u20E1__u2440_/* $VF was: spr㈫⃡⑀ */(new sprddk(sprhve).spr_u2535__u2013_/* $VF was: spr┵– */());
         Object object = null;

         try {
            object = CertPathBuilder.getInstance(sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019.\u0000="), "BC");
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new sprxbi(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "9\b\u001a\r\u0005\u000f\u001e]\t\u0011\u000b\u000e\u0019]\t\u0012\u001f\u0011\u000e]\u0004\u0012\u001e]\b\u0018J\u001e\u0018\u0018\u000b\t\u000f\u0019D"
               ),
               nosuchproviderexception
            );
         } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
            throw new sprxbi(
               sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("6<\u00159\n;\u0011i\u0006%\u0004:\u0016i\u0006&\u0010%\u0001i\u000b&\u0011i\u0007,E*\u0017,\u0004=\u0000-K"),
               nosuchalgorithmexception
            );
         }

         CertPathBuilder certpathbuilder = (CertPathBuilder)object;

         try {
            certpathbuilderresult = certpathbuilder.build(new spritj(sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */()).spr_u2535__u2013_/* $VF was: spr┵– */());
         } catch (CertPathBuilderException certpathbuilderexception) {
            sprxbi = new sprxbi(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0014\u0005\u0013J\r\u000b\t\u0002]\f\u0012\u0018]\u001a\b\b\u0011\u0003\u001eJ\u0016\u000f\u0004J\u001e\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0018J\u0012\f]\u000b\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\t\u0012\u001f\u0011\u000e]\u0004\u0012\u001e]\b\u0018J\u001f\u001f\u0014\u0006\u0019D"
               ),
               certpathbuilderexception
            );
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new RuntimeException(invalidalgorithmparameterexception.getMessage());
         }
      }

      if (sprxbi != null) {
         throw sprxbi;
      } else {
         return certpathbuilderresult.getCertPath();
      }
   }

   public static CertPathValidatorResult spr_u2511__u233B_/* $VF was: spr┑⌻ */(CertPath certpath, sprgak sprgak) throws CertPathValidatorException {
      Object object = null;

      try {
         object = CertPathValidator.getInstance(sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019.\u0000="), "BC");
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprxbi(
            sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\b\u001a\r\u0005\u000f\u001e]\t\u0011\u000b\u000e\u0019]\t\u0012\u001f\u0011\u000e]\u0004\u0012\u001e]\b\u0018J\u001e\u0018\u0018\u000b\t\u000f\u0019D"
            ),
            nosuchproviderexception
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprxbi(
            sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("6<\u00159\n;\u0011i\u0006%\u0004:\u0016i\u0006&\u0010%\u0001i\u000b&\u0011i\u0007,E*\u0017,\u0004=\u0000-K"),
            nosuchalgorithmexception
         );
      }

      CertPathValidator certpathvalidator = (CertPathValidator)object;

      try {
         return certpathvalidator.validate(certpath, sprgak);
      } catch (CertPathValidatorException certpathvalidatorexception) {
         throw new sprxbi(
            sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ">\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0014\u0005\u0013J\r\u000b\t\u0002]\f\u0012\u0018]\u0003\u000e\u0019\b\u000f\u000fJ\u001e\u000f\u000f\u001e\u0014\f\u0014\t\u001c\u001e\u0018J\u0012\f]\u000b\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\t\u0012\u001f\u0011\u000e]\u0004\u0012\u001e]\b\u0018J\u000b\u000b\u0011\u0003\u0019\u000b\t\u000f\u0019D"
            ),
            certpathvalidatorexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new RuntimeException(invalidalgorithmparameterexception.getMessage());
      }
   }

   public static void spr_u2583__u233B_/* $VF was: spr▃⌻ */(X509Certificate x509certificate, sprgak sprgak) throws CertPathValidatorException {
      boolean[] aboolean;
      if ((aboolean = x509certificate.getKeyUsage()) == null || aboolean.length > 0 && aboolean[0] || aboolean.length > 1 && aboolean[1]) {
         if (x509certificate.getBasicConstraints() != -1) {
            throw new CertPathValidatorException(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\u0003\u000e\u0019\b\u000f\u000fJ\u0014\u0019]\u000b\u0011\u0019\u0012J\u001cJ\r\u001f\u001f\u0006\u0014\t]\u0001\u0018\u0013]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\u0003\u000e\u0019\b\u000f\u000fD"
               )
            );
         }
      } else {
         throw new CertPathValidatorException(
            sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\b\u0011=\u0017 \u0007<\u0011,E*\u0000;\u0011 \u0003 \u0006(\u0011,E \u0016:\u0010,\u0017i\u0015<\u0007%\f*E\"\u00000E*\u0004'\u000b&\u0011i\u0007,E<\u0016,\u0001i\u0011&E?\u0004%\f-\u0004=\u0000i\u0001 \u0002 \u0011(\ti\u0016 \u0002'\u0004=\u0010;\u0000:K"
            )
         );
      }
   }

   public static void spr_u2513__u233C_/* $VF was: spr┓⌼ */(sprbd sprbd, CertPath certpath, CertPath certpath1, sprgak sprgak, Set set) throws CertPathValidatorException {
      Set set1;
      Set set2;
      if ((set1 = sprbd.getCriticalExtensionOIDs()).contains(spr_u2026_)) {
         try {
            sprbjm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgai.spr_u2156__u2019_/* $VF was: spr⅖’ */(sprbd, spr_u2026_));
         } catch (sprlhi sprlhi) {
            throw new sprxbi(
               sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("1(\u0017.\u0000=E \u000b/\n;\b(\u0011 \n'E,\u001d=\u0000'\u0016 \n'E*\n<\t-E'\n=E+\u0000i\u0017,\u0004-K"),
               sprlhi
            );
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new sprxbi(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">\u001c\u0018\u001a\u000f\tJ\u0014\u0004\u001b\u0005\u000f\u0007\u001c\u001e\u0014\u0005\u0013J\u0018\u0012\t\u000f\u0013\u0019\u0014\u0005\u0013J\u001e\u0005\b\u0006\u0019J\u0013\u0005\tJ\u001f\u000f]\u0018\u0018\u000b\u0019D"
               ),
               illegalargumentexception
            );
         }

         set2 = set1;
      } else {
         set2 = set1;
      }

      set2.remove(spr_u2026_);
      Iterator iterator = set.iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         ((sprzqe)iterator.next()).spr_u2327__u222D_/* $VF was: spr⌧∭ */(sprbd, certpath, certpath1, set1);
      }

      if (!set1.isEmpty()) {
         throw new CertPathValidatorException(
            new StringBuilder()
               .insert(
                  0,
                  sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\b\u0011=\u0017 \u0007<\u0011,E*\u0000;\u0011 \u0003 \u0006(\u0011,E*\n'\u0011(\f'\u0016i\u0010'\u0016<\u00159\n;\u0011,\u0001i\u0006;\f=\f*\u0004%E,\u001d=\u0000'\u0016 \n'\u0016sE"
                  )
               )
               .append(set1)
               .toString()
         );
      }
   }

   public static void spr_u2155__u233B_/* $VF was: spr⅕⌻ */(sprbd sprbd, sprgak sprgak, Date date, Date date1, X509Certificate x509certificate, List list, sprrr sprrr) throws CertPathValidatorException {
      if (sprgak.spr_u233B__u2440_/* $VF was: spr⌻⑀ */()) {
         if (sprbd.getExtensionValue(spr_u203C_) == null) {
            sprvcm sprvcm = null;

            try {
               sprvcm = sprvcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgai.spr_u2156__u2019_/* $VF was: spr⅖’ */(sprbd, spr_u2031_));
            } catch (sprlhi sprlhixxx) {
               throw new CertPathValidatorException(
                  sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ")/&]\u000e\u0014\u0019\t\u0018\u0014\b\b\u001e\u0014\u0005\u0013J\r\u0005\u0014\u0004\tJ\u0018\u0012\t\u000f\u0013\u0019\u0014\u0005\u0013J\u001e\u0005\b\u0006\u0019J\u0013\u0005\tJ\u001f\u000f]\u0018\u0018\u000b\u0019D"
                  ),
                  sprlhixxx
               );
            }

            ArrayList arraylist = new ArrayList();

            try {
               arraylist.addAll(sprgai.spr_u2042__u233E_/* $VF was: spr⁂⌾ */(sprvcm, sprgak.spr_u215E__u233E_/* $VF was: spr⅞⌾ */(), date1, sprrr));
            } catch (sprlhi sprlhix) {
               throw new CertPathValidatorException(
                  sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "+&E(\u0001-\f=\f&\u000b(\ti&\u001b)i\t&\u0006(\u0011 \n'\u0016i\u0006&\u0010%\u0001i\u0007,E-\u0000*\n-\u0000-E/\u0017&\bi&\u001b)i\u0001 \u0016=\u0017 \u0007<\u0011 \n'E9\n \u000b=E,\u001d=\u0000'\u0016 \n'K"
                  ),
                  sprlhix
               );
            }

            sprmdk sprmdk = new sprmdk(sprgak);

            Iterator iterator;
            for (Iterator iterator1 = iterator = arraylist.iterator(); iterator1.hasNext(); iterator1 = iterator) {
               sprmdk.spr_u2510__u2444_/* $VF was: spr┐⑄ */((sprkl)arraylist);
            }

            sprgak = sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */();
            sprefi sprefi = new sprefi();
            sprgth sprgth = new sprgth();
            sprlhi sprlhixxxx = null;
            boolean flag = false;
            if (sprvcm != null) {
               Object object = null;

               try {
                  object = sprvcm.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
               } catch (Exception exception1) {
                  throw new sprxbi(
                     sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "9\u0003\u000e\u001e\u000f\u0003\u001f\u001f\t\u0003\u0012\u0004]\u001a\u0012\u0003\u0013\u001e\u000eJ\u001e\u0005\b\u0006\u0019J\u0013\u0005\tJ\u001f\u000f]\u0018\u0018\u000b\u0019D"
                     ),
                     exception1
                  );
               }

               try {
                  for (int i = 0; i < ((Object[])object).length && sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprgth.spr_u2553__u2030_/* $VF was: spr╓‰ */(); flag = true) {
                     sprgak sprgakx = (sprgak)sprgak.clone();
                     sprjgm sprjgm = (sprjgm)((Object[])object)[i];
                     i++;
                     spr_u251B__u233C_/* $VF was: spr┛⌼ */(sprjgm, sprbd, sprgakx, date, date1, x509certificate, sprefi, sprgth, list, sprrr);
                  }
               } catch (sprlhi sprlhix) {
                  sprlhixxxx = new sprlhi(
                     sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0007\ni\u0013(\t \u0001i&\u001b)i\u0003&\u0017i\u0001 \u0016=\u0017 \u0007<\u0011 \n'E9\n \u000b=E/\n<\u000b-K"
                     ),
                     sprlhix
                  );
               }
            }

            boolean flag1;
            label85: {
               label84:
               if (sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprgth.spr_u2553__u2030_/* $VF was: spr╓‰ */()) {
                  try {
                     sprnbm sprnbm;
                     try {
                        sprnbm = sprooh.spr_u2535__u201C_/* $VF was: spr┵“ */(sprbd);
                     } catch (Exception exception) {
                        throw new sprlhi(
                           sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "#\u000e\u0019\b\u000f\u000fJ\u001b\u0018\u0012\u0007]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\f\u0012\u0018])/&]\t\u0012\u001f\u0011\u000e]\u0004\u0012\u001e]\b\u0018J\u000f\u000f\u0018\u0004\u001e\u0005\u0019\u000f\u0019D"
                           ),
                           exception
                        );
                     }

                     boolean flag2 = false;
                     sprjgm sprjgmx = new sprjgm(new sprhhm(0, new spraem(new sprigm(4, sprnbm))), null, null);
                     sprgak sprgakx = (sprgak)sprgak.clone();
                     spr_u251B__u233C_/* $VF was: spr┛⌼ */(sprjgmx, sprbd, sprgakx, date, date1, x509certificate, sprefi, sprgth, list, sprrr);
                     flag = true;
                  } catch (sprlhi sprlhix) {
                     sprlhixxxx = new sprlhi(
                        sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0007\ni\u0013(\t \u0001i&\u001b)i\u0003&\u0017i\u0001 \u0016=\u0017 \u0007<\u0011 \n'E9\n \u000b=E/\n<\u000b-K"
                        ),
                        sprlhix
                     );
                     break label84;
                  }

                  flag1 = flag;
                  break label85;
               }

               flag1 = flag;
            }

            if (!flag1) {
               throw new sprxbi(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0012J\u000b\u000b\u0011\u0003\u0019J>81J\u001b\u0005\b\u0004\u0019D"), sprlhixxxx);
            }

            if (sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */() != 11) {
               String s = new StringBuilder()
                  .insert(
                     0,
                     sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "$=\u0011;\f+\u0010=\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i\u0017,\u0013&\u0006(\u0011 \n'E(\u0003=\u0000;E"
                     )
                  )
                  .append(sprefi.spr_u2504__u2030_/* $VF was: spr┄‰ */())
                  .toString();
               s = new StringBuilder()
                  .insert(0, s)
                  .append(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("QJ\u000f\u000f\u001c\u0019\u0012\u0004GJ"))
                  .append(sprmuh.spr_u2022_[sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */()])
                  .toString();
               throw new CertPathValidatorException(s);
            }

            if (!sprgth.spr_u2553__u2030_/* $VF was: spr╓‰ */() && sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11) {
               sprefi.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(12);
            }

            if (sprefi.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 12) {
               throw new CertPathValidatorException(
                  sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "$=\u0011;\f+\u0010=\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i\u0016=\u0004=\u0010:E*\n<\t-E'\n=E+\u0000i\u0001,\u0011,\u0017$\f'\u0000-K"
                  )
               );
            }
         } else if (sprbd.getExtensionValue(spr_u2031_) != null || sprbd.getExtensionValue(spr_u201D_) != null) {
            throw new CertPathValidatorException(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$\u0012J\u000f\u000f\u000bJ\u001c\u001c\u001c\u0003\u0011J\u0018\u0012\t\u000f\u0013\u0019\u0014\u0005\u0013J\u0014\u0019]\u0019\u0018\u001eQJ\u001f\u001f\tJ\u001c\u0006\u000e\u0005]\u000b\u0013J<)]\u0018\u0018\u001c\u0012\t\u001c\u001e\u0014\u0005\u0013J\r\u0005\u0014\u0004\t\u000f\u000fD"
               )
            );
         }
      }
   }

   public static void spr_u250B__u233B_/* $VF was: spr┋⌻ */(sprbd sprbd, Date date) throws CertPathValidatorException {
      try {
         sprbd.spr_uFE3B_/* $VF was: spr︻ */(date);
      } catch (CertificateExpiredException certificateexpiredexception) {
         throw new sprxbi(
            sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("$=\u0011;\f+\u0010=\u0000i\u0006,\u0017=\f/\f*\u0004=\u0000i\f:E'\n=E?\u0004%\f-K"), certificateexpiredexception
         );
      } catch (CertificateNotYetValidException certificatenotyetvalidexception) {
         throw new sprxbi(
            sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\u0003\u000eJ\u0013\u0005\tJ\u000b\u000b\u0011\u0003\u0019D"
            ),
            certificatenotyetvalidexception
         );
      }
   }

   public static void spr_u2021__u233C_/* $VF was: spr‡⌼ */(X509Certificate x509certificate, Set set) throws CertPathValidatorException {
      Set set1 = set;
      boolean flag = false;

      for (Object __recoveredObject512 : set1) { TrustAnchor trustanchor = (TrustAnchor)__recoveredObject512;
         if (x509certificate.getSubjectX500Principal().getName(sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u000f&{W|V")).equals(trustanchor.getCAName())
            || x509certificate.equals(trustanchor.getTrustedCert())) {
            flag = true;
         }
      }

      if (!flag) {
         throw new CertPathValidatorException(
            sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\t\u001e\u000f\u0003\u001f\u001f\t\u000f]\t\u0018\u0018\t\u0003\u001b\u0003\u001e\u000b\t\u000f]\u0003\u000e\u0019\b\u000f\u000fJ\u0014\u0019]\u0004\u0012\u001e]\u000e\u0014\u0018\u0018\t\t\u0006\u0004J\t\u0018\b\u0019\t\u000f\u0019D"
            )
         );
      }
   }

   private static /* synthetic */ void spr_u251B__u233C_(sprjgm arg0, sprbd arg1, sprgak arg2, Date arg3, Date arg4, X509Certificate arg5, sprefi arg6, sprgth arg7, List arg8, sprrr arg9) throws sprlhi, sprluh {
        Iterator iterator;
        if (arg1.getExtensionValue(sprmbm.spr_u2030_.spr_u2539__u2018_()) != null) {
            return;
        }
        if (arg4.getTime() > arg3.getTime()) {
            throw new sprlhi(sprfzk.spr_u2156__u201C_((String)"3(\t \u0001(\u0011 \n'E=\f$\u0000i\f:E \u000bi\u0003<\u0011<\u0017,K"));
        }
        Set set = sprgai.spr_u2019__u233E_(new sprwzj(arg2, arg4, null, -1, arg5, null), arg0, arg1, arg2, arg4);
        boolean bl = false;
        sprlhi sprlhi2 = null;
        Iterator iterator2 = iterator = set.iterator();
        while (iterator2.hasNext() && arg6.spr_u250C__u2030_() == 11 && !arg7.spr_u2553__u2030_()) {
            sprgth sprgth2;
            X509CRL x509CRL;
            block10: {
                x509CRL = (X509CRL)iterator.next();
                sprgth2 = sprmuh.spr_u251D__u2327_((X509CRL)x509CRL, (sprjgm)arg0);
                if (sprgth2.spr_u2440__u233C_(arg7)) break block10;
                iterator2 = iterator;
            }
            try {
                X509CRL x509CRL2 = x509CRL;
                PublicKey publicKey = sprmuh.spr_u2158__u2030_((X509CRL)x509CRL2, (Set)sprmuh.spr_u233A__u2327_((X509CRL)x509CRL2, (Object)arg1, null, null, (sprgak)arg2, (List)arg8, (sprrr)arg9));
                X509CRL x509CRL3 = null;
                if (arg2.spr_u25A6__u201D_()) {
                    x509CRL3 = sprmuh.spr_u322C__u20DD__u2030_((Set)sprgai.spr_u25D1__u233E_(arg3, x509CRL, arg2.spr_u2592__u2022_(), arg2.spr_u2501__u2444_(), arg9), (PublicKey)publicKey);
                }
                if (arg2.spr_u2516__u201D_() != 1 && arg1.spr_u00A9_().getTime() < x509CRL.getThisUpdate().getTime()) {
                    throw new sprlhi(sprjjaa.spr_u2156__u201C_((String)"3\u0005]\u001c\u001c\u0006\u0014\u000e])/&]\f\u0012\u0018]\t\b\u0018\u000f\u000f\u0013\u001e]\u001e\u0014\u0007\u0018J\u001b\u0005\b\u0004\u0019D"));
                }
                sprbd sprbd2 = arg1;
                sprmuh.spr_u2544__u2327_((sprjgm)arg0, (Object)sprbd2, (X509CRL)x509CRL);
                sprmuh.spr_u252B__u2327_((sprjgm)arg0, (Object)sprbd2, (X509CRL)x509CRL);
                X509CRL x509CRL4 = x509CRL;
                sprmuh.spr_u00B6__u2326_((X509CRL)x509CRL3, (X509CRL)x509CRL4, (sprgak)arg2);
                Date date = arg4;
                sprmuh.spr_u2580__u233E_((Date)date, (X509CRL)x509CRL3, (Object)arg1, (sprefi)arg6, (sprgak)arg2);
                sprmuh.spr_u00A7__u233C_((Date)date, (X509CRL)x509CRL4, (Object)arg1, (sprefi)arg6);
                if (arg6.spr_u250C__u2030_() == 8) {
                    arg6.spr_u322B__u20E1__u2030_(11);
                }
                arg7.spr_u233C__u233C_(sprgth2);
                bl = true;
                iterator2 = iterator;
            }
            catch (sprlhi sprlhi3) {
                sprlhi2 = sprlhi3;
                iterator2 = iterator;
            }
        }
        if (!bl) {
            throw sprlhi2;
        }
    }
}
