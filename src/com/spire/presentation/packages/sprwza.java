package com.spire.presentation.packages;


import com.spire.presentation.packages.sprba;
import com.spire.presentation.packages.sprbab;
import com.spire.presentation.packages.sprhn;
import com.spire.presentation.packages.spritd;
import com.spire.presentation.packages.sprkvd;
import com.spire.presentation.packages.sprrwd;
import com.spire.presentation.packages.sprsya;
import com.spire.presentation.packages.sprua;
import java.security.Provider;

public class sprwza {
   private sprhn spr_u203C_ = new sprkvd();
   private boolean spr_u201D_ = false;
   private sprba spr_u2031_ = sprsya.spr_u201D_;

   public sprwza spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new spritd(provider);
      return this;
   }

   public sprwza spr_u250C__u203B_/* $VF was: spr┌※ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      return this;
   }

   public sprwza spr_u2586__u2042_/* $VF was: spr▆⁂ */(sprba sprba) {
      this.spr_u2031_ = sprba;
      return this;
   }

   public sprua spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      return new sprbab(this, achar);
   }

   public sprwza spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprrwd(s);
      return this;
   }

   public static sprhn spr_u250D__u203B_(sprwza arg0) {
      return arg0.spr_u203C_;
   }

   public static /* synthetic */ sprba spr_u3028__u2042_(sprwza arg0) {
        return arg0.spr_u2031_;
    }

   public static boolean spr_u2154__u2042_(com.spire.presentation.packages.sprwza arg0) {
      boolean recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
