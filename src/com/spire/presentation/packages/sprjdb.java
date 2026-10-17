package com.spire.presentation.packages;


import com.spire.presentation.packages.sprca;
import com.spire.presentation.packages.sprhn;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.spritd;
import com.spire.presentation.packages.sprkvd;
import com.spire.presentation.packages.sprrwd;
import com.spire.presentation.packages.sprrza;
import com.spire.presentation.packages.sprya;
import java.security.Provider;

public class sprjdb implements sprya {
   private sprhn spr_u2031_ = new sprkvd();

   public sprjdb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprrwd(s);
      return this;
   }

   @Override
   public sprca spr_u2446_/* $VF was: spr⑆ */(sprije sprije) {
      return new sprrza(this, sprije);
   }

   public sprjdb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new spritd(provider);
      return this;
   }

   public static /* synthetic */ sprhn spr_u2582__u2042_(sprjdb arg0) {
        return arg0.spr_u2031_;
    }
}
