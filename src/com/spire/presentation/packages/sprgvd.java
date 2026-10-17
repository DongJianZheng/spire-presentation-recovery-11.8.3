package com.spire.presentation.packages;

import java.io.IOException;

public class sprgvd implements sprmn {
   private sprol spr_u2026_;
   private sprije spr_u203C_;
   private sprdce spr_u201D_;
   private spruhe spr_u2031_;

   public sprgvd(sprol sprol) {
      this.spr_u2026_ = sprol;
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      sprgvd sprgvd = new sprgvd(this.spr_u2026_);
      sprgvd.spr_u203C_ = this.spr_u203C_;
      sprgvd.spr_u2031_ = this.spr_u2031_;
      sprgvd.spr_u201D_ = this.spr_u201D_;
      return sprgvd;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprgvd sprgvdx;
      sprgvd sprgvdx__local27_14 = sprgvdx = (sprgvd)sprrj;
      this.spr_u2026_ = sprgvdx__local27_14.spr_u2026_;
      this.spr_u203C_ = sprgvdx__local27_14.spr_u203C_;
      this.spr_u2031_ = sprgvdx__local27_14.spr_u2031_;
      this.spr_u201D_ = sprgvdx__local27_14.spr_u201D_;
   }

   @Override
   public void spr_u322F__u20E0_/* $VF was: spr㈯⃠ */(sprcud sprcud, sprcyd sprcyd) throws sprrrd {
      if (this.spr_u2031_ != null && !this.spr_u2031_.equals(sprcyd.spr_u2022_/* $VF was: spr• */())) {
         throw new sprrrd(sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("~*O;T)T,\\;XoT<N:XoY X<\u001d!R;\u001d\"\\;^'\u001d?\\=X!I"));
      }

      if (this.spr_u201D_ != null) {
         try {
            sprdce sprdce;
            sprcyd sprcydx;
            if (this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().equals(this.spr_u203C_)) {
               sprdce = this.spr_u201D_;
               sprcydx = sprcyd;
            } else {
               sprdce = new sprdce(this.spr_u203C_, this.spr_u201D_.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
               sprcydx = sprcyd;
            }

            if (!sprcydx.spr_u2557__u2042_/* $VF was: spr╗⁂ */(this.spr_u2026_.spr_u2018__uFEFF__u2014_/* $VF was: spr‘﻿— */(sprdce))) {
               throw new sprrrd(sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016['J<X<]4J0\u001e&W2P4J L0\u001e;Q!\u001e3Q'\u001e%K7R<]uU0GuW;\u001e%_'[;J"));
            }
         } catch (sprfya sprfya) {
            throw new sprrrd(
               new StringBuilder()
                  .insert(0, sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("h!\\-Q*\u001d;Ro^=X.I*\u001d9X=T)T*Ou\u001d"))
                  .append(sprfya.getMessage())
                  .toString(),
               sprfya
            );
         } catch (sprexd sprexd) {
            throw new sprrrd(
               new StringBuilder()
                  .insert(0, sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000P4\\9[uJ:\u001e#_9W1_![uM<Y;_!K'[o\u001e"))
                  .append(sprexd.getMessage())
                  .toString(),
               sprexd
            );
         } catch (IOException ioexception) {
            throw new sprrrd(
               new StringBuilder()
                  .insert(0, sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aS._#XoI \u001d-H&Q+\u001d?H-Q&^oV*Du\u001d"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }

      this.spr_u2031_ = sprcyd.spr_u2019__u203B_/* $VF was: spr’※ */();
      this.spr_u201D_ = sprcyd.spr_u2503__u203B_/* $VF was: spr┃※ */();
      if (this.spr_u203C_ != null) {
         if (!this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().equals(this.spr_u203C_.spr_u250F_/* $VF was: spr┏ */())) {
            this.spr_u203C_ = this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */();
            return;
         }

         if (!this.spr_u2587__u21A0_/* $VF was: spr▇↠ */(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
            this.spr_u203C_ = this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */();
            return;
         }
      } else {
         this.spr_u203C_ = this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */();
      }
   }

   private boolean spr_u2587__u21A0_(com.spire.presentation.packages.spra arg0) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcre);
         if ((recoveredValue0 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
