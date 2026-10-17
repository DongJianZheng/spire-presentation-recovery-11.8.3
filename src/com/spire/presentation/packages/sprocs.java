package com.spire.presentation.packages;


import com.spire.presentation.packages.sprals;
import com.spire.presentation.packages.spregs;
import com.spire.presentation.packages.sprfcs;
import com.spire.presentation.packages.sprkq;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprqas;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprubs;
import com.spire.presentation.packages.sprues;
import com.spire.presentation.packages.sprvns;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprvwr;
import com.spire.presentation.packages.sprxfca;
public final class sprocs implements sproq<sprqas>, sprtca<sprqas>, sprkq {
   private int spr_u203C_;
   private boolean spr_u201D_;
   private sprvrx<sprqas> spr_u2031_;

   private sprocs(boolean circular) {
      this.spr_u203C_ = -1;
      this.spr_u201D_ = circular;
      this.spr_u2031_ = new sprvrx<>();
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
   }

   public sprqas spr_u2446__u2545_/* $VF was: spr⑆╅ */(sprqas sprqas) {
      int a;
      if ((a = this.spr_u2031_.indexOf(sprqas)) >= 0 && sprqas != null && this.spr_u2031_.size() != 0) {
         if (a < this.spr_u2031_.size() - 1 && this.spr_u2031_.get(a + 1) != null) {
            return this.spr_u2031_.get(a + 1);
         } else {
            return this.spr_u201D_ && a == this.spr_u2031_.size() - 1 && this.spr_u2031_.get(0) != null ? this.spr_u2031_.get(0) : null;
         }
      } else {
         return null;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = -1;
   }

   public sprocs spr_u254B__u2544_/* $VF was: spr╋╄ */(sprues sprues, double d0) {
      if (sprues != null && sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         int i = 0;
         double d1 = 0.0;
         int j = 0;
         sprfcs sprfcs = this.spr_u2031_.get(j).spr_u2578__u2545_/* $VF was: spr╸╅ */();
         sprfcs sprfcsx = this.spr_u2031_.get(j).spr_u2503__uFE34_/* $VF was: spr┃︴ */();
         sprocs sprocs = new sprocs(this.spr_u201D_);

         while (j < this.spr_u2031_.size()) {
            if (this.spr_u2031_.get(j) == null) {
               throw new IllegalStateException(sprxfca.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u000eE\u0006G\u0005V\u0018\u0002\u0002QKL\u001eN\u0007\f"));
            }

            sprvns a;
            if ((a = sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u2534_/* $VF was: spr┴ */(i)).spr_u215D__u2547_/* $VF was: spr⅝╇ */() + a.spr_u2530__u2557_/* $VF was: spr┰╗ */() - d1 < 1.0E-6) {
               d1 = 0.0;
               i = (i + 1) % sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
               a = sprues.spr_u00A9__u2557_/* $VF was: spr©╗ */().spr_u2534_/* $VF was: spr┴ */(i);
            }

            sprubs sprubs = com.spire.presentation.packages.sprubs.spr_u232D__u2544_/* $VF was: spr⌭╄ */(sprfcs, sprfcsx);
            int k = d1 < a.spr_u215D__u2547_/* $VF was: spr⅝╇ */() ? 1 : 0;
            double d2 = k != 0 ? a.spr_u215D__u2547_/* $VF was: spr⅝╇ */() - d1 : a.spr_u2530__u2557_/* $VF was: spr┰╗ */() - (d1 - a.spr_u215D__u2547_/* $VF was: spr⅝╇ */());
            double ax;
            if ((ax = d0 * d2 / 100000.0) < sprubs.spr_u2553__u253E_/* $VF was: spr╓┾ */()) {
               d1 += d2;
               sprfcs sprfcsxx = sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(sprfcs, sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(sprubs.spr_u253D__u203C_/* $VF was: spr┽‼ */(), ax));
               sprfcs sprfcsxxx;
               if (k != 0) {
                  sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(sprfcs, sprfcsxx);
                  sprfcsxxx = sprfcsxx;
               } else {
                  sprocs.spr_u25CF__u2545_/* $VF was: spr●╅ */();
                  sprfcsxxx = sprfcsxx;
               }

               sprfcs = sprfcsxxx;
            } else {
               d1 += sprubs.spr_u2553__u253E_/* $VF was: spr╓┾ */() / d0 * 100000.0;
               if (k != 0) {
                  sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(sprfcs, sprfcsx);
               } else {
                  sprocs.spr_u25CF__u2545_/* $VF was: spr●╅ */();
               }

               if (++j < this.spr_u2031_.size()) {
                  sprfcs = this.spr_u2031_.get(j).spr_u2578__u2545_/* $VF was: spr╸╅ */();
                  sprfcsx = this.spr_u2031_.get(j).spr_u2503__uFE34_/* $VF was: spr┃︴ */();
               }
            }
         }

         return sprocs;
      } else {
         return this;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprocs spr_u252A__u2544_/* $VF was: spr┪╄ */(spregs spregs) {
      switch (sprvwr.spr_u2031_[spregs.ordinal()]) {
         case 1:
         case 2:

            return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
         case 3:
            throw new UnsupportedOperationException();
         default:
            throw new UnsupportedOperationException();
      }
   }

   public sprocs spr_u2539__u2544_/* $VF was: spr┹╄ */(double d0, double d1, double d2) {
      sprocs sprocs = new sprocs(this.spr_u201D_);

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprqas ax;
         if ((ax = this.spr_u2031_.get(a)) == null) {
            sprocs.spr_u25CF__u2545_/* $VF was: spr●╅ */();
         } else {
            sprubs axx = ax.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */().spr_u2502__u2544_/* $VF was: spr│╄ */();
            double axxx = (d1 + (d2 - d1 - 1.0) / 2.0) * d0;
            sprfcs axxxx = sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(axx, axxx));
            sprfcs sprfcsx = sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(ax.spr_u2503__uFE34_/* $VF was: spr┃︴ */(), sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(axx, axxx));
            sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(axxxx, sprfcsx);
         }
      }

      return sprocs;
   }

   @Override
   public boolean hasNext() {
      sprocs sprocs = this;
      this.spr_u203C_++;

      while (sprocs.spr_u203C_ < this.spr_u2031_.size()) {
         if (this.spr_u2031_.get(this.spr_u203C_) != null) {
            return true;
         }

         sprocs = this;
         this.spr_u203C_++;
      }

      return false;
   }

   public sprocs spr_u2587__u2544_/* $VF was: spr▇╄ */(double d0) {
      sprocs sprocs = new sprocs(this.spr_u201D_);

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprqas ax;
         if ((ax = this.spr_u2031_.get(a)) == null) {
            sprocs.spr_u25CF__u2545_/* $VF was: spr●╅ */();
         } else if (ax.spr_u215A__u2506_/* $VF was: spr⅚┆ */() != null) {
            sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), ax.spr_u2503__uFE34_/* $VF was: spr┃︴ */());
         } else {
            double d1 = d0;
            sprqas sprqasx = sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), ax.spr_u2503__uFE34_/* $VF was: spr┃︴ */());

