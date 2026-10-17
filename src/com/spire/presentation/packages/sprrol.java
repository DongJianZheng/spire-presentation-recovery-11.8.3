package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class sprrol {
   private sprddm spr_u2020_;
   private sprlwl spr_u2026_ = new sprlwl(null);
   private sprak spr_u203C_;
   private boolean spr_u201D_;
   private sprak spr_u2031_;

   public sprrol spr_u2536__u21A1_/* $VF was: spr┶↡ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      return this;
   }

   public sprxxl spr_u2589__u21A1_/* $VF was: spr▉↡ */(String s, PrivateKey privatekey, byte[] abyte) throws sprhjg {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      sprcf sprcf = this.spr_u2026_.spr_u2554__u21A1_/* $VF was: spr╔↡ */(s, privatekey);
      return this.spr_u25A0__u21A0_/* $VF was: spr■↠ */().spr_u203C__u246B_/* $VF was: spr‼⑫ */(sprcf, abyte);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
      int i2 = 1 << 3 ^ 2 ^ 5;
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

   public sprrol spr_u250C__u246B_/* $VF was: spr┌⑫ */(sprak sprak) {
      this.spr_u203C_ = sprak;
      return this;
   }

   public sprxxl spr_u2522__u246B_/* $VF was: spr┢⑫ */(String s, PrivateKey privatekey, sprtpl sprtpl) throws sprhjg {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      sprcf sprcf = this.spr_u2026_.spr_u2554__u21A1_/* $VF was: spr╔↡ */(s, privatekey);
      return this.spr_u25A0__u21A0_/* $VF was: spr■↠ */().spr_u258D__u244A_/* $VF was: spr▍⑊ */(sprcf, sprtpl);
   }

   public sprrol spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) throws sprhjg {
      this.spr_u2026_ = new sprzvl(provider);
      return this;
   }

   public sprrol spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) throws sprhjg {
      this.spr_u2026_ = new sproql(s);
      return this;
   }

   public sprxxl spr_u258B__u21A1_/* $VF was: spr▋↡ */(String s, PrivateKey privatekey, X509Certificate x509certificate) throws sprhjg, CertificateEncodingException {
      privatekey = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
      sprcf sprcf = this.spr_u2026_.spr_u2554__u21A1_/* $VF was: spr╔↡ */(s, privatekey);
      return this.spr_u25A0__u21A0_/* $VF was: spr■↠ */().spr_u258D__u244A_/* $VF was: spr▍⑊ */(sprcf, new sprowl(x509certificate));
   }

   public sprrol spr_u252F__u246B_/* $VF was: spr┯⑫ */(sprak sprak) {
      this.spr_u2031_ = sprak;
      return this;
   }

   public sprrol spr_u2512__u246B_/* $VF was: spr┒⑫ */(sprjpm sprjpm) {
      this.spr_u203C_ = new sprjvl(sprjpm);
      return this;
   }

   public sprrol spr_u2521__u246B_/* $VF was: spr┡⑫ */(sprddm sprddm) {
      this.spr_u2020_ = sprddm;
      return this;
   }

   public sprrol() throws sprhjg {
   }

   private spruwl spr_u25A0__u21A0_() throws sprhjg {
      spruwl var1;
      (var1 = new spruwl(this.spr_u2026_.spr_u2449__u21A0_())).spr_u2536__u21A1_(this.spr_u201D_);
      var1.spr_u2521__u246B_(this.spr_u2020_);
      var1.spr_u250C__u246B_(this.spr_u203C_);
      var1.spr_u252F__u246B_(this.spr_u2031_);
      return var1;
   }
}
