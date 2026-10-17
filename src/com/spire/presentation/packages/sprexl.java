package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprexl {
   private sprwv spr_u2026_;
   private sprsi spr_u203C_;
   private sprlj spr_u201D_;
   private sprwnl spr_u2031_ = new sprwnl(null);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 2 << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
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

   public sprexl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprrrl(provider);
      return this;
   }

   public sprexl spr_u2531__u246B_/* $VF was: spr┱⑫ */(sprwv sprwv) {
      this.spr_u2026_ = sprwv;
      return this;
   }

   public sprsvl spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(X509Certificate x509certificate) throws sprhjg {
      return new sprsvl(this.spr_u2026_, this.spr_u203C_, this.spr_u2031_.spr_u2585__u21A0_/* $VF was: spr▅↠ */(x509certificate), this.spr_u201D_);
   }

   public sprexl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new spreql(s);
      return this;
   }

   public sprexl(sprlj sprlj) {
      this.spr_u2026_ = new sprevl();
      this.spr_u203C_ = new sprhmg();
      this.spr_u201D_ = sprlj;
   }

   public sprsvl spr_u322B__u20E1__uFEFF__u2014_/* $VF was: spr㈫⃡﻿— */(sprtpl sprtpl) throws sprhjg, CertificateException {
      return new sprsvl(this.spr_u2026_, this.spr_u203C_, this.spr_u2031_.spr_u254B__u246B_/* $VF was: spr╋⑫ */(sprtpl), this.spr_u201D_);
   }

   public sprexl spr_u258E__u246B_/* $VF was: spr▎⑫ */(sprsi sprsi) {
      this.spr_u203C_ = sprsi;
      return this;
   }

   public sprsvl spr_u2525__u203B_/* $VF was: spr┥※ */(PublicKey publickey) throws sprhjg {
      return new sprsvl(this.spr_u2026_, this.spr_u203C_, this.spr_u2031_.spr_u2247__u21A0_/* $VF was: spr≇↠ */(publickey), this.spr_u201D_);
   }
}
