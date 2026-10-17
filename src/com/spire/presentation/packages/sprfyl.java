package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class sprfyl implements sprmh {
   private SecretKey spr_u2026_;
   private sprddm spr_u201D_;
   private Cipher spr_u2031_;
   public final com.spire.presentation.packages.sprdtl spr_u203C_;

   public sprfyl(sprdtl sprdtl, sprlem sprlem, int i, SecureRandom securerandom) throws sprcsl {
      super();
      sprdtl sprdtlx = sprdtl;
      this.spr_u203C_ = sprdtl;
      KeyGenerator keygenerator = sprdtl.spr_u2476__u2476_/* $VF was: spr⑶⑶ */(sprdtlx).spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem);
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      if (i < 0) {
         i = sprdtl.spr_u2587__uFE3B_/* $VF was: spr▇︻ */().spr_u2586__u2013_/* $VF was: spr▆– */(sprlem);
      }

      sprfyl sprfyl;
      if (i < 0) {
         sprfyl = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprfyl = this;
      }

      sprfyl.spr_u2031_ = sprdtl.spr_u2476__u2476_/* $VF was: spr⑶⑶ */(sprdtl).spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem);
      this.spr_u2026_ = keygenerator.generateKey();
      AlgorithmParameters algorithmparameters = sprdtl.spr_u2476__u2476_/* $VF was: spr⑶⑶ */(sprdtl).spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem, this.spr_u2026_, securerandom);

      try {
         this.spr_u2031_.init(1, this.spr_u2026_, algorithmparameters, securerandom);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\b}\u0004p\u0003<\u0012sFu\bu\u0012u\u0007p\u000ff\u0003<\u0005u\u0016t\u0003n\\<"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }

      if (algorithmparameters == null) {
         algorithmparameters = this.spr_u2031_.getParameters();
      }

      this.spr_u201D_ = sprdtl.spr_u2476__u2476_/* $VF was: spr⑶⑶ */(sprdtl).spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem, algorithmparameters);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprgek(outputstream, this.spr_u2031_);
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new spreqg(this.spr_u201D_, this.spr_u2026_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }
}
