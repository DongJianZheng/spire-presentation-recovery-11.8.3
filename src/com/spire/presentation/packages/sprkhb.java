package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfbe;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprfhb;
import com.spire.presentation.packages.sprhya;
import com.spire.presentation.packages.sprknd;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprlid;
import com.spire.presentation.packages.sprmf;
import com.spire.presentation.packages.sproa;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprwfd;
import com.spire.presentation.packages.sprxdd;
import java.security.SecureRandom;

public class sprkhb {
   private sprko spr_u2026_;
   private sprtzd spr_u203C_;
   private sprxdd spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprkhb(sprtzd sprtzd, sprff sprff, sprko sprko) {
      this.spr_u203C_ = sprtzd;
      this.spr_u201D_ = new sprknd(sprff, new sprwfd());
      this.spr_u2026_ = sprko;
   }

   public sproa spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new SecureRandom();
      }

      byte[] abyte1 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.nextBytes(abyte);
      sprfbe sprfbe = new sprfbe(abyte, 1024);
      sprt sprt = sprfhb.spr_u21AE__u203B_/* $VF was: spr↮※ */(this.spr_u203C_, this.spr_u2026_, this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */(), sprfbe, achar);
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
      return new sprhya(this, sprfbe, achar);
   }

   public sprkhb(sprtzd sprtzd, sprff sprff) {
      this(sprtzd, sprff, new sprlid());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = 4 << 4 ^ 4 << 1;
      int i2 = 3 << 3 ^ 3 ^ 5;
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

   public static /* synthetic */ sprtzd spr_u257F__u2042_(sprkhb arg0) {
        return arg0.spr_u203C_;
    }

   public static com.spire.presentation.packages.sprxdd spr_u2543__u203B_(com.spire.presentation.packages.sprkhb arg0) {
      com.spire.presentation.packages.sprxdd recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
