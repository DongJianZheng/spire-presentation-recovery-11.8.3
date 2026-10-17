package com.spire.presentation.packages;

public class sprspba implements spreja {
   private sprtmba spr_u2019_;
   private sprxlba spr_u00B6_;
   private boolean spr_u201C_;
   public sprwvn spr_u2018_ = new sprwvn();
   public boolean spr_u2020_ = false;
   private sprrdba spr_u2026_;
   public boolean spr_u203C_;
   private boolean spr_u201D_ = true;
   private sprxlba spr_u2031_;

   @Override
   public void spr_u2515__u00B6_/* $VF was: spr┕¶ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public boolean spr_u258B__u2109_/* $VF was: spr▋℉ */() {
      return this.spr_u201D_;
   }

   public int spr_u2530__u3004_/* $VF was: spr┰〄 */() {
      int i = 0;
      float f = 0.0F;
      sprspba sprspba;
      if (this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */() <= 6.0F) {
         f = 0.6F;
         sprspba = this;
      } else {
         f = 0.465F;
         sprspba = this;
      }

      if (sprspba.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null) {
         return (i = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */() * f)) < 3 ? 3 : i;
      } else {
         return 0;
      }
   }

   public sprxlba spr_u201D__u3020_/* $VF was: spr”〠 */() {
      return this.spr_u2031_;
   }

   public sprxlba spr_u2159__u2109_/* $VF was: spr⅙℉ */() {
      return this.spr_u00B6_;
   }

   public float spr_u2589__u2109_/* $VF was: spr▉℉ */() {
      float f = 0.0F;
      if (this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null) {
         if ((f = this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */() * 0.25F) < 2.0F) {
            f = 2.0F;
         }

         return -f;
      } else {
         return 0.0F;
      }
   }

   @Override
   public boolean spr_u2533__u00A7_/* $VF was: spr┳§ */() {
      return this.spr_u201C_;
   }

   public sprphja spr_u2507__u3004_/* $VF was: spr┇〄 */() {
      return new sprphja(this.spr_u322E__u20DE__u3004_/* $VF was: spr㈮⃞〄 */(), this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */());
   }

   @Override
   public sprrdba spr_u258F__u00B6_/* $VF was: spr▏¶ */() {
      return this.spr_u2026_;
   }

   public float spr_u2030__u3020_/* $VF was: spr‰〠 */() {
      float f = 0.0F;
      float f1 = 0.01F;
      sprspba sprspba;
      if (this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */() <= 6.0F) {
         f1 = 0.0F;
         sprspba = this;
      } else {
         f1 += this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */() * 0.02F;
         sprspba = this;
      }

      if (sprspba.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null) {
         if ((f = this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */() * f1) > 10.0F) {
            f = 10.0F;
         }

         return -f;
      } else {
         return 0.0F;
      }
   }

   @Override
   public void spr_u2557__u00A7_/* $VF was: spr╗§ */(sprrdba sprrdba) {
      this.spr_u2026_ = sprrdba;
   }

   public void spr_u2581__u3004_/* $VF was: spr▁〄 */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public sprspba(sprlmba sprlmba, Object object, sprgkba sprgkba) {
      this.spr_u201C_ = true;
      this.spr_u203C_ = false;
      this.spr_u2019_ = new sprtmba(sprlmba, object, sprgkba.spr_u00AE_, sprgeba.spr_u2046_);
      this.spr_u2026_ = sprrdba.spr_u2026_;
      this.spr_u2031_ = new sprxlba(sprlmba);
      this.spr_u00B6_ = new sprxlba(sprlmba);
   }

   public int spr_u322F__u20E0__u3004_/* $VF was: spr㈯⃠〄 */() {
      int i = 0;
      if (this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null) {
         return (i = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */() * 0.2F)) < 4 ? 4 : i;
      } else {
         return 0;
      }
   }

   @Override
   public spraha spr_u322D__u20DF__u00A7_/* $VF was: spr㈭⃟§ */() {
      return this.spr_u2031_;
   }

   public int spr_u3028__u3180_() {
      return this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null ? sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */()) : 0;
   }

   public int spr_u322E__u20DE__u3004_() {
      boolean recoveredValue0 = this.spr_u2583__u3004_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (int)(27);
      } else {
         return (int)(36);
      }
   }

   @Override
   public sprgea spr_u2540__u00A7_/* $VF was: spr╀§ */() {
      return this.spr_u2019_;
   }

   public int spr_u2018__u3004_/* $VF was: spr‘〄 */() {
      int i = 0;
      return this.spr_u2019_.spr_u224B__u2018_/* $VF was: spr≋‘ */() != null ? sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(this.spr_u2019_.spr_u25A6__u2109_/* $VF was: spr▦℉ */() * 0.2F) : 0;
   }

   public sprtmba spr_u2503__u2109_/* $VF was: spr┃℉ */() {
      return this.spr_u2019_;
   }

   private boolean spr_u2583__u3004_() {
      com.spire.presentation.packages.sprxlba recoveredValue0 = ((com.spire.presentation.packages.sprspba)(this)).spr_u2159__u2109_();
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprxuba recoveredValue6 = (com.spire.presentation.packages.sprxuba)(recoveredValue5);
            com.spire.presentation.packages.sprxuba recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprmeba recoveredValue8 = ((com.spire.presentation.packages.sprxuba)(recoveredValue6)).spr_u2583_();
            com.spire.presentation.packages.sprmeba recoveredValue9 = com.spire.presentation.packages.sprmeba.spr_u2020_;
            if (((java.lang.Object)(recoveredValue8)) != ((java.lang.Object)(recoveredValue9))) {
               com.spire.presentation.packages.sprvmba recoveredValue10 = ((com.spire.presentation.packages.sprxuba)(recoveredValue7)).spr_u252B__u3004_();
               com.spire.presentation.packages.sprvmba recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  continue looprecoveredValue3;
               } else {
                  boolean recoveredValue12 = ((com.spire.presentation.packages.sprxuba)(recoveredValue7)).spr_u252D__u00A7_();
                  if ((recoveredValue12 ? 1 : 0) != 0) {
                     continue looprecoveredValue3;
                  } else {
                     com.spire.presentation.packages.sprsnba recoveredValue13 = ((com.spire.presentation.packages.sprvmba)(recoveredValue11)).spr_u251C__u2109_();
                     com.spire.presentation.packages.sprcuba recoveredValue14 = ((com.spire.presentation.packages.sprsnba)(recoveredValue13)).spr_u252A__u3004_();
                     com.spire.presentation.packages.sprebba recoveredValue15 = ((com.spire.presentation.packages.sprcuba)(recoveredValue14)).spr_u252E__u00A7_();
                     com.spire.presentation.packages.sprebba recoveredValue16 = com.spire.presentation.packages.sprebba.spr_u201D_;
                     if (((java.lang.Object)(recoveredValue15)) == ((java.lang.Object)(recoveredValue16))) {
                        continue looprecoveredValue3;
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprqrba recoveredValue17 = ((com.spire.presentation.packages.sprxuba)(recoveredValue7)).spr_u2530__u00A7_();
               com.spire.presentation.packages.sprqrba recoveredValue18 = recoveredValue17;
               if (recoveredValue17 == null) {
                  continue looprecoveredValue3;
               } else {
                  boolean recoveredValue19 = ((com.spire.presentation.packages.sprxuba)(recoveredValue7)).spr_u252D__u00A7_();
                  if ((recoveredValue19 ? 1 : 0) != 0) {
                     continue looprecoveredValue3;
                  } else {
                     boolean recoveredValue20 = ((com.spire.presentation.packages.sprqrba)(recoveredValue18)).spr_u2529__u2103_();
                     if ((recoveredValue20 ? 1 : 0) == 0) {
                        continue looprecoveredValue3;
                     } else {
                        com.spire.presentation.packages.sprsnba recoveredValue21 = ((com.spire.presentation.packages.sprqrba)(recoveredValue18)).spr_u2510__u2103_();
                        com.spire.presentation.packages.sprcuba recoveredValue22 = ((com.spire.presentation.packages.sprsnba)(recoveredValue21)).spr_u252A__u3004_();
                        com.spire.presentation.packages.sprebba recoveredValue23 = ((com.spire.presentation.packages.sprcuba)(recoveredValue22)).spr_u252E__u00A7_();
                        com.spire.presentation.packages.sprebba recoveredValue24 = com.spire.presentation.packages.sprebba.spr_u201D_;
                        if (((java.lang.Object)(recoveredValue23)) == ((java.lang.Object)(recoveredValue24))) {
                           continue looprecoveredValue3;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
