package com.spire.presentation.packages;

public class sprffha extends spramha {
   public boolean spr_u2020_;
   public String[] spr_u2026_ = null;
   public sprfpha[] spr_u203C_;
   public String[] spr_u201D_ = null;
   public long[] spr_u2031_ = null;

   public String[] spr_u06E9__u21A0__uFEFF__u2014_/* $VF was: spr۩↠﻿— */() {
      return this.spr_u2026_;
   }

   public String spr_u25D1__u21A1__uFEFF__u2014_/* $VF was: spr◑↡﻿— */(String s, Object object) {
      if (object instanceof String) {
         throw new sprkfja();
      }

      long i = 0L;

      try {
         if (spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(object.getClass()).spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
            i = ((sprjeq)object).spr_u25A7__u2530_/* $VF was: spr▧┰ */();
         } else {
            i = sprpkja.spr_u250B__u2018_/* $VF was: spr┋‘ */(object);
         }
      } catch (sprrpha sprrpha) {
         throw new sprkfja();
      } catch (sprrdia sprrdia) {
         throw new spreica();
      }

      int j;
      for (int k = j = 0; k < this.spr_u2551__u00AC_/* $VF was: spr║¬ */().length; k = ++j) {
         if (this.spr_u2551__u00AC_/* $VF was: spr║¬ */()[j] == i) {
            return this.spr_u2585__u21A1__uFEFF__u2014_/* $VF was: spr▅↡﻿— */()[j];
         }
      }

      if (this.spr_u00A7__u21A0__uFEFF__u2014_/* $VF was: spr§↠﻿— */() && i == 0L) {
         return sprraia.spr_u201D_;
      }

      String s1 = sprraia.spr_u201D_;
      if (this.spr_u00A7__u21A0__uFEFF__u2014_/* $VF was: spr§↠﻿— */()) {
         s1 = sprdvga.spr_u2020__u2022__uFEFF__u2014_/* $VF was: spr†•﻿— */(i, this.spr_u2585__u21A1__uFEFF__u2014_/* $VF was: spr▅↡﻿— */(), this.spr_u2551__u00AC_/* $VF was: spr║¬ */(), s);
      }

      if (s1.length() == 0) {
         sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
         String s2 = sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0000\u001c\u0017\u001a\u0000GN\u0014\u0007\tH\u0013\u0007\u0006\u0007\u0011F\u000bN\u0003\u0007\u0011F\u000bR\u0002\u0007\u0001H\u0015\u0007\u001c\u0016\u001a\t"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = i;
         aobject[1] = s;
         throw new spreica(sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s2, aobject));
      } else {
         return s1;
      }
   }

   public java.lang.String spr_u2156__u21A1__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprffha)(this)).spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprfpha[] recoveredValue1 = ((com.spire.presentation.packages.sprffha)(this)).spr_u203C_;
         com.spire.presentation.packages.sprfpha[] recoveredValue2 = recoveredValue1;
         int recoveredValue3 = recoveredValue1.length;
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            if (recoveredValue7 >= recoveredValue4) {
               return (java.lang.String)(null);
            } else {
               com.spire.presentation.packages.sprfpha recoveredValue9 = recoveredValue2[recoveredValue6];
               com.spire.presentation.packages.sprfpha recoveredValue10 = recoveredValue9;
               java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprfpha)(recoveredValue9)).spr_u2521__u21A0__uFEFF__u2014_();
               boolean recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.String)(arg1));
               if (!((recoveredValue12 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprfpha)(recoveredValue10)).spr_u2026__u21A0__uFEFF__u2014_();
                  return (java.lang.String)(recoveredValue13);
               }
               int recoveredValue14 = recoveredValue6 + (1);
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue14);
               recoveredValue6 = recoveredValue15;
               recoveredValue7 = recoveredValue16;
               continue looprecoveredValue8;
            }
         }
      } else {
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(arg1));
         java.lang.String recoveredValue18 = recoveredValue17;
         int recoveredValue19 = ((java.lang.String)(recoveredValue17)).length();
         if (!(recoveredValue19 != 0)) {
            java.lang.String recoveredValue20 = "0";
            return (java.lang.String)(recoveredValue20);
         }
         com.spire.presentation.packages.sprghha recoveredValue22 = new com.spire.presentation.packages.sprghha();
         com.spire.presentation.packages.sprghha recoveredValue23 = recoveredValue22;
         java.lang.String[] recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u257C__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue18), (char[])(null));
         java.lang.String[] recoveredValue25 = recoveredValue24;
         java.lang.String[] recoveredValue26 = recoveredValue24;
         int recoveredValue27 = recoveredValue26.length;
         int recoveredValue28 = recoveredValue27;
         int recoveredValue29 = 0;
         int recoveredValue30 = (int)(recoveredValue29);
         int recoveredValue31 = (int)(0);
         looprecoveredValue32: while (true) {
            if (recoveredValue31 >= recoveredValue28) {
               java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).toString();
               return (java.lang.String)(recoveredValue33);
            } else {
               java.lang.String recoveredValue34 = recoveredValue26[recoveredValue30];
               java.lang.String recoveredValue35 = recoveredValue34;
               java.lang.String recoveredValue36 = com.spire.presentation.packages.sprraia.spr_u201D_;
               boolean recoveredValue37 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue34), (java.lang.String)(recoveredValue36));
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue38 = null;
                  int recoveredValue39 = 0;
                  java.lang.Object recoveredValue40 = (java.lang.Object)((java.lang.Object)(recoveredValue38));
                  int recoveredValue41 = (int)(recoveredValue39);
                  int recoveredValue42 = (int)(0);
                  looprecoveredValue43: while (true) {
                     java.lang.String[] recoveredValue44 = ((com.spire.presentation.packages.sprffha)(this)).spr_u2585__u21A1__uFEFF__u2014_();
                     int recoveredValue45 = recoveredValue44.length;
                     if (recoveredValue42 >= recoveredValue45) {
                        if (recoveredValue40 == null) {
                           com.spire.presentation.packages.sprvfja recoveredValue47;
                           java.lang.String recoveredValue48;
                           java.lang.String recoveredValue49;
                           java.lang.Object[] recoveredValue50;
                           java.lang.String recoveredValue51;
                           com.spire.presentation.packages.spreica recoveredValue52 = new com.spire.presentation.packages.spreica((switch (0) { default -> {
                              recoveredValue47 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
                              recoveredValue48 = "!]6[!\u0006oU&HiR&G&PgJoB&PgJsC&@iT&]7[(";
                              recoveredValue49 = com.spire.presentation.packages.spruoo.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
                              recoveredValue50 = new java.lang.Object[2];
                              ((java.lang.Object[])(recoveredValue50))[0] = recoveredValue35;
                              ((java.lang.Object[])(recoveredValue50))[1] = arg0;
                              recoveredValue51 = com.spire.presentation.packages.sprraia.spr_u252E__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprcta)(recoveredValue47), (java.lang.String)(recoveredValue49), (java.lang.Object[])(recoveredValue50));
                              yield (java.lang.String)(recoveredValue51);
                           } }));
                           throw recoveredValue52;
                        } else {
                           int recoveredValue53 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u2031__u2013_();
                           if (recoveredValue53 <= 0) {
                              com.spire.presentation.packages.sprghha recoveredValue54 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u253F__u2523_((java.lang.String)((java.lang.String)(recoveredValue40)));
                              int recoveredValue55 = recoveredValue30 + (1);
                              int recoveredValue56 = (int)(recoveredValue55);
                              int recoveredValue57 = (int)(recoveredValue55);
                              recoveredValue30 = recoveredValue56;
                              recoveredValue31 = recoveredValue57;
                              continue looprecoveredValue32;
                           } else {
                              com.spire.presentation.packages.sprghha recoveredValue58 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u257D__u2523_((char)((char)(44)));
                              com.spire.presentation.packages.sprghha recoveredValue59 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u253F__u2523_((java.lang.String)((java.lang.String)(recoveredValue40)));
                              int recoveredValue60 = recoveredValue30 + (1);
                              int recoveredValue61 = (int)(recoveredValue60);
                              int recoveredValue62 = (int)(recoveredValue60);
                              recoveredValue30 = recoveredValue61;
                              recoveredValue31 = recoveredValue62;
                              continue looprecoveredValue32;
                           }
                        }
                     } else {
                        java.lang.String[] recoveredValue63 = ((com.spire.presentation.packages.sprffha)(this)).spr_u2585__u21A1__uFEFF__u2014_();
                        java.lang.String recoveredValue64 = recoveredValue63[recoveredValue41];
                        boolean recoveredValue65 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue35));
                        if ((recoveredValue65 ? 1 : 0) == 0) {
                           int recoveredValue66 = recoveredValue41 + (1);
                           java.lang.Object recoveredValue67 = (java.lang.Object)((java.lang.Object)(recoveredValue40));
                           int recoveredValue68 = (int)(recoveredValue66);
                           int recoveredValue69 = (int)(recoveredValue66);
                           recoveredValue40 = recoveredValue67;
                           recoveredValue41 = recoveredValue68;
                           recoveredValue42 = recoveredValue69;
                           continue looprecoveredValue43;
                        } else {
                           java.lang.String[] recoveredValue70 = ((com.spire.presentation.packages.sprffha)(this)).spr_u06E9__u21A0__uFEFF__u2014_();
                           java.lang.String recoveredValue71 = recoveredValue70[recoveredValue41];
                           java.lang.String recoveredValue72 = recoveredValue71;
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprvfja recoveredValue74;
                              java.lang.String recoveredValue75;
                              java.lang.String recoveredValue76;
                              java.lang.Object[] recoveredValue77;
                              java.lang.String recoveredValue78;
                              com.spire.presentation.packages.spreica recoveredValue79 = new com.spire.presentation.packages.spreica((switch (0) { default -> {
                                 recoveredValue74 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
                                 recoveredValue75 = "!]6[!\u0006oU&HiR&G&PgJoB&PgJsC&@iT&]7[(";
                                 recoveredValue76 = com.spire.presentation.packages.spruoo.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
                                 recoveredValue77 = new java.lang.Object[2];
                                 ((java.lang.Object[])(recoveredValue77))[0] = recoveredValue35;
                                 ((java.lang.Object[])(recoveredValue77))[1] = arg0;
                                 recoveredValue78 = com.spire.presentation.packages.sprraia.spr_u252E__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprcta)(recoveredValue74), (java.lang.String)(recoveredValue76), (java.lang.Object[])(recoveredValue77));
                                 yield (java.lang.String)(recoveredValue78);
                              } }));
                              throw recoveredValue79;
                           } else {
                              int recoveredValue80 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u2031__u2013_();
                              if (recoveredValue80 <= 0) {
                                 com.spire.presentation.packages.sprghha recoveredValue81 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u253F__u2523_((java.lang.String)(recoveredValue72));
                                 int recoveredValue82 = recoveredValue30 + (1);
                                 int recoveredValue83 = (int)(recoveredValue82);
                                 int recoveredValue84 = (int)(recoveredValue82);
                                 recoveredValue30 = recoveredValue83;
                                 recoveredValue31 = recoveredValue84;
                                 continue looprecoveredValue32;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue85 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u257D__u2523_((char)((char)(44)));
                                 com.spire.presentation.packages.sprghha recoveredValue86 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u253F__u2523_((java.lang.String)(recoveredValue72));
                                 int recoveredValue87 = recoveredValue30 + (1);
                                 int recoveredValue88 = (int)(recoveredValue87);
                                 int recoveredValue89 = (int)(recoveredValue87);
                                 recoveredValue30 = recoveredValue88;
                                 recoveredValue31 = recoveredValue89;
                                 continue looprecoveredValue32;
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue90 = recoveredValue30 + (1);
                  int recoveredValue91 = (int)(recoveredValue90);
                  int recoveredValue92 = (int)(recoveredValue90);
                  recoveredValue30 = recoveredValue91;
                  recoveredValue31 = recoveredValue92;
                  continue looprecoveredValue32;
               }
            }
         }
      }
   }

   public boolean spr_u00A7__u21A0__uFEFF__u2014_/* $VF was: spr§↠﻿— */() {
      return this.spr_u2020_;
   }

   public long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   public sprffha(sprfpha[] asprfpha, boolean i) {
      this.spr_u203C_ = asprfpha;
      this.spr_u2020_ = (boolean)i;
      String[] astring = new String[this.spr_u203C_.length];
      boolean flag = true;
      this.spr_u2026_ = astring;
      astring = new String[this.spr_u203C_.length];
      flag = true;
      this.spr_u201D_ = astring;
      long[] along1 = new long[this.spr_u203C_.length];
      flag = true;
      this.spr_u2031_ = along1;

      int j;
      for (int l = j = 0; l < this.spr_u203C_.length; l = j) {
         sprfpha sprfpha = this.spr_u203C_[j];
         this.spr_u2026_[j] = sprfpha.spr_u2026__u21A0__uFEFF__u2014_/* $VF was: spr…↠﻿— */();
         this.spr_u201D_[j] = sprfpha.spr_u2521__u21A0__uFEFF__u2014_/* $VF was: spr┡↠﻿— */();
         long[] along = this.spr_u2031_;
         int k = j;
         long i1 = sprfpha.spr_u2540_/* $VF was: spr╀ */();
         j++;
         along[k] = i1;
      }
   }

   public String[] spr_u2585__u21A1__uFEFF__u2014_/* $VF was: spr▅↡﻿— */() {
      return this.spr_u201D_;
   }

   public sprfpha[] spr_u2527__u21A1__uFEFF__u2014_/* $VF was: spr┧↡﻿— */() {
      return this.spr_u203C_;
   }
}
