package com.spire.presentation.packages;

import com.spire.presentation.TriState;
import com.spire.presentation.drawing.FillFormatType;

public class sprsmba implements sprega {
   private int spr_u2019_;
   private String spr_u00B6_ = "";
   private sprixba spr_u201C_;
   private boolean spr_u2018_;
   private sprpzaa spr_u2020_ = sprpzaa.spr_u2018_;
   private boolean spr_u2026_;
   private sprtmba spr_u203C_;
   private sprwjba spr_u201D_;
   private sprwjba spr_u2031_;

   public void spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      if (this.spr_u00AC__u2026_/* $VF was: spr¬… */() != null) {
         this.spr_u2018_ = true;
      }

      if (this.spr_u322F__u20E0__u00B6_/* $VF was: spr㈯⃠¶ */() != sprpzaa.spr_u2018_ && this.spr_u253F__u2026_/* $VF was: spr┿… */()) {
         this.spr_u203C_.spr_u2013__u3020_/* $VF was: spr–〠 */();
         if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_ != null && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_ != null) {
            this.spr_u2508__u2026_/* $VF was: spr┈… */(this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.getText());
            sprsmba sprsmba;
            if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u2021_.equals(Float.NaN)) {
               sprsmba = this;
               this.spr_u2019_ = 270;
            } else {
               sprsmba = this;
               this.spr_u2019_ = Integer.parseInt(this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u2021_.toString());
            }

