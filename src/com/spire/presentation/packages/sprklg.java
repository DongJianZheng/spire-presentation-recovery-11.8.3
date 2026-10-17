package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgh;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprmpg;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.spruqb;
import com.spire.presentation.packages.sprxil;
import java.security.Provider;
import java.security.SecureRandom;

public class sprklg {
   private SecureRandom spr_u203C_;
   private sprrr spr_u201D_ = new sprrul();
   private final String spr_u2031_;

   public sprklg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2;
      int l1 = (2 ^ 5) << 4 ^ 2 << 1;
      int i2 = (2 ^ 5) << 3 ^ 4;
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

   public sprgh spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new SecureRandom();
      }

      int i = this.spr_u2031_.startsWith(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\f]d")) ? 16 : 8;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.nextBytes(abyte);
      return new sprmpg(this, abyte, achar);
   }

   public sprklg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprkhi(provider);
      return this;
   }

   public sprklg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprxil(s);
      return this;
   }

   public sprklg(String s) {
      this.spr_u2031_ = s;
   }

   public static /* synthetic */ String spr_u2505__u232B_(sprklg arg0) {
        return arg0.spr_u2031_;
    }

   public static com.spire.presentation.packages.sprrr spr_u232D__u232B_(com.spire.presentation.packages.sprklg arg0) {
      com.spire.presentation.packages.sprrr recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
