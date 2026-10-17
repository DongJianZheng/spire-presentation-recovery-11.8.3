package com.spire.presentation.packages;

public class sprpzq extends sprrhq {
   public sprtpq spr_u257F__u252F_/* $VF was: spr╿┯ */() {
      byte a;
      if ((((a = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) & 255) < 28 || (a & 255) > 29) && ((a & 255) < 32 || (a & 255) > 254)) {
         return a == 30 ? sprtpq.spr_u2020_ : sprtpq.spr_u2031_;
      } else {
         return sprtpq.spr_u2026_;
      }
   }

   public int spr_u25A9__u2500_/* $VF was: spr▩─ */() {
      byte a;
      if ((a = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) == 28) {
         if (this.spr_u201D_ + 2 < this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int i = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int j = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            return (short)(i << 8 | j);
         }
      } else if (a == 29) {
         if (this.spr_u201D_ + 4 < this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int i1 = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int l1 = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int k = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int l = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            return i1 << 24 | l1 << 16 | k << 8 | l;
         }
      } else {
         if ((a & 255) <= 246) {
            return (a & 0xFF) - 139;
         }

         if ((a & 255) <= 250) {
            if (this.spr_u201D_ + 1 < this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               int j1 = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
               return ((a & 0xFF) - 247) * 256 + j1 + 108;
            }
         } else if ((a & 255) <= 254 && this.spr_u201D_ + 1 < this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int k1 = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            return -(((a & 0xFF) - 251) * 256) - k1 - 108;
         }
      }

      return 0;
   }

   public sprpzq(sprqdr sprqdr) {
      super(sprqdr);
   }

   public double spr_u2592__u2530_/* $VF was: spr▒┰ */() {
      int i = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_);
      StringBuilder stringbuilder = new StringBuilder();
      int k = 1;
      int l = 0;

      label61:
      while (true) {
         for (int i1 = l; i1 == 0; i1 = l) {
            int j;
            if (((k != 0 ? (j = (byte)((i & 0xFF) >> 4)) : (j = (byte)(i & 0xFF & 15))) & 0xFF) >= 0 && (j & 0xFF) <= 9) {
               i1 = l;
               stringbuilder.append(j);
            } else {
               switch (j) {
                  case 10:

                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
                        stringbuilder, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */()
                     );
                     i1 = l;
                     break;
                  case 11:
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z"));
                     i1 = l;
                     break;
                  case 12:
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0004"));
                     i1 = l;
                     break;
                  case 14:
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, "-");
                     i1 = l;
                     break;
                  case 15:
                     l = 1;
                  case 13:
                  default:
                     i1 = l;
               }
            }

            if (i1 != 0) {
               return sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(stringbuilder.toString(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
            }

            k = k == 0 ? 1 : 0;
            if (k == 0) {
               continue label61;
            }

            i = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_);
         }

         return sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(stringbuilder.toString(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   public String spr_u2547__u252F_/* $VF was: spr╇┯ */() {
      byte a;
      if (((a = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) & 255) > 31) {
         throw new sprpuq("Unkown object type in program.");
      }

      switch (a) {
         case 6:

            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013s$z\u0007~=j4l");
         case 7:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("w]PLJkT\\]Z");
         case 8:
            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y0r8s(]=j4l");
         case 9:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HU@TPw]PLJkT\\]Z");
         case 10:
            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L%{\u0019H");
         case 11:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("zLMn~");
         case 12:
            if (this.spr_u201D_ + 1 >= this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0017h");
            } else {
               this.spr_u201D_++;
               switch (this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_) & 0xFF) {
                  case 9:

                     return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("kT\\]z[HTL");
                  case 10:
                     return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]=j4L9v7k");
                  case 11:
                     return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("zEML~\\BS");
                  case 12:
                     return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L%z<L?~!W");
                  case 13:
                     return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("zLLUzVHH\u007f");
                  case 14:
                     return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y>m2z\u0013p={");
                  case 15:
                  case 16:
                  default:
                     return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q~^");
                  case 17:
                     return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("eYG_\\YN]nJFMY");
                  case 18:
                     return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)o0q\"v>q\u0017~2k>m");
                  case 19:
                     return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("@V@L@YEjHVMWDkL]M");
               }
            }
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         default:
            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q~^");
         case 19:
            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L$}#l");
         case 20:
            return sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("M]OY\\T]o@\\]Pq");
         case 21:
            return sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("q>r8q0s\u0006v5k9G");
      }
   }
}
