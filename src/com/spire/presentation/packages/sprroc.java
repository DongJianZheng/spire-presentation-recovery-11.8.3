package com.spire.presentation.packages;


import com.spire.presentation.packages.sprccb;
import com.spire.presentation.packages.sprcfd;
import com.spire.presentation.packages.spreld;
import com.spire.presentation.packages.sprji;
import com.spire.presentation.packages.sprniy;
import com.spire.presentation.packages.sprnnb;
import com.spire.presentation.packages.sprpcd;
import com.spire.presentation.packages.sprqfc;
import com.spire.presentation.packages.sprrob;
import com.spire.presentation.packages.sprshd;
import com.spire.presentation.packages.sprukd;
import com.spire.presentation.packages.sprvfk;
import com.spire.presentation.packages.sprwnd;
import com.spire.presentation.packages.sprxfc;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprroc extends KeyPairGenerator {
   public sprukd spr_u2018_ = new sprukd();
   public SecureRandom spr_u2020_;
   public spreld spr_u2026_;
   public sprnnb spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_ = 1024;

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof sprnnb)) {
         throw new InvalidAlgorithmParameterException(
            sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u001b?\u001b \u001f9\u001f?Z\"\u0018'\u001f.\u000em\u0014\"\u000em\u001bm=\u0002)\u0019IyK}*,\b,\u0017(\u000e(\b\u001e\n(\u0019"
            )
         );
      }

      this.spr_u252A__u2022_/* $VF was: spr┪• */((sprnnb)algorithmparameterspec, securerandom);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2031_ = i;
      this.spr_u2020_ = securerandom;
   }

   public sprroc() {
      super(sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("aQuJ\u0015*\u0017."));
      this.spr_u2020_ = null;
      this.spr_u201D_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u252A__u2022_/* $VF was: spr┪• */(new sprnnb(sprji.spr_u00AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), new SecureRandom());
      }

      sprwnd sprwnd;
      sprpcd sprpcd = (sprpcd)(sprwnd = this.spr_u2018_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprshd sprshd = (sprshd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprqfc(sprpcd, this.spr_u203C_), new sprxfc(sprshd, this.spr_u203C_));
   }

   private /* synthetic */ void spr_u252A__u2022_(sprnnb arg0, SecureRandom arg1) {
        sprrob sprrob2 = arg0.spr_u2506__uFEFF__u2014_();
        sprroc sprroc2 = this;
        this.spr_u2026_ = new spreld(arg1, new sprcfd(sprrob2.spr_u2523__u2046_(), sprrob2.spr_u322C__u20DD_(), sprrob2.spr_u2026__u00A9_()));
        this.spr_u2018_.spr_u250D_((sprccb)this.spr_u2026_);
        sprroc2.spr_u201D_ = true;
        sprroc2.spr_u203C_ = arg0;
    }
}
