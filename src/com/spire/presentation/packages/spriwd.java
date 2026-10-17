package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbsa;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.spred;
import com.spire.presentation.packages.sprfa;
import com.spire.presentation.packages.sprkte;
import com.spire.presentation.packages.spron;
import com.spire.presentation.packages.sprrsq;
import com.spire.presentation.packages.sprywa;
import com.spire.presentation.packages.sprzod;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
public class spriwd {
   private sprkte spr_u201D_;
   private spron spr_u2031_;

   public char[] spr_u2502__u21AE_/* $VF was: spr│↮ */(spred spred) throws sprzod {
      return sprywa.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u2519__u21AE_/* $VF was: spr┙↮ */(spred)).toCharArray();
   }

   public spriwd(sprkte sprkte, spron spron) {
      this.spr_u201D_ = sprkte;
      this.spr_u2031_ = spron;
   }

   public spriwd(sprkte sprkte) {
      this.spr_u201D_ = sprkte;
   }

   public sprcyd spr_u2510__u21AE_/* $VF was: spr┐↮ */(spred spred) throws sprzod {
      return new sprcyd(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2519__u21AE_/* $VF was: spr┙↮ */(spred)));
   }

   private /* synthetic */ byte[] spr_u2519__u21AE_(spred arg0) throws sprzod {
        if (this.spr_u201D_.spr_u2030__u222B_() != null) {
            throw new UnsupportedOperationException();
        }
        if (this.spr_u201D_.spr_u25CD__u21C6_() != null) {
            throw new UnsupportedOperationException();
        }
        sprfa sprfa2 = arg0.spr_u222B__uFEFF__u2014_(this.spr_u201D_.spr_u322D__u20DF__u222B_(), this.spr_u201D_.spr_u2524__u222B_(), this.spr_u201D_.spr_u00B6__u222B_().spr_u00A7__u00AC_());
        InputStream inputStream = sprfa2.spr_u2508_((InputStream)new ByteArrayInputStream(this.spr_u201D_.spr_u2153__u222B_().spr_u00A7__u00AC_()));
        try {
            byte[] byArray = sprbsa.spr_u203C__u201D_((InputStream)inputStream);
            if (this.spr_u2031_ == null) return byArray;
            return this.spr_u2031_.spr_u25A7__uFEFF__u2014_(byArray);
        }
        catch (IOException iOException) {
            throw new sprzod(new StringBuilder().insert(0, sprrsq.spr_u2156__u201C_((String)"\u0014u9z8`wd6f$qwp2w%m'`2pwp6`6.w")).append(iOException.getMessage()).toString(), (Throwable)iOException);
        }
    }
}
