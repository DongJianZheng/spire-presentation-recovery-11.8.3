package com.spire.presentation.packages;


import com.spire.presentation.packages.sprczj;
import com.spire.presentation.packages.sprfqk;
import com.spire.presentation.packages.sprfsj;
import com.spire.presentation.packages.sprgye;
import com.spire.presentation.packages.sprihp;
import com.spire.presentation.packages.sprjrk;
import com.spire.presentation.packages.sprksb;
import com.spire.presentation.packages.sprpqk;
import com.spire.presentation.packages.sprquk;
import com.spire.presentation.packages.sprrhi;
import com.spire.presentation.packages.sprryk;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprwsk;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprzbk;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;

public class sprfak extends KeyPairGenerator {
   private static Hashtable spr_u201C_ = new Hashtable();
   public boolean spr_u2018_;
   private static Object spr_u2020_ = new Object();
   public sprfqk spr_u2026_ = new sprfqk();
   public sprpqk spr_u203C_;
   public int spr_u201D_ = 2048;
   public SecureRandom spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = securerandom;
      this.spr_u2018_ = false;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2018_) {
         Integer integer = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u201D_);
         sprfak sprfak;
         if (spr_u201C_.containsKey(integer)) {
            this.spr_u203C_ = (sprpqk)spr_u201C_.get(integer);
            sprfak = this;
         } else {
            DHParameterSpec dhparameterspec;
            if ((dhparameterspec = sprsci.spr_u203B_.spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(this.spr_u201D_)) != null) {
               sprfak = this;
               this.spr_u203C_ = this.spr_u25A6__u2440_/* $VF was: spr▦⑀ */(this.spr_u2031_, dhparameterspec);
            } else {
               Object object = spr_u2020_;
               synchronized (spr_u2020_) {
                  if (spr_u201C_.containsKey(integer)) {
                     this.spr_u203C_ = (sprpqk)spr_u201C_.get(integer);
                     sprfak = (sprfak)object;
                  } else {
                     sprjrk sprjrk = new sprjrk();
                     sprfak = (sprfak)object;
                     sprjrk.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(this.spr_u201D_), this.spr_u2031_);
                     this.spr_u203C_ = new sprpqk(this.spr_u2031_, sprjrk.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
                     spr_u201C_.put(integer, this.spr_u203C_);
                  }

                  // $VF: monitorexit
               }

               sprfak = this;
            }
         }

         sprfak.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2018_ = true;
      }

      sprsil sprsil;
      sprryk sprryk = (sprryk)(sprsil = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprquk sprquk = (sprquk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprczj(sprryk), new sprzbk(sprquk));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f9\u000e9\u0011=\b=\u000ex\u0013:\u0016=\u001f,\\6\u0013,\\9\\\u001c4\b\u001d*\u001d5\u0019,\u0019*/(\u0019;")
         );
      }

      DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;

      try {
         this.spr_u203C_ = this.spr_u25A6__u2440_/* $VF was: spr▦⑀ */(securerandom, dhparameterspec);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new InvalidAlgorithmParameterException(illegalargumentexception.getMessage(), illegalargumentexception);
      }

      this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
      this.spr_u2018_ = true;
   }

   public sprfak() {
      super(sprihp.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0006"));
      this.spr_u2018_ = false;
   }

   private /* synthetic */ sprpqk spr_u25A6__u2440_(SecureRandom arg0, DHParameterSpec arg1) {
        if (arg1 instanceof sprrhi) {
            return new sprpqk(arg0, ((sprrhi)arg1).spr_u2121__uFE3B_());
        }
        return new sprpqk(arg0, new sprwsk(arg1.getP(), arg1.getG(), null, arg1.getL()));
    }
}
