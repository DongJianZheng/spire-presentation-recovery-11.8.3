package com.spire.presentation.packages;

public class sprwlfa implements sprhba {
   private sprcrfa spr_u201D_ = new sprcrfa();
   private int[] spr_u2031_;

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      if (sprcrfa.equals(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_))) {
         this.spr_u2031_ = aint;
      } else {
         sprcrfa sprcrfax;
         if ((sprcrfax = sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(this.spr_u201D_.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                     .spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                  .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               > 0
            && sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
            sprcrfa sprcrfaxx;
            if (this.spr_u2031_ == null) {
               try {
                  int[] aint1 = new int[(int)(
                     spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 9) * this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  )];
                  boolean flag = true;
                  this.spr_u2031_ = aint1;
               } catch (OutOfMemoryError outofmemoryerror) {
                  throw new sprfifa(
                     sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001d\u00040\u000b1\u0011~\u00042\t1\u0006?\u0011;E-\n~\b?\u000b'E<\u001c*\u0000-K~0-\u0000~)1\u0004:5?\u0017*\f?\t\u000e\f&\u00002\u0016~\f0\u0016*\u0000?\u0001p"
                     )
                  );
               } catch (sprskia sprskia) {
                  throw new sprfifa(
                     sprope.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "6!\u001b.\u001a4U!\u0019,\u001a#\u00144\u0010`\u0006/U-\u0014.\f`\u00179\u0001%\u0006nU\u0015\u0006%U\f\u001a!\u0011\u0010\u00142\u0001)\u0014,%)\r%\u00193U)\u001b3\u0001%\u0014$["
                     )
                  );
               }

               sprcrfaxx = sprcrfa;
            } else {
               sprcrfaxx = sprcrfa;
            }

            if (sprcrfaxx.spr_u2580__u2509_/* $VF was: spr▀┉ */() == this.spr_u201D_.spr_u2580__u2509_/* $VF was: spr▀┉ */()
               && sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */() == this.spr_u201D_.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
               int k1 = 0;
               int l1;
               if ((l1 = (sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() - this.spr_u201D_.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) < 0) {
                  k1 = l1 * -1;
                  l1 = 0;
               }

               System.arraycopy(aint, k1, this.spr_u2031_, l1, sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               return;
            }

            int i = 0;
            int j;
            if ((j = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() - this.spr_u201D_.spr_u250E__u250A_/* $VF was: spr┎┊ */()) < 0) {
               i = (this.spr_u201D_.spr_u250E__u250A_/* $VF was: spr┎┊ */() - sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               j = 0;
            }

            int k;
            if ((k = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() - this.spr_u201D_.spr_u2580__u2509_/* $VF was: spr▀┉ */()) < 0) {
               i += k * -1;
               k = 0;
            }

            int l;
            for (int i2 = l = 0; i2 < sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(); i2 = l) {
               int i1 = i + l * sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               int j2 = j;
               int k2 = this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               j++;
               int j1 = j2 * k2 + k;
               l++;
               System.arraycopy(aint, i1, this.spr_u2031_, j1, sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            }
         }
      }
   }

   public int[] spr_u2023__u2547_/* $VF was: spr‣╇ */() {
      return this.spr_u2031_;
   }

   public sprwlfa(sprcrfa sprcrfa) {
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u201D_);
   }
}
