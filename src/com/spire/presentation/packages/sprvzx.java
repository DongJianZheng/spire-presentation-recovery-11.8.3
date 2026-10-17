package com.spire.presentation.packages;

public class sprvzx extends sprccy {
   private sprzhy[] spr_u203C_;
   public static final int spr_u201D_ = 4001;
   private sprjdy[] spr_u2031_;

   public void spr_u2449__u2586_() {
      this.spr_u25A6__u2586_();
      this.spr_u2159__u2586_();
      return;
   }

   public sprzhy[] spr_u25A1__u2585_/* $VF was: spr□▅ */() {
      return this.spr_u203C_;
   }

   public void spr_u2153__u2585_/* $VF was: spr⅓▅ */(sprjdy[] asprjdy) {
      this.spr_u2031_ = asprjdy;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      if (this.spr_u203C_ != null && this.spr_u2031_ != null) {
         if (this.spr_u203C_.length >= 1 && this.spr_u2031_.length >= 1) {
            int a;
            for (int k = a = 0; k < this.spr_u203C_.length; k = ++a) {
               if (!this.spr_u203C_[a].spr_u25A8__u2586_/* $VF was: spr▨▆ */().spr_u250A__u2013_/* $VF was: spr┊– */() || (this.spr_u203C_[a].spr_u2523__u2523_/* $VF was: spr┣┣ */() & 65535) != 0) {
                  return false;
               }
            }

            for (int j = a = 0; j < this.spr_u2031_.length; j = ++a) {
               if (!this.spr_u2031_[a].spr_u2122__u2586_/* $VF was: spr™▆ */().spr_u250A__u2013_/* $VF was: spr┊– */()) {
                  return false;
               }
            }

            return true;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int a;
      for (int k = a = 0; k < this.spr_u203C_.length; k = a) {
         this.spr_u203C_[a++].spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }

      for (int j = a = 0; j < this.spr_u2031_.length; j = a) {
         this.spr_u2031_[a++].spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }

   public sprvzx(sprfgy sprfgy) {
      super(sprfgy);
      sprjdy[] asprjdy = new sprjdy[1];
      boolean flag = true;
      boolean flag1 = false;
      asprjdy[0] = new sprjdy();
      this.spr_u2031_ = asprjdy;
      sprzhy[] asprzhy = new sprzhy[1];
      flag = true;
      asprzhy[0] = new sprzhy();
      this.spr_u203C_ = asprzhy;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4001);
   }

   public sprjdy[] spr_u2512__u2586_/* $VF was: spr┒▆ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int l = a = 0; l < this.spr_u203C_.length; l = a) {
         sprzhy sprzhy = this.spr_u203C_[a];
         a++;
         i += sprzhy.spr_u252F__u2013_/* $VF was: spr┯– */();
      }

      for (int k = a = 0; k < this.spr_u2031_.length; k = a) {
         sprjdy sprjdy = this.spr_u2031_[a];
         a++;
         i += sprjdy.spr_u252F__u2013_/* $VF was: spr┯– */();
      }

      return i;
   }

   public void spr_u244A__u2586_/* $VF was: spr⑊▆ */(sprzhy[] asprzhy) {
      this.spr_u203C_ = asprzhy;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      long a = this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();
      long ax = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      int k = this.spr_u257B__u00AE_/* $VF was: spr╻® */().spr_u25A7__u2585_/* $VF was: spr▧▅ */() + 1;
      sprvrx sprvrx = new sprvrx();

      int axx;
      for (int i1 = axx = k; i1 > 0; i1 = axx) {
         sprzhy axxx = new sprzhy();
         axxx.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         axx -= (int)(axxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() & 4294967295L);
         sprvrx.add(axxx);
      }

      if (axx != 0) {
         String s1 = sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000h7u7:,tey-{7iey*o+ne e:>*84");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = axx;
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         throw new Exception(s);
      }

      this.spr_u203C_ = (sprzhy[])sprvrx.toArray();
      sprvrx sprvrxx = new sprvrx();
      axx = k;

      while (axx > 0) {
         sprjdy axxx = new sprjdy();
         axxx.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
         axx -= (int)(axxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() & 4294967295L);
         sprvrxx.add(axxx);
         if (sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - ax == this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() && axx == 1) {
            axx = 0;
         }
      }

      if (axx != 0) {
         String s2 = sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("`6W+WdL*\u0005'M%W7\u0005'J1K0\u0005~\u0005?\u00159\u000b");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = axx;
         throw new Exception(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject1));
      }

      this.spr_u2031_ = (sprjdy[])sprvrxx.toArray();
   }

