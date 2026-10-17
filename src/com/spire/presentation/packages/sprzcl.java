package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class sprzcl implements sprpw {
   private SecretKey spr_u2020_;
   private Cipher spr_u2026_;
   private sprbqg spr_u201D_;
   private sprddm spr_u2031_;
   public final com.spire.presentation.packages.spricl spr_u203C_;

   @Override
   public byte[] spr_uFE34__u2013_/* $VF was: spr︴– */() {
      return this.spr_u201D_.spr_u2444_/* $VF was: spr⑄ */();
   }

   public sprzcl(spricl spricl, sprlem sprlem, int i, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws sprlyl {
      super();
      spricl spriclx = spricl;
      this.spr_u203C_ = spricl;
      KeyGenerator keygenerator = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spriclx).spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem);
      securerandom = sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom);
      sprzcl sprzcl;
      if (i < 0) {
         sprzcl = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprzcl = this;
      }

      sprzcl.spr_u2026_ = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprlem);
      this.spr_u2020_ = keygenerator.generateKey();
      if (algorithmparameters == null) {
         algorithmparameters = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem, this.spr_u2020_, securerandom);
      }

      try {
         this.spr_u2026_.init(1, this.spr_u2020_, algorithmparameters, securerandom);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4F8K?\u0007.HzN4N.N;K3]?\u00079N*O?U`\u0007"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }

      if (algorithmparameters == null) {
         algorithmparameters = this.spr_u2026_.getParameters();
      }

      this.spr_u2031_ = spricl.spr_u3180__u246B_/* $VF was: sprㆀ⑫ */(spricl).spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem, algorithmparameters);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      sprrrm sprrrm = com.spire.presentation.packages.sprrrm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */());
      this.spr_u201D_ = new sprbqg(outputstream, sprrrm.spr_u2159__u222B_/* $VF was: spr⅙∫ */());
      return new sprgek(this.spr_u201D_, this.spr_u2026_);
   }

   @Override
   public OutputStream spr_u21C7__u2013_/* $VF was: spr⇇– */() {
      return spricl.spr_u2587__uFE3B_/* $VF was: spr▇︻ */() ? new sprinl(this.spr_u2026_) : null;
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new spreqg(this.spr_u2031_, this.spr_u2020_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }
}
