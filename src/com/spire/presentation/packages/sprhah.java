package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprjas;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprkwg;
import com.spire.presentation.packages.sprmrg;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprth;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvah;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.sprxug;
import java.security.Provider;

public class sprhah {
   private sprvah spr_u203C_;
   private sprth spr_u201D_;
   private sprcyg spr_u2031_ = new sprcyg(new sprrul());

   public sprhah spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprcyg(new sprxil(s));
      this.spr_u203C_ = new sprvah(this.spr_u2031_);
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4;
      int l1 = (3 ^ 5) << 4 ^ 1 << 1;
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

   public sprhah() {
      this.spr_u203C_ = new sprvah(this.spr_u2031_);
      this.spr_u201D_ = null;
   }

   public sprhah(sprth sprth) {
      this.spr_u203C_ = new sprvah(this.spr_u2031_);
      this.spr_u201D_ = sprth;
   }

   public sprhah spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprcyg(new sprkhi(provider));
      this.spr_u203C_ = new sprvah(this.spr_u2031_);
      return this;
   }

   public sprxug spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u201D_ == null) {
         try {
            this.spr_u201D_ = new sprmrg(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */();
         } catch (sprtqg sprtqg) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("gLd@pQ#FbI`PoDwJq\u0005sWlSjAfW#FbKmJw\u0005a@#GvLoQ#RjQk\u0005`PqWfKw\u0005k@oUfW9\u0005"))
                  .append(sprtqg.getMessage())
                  .toString()
            );
         }
      }

      return new sprkwg(this, achar, this.spr_u201D_);
   }

   public static sprvah spr_u2157__u2326_(sprhah arg0) {
      return arg0.spr_u203C_;
   }

   public static /* synthetic */ sprcyg spr_u2539__u2326_(sprhah arg0) {
        return arg0.spr_u2031_;
    }
}
