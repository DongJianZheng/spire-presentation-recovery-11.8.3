package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;

public class sprasd {
   private sprzxd spr_u2020_ = new sprzxd(new sprypd());
   private final sprtzd spr_u2026_;
   private SecureRandom spr_u203C_;
   private static final sprba spr_u201D_ = sprsya.spr_u201D_;
   private final int spr_u2031_;

   public sprasd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sproa spr_u2535__u2013_/* $VF was: spr┵– */() throws sprlqd {
      return new spryqd(this, this.spr_u2026_, this.spr_u2031_, this.spr_u203C_);
   }

   public sprasd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_ = new sprzxd(new sprqrd(provider));
      return this;
   }

   public sprasd(sprtzd sprtzd, int i) {
      this.spr_u2026_ = sprtzd;
      this.spr_u2031_ = i;
      int j = spr_u201D_.spr_u251D_/* $VF was: spr┝ */(sprtzd);
      if (sprtzd.equals(sprm.spr_u246B_)) {
         if (i != 168 && i != j) {
            throw new IllegalArgumentException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";;1: '76&u90+\u0006;/7u4: u7;1'+%&<=;\u001d\u001c\u0016u\"4!&71r!=u0 ;960 {"));
         }
      } else if (j > 0 && j != i) {
         throw new IllegalArgumentException(
            sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\u00193\u0018\"\u00055\u0014$W;\u0012)$9\r5W6\u0018\"W5\u00193\u0005)\u0007$\u001e?\u0019\u001f>\u0014W \u0016#\u00045\u0013p\u0003?W2\u00029\u001b4\u0012\"Y"
            )
         );
      }
   }

   public sprasd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_ = new sprzxd(new sprbqd(s));
      return this;
   }

   public sprasd(sprtzd sprtzd) {
      this(sprtzd, spr_u201D_.spr_u251D_/* $VF was: spr┝ */(sprtzd));
   }

   public static sprzxd spr_u251D__u21A1_(sprasd arg0) {
      return arg0.spr_u2020_;
   }
}
