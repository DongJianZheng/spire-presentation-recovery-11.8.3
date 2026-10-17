package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class sprxkg {
   public static final String spr_u201C_ = sprrdm.spr_u232C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2018_ = sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2020_ = sprrdm.spr_u203B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final int spr_u2026_ = 5;
   public static final String spr_u203C_ = sprrdm.spr_u2243_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final int spr_u201D_ = 6;
   public static final String spr_u2031_ = sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static void spr_u3028__u2327_/* $VF was: spr〨⌧ */(
      sprjgm sprjgm,
      sprgak sprgak,
      Date date,
      Date date1,
      X509Certificate x509certificate,
      X509Certificate x509certificate1,
      PublicKey publickey,
      sprahg sprahg,
      sprdog sprdog,
      List list,
      sprrr sprrr
   ) throws sprglg, sprmmg {
      if (date1.getTime() > date.getTime()) {
         throw new sprglg(
            sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u0000\u0007\b\u000f\u0000\u001f\b\u0004\u000fK\u0015\u0002\f\u000eA\u0002\u0012K\b\u0005A\r\u0014\u001f\u0014\u0019\u0004E"
            )
         );
      }

      Set set = sprrjg.spr_u2587__u2327_/* $VF was: spr▇⌧ */(sprjgm, x509certificate, date1, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */(), sprgak.spr_u2501__u2444_/* $VF was: spr━⑄ */());
      boolean flag = false;
      sprglg sprglgx = null;
      Iterator iterator;
      Iterator iterator1 = iterator = set.iterator();

      while (iterator1.hasNext() && sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprdog.spr_u2553__u2030_/* $VF was: spr╓‰ */()) {
         label72: {
            try {
               X509CRL x509crl;
               sprdog sprdogx;
               if (!(sprdogx = spr_u251D__u2327_/* $VF was: spr┝⌧ */(x509crl = (X509CRL)iterator.next(), sprjgm)).spr_u00AC__u2327_/* $VF was: spr¬⌧ */(sprdog)) {
                  break label72;
               }

               PublicKey publickey1 = spr_u2158__u2030_/* $VF was: spr⅘‰ */(
                  x509crl, spr_u233A__u2327_/* $VF was: spr⌺⌧ */(x509crl, x509certificate, x509certificate1, publickey, sprgak, list, sprrr)
               );
               X509CRL x509crl1 = null;
               if (sprgak.spr_u25A6__u201D_/* $VF was: spr▦” */()) {
                  x509crl1 = spr_u322C__u20DD__u2030_/* $VF was: spr㈬⃝‰ */(
                     sprrjg.spr_u252F__u2327_/* $VF was: spr┯⌧ */(date1, x509crl, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */(), sprgak.spr_u2501__u2444_/* $VF was: spr━⑄ */()), publickey1
                  );
               }

               if (sprgak.spr_u2516__u201D_/* $VF was: spr┖” */() != 1 && x509certificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime()) {
                  throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019MwT6N>Fwa\u0005nwD8PwA\"P%G9VwV>O2\u00021M\"L3\f"));
               }

               spr_u2544__u2327_/* $VF was: spr╄⌧ */(sprjgm, x509certificate, x509crl);
               spr_u252B__u2327_/* $VF was: spr┫⌧ */(sprjgm, x509certificate, x509crl);
               spr_u00B6__u2326_/* $VF was: spr¶⌦ */(x509crl1, x509crl, sprgak);
               spr_u25CF__u2327_/* $VF was: spr●⌧ */(date1, x509crl1, x509certificate, sprahg, sprgak);
               spr_u2120__u2328_/* $VF was: spr℠⌨ */(date1, x509crl, x509certificate, sprahg);
               if (sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 8) {
                  sprahg.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(11);
               }

               sprdog.spr_u257B__u2327_/* $VF was: spr╻⌧ */(sprdogx);
               Set set1;
               if ((set1 = x509crl.getCriticalExtensionOIDs()) != null) {
                  HashSet hashset;
                  (hashset = new HashSet(set1)).remove(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  hashset.remove(sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  if (!hashset.isEmpty()) {
                     throw new sprglg(
                        sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "(3'A\b\u000e\u0005\u0015\n\b\u0005\u0012K\u0014\u0005\u0012\u001e\u0011\u001b\u000e\u0019\u0015\u000e\u0005K\u0002\u0019\b\u001f\b\b\u0000\u0007A\u000e\u0019\u001f\u0004\u0005\u0012\u0002\u000e\u0005\u0012E"
                        )
                     );
                  }
               }

               if (x509crl1 != null && (set1 = x509crl1.getCriticalExtensionOIDs()) != null) {
                  HashSet hashset1;
                  (hashset1 = new HashSet(set1)).remove(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  hashset1.remove(sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  if (!hashset1.isEmpty()) {
                     throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013G;V6\u0002\u0014p\u001b\u00024M9V6K9QwW9Q\"R'M%V2FwA%K#K4C;\u00022Z#G9Q>M9\f"));
                  }
               }

               flag = true;
            } catch (sprglg sprglgx__local115_29) {
               sprglgx__local115_29 = sprglgx__local115_29;
               iterator1 = iterator;
               continue;
            }

            iterator1 = iterator;
            continue;
         }

         iterator1 = iterator;
      }

      if (!flag) {
         throw sprglgx;
      }
   }

   public static void spr_u25CF__u2327_/* $VF was: spr●⌧ */(Date date, X509CRL x509crl, Object object, sprahg sprahg, sprgak sprgak) throws sprglg {
      if (sprgak.spr_u25A6__u201D_/* $VF was: spr▦” */() && x509crl != null) {
         sprrjg.spr_u21A0__u2327_/* $VF was: spr↠⌧ */(date, x509crl, object, sprahg);
      }
   }

   public static PublicKey spr_u2158__u2030_/* $VF was: spr⅘‰ */(X509CRL x509crl, Set set) throws sprglg {
      Exception exception = null;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         PublicKey publickey = (PublicKey)iterator.next();

         try {
            x509crl.verify(publickey);
            return publickey;
         } catch (Exception exception1) {
            exception = exception1;
         }
      }

      throw new sprglg(sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\n\u000f\u0005\u000e\u001fA\u001d\u0004\u0019\b\r\u0018K\"9-E"), exception);
   }

   public static Set[] spr_u201C__u2326_/* $VF was: spr“⌦ */(sprgak sprgak, Date date, Date date1, X509Certificate x509certificate, X509CRL x509crl) throws sprglg {
      X509CRLSelector x509crlselector;
      (x509crlselector = new X509CRLSelector()).setCertificateChecking(x509certificate);

      try {
         x509crlselector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
      } catch (IOException ioexception) {
         throw new sprglg(
            new StringBuilder()
               .insert(0, sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("a6L9M#\u00022Z#P6A#\u0002>Q$W2PwD%M:\u0002\u0014p\u001b\f"))
               .append(ioexception)
               .toString(),
            ioexception
         );
      }

      Set set = sprgkg.spr_u2247__u2326_/* $VF was: spr≇⌦ */(
         new sprwck(x509crlselector).spr_u2524__u201C_/* $VF was: spr┤“ */(true).spr_u2535__u2013_/* $VF was: spr┵– */(),
         date1,
         sprgak.spr_u2592__u2022_/* $VF was: spr▒• */(),
         sprgak.spr_u2501__u2444_/* $VF was: spr━⑄ */()
      );
      HashSet hashset = new HashSet();
      if (sprgak.spr_u25A6__u201D_/* $VF was: spr▦” */()) {
         try {
            hashset.addAll(sprrjg.spr_u252F__u2327_/* $VF was: spr┯⌧ */(date1, x509crl, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */(), sprgak.spr_u2501__u2444_/* $VF was: spr━⑄ */()));
         } catch (sprglg sprglg) {
            throw new sprglg(
               sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ".\u0019\b\u0004\u001b\u0015\u0002\u000e\u0005A\u0004\u0003\u001f\u0000\u0002\u000f\u0002\u000f\fA\u000f\u0004\u0007\u0015\nA(3'\u0012E"
               ),
               sprglg
            );
         }
      }

      Set[] aset = new Set[2];
      boolean flag = true;
      aset[0] = set;
      aset[1] = hashset;
      return aset;
   }

   public static void spr_u00B6__u2326_/* $VF was: spr¶⌦ */(X509CRL x509crl, X509CRL x509crl1, sprgak sprgak) throws sprglg {
      if (x509crl != null) {
         sprwzl sprwzl = null;

         try {
            sprwzl = sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl1, sprrdm.spr_uFE3B_));
         } catch (Exception exception1) {
            throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(">Q$W>L0\u00023K$V%K5W#K8LwR8K9VwG/V2L$K8LwA8W;FwL8Vw@2\u00023G4M3G3\f"), exception1);
         }

         if (sprgak.spr_u25A6__u201D_/* $VF was: spr▦” */()) {
            if (!x509crl.getIssuerX500Principal().equals(x509crl1.getIssuerX500Principal())) {
               throw new sprglg(
                  sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\b\u000e\u0006\u0011\u0007\u0004\u001f\u0004K\"9-K\b\u0018\u0012\u001e\u0004\u0019A\u000f\u000e\u000e\u0012K\u000f\u0004\u0015K\f\n\u0015\b\tK\u0005\u000e\r\u001f\u0000K\"9-K\b\u0018\u0012\u001e\u0004\u0019"
                  )
               );
            }

            Object object = null;

            try {
               object = sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl, sprrdm.spr_uFE3B_));
            } catch (Exception exception) {
               throw new sprglg(
                  sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("k$Q\"K9EwF>Q#P>@\"V>M9\u0002'M>L#\u00022Z#G9Q>M9\u00021P8OwF2N#Cwa\u0005nwA8W;FwL8Vw@2\u00023G4M3G3\f"),
                  exception
               );
            }

            boolean flag1;
            label70: {
               boolean flag = false;
               if (sprwzl == null) {
                  if (object == null) {
                     flag1 = flag = true;
                     break label70;
                  }
               } else if (sprwzl.equals(object)) {
                  flag = true;
               }

               flag1 = flag;
            }

            if (!flag1) {
               throw new sprglg(
                  sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "(\u0018\u0012\u001e\b\u0005\u0006K\u0005\u0002\u0012\u001f\u0013\u0002\u0003\u001e\u0015\u0002\u000e\u0005A\u001b\u000e\u0002\u000f\u001fA\u000e\u0019\u001f\u0004\u0005\u0012\u0002\u000e\u0005A\r\u0013\u0004\fK\u0005\u000e\r\u001f\u0000K\"9-K\u0000\u0005\u0005K\u0002\u0004\f\u001b\r\u000e\u0015\u000eA(3'A\u000f\u000e\u000e\u0012K\u000f\u0004\u0015K\f\n\u0015\b\tE"
                  )
               );
            }

            sprxgf sprxgfx = null;

            try {
               sprxgfx = sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl1, sprrdm.spr_u203B_);
            } catch (sprglg sprglg) {
               throw new sprglg(
                  sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016W#J8P>V.\u0002<G.\u0002>F2L#K1K2PwG/V2L$K8LwA8W;FwL8Vw@2\u00022Z#P6A#G3\u00021P8OwA8O'N2V2\u0002\u0014p\u001b\f"
                  ),
                  sprglg
               );
            }

            sprxgf sprxgfx__local266_20 = null;

            try {
               sprxgfx__local266_20 = sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl, sprrdm.spr_u203B_);
            } catch (sprglg sprglgx) {
               throw new sprglg(
                  sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "*\u0014\u001f\t\u0004\u0013\u0002\u0015\u0012A\u0000\u0004\u0012A\u0002\u0005\u000e\u000f\u001f\b\r\b\u000e\u0013K\u0004\u0013\u0015\u000e\u000f\u0018\b\u0004\u000fK\u0002\u0004\u0014\u0007\u0005K\u000f\u0004\u0015K\u0003\u000eA\u000e\u0019\u001f\u0013\n\u0002\u001f\u0004\u000fA\r\u0013\u0004\fK\u0005\u000e\r\u001f\u0000K\"9-E"
                  ),
                  sprglgx
               );
            }

            if (sprxgfx__local266_20 == null) {
               throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0005nwC\"V?M%K#[wI2[wK3G9V>D>G%\u0002>QwL\"N;\f"));
            }

            if (sprxgfx__local266_20 == null) {
               throw new sprglg(
                  sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "/\u0004\u0007\u0015\nA(3'A\n\u0014\u001f\t\u0004\u0013\u0002\u0015\u0012A\u0000\u0004\u0012A\u0002\u0005\u000e\u000f\u001f\b\r\b\u000e\u0013K\b\u0018A\u0005\u0014\u0007\rE"
                  )
               );
            }

            if (!sprxgfx__local266_20.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprxgfx__local266_20)) {
               throw new sprglg(
                  sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0013G;V6\u0002\u0014p\u001b\u00026W#J8P>V.\u0002<G.\u0002>F2L#K1K2PwF8G$\u00029M#\u0002:C#A?\u00024M:R;G#Gwa\u0005nwC\"V?M%K#[wI2[wK3G9V>D>G%\f"
                  )
               );
            }
         }
      }
   }

   public static X509CRL spr_u322C__u20DD__u2030_/* $VF was: spr㈬⃝‰ */(Set set, PublicKey publickey) throws sprglg {
      Exception exception = null;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         X509CRL x509crl = (X509CRL)iterator.next();

         try {
            x509crl.verify(publickey);
            return x509crl;
         } catch (Exception exception1) {
            exception = exception1;
         }
      }

      if (exception != null) {
         throw new sprglg(
            sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\n\u000f\u0005\u000e\u001fA\u001d\u0004\u0019\b\r\u0018K\u0005\u000e\r\u001f\u0000K\"9-E"), exception
         );
      } else {
         return null;
      }
   }

   public static void spr_u2120__u2328_/* $VF was: spr℠⌨ */(Date date, X509CRL x509crl, Object object, sprahg sprahg) throws sprglg {
      if (sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11) {
         sprrjg.spr_u21A0__u2327_/* $VF was: spr↠⌧ */(date, x509crl, object, sprahg);
      }
   }

   public static java.util.Set spr_u2593__u2327_(com.spire.presentation.packages.sprgak arg0, java.util.Date arg1, java.security.cert.X509Certificate arg2, java.security.cert.X509CRL arg3) throws com.spire.presentation.packages.sprglg {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u25A6__u201D_();
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return (java.util.Set)(recoveredValue2);
      } else {
         java.lang.Object recoveredValue4 = null;
         com.spire.presentation.packages.sprvcm recoveredValue16;
         tryExitrecoveredValue5: {
   try {
            com.spire.presentation.packages.sprlem recoveredValue6 = com.spire.presentation.packages.sprrdm.spr_u2243_;
            com.spire.presentation.packages.sprxgf recoveredValue7 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(arg2), (com.spire.presentation.packages.sprlem)(recoveredValue6));
            com.spire.presentation.packages.sprvcm recoveredValue8 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprvcm recoveredValue9 = recoveredValue8;
            recoveredValue16 = (com.spire.presentation.packages.sprvcm)(recoveredValue9);
            break tryExitrecoveredValue5;
         } catch (com.spire.presentation.packages.sprglg recoveredValue11) {
            com.spire.presentation.packages.sprglg recoveredValue15 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprqve.spr_u2156__u201C_((java.lang.String)(("d%G$J2Q#\u0002\u0014p\u001b\u00022Z#G9Q>M9\u00024M\"N3\u00029M#\u00025GwF2A8F2FwD%M:\u00024G%V>D>A6V2\f"))))), (java.lang.Throwable)(recoveredValue11));
            throw recoveredValue15;
         }
         }
         if (recoveredValue16 != null) {
            if (!(recoveredValue16 == null)) {
               java.util.ArrayList recoveredValue18 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue19 = recoveredValue18;
               java.util.List recoveredValue20 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u2501__u2444_();
               boolean recoveredValue21 = ((java.util.List)(recoveredValue18)).addAll((java.util.Collection)(recoveredValue20));
               tryExitrecoveredValue22: {
         try {
                  java.util.Map recoveredValue23 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u215E__u233E_();
                  java.util.List recoveredValue24 = com.spire.presentation.packages.sprrjg.spr_u21A0__u2326_((com.spire.presentation.packages.sprvcm)(recoveredValue16), (java.util.Map)(recoveredValue23));
                  boolean recoveredValue25 = ((java.util.List)(recoveredValue19)).addAll((java.util.Collection)(recoveredValue24));
                  
                  break tryExitrecoveredValue22;
               } catch (com.spire.presentation.packages.sprglg recoveredValue27) {
                  com.spire.presentation.packages.sprglg recoveredValue31 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprqve.spr_u2156__u201C_((java.lang.String)(("\u0019MwL2UwF2N#Cwa\u0005nwN8A6V>M9QwA8W;Fw@2\u00026F3G3\u00021P8Owd%G$J2Q#\u0002\u0014p\u001b\u00022Z#G9Q>M9\f"))))), (java.lang.Throwable)(recoveredValue27));
                  throw recoveredValue31;
               }
               }
               try {
                  java.util.List recoveredValue32 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u2592__u2022_();
                  java.util.Set recoveredValue33 = com.spire.presentation.packages.sprrjg.spr_u252F__u2327_((java.util.Date)(arg1), (java.security.cert.X509CRL)(arg3), (java.util.List)(recoveredValue32), (java.util.List)(recoveredValue19));
                  boolean recoveredValue34 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue33));
                  return (java.util.Set)(recoveredValue2);
               } catch (com.spire.presentation.packages.sprglg recoveredValue35) {
                  com.spire.presentation.packages.sprglg recoveredValue39 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprsra.spr_u2156__u201C_((java.lang.String)((".\u0019\b\u0004\u001b\u0015\u0002\u000e\u0005A\u0004\u0003\u001f\u0000\u0002\u000f\u0002\u000f\fA\u000f\u0004\u0007\u0015\nA(3'\u0012E"))))), (java.lang.Throwable)(recoveredValue35));
                  throw recoveredValue39;
               }
            }
            return (java.util.Set)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprvcm recoveredValue51;
            tryExitrecoveredValue40: {
      try {
               com.spire.presentation.packages.sprlem recoveredValue41 = com.spire.presentation.packages.sprrdm.spr_u2243_;
               com.spire.presentation.packages.sprxgf recoveredValue42 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(arg3), (com.spire.presentation.packages.sprlem)(recoveredValue41));
               com.spire.presentation.packages.sprvcm recoveredValue43 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue42));
               com.spire.presentation.packages.sprvcm recoveredValue44 = recoveredValue43;
               recoveredValue51 = (com.spire.presentation.packages.sprvcm)(recoveredValue44);
               break tryExitrecoveredValue40;
            } catch (com.spire.presentation.packages.sprglg recoveredValue46) {
               com.spire.presentation.packages.sprglg recoveredValue50 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprsra.spr_u2156__u201C_((java.lang.String)(("-\u0013\u000e\u0012\u0003\u0004\u0018\u0015K\"9-K\u0004\u0013\u0015\u000e\u000f\u0018\b\u0004\u000fK\u0002\u0004\u0014\u0007\u0005K\u000f\u0004\u0015K\u0003\u000eA\u000f\u0004\b\u000e\u000f\u0004\u000fA\r\u0013\u0004\fK\"9-E"))))), (java.lang.Throwable)(recoveredValue46));
               throw recoveredValue50;
            }
            }
            if (!(recoveredValue51 == null)) {
               java.util.ArrayList recoveredValue53 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue54 = recoveredValue53;
               java.util.List recoveredValue55 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u2501__u2444_();
               boolean recoveredValue56 = ((java.util.List)(recoveredValue53)).addAll((java.util.Collection)(recoveredValue55));
               tryExitrecoveredValue57: {
         try {
                  java.util.Map recoveredValue58 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u215E__u233E_();
                  java.util.List recoveredValue59 = com.spire.presentation.packages.sprrjg.spr_u21A0__u2326_((com.spire.presentation.packages.sprvcm)(recoveredValue51), (java.util.Map)(recoveredValue58));
                  boolean recoveredValue60 = ((java.util.List)(recoveredValue54)).addAll((java.util.Collection)(recoveredValue59));
                  
                  break tryExitrecoveredValue57;
               } catch (com.spire.presentation.packages.sprglg recoveredValue62) {
                  com.spire.presentation.packages.sprglg recoveredValue66 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprqve.spr_u2156__u201C_((java.lang.String)(("\u0019MwL2UwF2N#Cwa\u0005nwN8A6V>M9QwA8W;Fw@2\u00026F3G3\u00021P8Owd%G$J2Q#\u0002\u0014p\u001b\u00022Z#G9Q>M9\f"))))), (java.lang.Throwable)(recoveredValue62));
                  throw recoveredValue66;
               }
               }
               try {
                  java.util.List recoveredValue67 = ((com.spire.presentation.packages.sprgak)(arg0)).spr_u2592__u2022_();
                  java.util.Set recoveredValue68 = com.spire.presentation.packages.sprrjg.spr_u252F__u2327_((java.util.Date)(arg1), (java.security.cert.X509CRL)(arg3), (java.util.List)(recoveredValue67), (java.util.List)(recoveredValue54));
                  boolean recoveredValue69 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue68));
                  return (java.util.Set)(recoveredValue2);
               } catch (com.spire.presentation.packages.sprglg recoveredValue70) {
                  com.spire.presentation.packages.sprglg recoveredValue74 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprsra.spr_u2156__u201C_((java.lang.String)((".\u0019\b\u0004\u001b\u0015\u0002\u000e\u0005A\u0004\u0003\u001f\u0000\u0002\u000f\u0002\u000f\fA\u000f\u0004\u0007\u0015\nA(3'\u0012E"))))), (java.lang.Throwable)(recoveredValue70));
                  throw recoveredValue74;
               }
            }
            return (java.util.Set)(recoveredValue2);
         }
      }
   }

   public static com.spire.presentation.packages.sprdog spr_u251D__u2327_(java.security.cert.X509CRL arg0, com.spire.presentation.packages.sprjgm arg1) throws com.spire.presentation.packages.sprglg {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprwzl recoveredValue12;
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprrdm.spr_uFE3B_;
         com.spire.presentation.packages.sprxgf recoveredValue3 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(arg0), (com.spire.presentation.packages.sprlem)(recoveredValue2));
         com.spire.presentation.packages.sprwzl recoveredValue4 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprwzl recoveredValue5 = recoveredValue4;
         recoveredValue12 = (com.spire.presentation.packages.sprwzl)(recoveredValue5);
         break tryExitrecoveredValue1;
      } catch (java.lang.Exception recoveredValue7) {
         com.spire.presentation.packages.sprglg recoveredValue11 = new com.spire.presentation.packages.sprglg((java.lang.String)((com.spire.presentation.packages.sprqve.spr_u2156__u201C_((java.lang.String)(("\u001eQ$W>L0\u00023K$V%K5W#K8LwR8K9VwG/V2L$K8LwA8W;FwL8Vw@2\u00023G4M3G3\f"))))), (java.lang.Throwable)(recoveredValue7));
         throw recoveredValue11;
      }
      }
      if (recoveredValue12 == null) {
         if (recoveredValue12 == null) {
            com.spire.presentation.packages.sprxfm recoveredValue13 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
            if (!(recoveredValue13 != null)) {
               com.spire.presentation.packages.sprdog recoveredValue14 = com.spire.presentation.packages.sprdog.spr_u201D_;
               return (com.spire.presentation.packages.sprdog)(recoveredValue14);
            }
            com.spire.presentation.packages.sprxfm recoveredValue15 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
            if (recoveredValue15 != null) {
               com.spire.presentation.packages.sprdog recoveredValue18 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
               if (recoveredValue12 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue21 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                  com.spire.presentation.packages.sprdog recoveredValue22 = ((com.spire.presentation.packages.sprdog)(recoveredValue18)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue21));
                  return (com.spire.presentation.packages.sprdog)(recoveredValue22);
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue23 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  com.spire.presentation.packages.sprdog recoveredValue24 = ((com.spire.presentation.packages.sprdog)(recoveredValue18)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue23));
                  return (com.spire.presentation.packages.sprdog)(recoveredValue24);
               }
            } else {
               com.spire.presentation.packages.sprdog recoveredValue25 = com.spire.presentation.packages.sprdog.spr_u201D_;
               if (recoveredValue12 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue28 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                  com.spire.presentation.packages.sprdog recoveredValue29 = ((com.spire.presentation.packages.sprdog)(recoveredValue25)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue28));
                  return (com.spire.presentation.packages.sprdog)(recoveredValue29);
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue30 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  com.spire.presentation.packages.sprdog recoveredValue31 = ((com.spire.presentation.packages.sprdog)(recoveredValue25)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue30));
                  return (com.spire.presentation.packages.sprdog)(recoveredValue31);
               }
            }
         } else {
            com.spire.presentation.packages.sprxfm recoveredValue32 = ((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_();
            if (recoveredValue32 != null) {
               com.spire.presentation.packages.sprxfm recoveredValue33 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (recoveredValue33 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue36 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue39 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue40 = ((com.spire.presentation.packages.sprdog)(recoveredValue36)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue39));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue40);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue41 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue42 = ((com.spire.presentation.packages.sprdog)(recoveredValue36)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue41));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue42);
                  }
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue43 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue46 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue47 = ((com.spire.presentation.packages.sprdog)(recoveredValue43)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue46));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue47);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue48 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue49 = ((com.spire.presentation.packages.sprdog)(recoveredValue43)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue48));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue49);
                  }
               }
            } else {
               com.spire.presentation.packages.sprxfm recoveredValue50 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (!(recoveredValue50 != null)) {
                  com.spire.presentation.packages.sprdog recoveredValue51 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  return (com.spire.presentation.packages.sprdog)(recoveredValue51);
               }
               com.spire.presentation.packages.sprxfm recoveredValue52 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (recoveredValue52 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue55 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue58 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue59 = ((com.spire.presentation.packages.sprdog)(recoveredValue55)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue58));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue59);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue60 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue61 = ((com.spire.presentation.packages.sprdog)(recoveredValue55)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue60));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue61);
                  }
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue62 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue65 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue66 = ((com.spire.presentation.packages.sprdog)(recoveredValue62)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue65));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue66);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue67 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue68 = ((com.spire.presentation.packages.sprdog)(recoveredValue62)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue67));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue68);
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprxfm recoveredValue69 = ((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_();
         if (recoveredValue69 == null) {
            if (recoveredValue12 == null) {
               com.spire.presentation.packages.sprxfm recoveredValue70 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (!(recoveredValue70 != null)) {
                  com.spire.presentation.packages.sprdog recoveredValue71 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  return (com.spire.presentation.packages.sprdog)(recoveredValue71);
               }
               com.spire.presentation.packages.sprxfm recoveredValue72 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (recoveredValue72 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue75 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue78 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue79 = ((com.spire.presentation.packages.sprdog)(recoveredValue75)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue78));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue79);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue80 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue81 = ((com.spire.presentation.packages.sprdog)(recoveredValue75)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue80));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue81);
                  }
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue82 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue85 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue86 = ((com.spire.presentation.packages.sprdog)(recoveredValue82)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue85));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue86);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue87 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue88 = ((com.spire.presentation.packages.sprdog)(recoveredValue82)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue87));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue88);
                  }
               }
            } else {
               com.spire.presentation.packages.sprxfm recoveredValue89 = ((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_();
               if (recoveredValue89 != null) {
                  com.spire.presentation.packages.sprxfm recoveredValue90 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (recoveredValue90 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue93 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue96 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue97 = ((com.spire.presentation.packages.sprdog)(recoveredValue93)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue96));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue97);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue98 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue99 = ((com.spire.presentation.packages.sprdog)(recoveredValue93)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue98));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue99);
                     }
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue100 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue103 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue104 = ((com.spire.presentation.packages.sprdog)(recoveredValue100)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue103));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue104);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue105 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue106 = ((com.spire.presentation.packages.sprdog)(recoveredValue100)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue105));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue106);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprxfm recoveredValue107 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (!(recoveredValue107 != null)) {
                     com.spire.presentation.packages.sprdog recoveredValue108 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     return (com.spire.presentation.packages.sprdog)(recoveredValue108);
                  }
                  com.spire.presentation.packages.sprxfm recoveredValue109 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (recoveredValue109 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue112 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue115 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue116 = ((com.spire.presentation.packages.sprdog)(recoveredValue112)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue115));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue116);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue117 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue118 = ((com.spire.presentation.packages.sprdog)(recoveredValue112)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue117));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue118);
                     }
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue119 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue122 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue123 = ((com.spire.presentation.packages.sprdog)(recoveredValue119)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue122));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue123);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue124 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue125 = ((com.spire.presentation.packages.sprdog)(recoveredValue119)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue124));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue125);
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprxfm recoveredValue126 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
            if (!(recoveredValue126 == null)) {
               com.spire.presentation.packages.sprdog recoveredValue129 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
               com.spire.presentation.packages.sprdog recoveredValue132 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
               com.spire.presentation.packages.sprdog recoveredValue133 = ((com.spire.presentation.packages.sprdog)(recoveredValue129)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue132));
               return (com.spire.presentation.packages.sprdog)(recoveredValue133);
            }
            if (recoveredValue12 == null) {
               com.spire.presentation.packages.sprxfm recoveredValue134 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (!(recoveredValue134 != null)) {
                  com.spire.presentation.packages.sprdog recoveredValue135 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  return (com.spire.presentation.packages.sprdog)(recoveredValue135);
               }
               com.spire.presentation.packages.sprxfm recoveredValue136 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
               if (recoveredValue136 != null) {
                  com.spire.presentation.packages.sprdog recoveredValue139 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue142 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue143 = ((com.spire.presentation.packages.sprdog)(recoveredValue139)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue142));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue143);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue144 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue145 = ((com.spire.presentation.packages.sprdog)(recoveredValue139)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue144));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue145);
                  }
               } else {
                  com.spire.presentation.packages.sprdog recoveredValue146 = com.spire.presentation.packages.sprdog.spr_u201D_;
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue149 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                     com.spire.presentation.packages.sprdog recoveredValue150 = ((com.spire.presentation.packages.sprdog)(recoveredValue146)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue149));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue150);
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue151 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     com.spire.presentation.packages.sprdog recoveredValue152 = ((com.spire.presentation.packages.sprdog)(recoveredValue146)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue151));
                     return (com.spire.presentation.packages.sprdog)(recoveredValue152);
                  }
               }
            } else {
               com.spire.presentation.packages.sprxfm recoveredValue153 = ((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_();
               if (recoveredValue153 != null) {
                  com.spire.presentation.packages.sprxfm recoveredValue154 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (recoveredValue154 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue157 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue160 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue161 = ((com.spire.presentation.packages.sprdog)(recoveredValue157)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue160));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue161);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue162 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue163 = ((com.spire.presentation.packages.sprdog)(recoveredValue157)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue162));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue163);
                     }
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue164 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue167 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue168 = ((com.spire.presentation.packages.sprdog)(recoveredValue164)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue167));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue168);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue169 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue170 = ((com.spire.presentation.packages.sprdog)(recoveredValue164)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue169));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue170);
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprxfm recoveredValue171 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (!(recoveredValue171 != null)) {
                     com.spire.presentation.packages.sprdog recoveredValue172 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     return (com.spire.presentation.packages.sprdog)(recoveredValue172);
                  }
                  com.spire.presentation.packages.sprxfm recoveredValue173 = ((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_();
                  if (recoveredValue173 != null) {
                     com.spire.presentation.packages.sprdog recoveredValue176 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprjgm)(arg1)).spr_u2526__u2030_())));
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue179 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue180 = ((com.spire.presentation.packages.sprdog)(recoveredValue176)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue179));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue180);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue181 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue182 = ((com.spire.presentation.packages.sprdog)(recoveredValue176)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue181));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue182);
                     }
                  } else {
                     com.spire.presentation.packages.sprdog recoveredValue183 = com.spire.presentation.packages.sprdog.spr_u201D_;
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprdog recoveredValue186 = new com.spire.presentation.packages.sprdog((com.spire.presentation.packages.sprxfm)((((com.spire.presentation.packages.sprwzl)(recoveredValue12)).spr_u222F__u21C7_())));
                        com.spire.presentation.packages.sprdog recoveredValue187 = ((com.spire.presentation.packages.sprdog)(recoveredValue183)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue186));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue187);
                     } else {
                        com.spire.presentation.packages.sprdog recoveredValue188 = com.spire.presentation.packages.sprdog.spr_u201D_;
                        com.spire.presentation.packages.sprdog recoveredValue189 = ((com.spire.presentation.packages.sprdog)(recoveredValue183)).spr_u2046__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue188));
                        return (com.spire.presentation.packages.sprdog)(recoveredValue189);
                     }
                  }
               }
            }
         }
      }
   }

   public static Set spr_u233A__u2327_/* $VF was: spr⌺⌧ */(
      X509CRL x509crl, Object object, X509Certificate x509certificate, PublicKey publickey, sprgak sprgak, List list, sprrr sprrr
   ) throws sprglg {
      X509CertSelector x509certselector = new X509CertSelector();

      try {
         byte[] abyte = x509crl.getIssuerX500Principal().getEncoded();
         x509certselector.setSubject(abyte);
      } catch (IOException ioexception) {
         throw new sprglg(
            sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\u0014\t\u000b\u000e\u0002\u001fA\b\u0013\u0002\u0015\u000e\u0013\u0002\u0000K\u0007\u0004\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004K\u0012\u000e\r\u000e\u0002\u001f\u000e\u0019A\u001f\u000eK\u0007\u0002\u000f\u000fA\u0002\u0012\u0018\u0014\u000e\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004K\u0007\u0004\u0013K\"9-K\u0002\u0004\u0014\u0007\u0005K\u000f\u0004\u0015K\u0003\u000eA\u0018\u0004\u001f"
            ),
            ioexception
         );
      }

      sprexj sprexj = new sprddk(x509certselector).spr_u2535__u2013_/* $VF was: spr┵– */();
      LinkedHashSet linkedhashset = new LinkedHashSet();

      try {
         sprrjg.spr_u2500__u2327_/* $VF was: spr─⌧ */(linkedhashset, sprexj, sprgak.spr_u2022__u2444_/* $VF was: spr•⑄ */());
         sprrjg.spr_u2500__u2327_/* $VF was: spr─⌧ */(linkedhashset, sprexj, sprgak.spr_u2592__u2022_/* $VF was: spr▒• */());
      } catch (sprglg sprglgx) {
         throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eQ$W2PwA2P#K1K4C#GwD8Pwa\u0005nwA6L9M#\u00025GwQ2C%A?G3\f"), sprglgx);
      }

      linkedhashset.add(x509certificate);
      ArrayList arraylist = new ArrayList();
      ArrayList arraylist1 = new ArrayList();
      Iterator iterator = linkedhashset.iterator();

      label87:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            X509Certificate x509certificate1;
            if (!(x509certificate1 = (X509Certificate)iterator.next()).equals(x509certificate)) {
               try {
                  CertPathBuilder certpathbuilder = sprrr.spr_uFEFF__u2014__u2013_/* $VF was: spr﻿—– */(sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */("1 (3"));
                  X509CertSelector x509certselector1;
                  (x509certselector1 = new X509CertSelector()).setCertificate(x509certificate1);
                  sprmdk sprmdk = new sprmdk(sprgak).spr_u322B__u20E1__u2440_/* $VF was: spr㈫⃡⑀ */(new sprddk(x509certselector1).spr_u2535__u2013_/* $VF was: spr┵– */());
                  if (list.contains(x509certificate1)) {
                     sprmdk.spr_u2247__u2440_/* $VF was: spr≇⑀ */(false);
                  } else {
                     sprmdk.spr_u2247__u2440_/* $VF was: spr≇⑀ */(true);
                  }

                  sprivj sprivj = new spritj(sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */()).spr_u2535__u2013_/* $VF was: spr┵– */();
                  List list1 = certpathbuilder.build(sprivj).getCertPath().getCertificates();
                  arraylist.add(x509certificate1);
                  arraylist1.add(sprrjg.spr_u203B__u2326_/* $VF was: spr※⌦ */(list1, 0, sprrr));
                  continue label87;
               } catch (CertPathBuilderException certpathbuilderexception) {
                  throw new sprglg(
                     sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("a2P#r6V?\u00021M%\u0002\u0014p\u001b\u0002$K0L2PwD6K;G3\u0002#MwT6N>F6V2\f"), certpathbuilderexception
                  );
               } catch (CertPathValidatorException certpathvalidatorexception) {
                  throw new sprglg(
                     sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        ";\u0014\t\r\u0002\u0002K\n\u000e\u0018K\u000e\rA\u0002\u0012\u0018\u0014\u000e\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004K\u000e\rA(3'A\b\u000e\u001e\r\u000fA\u0005\u000e\u001fA\t\u0004K\u0013\u000e\u0015\u0019\b\u000e\u0017\u000e\u0005E"
                     ),
                     certpathvalidatorexception
                  );
               } catch (Exception exception) {
                  throw new sprglg(exception.getMessage());
               }
            }

            iterator1 = iterator;
            arraylist.add(x509certificate1);
            arraylist1.add(publickey);
         }

         HashSet hashset = new HashSet();
         sprglg sprglg = null;

         int i;
         for (int j = i = 0; j < arraylist.size(); j = ++i) {
            boolean[] aboolean;
            if ((aboolean = ((X509Certificate)arraylist.get(i)).getKeyUsage()) == null || aboolean.length > 6 && aboolean[6]) {
               hashset.add(arraylist1.get(i));
            } else {
               sprglg = new sprglg(
                  sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "k$Q\"G%\u00024G%V>D>A6V2\u0002<G.\u0002\"Q6E2\u00022Z#G9Q>M9\u00023M2QwL8VwR2P:K#\u0002\u0014p\u001b\u0002$K0L>L0\f"
                  )
               );
            }
         }

         if (hashset.isEmpty() && sprglg == null) {
            throw new sprglg(
               sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "(\u0000\u0005\u000f\u0004\u0015K\u0007\u0002\u000f\u000fA\nA\u001d\u0000\u0007\b\u000fA\u0002\u0012\u0018\u0014\u000e\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004E"
               )
            );
         }

         if (hashset.isEmpty() && sprglg != null) {
            throw sprglg;
         }

         return hashset;
      }
   }

   public static void spr_u252B__u2327_/* $VF was: spr┫⌧ */(sprjgm sprjgm, Object object, X509CRL x509crl) throws sprglg {
      boolean flag1;
      sprwzl sprwzl = null;

      try {
         sprwzl = sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl, sprrdm.spr_uFE3B_));
      } catch (Exception exception2) {
         throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eQ$W>L0\u00023K$V%K5W#K8LwR8K9VwG/V2L$K8LwA8W;FwL8Vw@2\u00023G4M3G3\f"), exception2);
      }

      if (sprwzl != null) {
         if (sprwzl.spr_u3181__u21A0_/* $VF was: sprㆁ↠ */() != null) {
            sprhhm sprhhm = sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprwzl).spr_u3181__u21A0_/* $VF was: sprㆁ↠ */();
            ArrayList arraylist = new ArrayList();
            if (sprhhm.spr_u2583_/* $VF was: spr▃ */() == 0) {
               sprigm[] asprigm = spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2542__u2019_/* $VF was: spr╂’ */();

               int i;
               for (int l1 = i = 0; l1 < asprigm.length; l1 = i) {
                  arraylist.add(asprigm[i++]);
               }
            }

            if (sprhhm.spr_u2583_/* $VF was: spr▃ */() == 1) {
               sprrvm sprrvm = new sprrvm();

               try {
                  Enumeration enumeration1 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509crl.getIssuerX500Principal().getEncoded()).spr_u2532__u222B_/* $VF was: spr┲∫ */();

                  while (enumeration1.hasMoreElements()) {
                     sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */((sprco)enumeration1.nextElement());
                  }
               } catch (Exception exception3) {
                  throw new sprglg(
                     sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\"\u0004\u0014\u0007\u0005K\u000f\u0004\u0015K\u0013\u000e\u0000\u000fA(3'A\u0002\u0012\u0018\u0014\u000e\u0013E"
                     ),
                     exception3
                  );
               }

               sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               arraylist.add(new sprigm(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvm))));
            }

            boolean flag = false;
            if (sprjgm.spr_u3181__u21A0_/* $VF was: sprㆁ↠ */() != null) {
               sprhhm = sprjgm.spr_u3181__u21A0_/* $VF was: sprㆁ↠ */();
               sprigm[] asprigm2 = null;
               if (sprhhm.spr_u2583_/* $VF was: spr▃ */() == 0) {
                  asprigm2 = spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2542__u2019_/* $VF was: spr╂’ */();
               }

               if (sprhhm.spr_u2583_/* $VF was: spr▃ */() == 1) {
                  if (sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */() != null) {
                     asprigm2 = sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */().spr_u2542__u2019_/* $VF was: spr╂’ */();
                  } else {
                     sprigm[] asprigm3 = new sprigm[1];
                     boolean flag3 = true;
                     asprigm2 = asprigm3;

                     try {
                        asprigm2[0] = new sprigm(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509Certificate)object).getIssuerX500Principal().getEncoded()));
                     } catch (Exception exception1) {
                        throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014M\"N3\u00029M#\u0002%G6FwA2P#K1K4C#GwK$Q\"G%\f"), exception1);
                     }
                  }

                  int k;
                  for (int j1 = k = 0; j1 < asprigm2.length; j1 = k) {
                     Enumeration enumeration = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprigm2[k].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */())
                        .spr_u2532__u222B_/* $VF was: spr┲∫ */();
                     sprrvm sprrvmx = new sprrvm();

                     for (Enumeration enumeration2 = enumeration; enumeration2.hasMoreElements(); enumeration2 = enumeration) {
                        sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */((sprco)enumeration.nextElement());
                     }

                     sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                     int i2 = k;
                     sprigm sprigm = new sprigm(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmx)));
                     k++;
                     asprigm2[i2] = sprigm;
                  }
               }

               boolean flag2;
               label120: {
                  int l;
                  if (asprigm2 != null) {
                     for (int k1 = l = 0; k1 < asprigm2.length; k1 = ++l) {
                        if (arraylist.contains(asprigm2[l])) {
                           flag2 = flag = true;
                           break label120;
                        }
                     }
                  }

                  flag2 = flag;
               }

               if (!flag2) {
                  throw new sprglg(
                     sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "%\u000eK\f\n\u0015\b\tK\u0007\u0004\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004K\"9-K\b\u0018\u0012\u001e\b\u0005\u0006K\u0005\u0002\u0012\u001f\u0013\u0002\u0003\u001e\u0015\u0002\u000e\u0005A\u001b\u000e\u0002\u000f\u001fA\u0005\u0000\u0006\u0004K\u0015\u0004A\b3'(\u0018\u0012\u001e\u0004\u0019A(3'A\u000f\b\u0018\u0015\u0019\b\t\u0014\u001f\b\u0004\u000fK\u0011\u0004\b\u0005\u0015E"
                     )
                  );
               }
            } else {
               if (sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */() == null) {
                  throw new sprglg(
                     sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "g>V?G%\u0002#J2\u00024p\u001bk$Q\"G%\u00028PwV?GwF>Q#P>@\"V>M9r8K9VwD>G;FwO\"Q#\u00025GwA8L#C>L2FwK9\u0002\u0013K$V%K5W#K8L\u0007M>L#\f"
                     )
                  );
               }

               sprigm[] asprigm1 = sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */().spr_u2542__u2019_/* $VF was: spr╂’ */();
               int j;
               int i1 = j = 0;

               while (true) {
                  if (i1 >= asprigm1.length) {
                     flag1 = flag;
                     break;
                  }

                  if (arraylist.contains(asprigm1[j])) {
                     flag1 = flag = true;
                     break;
                  }

                  i1 = ++j;
               }

               if (!flag1) {
                  throw new sprglg(
                     sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "%\u000eK\f\n\u0015\b\tK\u0007\u0004\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004K\"9-K\b\u0018\u0012\u001e\b\u0005\u0006K\u0005\u0002\u0012\u001f\u0013\u0002\u0003\u001e\u0015\u0002\u000e\u0005A\u001b\u000e\u0002\u000f\u001fA\u0005\u0000\u0006\u0004K\u0015\u0004A\b3'(\u0018\u0012\u001e\u0004\u0019A(3'A\u000f\b\u0018\u0015\u0019\b\t\u0014\u001f\b\u0004\u000fK\u0011\u0004\b\u0005\u0015E"
                     )
                  );
               }
            }
         }

         sprbcm sprbcm = null;

         try {
            sprbcm = sprbcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */((X509Extension)object, sprrdm.spr_u232C_));
         } catch (Exception exception) {
            throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("`6Q>AwA8L$V%C>L#QwG/V2L$K8LwA8W;FwL8Vw@2\u00023G4M3G3\f"), exception);
         }

         if (object instanceof X509Certificate) {
            if (sprwzl.spr_u203C__u21C7_/* $VF was: spr‼⇇ */() && sprbcm != null && sprbcm.spr_u2578__u21C7_/* $VF was: spr╸⇇ */()) {
               throw new sprglg(
                  sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\"*A(\u0004\u0019\u0015K\"9-K\u000e\u0005\r\u0012A\b\u000e\u0005\u0015\n\b\u0005\u0012K\u0014\u0018\u0004\u0019A\b\u0004\u0019\u0015\u0002\u0007\u0002\u0002\n\u0015\u000e\u0012E"
                  )
               );
            }

            if (sprwzl.spr_u322C__u20DD__u21A0_/* $VF was: spr㈬⃝↠ */() && (sprbcm == null || !sprbcm.spr_u2578__u21C7_/* $VF was: spr╸⇇ */())) {
               throw new sprglg(sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012L3\u0002\u0014p\u001b\u00028L;[wA8L#C>L$\u0002\u0014cwA2P#K1K4C#G$\f"));
            }
         }

         if (sprwzl.spr_u2554__u21AE_/* $VF was: spr╔↮ */()) {
            throw new sprglg(
               sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0004\u000f\u0007\u0018(\u000e\u0005\u0015\n\b\u0005\u0012*\u0015\u001f\u0013\u0002\u0003\u001e\u0015\u000e\"\u000e\u0013\u001f\u0012K\u0003\u0004\u000e\u0007\u0004\n\u000fK\b\u0018A\n\u0012\u0018\u0004\u0019\u0015\u000e\u0005E"
               )
            );
         }
      }
   }

   public static void spr_u2544__u2327_/* $VF was: spr╄⌧ */(sprjgm sprjgm, Object object, X509CRL x509crl) throws sprglg {
      sprxgf sprxgf = sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl, sprrdm.spr_uFE3B_);
      boolean flag = false;
      if (sprxgf != null && sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf).spr_u258A__u21AE_/* $VF was: spr▊↮ */()) {
         flag = true;
      }

      byte[] abyte = x509crl.getIssuerX500Principal().getEncoded();
      boolean flag1 = false;
      if (sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */() != null) {
         sprigm[] asprigm = sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */().spr_u2542__u2019_/* $VF was: spr╂’ */();

         int i;
         for (int j = i = 0; j < asprigm.length; j = ++i) {
            if (asprigm[i].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 4) {
               try {
                  if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(asprigm[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */(), abyte)) {
                     flag1 = true;
                  }
               } catch (IOException ioexception) {
                  throw new sprglg(
                     sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0005nwK$Q\"G%\u0002>L1M%O6V>M9\u00021P8OwF>Q#P>@\"V>M9\u0002'M>L#\u00024C9L8Vw@2\u00023G4M3G3\f"),
                     ioexception
                  );
               }
            }
         }

         if (flag1 && !flag) {
            throw new sprglg(
               sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "%\u0002\u0012\u001f\u0013\u0002\u0003\u001e\u0015\u0002\u000e\u0005A\u001b\u000e\u0002\u000f\u001fA\b\u000e\u0005\u0015\n\b\u0005\u0012K\u00029-\"\u0012\u0018\u0014\u000e\u0013K\u0007\u0002\u0004\u0007\u0005K\u0003\u001e\u0015K\"9-K\b\u0018A\u0005\u000e\u001fA\u0002\u000f\u000f\b\u0019\u0004\b\u0015E"
               )
            );
         }

         if (!flag1) {
            throw new sprglg(
               sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0014p\u001b\u0002>Q$W2PwM1\u0002\u0014p\u001b\u00023M2QwL8VwO6V4Jwa\u0005nwK$Q\"G%\u00028DwF>Q#P>@\"V>M9\u0002'M>L#\f"
               )
            );
         }
      } else if (x509crl.getIssuerX500Principal().equals(((X509Certificate)object).getIssuerX500Principal())) {
         flag1 = true;
      }

      if (!flag1) {
         throw new sprglg(
            sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\n\u000f\u0005\u000e\u001fA\r\b\u0005\u0005K\f\n\u0015\b\t\u0002\u000f\fA(3'A\u0002\u0012\u0018\u0014\u000e\u0013K\u0007\u0004\u0013K\u0002\u000e\u0013\u001f\b\r\b\b\u0000\u001f\u0004E"
            )
         );
      }
   }
}
