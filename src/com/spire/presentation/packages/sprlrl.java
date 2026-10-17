package com.spire.presentation.packages;


import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprtw;
import com.spire.presentation.packages.spruu;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class sprlrl {
   public static sprnbm spr_u250F__u233E_/* $VF was: spr┏⌾ */(spruu spruu, X500Principal x500principal) {
      return sprnbm.spr_u2531__u2500_/* $VF was: spr┱─ */(spruu, spr_uFEFF__u2014__u233E_/* $VF was: spr﻿—⌾ */(x500principal));
   }

   public static sprnbm spr_u257E__u2476_/* $VF was: spr╾⑶ */(spruu spruu, X509Certificate x509certificate) {
      return x509certificate instanceof sprtw
         ? sprnbm.spr_u2531__u2500_/* $VF was: spr┱─ */(spruu, spr_u25A7__u233E_/* $VF was: spr▧⌾ */(((sprtw)x509certificate).spr_u203B__u00AC_/* $VF was: spr※¬ */()))
         : spr_u250F__u233E_/* $VF was: spr┏⌾ */(spruu, x509certificate.getIssuerX500Principal());
   }

   public static sprnbm spr_u224B__u2326_/* $VF was: spr≋⌦ */(X500Principal x500principal) {
      return sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_uFEFF__u2014__u233E_/* $VF was: spr﻿—⌾ */(x500principal));
   }

   public static sprnbm spr_u2030__u21C7_/* $VF was: spr‰⇇ */(X509Certificate x509certificate) {
      return x509certificate instanceof sprtw
         ? spr_u25A7__u233E_/* $VF was: spr▧⌾ */(((sprtw)x509certificate).spr_u203B__u00AC_/* $VF was: spr※¬ */())
         : spr_u224B__u2326_/* $VF was: spr≋⌦ */(x509certificate.getIssuerX500Principal());
   }

   public static sprnbm spr_u222F__u2500_/* $VF was: spr∯─ */(spruu spruu, X509Certificate x509certificate) {
      return x509certificate instanceof sprtw
         ? sprnbm.spr_u2531__u2500_/* $VF was: spr┱─ */(spruu, spr_u25A7__u233E_/* $VF was: spr▧⌾ */(((sprtw)x509certificate).spr_u232C__u2013_/* $VF was: spr⌬– */()))
         : spr_u250F__u233E_/* $VF was: spr┏⌾ */(spruu, x509certificate.getSubjectX500Principal());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 4 << 3 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 5;
      int j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprnbm spr_u2516__u21AE_/* $VF was: spr┖↮ */(X509Certificate x509certificate) {
      return x509certificate instanceof sprtw
         ? spr_u25A7__u233E_/* $VF was: spr▧⌾ */(((sprtw)x509certificate).spr_u232C__u2013_/* $VF was: spr⌬– */())
         : spr_u224B__u2326_/* $VF was: spr≋⌦ */(x509certificate.getSubjectX500Principal());
   }

   private static sprnbm spr_u25A7__u233E_(sprnbm arg0) {
      if (null == arg0) {
         throw new IllegalStateException();
      } else {
         return arg0;
      }
   }

   private static /* synthetic */ byte[] spr_uFEFF__u2014__u233E_(X500Principal arg0) {
        return sprlrl.spr_u2022__u233E_(arg0).getEncoded();
    }

   private static javax.security.auth.x500.X500Principal spr_u2022__u233E_(javax.security.auth.x500.X500Principal arg0) {
      if (((java.lang.Object)(null)) != ((java.lang.Object)(arg0))) {
         return (javax.security.auth.x500.X500Principal)(arg0);
      } else {
         java.lang.IllegalStateException recoveredValue1 = new java.lang.IllegalStateException();
         throw recoveredValue1;
      }
   }
}
