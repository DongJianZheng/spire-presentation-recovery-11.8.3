package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.util.Hashtable;

public class sprhck extends KeyPairGenerator {
   public SecureRandom spr_u201C_;
   public sprcyk spr_u2018_;
   public sprvzk spr_u2020_ = new sprvzk();
   private static Hashtable spr_u2026_ = new Hashtable();
   public boolean spr_u203C_;
   public int spr_u201D_ = 2048;
   private static Object spr_u2031_ = new Object();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      if (i >= 512 && i <= 4096 && (i >= 1024 || i % 64 == 0) && (i < 1024 || i % 1024 == 0)) {
         DSAParameterSpec dsaparameterspec;
         if ((dsaparameterspec = sprsci.spr_u203B_.spr_u21A1__u2013_/* $VF was: spr↡– */(i)) != null) {
            this.spr_u2018_ = new sprcyk(securerandom, new sprmqk(dsaparameterspec.getP(), dsaparameterspec.getQ(), dsaparameterspec.getG()));
            this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
            this.spr_u203C_ = true;
         } else {
            this.spr_u201D_ = i;
            this.spr_u201C_ = securerandom;
            this.spr_u203C_ = false;
         }
      } else {
         throw new InvalidParameterException(
            sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "UiTxHzRu\u0006pSnR=Dx\u0006{TrK=\u0013,\u0014=\u000b=\u0012-\u001f+\u0006|Hy\u0006|\u0006pSqRtVqC=I{\u0006,\u0016/\u0012=G\u007fIkC=\u0017-\u0014)"
            )
         );
      }
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DSAParameterSpec)) {
         throw new InvalidAlgorithmParameterException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("i:k:t>m>k{v9s>z/95v/9:9\u001fJ\u001aI:k:t>m>k\bi>z"));
      }

      DSAParameterSpec dsaparameterspec = (DSAParameterSpec)algorithmparameterspec;
      this.spr_u2018_ = new sprcyk(securerandom, new sprmqk(dsaparameterspec.getP(), dsaparameterspec.getQ(), dsaparameterspec.getG()));
      this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
      this.spr_u203C_ = true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         Integer integer = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u201D_);
         sprhck sprhck;
         if (spr_u2026_.containsKey(integer)) {
            this.spr_u2018_ = (sprcyk)spr_u2026_.get(integer);
            sprhck = this;
         } else {
            Object object = spr_u2031_;
            synchronized (spr_u2031_) {
               if (spr_u2026_.containsKey(integer)) {
                  this.spr_u2018_ = (sprcyk)spr_u2026_.get(integer);
                  sprhck = (sprhck)object;
               } else {
                  int i = sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(this.spr_u201D_);
                  spruvk spruvkx;
                  if (this.spr_u201D_ == 1024) {
                     spruvkx = new spruvk();
                     if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(
                        sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Ip\bnVtTx\bmUpIyCq\bnC~SoOi_3BnG3`TvN\u0017%\u00100\u0014{Io\u0017-\u0014)DtRn")
                     )) {
                        sprhck = this;
                        spruvkx.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, i, this.spr_u201C_);
                     } else {
                        sprrsk sprrskx = new sprrsk(1024, 160, i, this.spr_u201C_);
                        sprhck = this;
                        spruvkx.spr_u253F__u2447_/* $VF was: spr┿⑇ */(sprrskx);
                     }
                  } else if (this.spr_u201D_ > 1024) {
                     sprrsk sprrsk = new sprrsk(this.spr_u201D_, 256, i, this.spr_u201C_);
                     spruvkx = new spruvk(sprohl.spr_u258F__u2449_/* $VF was: spr▏⑉ */());
                     sprhck = this;
                     spruvkx.spr_u253F__u2447_/* $VF was: spr┿⑇ */(sprrsk);
                  } else {
                     spruvk spruvkx__local92_29 = spruvkx = new spruvk();
                     sprhck = this;
                     spruvkx__local92_29.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, i, this.spr_u201C_);
                  }

                  sprhck.spr_u2018_ = new sprcyk(this.spr_u201C_, spruvkx.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
                  spr_u2026_.put(integer, this.spr_u2018_);
                  sprhck = (sprhck)object;
               }

               // $VF: monitorexit
            }

            sprhck = this;
         }

         sprhck.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u203C_ = true;
      }

      sprsil sprsil;
      sprytk sprytk = (sprytk)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprusk sprusk = (sprusk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprgbk(sprytk), new sprsbk(sprusk));
   }

   public sprhck() {
      super("DSA");
      this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u203C_ = false;
   }
}
