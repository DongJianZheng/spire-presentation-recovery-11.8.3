package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprexa;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprhgb;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprja;
import com.spire.presentation.packages.sprrdb;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprta;
import com.spire.presentation.packages.sprudb;
import com.spire.presentation.packages.sprva;
import com.spire.presentation.packages.sprvfb;
import java.io.IOException;

public abstract class sprebb {
   public sprva spr_u2031_;

   public abstract sprhgb spr_u2541__u2042_/* $VF was: spr╁⁂ */(sprdce sprdce) throws IOException;

   public sprebb() {
      this.spr_u2031_ = sprudb.spr_u2031_;
   }

   public abstract sprta spr_u2505__u203B_/* $VF was: spr┅※ */(sprije sprije) throws sprfya;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 1;
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public sprja spr_u2532_/* $VF was: spr┲ */(sprcyd sprcyd) throws sprfya {
      return new sprvfb(this, sprcyd);
   }

   public sprja spr_u2511__u203B_/* $VF was: spr┑※ */(sprhgb sprhgb) throws sprfya {
      return new sprrdb(this, sprhgb);
   }

   public static /* synthetic */ sprexa spr_u251A__u203B_(sprebb arg0, sprije arg1, sprhgb arg2) throws sprfya {
        return arg0.spr_u2531__u203B_(arg1, arg2);
    }

   private com.spire.presentation.packages.sprexa spr_u2531__u203B_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprhgb arg1) throws com.spire.presentation.packages.sprfya {
      com.spire.presentation.packages.sprta recoveredValue0 = ((com.spire.presentation.packages.sprebb)(this)).spr_u2505__u203B_((com.spire.presentation.packages.sprije)(arg0));
      com.spire.presentation.packages.sprta recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprta)(recoveredValue0)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(arg1));
      com.spire.presentation.packages.sprexa recoveredValue3 = new com.spire.presentation.packages.sprexa((com.spire.presentation.packages.sprta)(recoveredValue1));
      return (com.spire.presentation.packages.sprexa)(recoveredValue3);
   }
}
