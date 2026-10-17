package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprejk;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlgg;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprmh;
import com.spire.presentation.packages.sprmol;
import com.spire.presentation.packages.sprmqfa;
import com.spire.presentation.packages.sprni;
import com.spire.presentation.packages.sprwol;
import com.spire.presentation.packages.sprwvl;
import com.spire.presentation.packages.sprxgf;
import java.security.SecureRandom;

public class sprqtl {
   private static final sprni spr_u2020_ = sprlgg.spr_u201D_;
   private final sprlem spr_u2026_;
   private SecureRandom spr_u203C_;
   private final int spr_u201D_;
   private sprmol spr_u2031_ = new sprmol();

   public sprmh spr_u2535__u2013_/* $VF was: spr┵– */() throws sprlyl {
      return this.spr_u2031_.spr_u254B__u244A_/* $VF was: spr╋⑊ */(this.spr_u2026_)
         ? new sprwvl(this, this.spr_u2026_, this.spr_u201D_, this.spr_u203C_)
         : new sprwol(this, this.spr_u2026_, this.spr_u201D_, this.spr_u203C_);
   }

   public sprqtl(sprlem sprlem) {
      this(sprlem, spr_u2020_.spr_u2586__u2013_/* $VF was: spr▆– */(sprlem));
   }

   public sprqtl spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   public sprqtl(sprlem sprlem, int i) {
      this.spr_u2026_ = sprlem;
      int j = spr_u2020_.spr_u2586__u2013_/* $VF was: spr▆– */(sprlem);
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u252F_)) {
         if (i != 168 && i != j) {
            throw new IllegalArgumentException(sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hqbpsmd|u?jzxLhed?gps?dqbmxouvnqNVE?q~rld{!kn?cjhsezs1"));
         }

         this.spr_u201D_ = 168;
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u203C_)) {
         if (i != 56 && i != j) {
            throw new IllegalArgumentException(
               sprmqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0015h\u001fi\u000et\u0019e\b&\u0017c\u0005U\u0015|\u0019&\u001ai\u000e&\u0019h\u001ft\u0005v\bo\u0013h3O8&\fg\u000fu\u0019b\\r\u0013&\u001es\u0015j\u0018c\u000e("
               )
            );
         }

         this.spr_u201D_ = 56;
      } else {
         if (j > 0 && j != i) {
            throw new IllegalArgumentException(sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hqbpsmd|u?jzxLhed?gps?dqbmxouvnqNVE?q~rld{!kn?cjhsezs1"));
         }

         this.spr_u201D_ = i;
      }
   }

   public static /* synthetic */ sprmol spr_u2551__u244A_(sprqtl arg0) {
        return arg0.spr_u2031_;
    }
}
