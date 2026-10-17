package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjyk {
   public SecureRandom spr_u201D_;
   public int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 2 << 3 ^ 3 ^ 5;
      int i2 = 4 << 4;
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

   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.nextBytes(abyte);
      return abyte;
   }

   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u201D_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u2031_ = (sprgye.spr_u251B__u2046_/* $VF was: spr┛⁆ */() + 7) / 8;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002}<O4}\u0016a?"), sprgye.spr_u251B__u2046_/* $VF was: spr┛⁆ */()));
   }
}
