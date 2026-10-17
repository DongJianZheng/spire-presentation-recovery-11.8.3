package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class sprhil implements sprmh {
   private sprddm spr_u203C_;
   private SecretKey spr_u201D_;
   private Cipher spr_u2031_;
   public final com.spire.presentation.packages.spricl spr_u2026_;

   public sprhil(spricl spricl, sprlem sprlem, int i, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws sprlyl {
      super();
      spricl spriclx = spricl;
      this.spr_u2026_ = spricl;
      KeyGenerator keygenerator = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spriclx).spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem);
      securerandom = sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom);
      sprhil sprhil;
      if (i < 0) {
         sprhil = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprhil = this;
      }

      sprhil.spr_u2031_ = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem);
      this.spr_u201D_ = keygenerator.generateKey();
      if (algorithmparameters == null) {
         algorithmparameters = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem, this.spr_u201D_, securerandom);
      }

      try {
         this.spr_u2031_.init(1, this.spr_u201D_, algorithmparameters, securerandom);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprcvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d_pS}T1E~\u0011x_xExP}XkT1RxAyTc\u000b1"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }

      if (algorithmparameters == null) {
         algorithmparameters = this.spr_u2031_.getParameters();
      }

      this.spr_u203C_ = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem, algorithmparameters);
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new spreqg(this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprgek(outputstream, this.spr_u2031_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }
}