   private void spr_u2159__u2586_() {
      com.spire.presentation.packages.sprjdy[] recoveredValue0 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprjdy[] recoveredValue1 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
         int recoveredValue2 = recoveredValue1.length;
         if (recoveredValue2 >= 2) {
            com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
            com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprjdy[] recoveredValue6 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
            com.spire.presentation.packages.sprjdy recoveredValue7 = recoveredValue6[0];
            com.spire.presentation.packages.sprjdy recoveredValue8 = recoveredValue7;
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).add((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = 1;
            com.spire.presentation.packages.sprjdy recoveredValue11 = (com.spire.presentation.packages.sprjdy)(recoveredValue8);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            looprecoveredValue14: while (true) {
               com.spire.presentation.packages.sprjdy[] recoveredValue15 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
               int recoveredValue16 = recoveredValue15.length;
               if (recoveredValue13 >= recoveredValue16) {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).size();
                  com.spire.presentation.packages.sprjdy[] recoveredValue18 = new com.spire.presentation.packages.sprjdy[recoveredValue17];
                  com.spire.presentation.packages.sprjdy[] recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = 0;
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(0);
                  looprecoveredValue23: while (true) {
                     int recoveredValue24 = recoveredValue19.length;
                     if (recoveredValue22 >= recoveredValue24) {
                        ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_ = recoveredValue19;
                        return;
                     } else {
                        java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).get((int)(recoveredValue21));
                        com.spire.presentation.packages.sprjdy recoveredValue26 = (com.spire.presentation.packages.sprjdy)(recoveredValue25);
                        int recoveredValue27 = recoveredValue21 + (1);
                        ((java.lang.Object[])(recoveredValue19))[recoveredValue21] = recoveredValue26;
                        int recoveredValue28 = (int)(recoveredValue27);
                        int recoveredValue29 = (int)(recoveredValue27);
                        recoveredValue21 = recoveredValue28;
                        recoveredValue22 = recoveredValue29;
                        continue looprecoveredValue23;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprjdy[] recoveredValue30 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprjdy recoveredValue31 = recoveredValue30[recoveredValue12];
                  boolean recoveredValue32 = ((com.spire.presentation.packages.sprjdy)(recoveredValue31)).spr_u252B__u2586_((com.spire.presentation.packages.sprjdy)(recoveredValue11));
                  if ((recoveredValue32 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprjdy[] recoveredValue33 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprjdy recoveredValue34 = recoveredValue33[recoveredValue12];
                     com.spire.presentation.packages.sprjdy recoveredValue35 = recoveredValue34;
                     boolean recoveredValue36 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).add((java.lang.Object)(recoveredValue35));
                     int recoveredValue37 = recoveredValue12 + (1);
                     com.spire.presentation.packages.sprjdy recoveredValue38 = (com.spire.presentation.packages.sprjdy)(recoveredValue35);
                     int recoveredValue39 = (int)(recoveredValue37);
                     int recoveredValue40 = (int)(recoveredValue37);
                     recoveredValue11 = recoveredValue38;
                     recoveredValue12 = recoveredValue39;
                     recoveredValue13 = recoveredValue40;
                     continue looprecoveredValue14;
                  } else {
                     long recoveredValue41 = ((com.spire.presentation.packages.sprjdy)(recoveredValue11)).spr_u2593__u00AC_();
                     long recoveredValue42 = (recoveredValue41 & 4294967295L);
                     com.spire.presentation.packages.sprjdy[] recoveredValue43 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprjdy recoveredValue44 = recoveredValue43[recoveredValue12];
                     long recoveredValue45 = ((com.spire.presentation.packages.sprjdy)(recoveredValue44)).spr_u2593__u00AC_();
                     long recoveredValue46 = (recoveredValue45 & 4294967295L);
                     long recoveredValue47 = (recoveredValue42 + recoveredValue46);
                     ((com.spire.presentation.packages.sprjdy)(recoveredValue11)).spr_u25A5__u2585_((long)(recoveredValue47));
                     int recoveredValue48 = recoveredValue12 + (1);
                     com.spire.presentation.packages.sprjdy recoveredValue49 = (com.spire.presentation.packages.sprjdy)(recoveredValue11);
                     int recoveredValue50 = (int)(recoveredValue48);
                     int recoveredValue51 = (int)(recoveredValue48);
                     recoveredValue11 = recoveredValue49;
                     recoveredValue12 = recoveredValue50;
                     recoveredValue13 = recoveredValue51;
                     continue looprecoveredValue14;
                  }
               }
            }
         } else {
            return;
         }
      }
   }

