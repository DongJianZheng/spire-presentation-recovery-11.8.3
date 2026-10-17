package com.spire.presentation.packages;


import com.spire.presentation.packages.spradda;
import com.spire.presentation.packages.spraka;
import com.spire.presentation.packages.sprecda;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprmae;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprpbda;
import com.spire.presentation.packages.sprpbe;
import com.spire.presentation.packages.sprqca;
import com.spire.presentation.packages.sprqeda;
import com.spire.presentation.packages.sprtaa;
import com.spire.presentation.packages.sprude;
import com.spire.presentation.packages.spruvca;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.spryfe;
import com.spire.presentation.packages.sprzvca;
import java.io.IOException;
import java.math.BigInteger;

public class sprbbda implements sprqca {
   private sprecda spr_u201C_;
   private spraka spr_u2018_;
   private sprtaa spr_u2020_;
   private sprqeda spr_u2026_;
   private sprzvca spr_u203C_;
   private spraka spr_u201D_ ;
   private BigInteger spr_u2031_;

   @Deprecated
   public sprecda spr_u253E__u2159_/* $VF was: spr┾⅙ */() {
      return this.spr_u201C_;
   }

   public sprecda spr_u257E__u2019_/* $VF was: spr╾’ */() {
      return this.spr_u201C_;
   }

   public sproq spr_u251C__u201C_/* $VF was: spr├“ */() {
      return new sprpbda(this.spr_u201D_);
   }

   public sprzvca spr_u2022_/* $VF was: spr• */() {
      return this.spr_u203C_;
   }

   

   public void spr_u257D__u201C_/* $VF was: spr╽“ */(sprmee sprmee) {
      this.spr_u201D_.spr_u2122__u00AC_/* $VF was: spr™¬ */(sprmee);
   }

   public void spr_u257F__u2158_/* $VF was: spr╿⅘ */(sprzvca sprzvca) {
      this.spr_u203C_ = sprzvca;
   }

   public void spr_u2584__u2158_/* $VF was: spr▄⅘ */(sprecda sprecda) {
      this.spr_u201C_ = sprecda;
   }

   public void spr_u06E9__u2159_/* $VF was: spr۩⅙ */(sprtaa sprtaa) {
      this.spr_u2020_ = sprtaa;
   }