            if (sprsmba.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_ != null && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.getCount() > 0) {
               label71:
               if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges() == null
                  || this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().getCount() <= 0) {
                  sprsmba = this;
               } else if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getLatinFont() == null) {
                  sprtmba sprtmba = this.spr_u203C_;
                  String s1 = sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0002~\np\u0011{");
                  sprsmba = this;
                  sprtmba.spr_u233A__u2018_/* $VF was: spr⌺‘ */(sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(s1, this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()));
               } else {
                  try {
                     String a = this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getLatinFont().getFontName();
                     this.spr_u203C_
                        .spr_u233A__u2018_/* $VF was: spr⌺‘ */(sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(a, this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()));
                  } catch (Exception exception) {
                     this.spr_u203C_
                        .spr_u233A__u2018_/* $VF was: spr⌺‘ */(
                           sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(
                              sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u001a\b\u0012\u0006\t\r"), this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()
                           )
                        );
                     break label71;
                  }

                  sprsmba = this;
               }

               if (sprsmba.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getFormat() != null) {
                  if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getFormat().isBold() == TriState.NULL
                     || this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getFormat().isBold() == TriState.TRUE) {
                     this.spr_u203C_
                        .spr_u233A__u2018_/* $VF was: spr⌺‘ */(
                           sprhhp.spr_u2518__u2520_/* $VF was: spr┘┠ */(
                              this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u2543__u250E_/* $VF was: spr╃┎ */(),
                              this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u00AC__u2519_/* $VF was: spr¬┙ */(),
                              1
                           )
                        );
                  }

                  if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.spr_u21C6_.get(0).getTextRanges().get(0).getFormat().getFill().getFillType() == FillFormatType.SOLID
                     )
                   {
                     this.spr_u203C_
                        .spr_u257F__u00A7_/* $VF was: spr╿§ */(
                           this.spr_u00AC__u2026_/* $VF was: spr¬… */()
                              .spr_u2031_
                              .spr_u2031_
                              .spr_u21C6_
                              .get(0)
                              .getTextRanges()
                              .get(0)
                              .getFormat()
                              .getFill()
                              .getSolidColor()
                              .spr_u2121__u2539_/* $VF was: spr℡┹ */()
                        );
                  }
               }
            }
         }

         if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_ != null
            && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_.spr_u201D_ != null
            && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_.spr_u201D_.spr_u201C_ != null
            && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_.spr_u201D_.spr_u2019_ != null) {
            this.spr_u203C_
               .spr_uFE3C_
               .spr_u253E__u2122_/* $VF was: spr┾™ */(
                  (int)(this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_.spr_u201D_.spr_u201C_.spr_u203C_ * this.spr_u203C_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */())
               );
            this.spr_u203C_
               .spr_uFE3C_
               .spr_u2122__u00A7_/* $VF was: spr™§ */(
                  (int)(this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2020_.spr_u201D_.spr_u2019_.spr_u203C_ * this.spr_u203C_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
               );
         }

         sprzdba.spr_u2512__u2102_/* $VF was: spr┒ℂ */(
            this.spr_u203C_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
            this.spr_u203C_.spr_uFE3C_,
            this.spr_u2327__u2018_/* $VF was: spr⌧‘ */(),
            this.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
            this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */(),
            this.spr_u203C_.spr_u2592__u00A7_/* $VF was: spr▒§ */(),
            this.spr_u258A__u00A7_/* $VF was: spr▊§ */(),
            this.spr_u2585__u00A7_/* $VF was: spr▅§ */()
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String spr_u2327__u2018_/* $VF was: spr⌧‘ */() {
      if (!"".equals(this.spr_u00B6_)) {
         return this.spr_u00B6_;
      }

      switch (sprjlba.spr_u2031_[this.spr_u2020_.ordinal()]) {
         case 1:

            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("-}\rw");
         case 2:
            return sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u000e\n\u001f\u0016\u001e\n\u001f\u0017");
         case 3:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u000b}\u0016a\u0002|\u0007a");
         case 4:
            return sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\r\u0017\b\u0012\u000b\u0015\u0017");
         case 5:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("!{\u000f~\n}\ra");
         case 6:
            return sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\t\r\u0017\b\u0012\u000b\u0015\u0017");
         default:
            return sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("-}\rw");
      }
   }

   @Override
   public void spr_u258D__u00B6_/* $VF was: spr▍¶ */(int i) {
      this.spr_u2019_ = i;
      this.spr_u2551__u3004_/* $VF was: spr║〄 */(false);
   }

   @Override
   public void spr_u2508__u2026_/* $VF was: spr┈… */(String s) {
      this.spr_u00B6_ = s;
   }

   public boolean spr_u2046__u3004_/* $VF was: spr⁆〄 */() {
      return this.spr_u2026_;
   }

   public sprtmba spr_u2503__u2109_/* $VF was: spr┃℉ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u253F__u2026_/* $VF was: spr┿… */() {
      return this.spr_u2018_;
   }

   public sprlfja spr_u232C__u3004_/* $VF was: spr⌬〄 */(sprphja sprphja) {
      sprlfja sprlfja = new sprlfja(0, 0);
      if (this.spr_u322F__u20E0__u00B6_/* $VF was: spr㈯⃠¶ */() != sprpzaa.spr_u2018_ && this.spr_u253F__u2026_/* $VF was: spr┿… */()) {
         String a = this.spr_u00B6_;
         if (this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_ != null && this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_ != null) {
            a = this.spr_u00AC__u2026_/* $VF was: spr¬… */().spr_u2031_.spr_u2031_.getText();
         }

         sprlfja = sprzdba.spr_u2515__u2102_/* $VF was: spr┕ℂ */(
            this.spr_u203C_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
            a,
            this.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
            this.spr_u203C_.spr_u224B__u2018_/* $VF was: spr≋‘ */(),
            sprphja,
            this.spr_u258A__u00A7_/* $VF was: spr▊§ */(),
            this.spr_u2585__u00A7_/* $VF was: spr▅§ */()
         );
      }

      this.spr_u203C_.spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_/* $VF was: spr◑⌮﻿— */(sprlfja);
      return sprlfja;
   }

   @Override
   public sprgea spr_u2540__u00A7_/* $VF was: spr╀§ */() {
      return this.spr_u203C_;
   }

   public void spr_u2551__u3004_/* $VF was: spr║〄 */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public sprpzaa spr_u322F__u20E0__u00B6_/* $VF was: spr㈯⃠¶ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2533__u2026_/* $VF was: spr┳… */(sprpzaa sprpzaa) {
      this.spr_u2020_ = sprpzaa;
   }

   @Override
   public void spr_u2536__u00A7_/* $VF was: spr┶§ */(sprwjba sprwjba) {
      this.spr_u201D_ = sprwjba;
   }

   @Override
   public sprwjba spr_u2585__u00A7_/* $VF was: spr▅§ */() {
      return this.spr_u2031_;
   }

   public sprsmba(sprlmba sprlmba, Object object, sprgkba sprgkba) {
      this.spr_u2018_ = false;
      this.spr_u203C_ = new sprtmba(sprlmba, object, sprgkba.spr_u2022_, sprgeba.spr_uFE3C_);
      this.spr_u2019_ = 0;
      this.spr_u203C_.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
      this.spr_u201D_ = sprwjba.spr_u2021_;
      this.spr_u2031_ = sprwjba.spr_u2021_;
      this.spr_u2026_ = true;
   }

   @Override
   public void spr_u215A__u00A7_/* $VF was: spr⅚§ */(sprwjba sprwjba) {
      this.spr_u2031_ = sprwjba;
   }

   @Override
   public sprwjba spr_u258A__u00A7_/* $VF was: spr▊§ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A2__u2026_/* $VF was: spr▢… */(sprixba sprixba) {
      this.spr_u201C_ = sprixba;
   }

   @Override
   public void spr_u2550__u2026_/* $VF was: spr═… */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public int spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u2019_;
   }

   @Override
   public sprixba spr_u00AC__u2026_/* $VF was: spr¬… */() {
      return this.spr_u201C_;
   }
}
