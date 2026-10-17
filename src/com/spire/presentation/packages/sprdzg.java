package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprfah;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprnql;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprsm;
import com.spire.presentation.packages.sprwrg;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.sprysg;
import java.security.Provider;
import java.security.SecureRandom;

public class sprdzg {
   private sprsm spr_u2020_;
   private sprcyg spr_u2026_ = new sprcyg(new sprrul());
   private SecureRandom spr_u203C_;
   private int spr_u201D_ = 96;
   private int spr_u2031_;

   public sprdzg(int i, sprsm sprsm, int j) {
      this.spr_u2031_ = i;
      this.spr_u2020_ = sprsm;
      if (j >= 0 && j <= 255) {
         this.spr_u201D_ = j;
      } else {
         throw new IllegalArgumentException(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("qtI\u0005m3l2\"0c*w#\")w2q/f#\")dfp'l!gf2fv)\"t7s,"));
      }
   }

   public sprdzg(int i, int j) {
      this(i, new sprwrg(), j);
   }

   public sprdzg(int i, sprsm sprsm) {
      this(i, sprsm, 96);
   }

   public sprysg spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new SecureRandom();
      }

      return new sprfah(this, this.spr_u2031_, this.spr_u2020_, this.spr_u201D_, this.spr_u203C_, achar);
   }

   public sprdzg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprcyg(new sprxil(s));
      return this;
   }

   public sprdzg(int i) {
      this(i, new sprwrg());
   }

   public sprdzg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sprdzg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprcyg(new sprkhi(provider));
      return this;
   }

   public static /* synthetic */ sprcyg spr_u222C__u232B_(sprdzg arg0) {
        return arg0.spr_u2026_;
    }
}
