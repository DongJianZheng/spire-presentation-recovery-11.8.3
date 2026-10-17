package com.spire.presentation.packages;

@sprtea
public class sprcgp {
   private byte[] spr_u2031_;

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_.length;
   }

   public void spr_u2476__u2526_/* $VF was: spr⑶┦ */(sprsjp sprsjp) {
      sprsjp.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   public static sprcgp spr_u2247__u2526_/* $VF was: spr≇┦ */(sprbhp sprbhp) {
      sprcgp sprcgpx;
      sprcgp sprcgpx__local17_14 = sprcgpx = new sprcgp();
      sprbhp.spr_u2532__u251E_/* $VF was: spr┲┞ */();
      sprbhp.spr_u2532__u251E_/* $VF was: spr┲┞ */();
      short short1 = sprbhp.spr_u2532__u251E_/* $VF was: spr┲┞ */();
      sprbhp.spr_u2525__u2526_/* $VF was: spr┥┦ */();
      sprbhp.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprbhp.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - 4L);
      sprcgpx__local17_14.spr_u2031_ = sprbhp.spr_u2046__u2514_/* $VF was: spr⁆└ */(short1);
      return sprcgpx__local17_14;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag1 = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      boolean flag = true;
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
}