   private void spr_u25A6__u2586_() {
      com.spire.presentation.packages.sprzhy[] recoveredValue0 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprzhy[] recoveredValue1 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
         int recoveredValue2 = recoveredValue1.length;
         if (recoveredValue2 >= 2) {
            com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
            com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprzhy[] recoveredValue6 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
            com.spire.presentation.packages.sprzhy recoveredValue7 = recoveredValue6[0];
            com.spire.presentation.packages.sprzhy recoveredValue8 = recoveredValue7;
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).add((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = 1;
            com.spire.presentation.packages.sprzhy recoveredValue11 = (com.spire.presentation.packages.sprzhy)(recoveredValue8);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            looprecoveredValue14: while (true) {
               com.spire.presentation.packages.sprzhy[] recoveredValue15 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
               int recoveredValue16 = recoveredValue15.length;
               if (recoveredValue13 >= recoveredValue16) {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).size();
                  com.spire.presentation.packages.sprzhy[] recoveredValue18 = new com.spire.presentation.packages.sprzhy[recoveredValue17];
                  com.spire.presentation.packages.sprzhy[] recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = 0;
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(0);
                  looprecoveredValue23: while (true) {
                     int recoveredValue24 = recoveredValue19.length;
                     if (recoveredValue22 >= recoveredValue24) {
                        ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_ = recoveredValue19;
                        return;
                     } else {
                        java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).get((int)(recoveredValue21));
                        com.spire.presentation.packages.sprzhy recoveredValue26 = (com.spire.presentation.packages.sprzhy)(recoveredValue25);
                        int recoveredValue27 = recoveredValue21 + (1);
                        ((java.lang.Object[])(recoveredValue19))[recoveredValue21] = recoveredValue26;
                        int recoveredValue28 = (int)(recoveredValue27);
                        int recoveredValue29 = (int)(recoveredValue27);
                        recoveredValue21 = recoveredValue28;
                        recoveredValue22 = recoveredValue29;
                        continue looprecoveredValue23;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzhy[] recoveredValue30 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprzhy recoveredValue31 = recoveredValue30[recoveredValue12];
                  boolean recoveredValue32 = ((com.spire.presentation.packages.sprzhy)(recoveredValue31)).spr_u224C__u2586_((com.spire.presentation.packages.sprzhy)(recoveredValue11));
                  if ((recoveredValue32 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzhy[] recoveredValue33 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzhy recoveredValue34 = recoveredValue33[recoveredValue12];
                     com.spire.presentation.packages.sprzhy recoveredValue35 = recoveredValue34;
                     boolean recoveredValue36 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).add((java.lang.Object)(recoveredValue35));
                     int recoveredValue37 = recoveredValue12 + (1);
                     com.spire.presentation.packages.sprzhy recoveredValue38 = (com.spire.presentation.packages.sprzhy)(recoveredValue35);
                     int recoveredValue39 = (int)(recoveredValue37);
                     int recoveredValue40 = (int)(recoveredValue37);
                     recoveredValue11 = recoveredValue38;
                     recoveredValue12 = recoveredValue39;
                     recoveredValue13 = recoveredValue40;
                     continue looprecoveredValue14;
                  } else {
                     long recoveredValue41 = ((com.spire.presentation.packages.sprzhy)(recoveredValue11)).spr_u2593__u00AC_();
                     long recoveredValue42 = (recoveredValue41 & 4294967295L);
                     com.spire.presentation.packages.sprzhy[] recoveredValue43 = ((com.spire.presentation.packages.sprvzx)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzhy recoveredValue44 = recoveredValue43[recoveredValue12];
                     long recoveredValue45 = ((com.spire.presentation.packages.sprzhy)(recoveredValue44)).spr_u2593__u00AC_();
                     long recoveredValue46 = (recoveredValue45 & 4294967295L);
                     long recoveredValue47 = (recoveredValue42 + recoveredValue46);
                     ((com.spire.presentation.packages.sprzhy)(recoveredValue11)).spr_u25A5__u2585_((long)(recoveredValue47));
                     int recoveredValue48 = recoveredValue12 + (1);
                     com.spire.presentation.packages.sprzhy recoveredValue49 = (com.spire.presentation.packages.sprzhy)(recoveredValue11);
                     int recoveredValue50 = (int)(recoveredValue48);
                     int recoveredValue51 = (int)(recoveredValue48);
                     recoveredValue11 = recoveredValue49;
                     recoveredValue12 = recoveredValue50;
                     recoveredValue13 = recoveredValue51;
                     continue looprecoveredValue14;
                  }
               }
            }
         } else {
            return;
         }
      }
   }
}