            while (d1 > 0.0) {
               sprubs axx;
               if ((axx = sprqasx.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */()).spr_u2553__u253E_/* $VF was: spr╓┾ */() > d1) {
                  sprqasx.spr_u2583__u2545_/* $VF was: spr▃╅ */(
                     sprubs.spr_u215C__u2543_/* $VF was: spr⅜╃ */(
                        sprqasx.spr_u2503__uFE34_/* $VF was: spr┃︴ */(),
                        sprubs.spr_u2583__u2543_/* $VF was: spr▃╃ */(sprqasx.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */().spr_u253D__u203C_/* $VF was: spr┽‼ */(), d1)
                     )
                  );
                  d1 = 0.0;
               } else if (ax.spr_u2519__u2506_/* $VF was: spr┙┆ */() != null) {
                  d1 -= sprqasx.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */().spr_u2553__u253E_/* $VF was: spr╓┾ */();
                  sprocs.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(sprocs.spr_u2031_.size() - 1);
                  sprqasx = sprocs.spr_u2031_.get(sprocs.spr_u2031_.size() - 1);
               } else {
                  d1 = 0.0;
                  ax.spr_u2583__u2545_/* $VF was: spr▃╅ */(sprubs.spr_u2595__u2543_/* $VF was: spr▕╃ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), axx.spr_u253D__u203C_/* $VF was: spr┽‼ */()));
               }
            }
         }
      }

      return sprocs;
   }

   @Override
   public sprtca<sprqas> iterator() {
      return null;
   }

   public sprocs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprocs sprocs = new sprocs(this.spr_u201D_);

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprqas ax;
         if ((ax = this.spr_u2031_.get(a)) == null) {
            sprocs.spr_u25CF__u2545_/* $VF was: spr●╅ */();
         } else {
            sprocs.spr_u2158__u2544_/* $VF was: spr⅘╄ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), ax.spr_u2503__uFE34_/* $VF was: spr┃︴ */());
         }
      }

      return sprocs;
   }

   public sprqas spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return this.spr_u203C_ >= 0 && this.spr_u203C_ < this.spr_u2031_.size() ? this.spr_u2031_.get(this.spr_u203C_) : null;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public com.spire.presentation.packages.sprocs spr_u2500__u2545_(double arg0, com.spire.presentation.packages.sprals arg1, com.spire.presentation.packages.sprals arg2) {
      com.spire.presentation.packages.sprocs recoveredValue0 = ((com.spire.presentation.packages.sprocs)(this)).spr_u233E__u2544_();
      com.spire.presentation.packages.sprocs recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvrx recoveredValue2 = ((com.spire.presentation.packages.sprocs)(recoveredValue0)).spr_u2031_;
      com.spire.presentation.packages.sprvrx recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).size();
      if (recoveredValue4 == 0) {
         return (com.spire.presentation.packages.sprocs)(recoveredValue1);
      } else {
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(0));
         com.spire.presentation.packages.sprqas recoveredValue6 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprqas recoveredValue7 = ((com.spire.presentation.packages.sprqas)(recoveredValue6)).spr_u2519__u2506_();
         if (!(recoveredValue7 == null)) {
            return (com.spire.presentation.packages.sprocs)(recoveredValue1);
         }
         com.spire.presentation.packages.sprals recoveredValue8 = com.spire.presentation.packages.sprals.spr_u00B6_;
         if (((java.lang.Object)(arg1)) == ((java.lang.Object)(recoveredValue8))) {
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(0));
            com.spire.presentation.packages.sprqas recoveredValue10 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprqas recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprfcs recoveredValue12 = ((com.spire.presentation.packages.sprqas)(recoveredValue10)).spr_u2578__u2545_();
            com.spire.presentation.packages.sprubs recoveredValue13 = ((com.spire.presentation.packages.sprqas)(recoveredValue11)).spr_u322F__u20E0__u2021_();
            com.spire.presentation.packages.sprubs recoveredValue14 = ((com.spire.presentation.packages.sprubs)(recoveredValue13)).spr_u253D__u203C_();
            double recoveredValue15 = (arg0 / 2.0D);
            com.spire.presentation.packages.sprubs recoveredValue16 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue14), (double)(recoveredValue15));
            com.spire.presentation.packages.sprfcs recoveredValue17 = com.spire.presentation.packages.sprubs.spr_u215C__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue12), (com.spire.presentation.packages.sprubs)(recoveredValue16));
            ((com.spire.presentation.packages.sprqas)(recoveredValue11)).spr_u252E__u2544_((com.spire.presentation.packages.sprfcs)(recoveredValue17));
            com.spire.presentation.packages.sprals recoveredValue18 = com.spire.presentation.packages.sprals.spr_u00B6_;
            if (((java.lang.Object)(arg2)) == ((java.lang.Object)(recoveredValue18))) {
               int recoveredValue19 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
               int recoveredValue20 = (recoveredValue19 - 1);
               java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue20));
               com.spire.presentation.packages.sprqas recoveredValue22 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue21));
               com.spire.presentation.packages.sprqas recoveredValue23 = recoveredValue22;
               if (recoveredValue22 == null) {
                  return (com.spire.presentation.packages.sprocs)(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprfcs recoveredValue24 = ((com.spire.presentation.packages.sprqas)(recoveredValue23)).spr_u2503__uFE34_();
                  com.spire.presentation.packages.sprubs recoveredValue25 = ((com.spire.presentation.packages.sprqas)(recoveredValue23)).spr_u322F__u20E0__u2021_();
                  com.spire.presentation.packages.sprubs recoveredValue26 = ((com.spire.presentation.packages.sprubs)(recoveredValue25)).spr_u253D__u203C_();
                  double recoveredValue27 = (arg0 / 2.0D);
                  com.spire.presentation.packages.sprubs recoveredValue28 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue26), (double)(recoveredValue27));
                  com.spire.presentation.packages.sprfcs recoveredValue29 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue24), (com.spire.presentation.packages.sprubs)(recoveredValue28));
                  ((com.spire.presentation.packages.sprqas)(recoveredValue23)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue29));
                  return (com.spire.presentation.packages.sprocs)(recoveredValue1);
               }
            } else {
               com.spire.presentation.packages.sprals recoveredValue30 = com.spire.presentation.packages.sprals.spr_u2018_;
               if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue30))) {
                  return (com.spire.presentation.packages.sprocs)(recoveredValue1);
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
                  int recoveredValue32 = (recoveredValue31 - 1);
                  java.lang.Object recoveredValue33 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue32));
                  com.spire.presentation.packages.sprqas recoveredValue34 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue33));
                  com.spire.presentation.packages.sprqas recoveredValue35 = recoveredValue34;
                  if (recoveredValue34 == null) {
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  } else {
                     com.spire.presentation.packages.sprfcs recoveredValue36 = ((com.spire.presentation.packages.sprqas)(recoveredValue35)).spr_u2503__uFE34_();
                     com.spire.presentation.packages.sprubs recoveredValue37 = ((com.spire.presentation.packages.sprqas)(recoveredValue35)).spr_u322F__u20E0__u2021_();
                     com.spire.presentation.packages.sprubs recoveredValue38 = ((com.spire.presentation.packages.sprubs)(recoveredValue37)).spr_u253D__u203C_();
                     double recoveredValue39 = (arg0 / 2.0D);
                     com.spire.presentation.packages.sprubs recoveredValue40 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue38), (double)(recoveredValue39));
                     com.spire.presentation.packages.sprfcs recoveredValue41 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue36), (com.spire.presentation.packages.sprubs)(recoveredValue40));
                     ((com.spire.presentation.packages.sprqas)(recoveredValue35)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue41));
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprals recoveredValue42 = com.spire.presentation.packages.sprals.spr_u2018_;
            if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue42))) {
               com.spire.presentation.packages.sprals recoveredValue43 = com.spire.presentation.packages.sprals.spr_u00B6_;
               if (((java.lang.Object)(arg2)) == ((java.lang.Object)(recoveredValue43))) {
                  int recoveredValue44 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
                  int recoveredValue45 = (recoveredValue44 - 1);
                  java.lang.Object recoveredValue46 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue45));
                  com.spire.presentation.packages.sprqas recoveredValue47 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue46));
                  com.spire.presentation.packages.sprqas recoveredValue48 = recoveredValue47;
                  if (recoveredValue47 == null) {
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  } else {
                     com.spire.presentation.packages.sprfcs recoveredValue49 = ((com.spire.presentation.packages.sprqas)(recoveredValue48)).spr_u2503__uFE34_();
                     com.spire.presentation.packages.sprubs recoveredValue50 = ((com.spire.presentation.packages.sprqas)(recoveredValue48)).spr_u322F__u20E0__u2021_();
                     com.spire.presentation.packages.sprubs recoveredValue51 = ((com.spire.presentation.packages.sprubs)(recoveredValue50)).spr_u253D__u203C_();
                     double recoveredValue52 = (arg0 / 2.0D);
                     com.spire.presentation.packages.sprubs recoveredValue53 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue51), (double)(recoveredValue52));
                     com.spire.presentation.packages.sprfcs recoveredValue54 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue49), (com.spire.presentation.packages.sprubs)(recoveredValue53));
                     ((com.spire.presentation.packages.sprqas)(recoveredValue48)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue54));
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  }
               } else {
                  com.spire.presentation.packages.sprals recoveredValue55 = com.spire.presentation.packages.sprals.spr_u2018_;
                  if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue55))) {
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  } else {
                     int recoveredValue56 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
                     int recoveredValue57 = (recoveredValue56 - 1);
                     java.lang.Object recoveredValue58 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue57));
                     com.spire.presentation.packages.sprqas recoveredValue59 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue58));
                     com.spire.presentation.packages.sprqas recoveredValue60 = recoveredValue59;
                     if (recoveredValue59 == null) {
                        return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                     } else {
                        com.spire.presentation.packages.sprfcs recoveredValue61 = ((com.spire.presentation.packages.sprqas)(recoveredValue60)).spr_u2503__uFE34_();
                        com.spire.presentation.packages.sprubs recoveredValue62 = ((com.spire.presentation.packages.sprqas)(recoveredValue60)).spr_u322F__u20E0__u2021_();
                        com.spire.presentation.packages.sprubs recoveredValue63 = ((com.spire.presentation.packages.sprubs)(recoveredValue62)).spr_u253D__u203C_();
                        double recoveredValue64 = (arg0 / 2.0D);
                        com.spire.presentation.packages.sprubs recoveredValue65 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue63), (double)(recoveredValue64));
                        com.spire.presentation.packages.sprfcs recoveredValue66 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue61), (com.spire.presentation.packages.sprubs)(recoveredValue65));
                        ((com.spire.presentation.packages.sprqas)(recoveredValue60)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue66));
                        return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue67 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(0));
               com.spire.presentation.packages.sprqas recoveredValue68 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue67));
               com.spire.presentation.packages.sprqas recoveredValue69 = recoveredValue68;
               com.spire.presentation.packages.sprfcs recoveredValue70 = ((com.spire.presentation.packages.sprqas)(recoveredValue68)).spr_u2578__u2545_();
               com.spire.presentation.packages.sprubs recoveredValue71 = ((com.spire.presentation.packages.sprqas)(recoveredValue69)).spr_u322F__u20E0__u2021_();
               com.spire.presentation.packages.sprubs recoveredValue72 = ((com.spire.presentation.packages.sprubs)(recoveredValue71)).spr_u253D__u203C_();
               double recoveredValue73 = (arg0 / 2.0D);
               com.spire.presentation.packages.sprubs recoveredValue74 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue72), (double)(recoveredValue73));
               com.spire.presentation.packages.sprfcs recoveredValue75 = com.spire.presentation.packages.sprubs.spr_u215C__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue70), (com.spire.presentation.packages.sprubs)(recoveredValue74));
               ((com.spire.presentation.packages.sprqas)(recoveredValue69)).spr_u252E__u2544_((com.spire.presentation.packages.sprfcs)(recoveredValue75));
               com.spire.presentation.packages.sprals recoveredValue76 = com.spire.presentation.packages.sprals.spr_u00B6_;
               if (((java.lang.Object)(arg2)) == ((java.lang.Object)(recoveredValue76))) {
                  int recoveredValue77 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
                  int recoveredValue78 = (recoveredValue77 - 1);
                  java.lang.Object recoveredValue79 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue78));
                  com.spire.presentation.packages.sprqas recoveredValue80 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue79));
                  com.spire.presentation.packages.sprqas recoveredValue81 = recoveredValue80;
                  if (recoveredValue80 == null) {
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  } else {
                     com.spire.presentation.packages.sprfcs recoveredValue82 = ((com.spire.presentation.packages.sprqas)(recoveredValue81)).spr_u2503__uFE34_();
                     com.spire.presentation.packages.sprubs recoveredValue83 = ((com.spire.presentation.packages.sprqas)(recoveredValue81)).spr_u322F__u20E0__u2021_();
                     com.spire.presentation.packages.sprubs recoveredValue84 = ((com.spire.presentation.packages.sprubs)(recoveredValue83)).spr_u253D__u203C_();
                     double recoveredValue85 = (arg0 / 2.0D);
                     com.spire.presentation.packages.sprubs recoveredValue86 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue84), (double)(recoveredValue85));
                     com.spire.presentation.packages.sprfcs recoveredValue87 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue82), (com.spire.presentation.packages.sprubs)(recoveredValue86));
                     ((com.spire.presentation.packages.sprqas)(recoveredValue81)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue87));
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  }
               } else {
                  com.spire.presentation.packages.sprals recoveredValue88 = com.spire.presentation.packages.sprals.spr_u2018_;
                  if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue88))) {
                     return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                  } else {
                     int recoveredValue89 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
                     int recoveredValue90 = (recoveredValue89 - 1);
                     java.lang.Object recoveredValue91 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).get((int)(recoveredValue90));
                     com.spire.presentation.packages.sprqas recoveredValue92 = (com.spire.presentation.packages.sprqas)((java.lang.Object)(recoveredValue91));
                     com.spire.presentation.packages.sprqas recoveredValue93 = recoveredValue92;
                     if (recoveredValue92 == null) {
                        return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                     } else {
                        com.spire.presentation.packages.sprfcs recoveredValue94 = ((com.spire.presentation.packages.sprqas)(recoveredValue93)).spr_u2503__uFE34_();
                        com.spire.presentation.packages.sprubs recoveredValue95 = ((com.spire.presentation.packages.sprqas)(recoveredValue93)).spr_u322F__u20E0__u2021_();
                        com.spire.presentation.packages.sprubs recoveredValue96 = ((com.spire.presentation.packages.sprubs)(recoveredValue95)).spr_u253D__u203C_();
                        double recoveredValue97 = (arg0 / 2.0D);
                        com.spire.presentation.packages.sprubs recoveredValue98 = com.spire.presentation.packages.sprubs.spr_u2583__u2543_((com.spire.presentation.packages.sprubs)(recoveredValue96), (double)(recoveredValue97));
                        com.spire.presentation.packages.sprfcs recoveredValue99 = com.spire.presentation.packages.sprubs.spr_u2595__u2543_((com.spire.presentation.packages.sprfcs)(recoveredValue94), (com.spire.presentation.packages.sprubs)(recoveredValue98));
                        ((com.spire.presentation.packages.sprqas)(recoveredValue93)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(recoveredValue99));
                        return (com.spire.presentation.packages.sprocs)(recoveredValue1);
                     }
                  }
               }
            }
         }
      }
   }


   public sprocs(sprfcs[] asprfcs, boolean i) {
      this((boolean)i);
      int k = 0;

      for (int a = 0; k < asprfcs.length - 1; k = a) {
         sprfcs sprfcs = asprfcs[a];
         int l = a + 1;
         a++;
         this.spr_u2158__u2544_/* $VF was: spr⅘╄ */(sprfcs, asprfcs[l]);
      }

      if (i) {
         this.spr_u2158__u2544_/* $VF was: spr⅘╄ */(asprfcs[asprfcs.length - 1], asprfcs[0]);
      }
   }

   public sprqas spr_u2557__u2545_/* $VF was: spr╗╅ */(sprqas sprqas) {
      int a;
      if ((a = this.spr_u2031_.indexOf(sprqas)) < 0 || sprqas == null || this.spr_u2031_.size() == 0) {
         return null;
      } else if (a > 0 && this.spr_u2031_.get(a - 1) != null) {
         return this.spr_u2031_.get(a - 1);
      } else {
         return this.spr_u201D_ && a == 0 && this.spr_u2031_.get(this.spr_u2031_.size() - 1) != null ? this.spr_u2031_.get(this.spr_u2031_.size() - 1) : null;
      }
   }

   private /* synthetic */ sprqas spr_u2158__u2544_(sprfcs begin, sprfcs end) {
        sprqas a;
        sprqas sprqas2 = a = new sprqas(begin, end, this);
        this.spr_u2031_.add(sprqas2);
        return sprqas2;
    }
   @Override
   public sprqas next() {
      return this.spr_u253A__u2536_();
   }

   private /* synthetic */ void spr_u25CF__u2545_() {
        if (this.spr_u2031_.size() > 0) {
            sprocs sprocs2 = this;
            if (sprocs2.spr_u2031_.get(sprocs2.spr_u2031_.size() - 1) == null) {
                return;
            }
        }
        this.spr_u2031_.add(null);
    }
}
