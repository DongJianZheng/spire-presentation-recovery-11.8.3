package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdza;
import com.spire.presentation.packages.sprhn;
import com.spire.presentation.packages.spritd;
import com.spire.presentation.packages.sprkvd;
import com.spire.presentation.packages.sprna;
import com.spire.presentation.packages.sprrwd;
import com.spire.presentation.packages.sprtkfa;
import java.security.Provider;
import java.security.SecureRandom;

public class sprldb {
   private sprhn spr_u203C_ = new sprkvd();
   private SecureRandom spr_u201D_;
   private final String spr_u2031_;

   public sprldb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new spritd(provider);
      return this;
   }

   public sprldb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprrwd(s);
      return this;
   }

   public sprldb(String s) {
      this.spr_u2031_ = s;
   }

   public sprna spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      int i = this.spr_u2031_.startsWith(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3A!)")) ? 16 : 8;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.nextBytes(abyte);
      return new sprdza(this, abyte, achar);
   }

   public sprldb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public static /* synthetic */ String spr_u2528__u2042_(sprldb arg0) {
        return arg0.spr_u2031_;
    }

   public static com.spire.presentation.packages.sprhn spr_u257C__u2042_(com.spire.presentation.packages.sprldb arg0) {
      com.spire.presentation.packages.sprhn recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