   public void spr_u21A1__u201C_/* $VF was: spr↡“ */(byte[] abyte) {
      try {
         this.spr_u257D__u201C_/* $VF was: spr╽“ */(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   public sprtaa spr_u2582__u201C_/* $VF was: spr▂“ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      sprtaa sprtaa;
      if ((sprtaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprtaa.class)) == null) {
         return false;
      }

      if (this.spr_u2020_ != null && !this.spr_u2020_.equals(sprtaa)) {
         return false;
      }

      if (this.spr_u2031_ != null && !sprtaa.spr_u00AC_/* $VF was: spr¬ */().equals(this.spr_u2031_)) {
         return false;
      }

      if (this.spr_u2026_ != null && !sprtaa.spr_u00AE_/* $VF was: spr® */().equals(this.spr_u2026_)) {
         return false;
      }

      if (this.spr_u203C_ != null && !sprtaa.spr_u2022_/* $VF was: spr• */().equals(this.spr_u203C_)) {
         return false;
      }

      if (this.spr_u201C_ != null && !sprtaa.spr_u2512__u2019_/* $VF was: spr┒’ */(this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return false;
      }

      sprxue sprxue;
      if ((this.spr_u201D_.size() > 0 || this.spr_u2018_.size() > 0) && (sprxue = sprtaa.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u224B_)) != null) {
         sprmae sprmae;
         try {
            sprmae = com.spire.presentation.packages.sprmae.spr_u2531__u201C_/* $VF was: spr┱“ */(spradda.spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprxue));
         } catch (RuntimeException runtimeexception) {
            return false;
         }

         spryfe[] aspryfe = sprmae.spr_u258F__u21AE_/* $VF was: spr▏↮ */();
         if (this.spr_u201D_.size() > 0) {
            boolean flag = false;

            int i;
            for (int l1 = i = 0; l1 < aspryfe.length && !flag; l1 = ++i) {
               sprpbe[] asprpbe = aspryfe[i].spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int j;
               for (int i1 = j = 0; i1 < asprpbe.length; i1 = ++j) {
                  sprmee sprmeex;
                  if ((sprmeex = asprpbe[j].spr_u2536__u21AE_/* $VF was: spr┶↮ */()) != null && this.spr_u201D_.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprmeex)) {
                     flag = true;
                     break;
                  }
               }
            }

            if (!flag) {
               return false;
            }
         }

         if (this.spr_u2018_.size() > 0) {
            boolean flag1 = false;

            int k;
            for (int j1 = k = 0; j1 < aspryfe.length && !flag1; j1 = ++k) {
               sprpbe[] asprpbe1 = aspryfe[k].spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int l;
               for (int k1 = l = 0; k1 < asprpbe1.length; k1 = ++l) {
                  sprmee sprmee;
                  if ((sprmee = asprpbe1[l].spr_u222B__u21AE_/* $VF was: spr∫↮ */()) != null && this.spr_u2018_.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprmee)) {
                     flag1 = true;
                     break;
                  }
               }
            }

            if (!flag1) {
               return false;
            }
         }
      }

      return true;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_;
   }

   public void spr_u2542__u2159_/* $VF was: spr╂⅙ */(sproq sproq) {
      this.spr_u201D_ = this.spr_u252E__u2158_/* $VF was: spr┮⅘ */(sproq);
   }

   public sproq spr_u2247__u201C_/* $VF was: spr≇“ */() {
      return new sprpbda(this.spr_u2018_);
   }

   public void spr_u2523__u201C_/* $VF was: spr┣“ */(sprmee sprmee) {
      this.spr_u2018_.spr_u2122__u00AC_/* $VF was: spr™¬ */(sprmee);
   }

   @Override
   public java.lang.Object spr_u322E__u20DE__u2013_() {
      com.spire.presentation.packages.sprbbda recoveredValue1 = new com.spire.presentation.packages.sprbbda((com.spire.presentation.packages.sprbbda)(this));
      return (java.lang.Object)(recoveredValue1);
   }

   public void spr_u2540__u201C_/* $VF was: spr╀“ */(byte[] abyte) {
      try {
         this.spr_u2523__u201C_/* $VF was: spr┣“ */(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
      } catch (IOException ioexception) {
         throw new sprlcia(ioexception.getMessage());
      }
   }

   public sprqeda spr_u00AE_/* $VF was: spr® */() {
      return this.spr_u2026_;
   }

   public void spr_u2522__u2158_/* $VF was: spr┢⅘ */(sprqeda sprqeda) {
      this.spr_u2026_ = sprqeda;
   }

   public void spr_u253A__u2159_/* $VF was: spr┺⅙ */(sproq sproq) {
      this.spr_u2018_ = this.spr_u252E__u2158_/* $VF was: spr┮⅘ */(sproq);
   }

   @Deprecated
   public void spr_u2594__u2158_/* $VF was: spr▔⅘ */(sprecda sprecda) {
      this.spr_u201C_ = sprecda;
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   private /* synthetic */ spraka spr_u252E__u2158_(sproq arg0) {
        spruvca spruvca2 = new spruvca();
        if (arg0 != null) {
            for (Object e : arg0) {
                if (spresca.spr_u2533__u2157_(e, sprmee.class)) {
                    spruvca2.spr_u2122__u00AC_(e);
                    continue;
                }
                try {
                    spruvca2.spr_u2122__u00AC_((Object)sprmee.spr_u2531__u201C_((Object)sprvva.spr_u25D1__u2019_((byte[])((byte[])e))));
                }
                catch (IOException iOException) {
                    throw new sprlcia(iOException.getMessage());
                }
            }
        }
        return spruvca2;
    }


   public sprbbda() {
      super();
      com.spire.presentation.packages.spruvca recoveredValue1 = new com.spire.presentation.packages.spruvca();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spruvca recoveredValue3 = new com.spire.presentation.packages.spruvca();
      this.spr_u2018_ = recoveredValue3;
      return;
   }

   private sprbbda(com.spire.presentation.packages.sprbbda arg0) {
      super();
      com.spire.presentation.packages.spruvca recoveredValue1 = new com.spire.presentation.packages.spruvca();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.spruvca recoveredValue3 = new com.spire.presentation.packages.spruvca();
      this.spr_u2018_ = recoveredValue3;
      com.spire.presentation.packages.sprtaa recoveredValue4 = ((com.spire.presentation.packages.sprbbda)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue4;
      com.spire.presentation.packages.sprecda recoveredValue5 = ((com.spire.presentation.packages.sprbbda)(arg0)).spr_u201C_;
      this.spr_u201C_ = recoveredValue5;
      com.spire.presentation.packages.sprqeda recoveredValue6 = ((com.spire.presentation.packages.sprbbda)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprzvca recoveredValue7 = ((com.spire.presentation.packages.sprbbda)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue7;
      java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprbbda)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue8;
      com.spire.presentation.packages.spruvca recoveredValue11 = new com.spire.presentation.packages.spruvca((com.spire.presentation.packages.sproq)((((com.spire.presentation.packages.sprbbda)(arg0)).spr_u2018_)));
      this.spr_u2018_ = recoveredValue11;
      com.spire.presentation.packages.spruvca recoveredValue14 = new com.spire.presentation.packages.spruvca((com.spire.presentation.packages.sproq)((((com.spire.presentation.packages.sprbbda)(arg0)).spr_u201D_)));
      this.spr_u201D_ = recoveredValue14;
      return;
   }
}
