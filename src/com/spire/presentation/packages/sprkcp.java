package com.spire.presentation.packages;

@sprtea
public class sprkcp {
   private sprrpp spr_u203C_;
   private static final int spr_u201D_ = Integer.MIN_VALUE;
   private sprfpp spr_u2031_;

   public String spr_uFE34__u2529_/* $VF was: spr︴┩ */(int i) {
      if (spr_u2339__u2521_/* $VF was: spr⌹┡ */(i)) {
         return null;
      }

      Object object;
      return sprrpp.spr_u252F__u2521_/* $VF was: spr┯┡ */(object = this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(i)) ? null : (String)object;
   }

   public void spr_u224B__u2521_/* $VF was: spr≋┡ */(int i, String s) {
      this.spr_u2449__u2529_/* $VF was: spr⑉┩ */(s, i);
   }

   public sprkcp() {
      this(true);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 5 << 1;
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

   public sprkcp(boolean i) {
      this.spr_u2031_ = new sprfpp((boolean)i);
      this.spr_u203C_ = new sprrpp();
   }

   public int spr_u3028__u2521_/* $VF was: spr〨┡ */(String s, int i) {
      return sprfgp.spr_u222B__u2521_/* $VF was: spr∫┡ */(this.spr_u2538__u2521_/* $VF was: spr┸┡ */(s), i);
   }

   public int spr_u2502__u2019_/* $VF was: spr│’ */(String s) {
      return this.spr_u3028__u2521_/* $VF was: spr〨┡ */(s, Integer.MIN_VALUE);
   }

   public int spr_u2538__u2521_/* $VF was: spr┸┡ */(String s) {
      if (s == null) {
         return Integer.MIN_VALUE;
      }

      int i;
      return sprfpp.spr_u2339__u2521_/* $VF was: spr⌹┡ */(i = this.spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s)) ? Integer.MIN_VALUE : i;
   }

   public void spr_u2449__u2529_/* $VF was: spr⑉┩ */(String s, int i) {
      this.spr_u2031_.spr_u257C__u2521_/* $VF was: spr╼┡ */(s, i);
      this.spr_u203C_.spr_u222B__u2514_/* $VF was: spr∫└ */(i, s);
   }

   public String spr_u2557__u2018_/* $VF was: spr╗‘ */(int i) {
      return this.spr_u2520__u2521_/* $VF was: spr┠┡ */(i, null);
   }

   public static boolean spr_u2339__u2521_/* $VF was: spr⌹┡ */(int i) {
      return i == Integer.MIN_VALUE;
   }

   public String spr_u2520__u2521_/* $VF was: spr┠┡ */(int i, String s) {
      return sprfgp.spr_u2535__u2521_/* $VF was: spr┵┡ */(this.spr_uFE34__u2529_/* $VF was: spr︴┩ */(i), s);
   }
}
