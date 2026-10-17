package com.spire.presentation.pdf.security;

import com.spire.presentation.packages.sprayca;
import com.spire.presentation.packages.sprjze;
import com.spire.presentation.packages.sproao;
import com.spire.presentation.packages.sprraia;

public class PdfSecurity {
   private String spr_u2026_ = "";
   private String spr_u203C_ = "";
   private PdfPermissionsFlags spr_u201D_ = PdfPermissionsFlags.Default;
   private PdfEncryptionKeySize spr_u2031_ = PdfEncryptionKeySize.Key_128_Bit;

   public void encrypt(String s, String s1, PdfPermissionsFlags pdfpermissionsflags, PdfEncryptionKeySize pdfencryptionkeysize) {
      if (s.equals(s1)) {
         throw new IllegalArgumentException(
            sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\rK\u001c\u0003\u0016S\u001cM)B\nP\u000eL\u000bGYB\u0017GYS\u001cQ\u0014J\nP\u0010L\u0017s\u0018P\nT\u0016Q\u001d\u0003\u001aB\u0017\u0003\u0017L\r\u0003\u001bFYW\u0011FYP\u0018N\u001c"
            )
         );
      }

      this.spr_u2026_ = s;
      this.spr_u203C_ = s1;
      this.spr_u201D_ = pdfpermissionsflags;
      this.spr_u2031_ = pdfencryptionkeysize;
   }

   public String getUserPassword() {
      return this.spr_u2026_;
   }

   public PdfEncryptionKeySize getKeySize() {
      return this.spr_u2031_;
   }

   public void encrypt(String s) {
      this.spr_u2026_ = s;
   }

   public void encrypt(String s, PdfPermissionsFlags pdfpermissionsflags) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         throw new IllegalStateException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("X>iv\\3~;e%\u007f?c8,&m%\u007f!c$hvo7bqxvn3,3a&x/,%x$e8kx"));
      }

      this.spr_u203C_ = s;
      this.spr_u201D_ = pdfpermissionsflags;
   }

   public String getOwnerPassword() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ (2 ^ 5) << 1;
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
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

   public boolean spr_u2153__u2530_/* $VF was: spr⅓┰ */() {
      return !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u2026_) || !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u203C_);
   }

   public PdfPermissionsFlags getPermissions() {
      return this.spr_u201D_;
   }

   public sproao spr_u2531__u252F_/* $VF was: spr┱┯ */() {
      return !this.spr_u2153__u2530_/* $VF was: spr⅓┰ */() ? null : new sproao(this.spr_u2026_, this.spr_u203C_, this.spr_u201D_.getValue(), this.spr_u2031_.getValue());
   }
}
