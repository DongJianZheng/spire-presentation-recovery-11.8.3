package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprzyd {
   private sprjzd spr_u2026_ = new sprjzd(this, null);
   private sprai spr_u203C_ = new sprxpd();
   private sprka spr_u201D_ = new sprwxa();
   private spraa spr_u2031_;

   public sprfsd spr_u2525__u203B_/* $VF was: spr┥※ */(PublicKey publickey) throws sprfya {
      return new sprfsd(this.spr_u203C_, this.spr_u201D_, this.spr_u2026_.spr_u2247__u21A0_/* $VF was: spr≇↠ */(publickey), this.spr_u2031_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ 2 ^ 5;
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

   public sprzyd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprbvd(this, s);
      return this;
   }

   public sprfsd spr_u2532_/* $VF was: spr┲ */(sprcyd sprcyd) throws sprfya, CertificateException {
      return new sprfsd(this.spr_u203C_, this.spr_u201D_, this.spr_u2026_.spr_u2534__u21A0_/* $VF was: spr┴↠ */(sprcyd), this.spr_u2031_);
   }

   public sprfsd spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(X509Certificate x509certificate) throws sprfya {
      return new sprfsd(this.spr_u203C_, this.spr_u201D_, this.spr_u2026_.spr_u2585__u21A0_/* $VF was: spr▅↠ */(x509certificate), this.spr_u2031_);
   }

   public sprzyd(spraa spraa) {
      this.spr_u2031_ = spraa;
   }

   public sprzyd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprqud(this, provider);
      return this;
   }

   public sprzyd spr_u2446__u21A0_/* $VF was: spr⑆↠ */(sprka sprka) {
      this.spr_u201D_ = sprka;
      return this;
   }

   public sprzyd spr_u2522__u21A0_/* $VF was: spr┢↠ */(sprai sprai) {
      this.spr_u203C_ = sprai;
      return this;
   }
}
