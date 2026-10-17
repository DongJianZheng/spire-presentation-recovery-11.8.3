package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509Certificate;
import java.util.Date;

public class sprwzj {
   private final int spr_u2018_;
   private final Date spr_u2020_;
   private final X509Certificate spr_u2026_;
   private final PublicKey spr_u203C_;
   private final CertPath spr_u201D_;
   private final sprgak spr_u2031_;

   public X509Certificate spr_u2120__u2440_/* $VF was: spr℠⑀ */() {
      return this.spr_u2026_;
   }

   public sprgak spr_u2019__u2444_/* $VF was: spr’⑄ */() {
      return this.spr_u2031_;
   }

   public PublicKey spr_u2013__u2444_/* $VF was: spr–⑄ */() {
      return this.spr_u203C_;
   }

   public Date spr_u232D__u2444_/* $VF was: spr⌭⑄ */() {
      return new Date(this.spr_u2020_.getTime());
   }

   public sprwzj(sprgak sprgak, Date date, CertPath certpath, int i, X509Certificate x509certificate, PublicKey publickey) {
      this.spr_u2031_ = sprgak;
      this.spr_u2020_ = date;
      this.spr_u201D_ = certpath;
      this.spr_u2018_ = i;
      this.spr_u2026_ = x509certificate;
      this.spr_u203C_ = publickey;
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2018_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 2 << 3 ^ 4;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public CertPath spr_u3027__u2019_/* $VF was: spr〧’ */() {
      return this.spr_u201D_;
   }
}
