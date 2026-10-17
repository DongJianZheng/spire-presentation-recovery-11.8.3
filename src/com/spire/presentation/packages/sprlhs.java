package com.spire.presentation.packages;

public final class sprlhs {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprqhs spr_u2544__u2546_/* $VF was: spr╄╆ */(sprogs[] asprogs, sprrgs sprrgs, sprgvja sprgvja) {
      sprcjs a = sprdis.spr_u322E__u20DE__u2545_/* $VF was: spr㈮⃞╅ */(asprogs[0], asprogs[1]);
      sprcjs ax = sprdis.spr_u322E__u20DE__u2545_/* $VF was: spr㈮⃞╅ */(asprogs[1], asprogs[2]);
      sprcjs sprcjsxx = sprdis.spr_u322E__u20DE__u2545_/* $VF was: spr㈮⃞╅ */(asprogs[0], asprogs[2]);
      sprqhs sprqhs;
      sprrgs sprrgsx;
      if (a != null && ax != null && sprcjsxx != null) {
         sprfcs sprfcs = null;
         sprfcs[] asprfcs3 = new sprfcs[1];
         boolean flag = true;
         asprfcs3[0] = sprfcs;
         sprfcs[] asprfcs = asprfcs3;
         int i = sprryr.spr_u253D__u2546_/* $VF was: spr┽╆ */(
                  a.spr_u2026__u00A9_/* $VF was: spr…© */(), a.spr_u2512__u00AC_/* $VF was: spr┒¬ */(), ax.spr_u2026__u00A9_/* $VF was: spr…© */(), ax.spr_u2512__u00AC_/* $VF was: spr┒¬ */(), asprfcs
               )
               != 1
            ? 1
            : 0;
         sprfcs = asprfcs[0];
         if (i != 0) {
            sprrgsx = sprrgs;
            sprqhs = spr_u232C__u2547_/* $VF was: spr⌬╇ */(sprrgs, sprgvja);
         } else {
            sprfcs sprfcsx = null;
            sprfcs[] asprfcs4 = new sprfcs[1];
            flag = true;
            asprfcs4[0] = sprfcsx;
            sprfcs[] asprfcs1 = asprfcs4;
            int j = sprryr.spr_u253D__u2546_/* $VF was: spr┽╆ */(
                     ax.spr_u2026__u00A9_/* $VF was: spr…© */(),
                     ax.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
                     sprcjsxx.spr_u2026__u00A9_/* $VF was: spr…© */(),
                     sprcjsxx.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
                     asprfcs1
                  )
                  != 1
               ? 1
               : 0;
            sprfcsx = asprfcs1[0];
            if (j != 0) {
               sprrgsx = sprrgs;
               sprqhs = spr_u232C__u2547_/* $VF was: spr⌬╇ */(sprrgs, sprgvja);
            } else {
               sprfcs sprfcsxx = null;
               sprfcs[] asprfcs5 = new sprfcs[1];
               flag = true;
               asprfcs5[0] = sprfcsxx;
               sprfcs[] asprfcs2 = asprfcs5;
               int k = sprryr.spr_u253D__u2546_/* $VF was: spr┽╆ */(
                        a.spr_u2026__u00A9_/* $VF was: spr…© */(),
                        a.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
                        sprcjsxx.spr_u2026__u00A9_/* $VF was: spr…© */(),
                        sprcjsxx.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
                        asprfcs2
                     )
                     != 1
                  ? 1
                  : 0;
               sprfcsxx = asprfcs2[0];
               if (k != 0) {
                  sprrgsx = sprrgs;
                  sprqhs = spr_u232C__u2547_/* $VF was: spr⌬╇ */(sprrgs, sprgvja);
               } else {
                  if ((sprqhs = spr_u2154__u2546_/* $VF was: spr⅔╆ */(sprfcs, sprfcsx, sprfcsxx)) == null) {
                     return null;
                  }

                  sprrgsx = sprrgs;
               }
            }
         }
      } else {
         sprrgsx = sprrgs;
         sprqhs = spr_u232C__u2547_/* $VF was: spr⌬╇ */(sprrgs, sprgvja);
      }

