package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;

public class spricl {
   private final int spr_u201C_;
   private sprddm spr_u2018_;
   private sprdul spr_u2020_ = new sprdul(new sprjrl());
   private final sprlem spr_u2026_;
   private static final sprni spr_u203C_ = sprlgg.spr_u201D_;
   private AlgorithmParameters spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprmh spr_u2535__u2013_/* $VF was: spr┵– */() throws sprlyl {
      if (this.spr_u201D_ != null) {
         return this.spr_u2020_.spr_u254B__u244A_/* $VF was: spr╋⑊ */(this.spr_u2026_)
            ? new sprzcl(this, this.spr_u2026_, this.spr_u201C_, this.spr_u201D_, this.spr_u2031_)
            : new sprhil(this, this.spr_u2026_, this.spr_u201C_, this.spr_u201D_, this.spr_u2031_);
      }

      sprco sprco;
      spricl spricl;
      if (this.spr_u2018_ != null && (sprco = this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */()) != null && !sprco.equals(sprpen.spr_u2031_)) {
         try {
            this.spr_u201D_ = this.spr_u2020_.spr_u2545__u246B_/* $VF was: spr╅⑫ */(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */());
            this.spr_u201D_.init(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
         } catch (Exception exception) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(0, sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("$x0t=sqb>6!d>u4e\"6!d>`8r4rqw=q>d8b9{\u0018r4x%\u007f7\u007f4dk6"))
                  .append(exception.toString())
                  .toString(),
               exception
            );
         }

         spricl = this;
      } else {
         spricl = this;
      }

      return spricl.spr_u2020_.spr_u254B__u244A_/* $VF was: spr╋⑊ */(this.spr_u2026_)
         ? new sprzcl(this, this.spr_u2026_, this.spr_u201C_, this.spr_u201D_, this.spr_u2031_)
         : new sprhil(this, this.spr_u2026_, this.spr_u201C_, this.spr_u201D_, this.spr_u2031_);
   }

   public spricl(sprlem sprlem) {
      this(sprlem, spr_u203C_.spr_u2586__u2013_/* $VF was: spr▆– */(sprlem));
   }

   public spricl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_ = new sprdul(new sprpfl(s));
      return this;
   }

   public spricl(sprddm sprddm) {
      this(sprddm.spr_u250F_/* $VF was: spr┏ */(), spr_u203C_.spr_u2586__u2013_/* $VF was: spr▆– */(sprddm.spr_u250F_/* $VF was: spr┏ */()));
      this.spr_u2018_ = sprddm;
   }

   public spricl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_ = new sprdul(new sprdhl(provider));
      return this;
   }

   public spricl(sprlem sprlem, int i) {
      this.spr_u2026_ = sprlem;
      int j = spr_u203C_.spr_u2586__u2013_/* $VF was: spr▆– */(sprlem);
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u252F_)) {
         if (i != 168 && i != j) {
            throw new IllegalArgumentException(
               sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")\u0016#\u00172\n%\u001b4X+\u001d9+)\u0002%X&\u00172X%\u0016#\n9\b4\u0011/\u0016\u000f1\u0004X0\u00193\u000b%\u001c`\f/X\"\r)\u0014$\u001d2V"
               )
            );
         }

         this.spr_u201C_ = 168;
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u203C_)) {
         if (i != 56 && i != j) {
            throw new IllegalArgumentException(sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("8x2y#d4u%6:s(E8l467y#64x2d(f%\u007f>x\u001e_\u00156!w\"e4rqb>63c8z5s#8"));
         }

         this.spr_u201C_ = 56;
      } else {
         if (j > 0 && j != i) {
            throw new IllegalArgumentException(
               sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")\u0016#\u00172\n%\u001b4X+\u001d9+)\u0002%X&\u00172X%\u0016#\n9\b4\u0011/\u0016\u000f1\u0004X0\u00193\u000b%\u001c`\f/X\"\r)\u0014$\u001d2V"
               )
            );
         }

         this.spr_u201C_ = i;
      }
   }

   public spricl spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   public spricl spr_u215C__u244A_/* $VF was: spr⅜⑊ */(AlgorithmParameters algorithmparameters) {
      this.spr_u201D_ = algorithmparameters;
      return this;
   }

   public static boolean spr_u2587__uFE3B_() {
      return spr_u232B__u246B_();
   }

   public static sprdul spr_u3180__u246B_(spricl arg0) {
      return arg0.spr_u2020_;
   }

   private static boolean spr_u232B__u246B_() {
      com.spire.presentation.packages.spragl recoveredValue1 = new com.spire.presentation.packages.spragl();
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      java.lang.Boolean recoveredValue3 = (java.lang.Boolean)(recoveredValue2);
      boolean recoveredValue4 = ((java.lang.Boolean)(recoveredValue3)).booleanValue();
      return recoveredValue4;
   }
}
