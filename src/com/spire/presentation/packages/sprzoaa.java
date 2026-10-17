package com.spire.presentation.packages;

public class sprzoaa {
   private spralq spr_u201D_ = new spralq();
   private spralq spr_u2031_ = new spralq();

   public sprzoaa(sprhyaa sprhyaa) {
      sprksaa a;
      byte[] ax;
      if ((a = sprhyaa.spr_u2550__u25A4_/* $VF was: spr═▤ */()) != null
         && a.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
         && a.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u215D__u2589_/* $VF was: spr⅝▉ */() != null
         && (ax = a.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u215D__u2589_/* $VF was: spr⅝▉ */().spr_u250D__u2587_/* $VF was: spr┍▇ */()) != null
         && ax.length >= 12) {
         int axx = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(ax, 2);
         int j = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(ax, 4);
         if (axx <= 64 && j <= 64 && (axx + j) * 44 + 12 == ax.length) {
            int k = 12;
            int l = axx;

            int axxx;
            for (int l1 = axxx = 0; l1 < 2; l1 = axxx) {
               for (l1 = l; l1 > 0; l1 = --l) {
                  int axxxx = sprtxaa.spr_u2536__u25A4_/* $VF was: spr┶▤ */(ax, k);
                  l1 = axxxx & 1;
                  k += 2;
                  if (l1 == 0) {
                     k += 42;
                  } else {
                     sprmqja sprmqja;
                     int axxxxx = ax[k + 1];
                     int axxxxxx = ax[k + 3];
                     int j2 = k + 5;
                     k += 6;
                     int axxxxxxx = ax[j2];
                     long j1 = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(ax, k);
                     sprmqja = null;
                     k += 4;
                     label45:
                     if ((j1 & 65535L) < 8L) {
                        try {
                           sprmqja = sprhyaa.spr_u00B6_.spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */((int)(j1 & 65535L));
                        } catch (sprftaa sprftaa) {
                           sprftaa.printStackTrace();
                           break label45;
                        }

                     } else {
                        sprmqja = sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(axxxxx, axxxxxx, axxxxxxx);
                     }

                     axxxxx = ax[k + 1];
                     axxxxxx = ax[k + 3];
                     int i2 = k + 5;
                     k += 6;
                     axxxxxxx = ax[i2];
                     k += 4;
                     k += 22;
                     sprmqja sprmqjax = sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(axxxxx, axxxxxx, axxxxxxx);
                     if (axxx == 0) {
                        this.spr_u201D_.put(sprmqjax, sprmqja);
                     } else {
                        this.spr_u2031_.put(sprmqjax, sprmqja);
                     }
                  }
               }

               axxx++;
               l = j;
            }
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3;
      int l1 = (2 ^ 5) << 4 ^ 3;
      int i2 = 5 << 4 ^ 3 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public spralq spr_u2542__u3181_/* $VF was: spr╂ㆁ */() {
      return this.spr_u201D_;
   }

   public spralq spr_u258C__u3181_/* $VF was: spr▌ㆁ */() {
      return this.spr_u2031_;
   }
}