      double d0 = sprrgsx.spr_u222C__u2546_/* $VF was: spr∬╆ */().spr_u21AE__u2547_/* $VF was: spr↮╇ */(sprqhs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      double d1 = sprrgs.spr_u222C__u2546_/* $VF was: spr∬╆ */().spr_u3027__u2546_/* $VF was: spr〧╆ */(sprqhs.spr_u3181_());
      if (Math.max(Math.abs(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - d0), Math.abs(sprgvja.spr_u3181_() - d1)) > 5.0) {
         sprqhs = spr_u232C__u2547_/* $VF was: spr⌬╇ */(sprrgs, sprgvja);
      }

      return sprqhs;
   }

   private static sprqhs spr_u232C__u2547_(sprrgs backBuffer, sprgvja crossI) {
      sprqhs var10000 = new sprqhs(backBuffer.spr_u222C__u2546_().spr_u2247__u2547_((double)crossI.spr_u2546__uFEFF__u2014_()), backBuffer.spr_u222C__u2546_().spr_u252D__u2546_((double)crossI.spr_u3181_()));
      var10000.spr_u2031_ = false;
      return var10000;
   }

   private static com.spire.presentation.packages.sprqhs spr_u2154__u2546_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprfcs arg2) {
      com.spire.presentation.packages.sprfcs recoveredValue7 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_())))));
      com.spire.presentation.packages.sprfcs recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprfcs recoveredValue16 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_()) - (((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_())))));
      com.spire.presentation.packages.sprfcs recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprfcs recoveredValue25 = new com.spire.presentation.packages.sprfcs((double)((((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_())))));
      com.spire.presentation.packages.sprfcs recoveredValue26 = recoveredValue25;
      double recoveredValue27 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u2546__uFEFF__u2014_();
      double recoveredValue28 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u2546__uFEFF__u2014_();
      double recoveredValue29 = (recoveredValue27 * recoveredValue28);
      double recoveredValue30 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u3181_();
      double recoveredValue31 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u3181_();
      double recoveredValue32 = (recoveredValue30 * recoveredValue31);
      double recoveredValue33 = (recoveredValue29 + recoveredValue32);
      double recoveredValue34 = java.lang.Math.sqrt((double)(recoveredValue33));
      double recoveredValue35 = recoveredValue34;
      double recoveredValue36 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u2546__uFEFF__u2014_();
      double recoveredValue37 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u2546__uFEFF__u2014_();
      double recoveredValue38 = (recoveredValue36 * recoveredValue37);
      double recoveredValue39 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u3181_();
      double recoveredValue40 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u3181_();
      double recoveredValue41 = (recoveredValue39 * recoveredValue40);
      double recoveredValue42 = (recoveredValue38 + recoveredValue41);
      double recoveredValue43 = java.lang.Math.sqrt((double)(recoveredValue42));
      double recoveredValue44 = recoveredValue43;
      double recoveredValue45 = ((com.spire.presentation.packages.sprfcs)(recoveredValue25)).spr_u2546__uFEFF__u2014_();
      double recoveredValue46 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u2546__uFEFF__u2014_();
      double recoveredValue47 = (recoveredValue45 * recoveredValue46);
      double recoveredValue48 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u3181_();
      double recoveredValue49 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u3181_();
      double recoveredValue50 = (recoveredValue48 * recoveredValue49);
      double recoveredValue51 = (recoveredValue47 + recoveredValue50);
      double recoveredValue52 = java.lang.Math.sqrt((double)(recoveredValue51));
      double recoveredValue53 = recoveredValue52;
      int recoveredValue54 = (recoveredValue35 < 1e-07D ? -1 : recoveredValue35 == 1e-07D ? 0 : 1);
      if (!(recoveredValue54 >= 0)) {
         com.spire.presentation.packages.sprqhs recoveredValue58 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_())));
         return (com.spire.presentation.packages.sprqhs)(recoveredValue58);
      }
      int recoveredValue59 = (recoveredValue44 < 1e-07D ? -1 : recoveredValue44 == 1e-07D ? 0 : 1);
      if (!(recoveredValue59 >= 0)) {
         com.spire.presentation.packages.sprqhs recoveredValue63 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_())));
         return (com.spire.presentation.packages.sprqhs)(recoveredValue63);
      }
      int recoveredValue64 = (recoveredValue53 < 1e-07D ? -1 : recoveredValue53 == 1e-07D ? 0 : 1);
      if (!(recoveredValue64 >= 0)) {
         com.spire.presentation.packages.sprqhs recoveredValue68 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_())));
         return (com.spire.presentation.packages.sprqhs)(recoveredValue68);
      }
      double recoveredValue69 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u2546__uFEFF__u2014_();
      double recoveredValue70 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u2546__uFEFF__u2014_();
      double recoveredValue71 = (recoveredValue69 * recoveredValue70);
      double recoveredValue72 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u3181_();
      double recoveredValue73 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u3181_();
      double recoveredValue74 = (recoveredValue72 * recoveredValue73);
      double recoveredValue75 = (recoveredValue71 + recoveredValue74);
      double recoveredValue76 = (recoveredValue35 * recoveredValue53);
      double recoveredValue77 = (recoveredValue75 / recoveredValue76);
      double recoveredValue78 = java.lang.Math.abs((double)(recoveredValue77));
      double recoveredValue79 = recoveredValue78;
      double recoveredValue80 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u2546__uFEFF__u2014_();
      double recoveredValue81 = -(recoveredValue80);
      double recoveredValue82 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u2546__uFEFF__u2014_();
      double recoveredValue83 = (recoveredValue81 * recoveredValue82);
      double recoveredValue84 = ((com.spire.presentation.packages.sprfcs)(recoveredValue8)).spr_u3181_();
      double recoveredValue85 = -(recoveredValue84);
      double recoveredValue86 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u3181_();
      double recoveredValue87 = (recoveredValue85 * recoveredValue86);
      double recoveredValue88 = (recoveredValue83 + recoveredValue87);
      double recoveredValue89 = (recoveredValue35 * recoveredValue44);
      double recoveredValue90 = (recoveredValue88 / recoveredValue89);
      double recoveredValue91 = java.lang.Math.abs((double)(recoveredValue90));
      double recoveredValue92 = recoveredValue91;
      double recoveredValue93 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u2546__uFEFF__u2014_();
      double recoveredValue94 = -(recoveredValue93);
      double recoveredValue95 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u2546__uFEFF__u2014_();
      double recoveredValue96 = -(recoveredValue95);
      double recoveredValue97 = (recoveredValue94 * recoveredValue96);
      double recoveredValue98 = ((com.spire.presentation.packages.sprfcs)(recoveredValue17)).spr_u3181_();
      double recoveredValue99 = -(recoveredValue98);
      double recoveredValue100 = ((com.spire.presentation.packages.sprfcs)(recoveredValue26)).spr_u3181_();
      double recoveredValue101 = -(recoveredValue100);
      double recoveredValue102 = (recoveredValue99 * recoveredValue101);
      double recoveredValue103 = (recoveredValue97 + recoveredValue102);
      double recoveredValue104 = (recoveredValue44 * recoveredValue53);
      double recoveredValue105 = (recoveredValue103 / recoveredValue104);
      double recoveredValue106 = java.lang.Math.abs((double)(recoveredValue105));
      double recoveredValue107 = recoveredValue106;
      int recoveredValue108 = (recoveredValue79 < recoveredValue92 ? -1 : recoveredValue79 == recoveredValue92 ? 0 : 1);
      if (recoveredValue108 >= 0) {
         int recoveredValue109 = (recoveredValue92 < recoveredValue79 ? -1 : recoveredValue92 == recoveredValue79 ? 0 : 1);
         if (recoveredValue109 >= 0) {
            int recoveredValue110 = (recoveredValue107 < recoveredValue79 ? -1 : recoveredValue107 == recoveredValue79 ? 0 : 1);
            if (recoveredValue110 >= 0) {
               return (com.spire.presentation.packages.sprqhs)(null);
            } else {
               int recoveredValue111 = (recoveredValue107 < recoveredValue92 ? -1 : recoveredValue107 == recoveredValue92 ? 0 : 1);
               if (!(recoveredValue111 >= 0)) {
                  com.spire.presentation.packages.sprqhs recoveredValue115 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_())));
                  return (com.spire.presentation.packages.sprqhs)(recoveredValue115);
               }
               return (com.spire.presentation.packages.sprqhs)(null);
            }
         } else {
            int recoveredValue116 = (recoveredValue92 < recoveredValue107 ? -1 : recoveredValue92 == recoveredValue107 ? 0 : 1);
            if (!(recoveredValue116 >= 0)) {
               com.spire.presentation.packages.sprqhs recoveredValue120 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_())));
               return (com.spire.presentation.packages.sprqhs)(recoveredValue120);
            }
            int recoveredValue121 = (recoveredValue107 < recoveredValue79 ? -1 : recoveredValue107 == recoveredValue79 ? 0 : 1);
            if (recoveredValue121 >= 0) {
               return (com.spire.presentation.packages.sprqhs)(null);
            } else {
               int recoveredValue122 = (recoveredValue107 < recoveredValue92 ? -1 : recoveredValue107 == recoveredValue92 ? 0 : 1);
               if (!(recoveredValue122 >= 0)) {
                  com.spire.presentation.packages.sprqhs recoveredValue126 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_())));
                  return (com.spire.presentation.packages.sprqhs)(recoveredValue126);
               }
               return (com.spire.presentation.packages.sprqhs)(null);
            }
         }
      } else {
         int recoveredValue127 = (recoveredValue79 < recoveredValue107 ? -1 : recoveredValue79 == recoveredValue107 ? 0 : 1);
         if (!(recoveredValue127 >= 0)) {
            com.spire.presentation.packages.sprqhs recoveredValue131 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_())));
            return (com.spire.presentation.packages.sprqhs)(recoveredValue131);
         }
         int recoveredValue132 = (recoveredValue92 < recoveredValue79 ? -1 : recoveredValue92 == recoveredValue79 ? 0 : 1);
         if (recoveredValue132 >= 0) {
            int recoveredValue133 = (recoveredValue107 < recoveredValue79 ? -1 : recoveredValue107 == recoveredValue79 ? 0 : 1);
            if (recoveredValue133 >= 0) {
               return (com.spire.presentation.packages.sprqhs)(null);
            } else {
               int recoveredValue134 = (recoveredValue107 < recoveredValue92 ? -1 : recoveredValue107 == recoveredValue92 ? 0 : 1);
               if (!(recoveredValue134 >= 0)) {
                  com.spire.presentation.packages.sprqhs recoveredValue138 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_())));
                  return (com.spire.presentation.packages.sprqhs)(recoveredValue138);
               }
               return (com.spire.presentation.packages.sprqhs)(null);
            }
         } else {
            int recoveredValue139 = (recoveredValue92 < recoveredValue107 ? -1 : recoveredValue92 == recoveredValue107 ? 0 : 1);
            if (!(recoveredValue139 >= 0)) {
               com.spire.presentation.packages.sprqhs recoveredValue143 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_())));
               return (com.spire.presentation.packages.sprqhs)(recoveredValue143);
            }
            int recoveredValue144 = (recoveredValue107 < recoveredValue79 ? -1 : recoveredValue107 == recoveredValue79 ? 0 : 1);
            if (recoveredValue144 >= 0) {
               return (com.spire.presentation.packages.sprqhs)(null);
            } else {
               int recoveredValue145 = (recoveredValue107 < recoveredValue92 ? -1 : recoveredValue107 == recoveredValue92 ? 0 : 1);
               if (!(recoveredValue145 >= 0)) {
                  com.spire.presentation.packages.sprqhs recoveredValue149 = new com.spire.presentation.packages.sprqhs((double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u2546__uFEFF__u2014_())), (double)((((com.spire.presentation.packages.sprfcs)(arg2)).spr_u3181_())));
                  return (com.spire.presentation.packages.sprqhs)(recoveredValue149);
               }
               return (com.spire.presentation.packages.sprqhs)(null);
            }
         }
      }
   }
}
