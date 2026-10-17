package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprpwj extends sprnij {
   public int spr_u203C_ = 2048;
   private int spr_u201D_ = 0;
   public SecureRandom spr_u2031_;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u2031_ = securerandom;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprtdm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*~NF\u000fD\u000f[\u000bB\u000bDNQ\u000bX\u000bD\u000fB\u0001DND\u000bG\u001b_\u001cS\u001d\u0016\u000f\u0016*~)S\u0000f\u000fD\u000f[\u000bB\u000bD=F\u000bUNP\u0001DN_\u0000_\u001a_\u000fZ\u0007E\u000fB\u0007Y\u0000"
            )
         );
      }

      DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
      this.spr_u203C_ = dhgenparameterspec.getPrimeSize();
      this.spr_u201D_ = dhgenparameterspec.getExponentSize();
      this.spr_u2031_ = securerandom;
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprjrk sprjrkx;
      sprjrk sprjrkx__local40_14 = sprjrkx = new sprjrk();
      int i = sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(this.spr_u203C_);
      sprjrkx__local40_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u203C_, i, sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(this.spr_u2031_));
      sprwsk sprwsk = sprjrkx__local40_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprieba.spr_u2156__u201C_/* $VF was: spr⅖“ */("v^"));
         algorithmparameters.init(new DHParameterSpec(sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */(), this.spr_u201D_));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
