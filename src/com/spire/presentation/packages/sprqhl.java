package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.AlgorithmParameters;
import java.security.SecureRandom;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

public class sprqhl implements sprsf {
   private Mac spr_u2026_;
   private sprddm spr_u203C_;
   private SecretKey spr_u201D_;
   public final com.spire.presentation.packages.sprydl spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprtck(this.spr_u2026_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2026_.doFinal();
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new spreqg(this.spr_u203C_, this.spr_u201D_);
   }

   public sprqhl(sprydl sprydl, sprlem sprlem, int i, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws sprlyl {
      super();
      sprydl sprydlx = sprydl;
      this.spr_u2031_ = sprydl;
      KeyGenerator keygenerator = sprydl.spr_u2578__u246B_/* $VF was: spr╸⑫ */(sprydlx).spr_u2018__u246B_/* $VF was: spr‘⑫ */(sprlem);
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      sprqhl sprqhl;
      if (i < 0) {
         sprqhl = this;
         keygenerator.init(securerandom);
      } else {
         keygenerator.init(i, securerandom);
         sprqhl = this;
      }

      sprqhl.spr_u201D_ = keygenerator.generateKey();
      if (algorithmparameters == null) {
         algorithmparameters = sprydl.spr_u2578__u246B_/* $VF was: spr╸⑫ */(sprydl).spr_u250B__u246B_/* $VF was: spr┋⑫ */(sprlem, this.spr_u201D_, securerandom);
      }

      this.spr_u203C_ = sprydl.spr_u2578__u246B_/* $VF was: spr╸⑫ */(sprydl).spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem, algorithmparameters);
      this.spr_u2026_ = sprydl.spr_u2578__u246B_/* $VF was: spr╸⑫ */(sprydl).spr_u2013__u246B_/* $VF was: spr–⑫ */(this.spr_u201D_, this.spr_u203C_);
   }
}
