package com.spire.presentation.packages;

import java.security.spec.KeySpec;

public class sprxoa implements KeySpec {
   private sprkqa spr_u00B6_;
   private int spr_u201C_;
   private sprmpa spr_u2018_;
   private sprxta[] spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private sprjta spr_u201D_;
   private sprxta spr_u2031_;

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u2020_;
   }

   public sprxoa(String s, int i, int j, sprmpa sprmpa, sprxta sprxta, sprkqa sprkqa, sprjta sprjta, sprxta[] asprxta) {
      this.spr_u203C_ = s;
      this.spr_u201C_ = i;
      this.spr_u2026_ = j;
      this.spr_u2018_ = sprmpa;
      this.spr_u2031_ = sprxta;
      this.spr_u00B6_ = sprkqa;
      this.spr_u201D_ = sprjta;
      this.spr_u2020_ = asprxta;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201C_;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = 5 << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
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

   public sprkqa spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u00B6_;
   }

   public sprxoa(String s, int i, int j, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3, byte[][] abyte4) {
      this.spr_u203C_ = s;
      this.spr_u201C_ = i;
      this.spr_u2026_ = j;
      this.spr_u2018_ = new sprmpa(abyte);
      this.spr_u2031_ = new sprxta(this.spr_u2018_, abyte1);
      this.spr_u00B6_ = new sprkqa(abyte2);
      this.spr_u201D_ = new sprjta(abyte3);
      sprxta[] asprxta1 = new sprxta[abyte4.length];
      boolean flag = true;
      this.spr_u2020_ = asprxta1;

      int k;
      for (int i1 = k = 0; i1 < abyte4.length; i1 = k) {
         sprxta[] asprxta = this.spr_u2020_;
         int l = k;
         sprxta sprxta = new sprxta(this.spr_u2018_, abyte4[k]);
         k++;
         asprxta[l] = sprxta;
      }
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u2018_;
   }

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u2031_;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u203C_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2026_;
   }
}
