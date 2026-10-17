package com.spire.presentation.packages;

@sprtea
public class sprtyx {
   private boolean spr_u201C_;
   private sprvrx spr_u2018_;
   private sprwey spr_u2020_;
   private sprfgy spr_u2026_;
   private int spr_u203C_;
   private sprwmx spr_u201D_;
   private short spr_u2031_;

   @sprtea
   public sprvrx spr_u2542__u2584_/* $VF was: spr╂▄ */(long i) {
      int a;
      for (int j1 = a = 0; j1 < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); j1 = ++a) {
         sprfgy ax;
         sprwey axx;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()
            && (axx = ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */()).spr_u252A__u2584_/* $VF was: spr┪▄ */() == i) {
            sprvrx axxx = new sprvrx();
            axxx.add(ax);
            int axxxx;
            int axxxxx;
            if (axx instanceof sprwey && (axxxx = axx.spr_uFEFF__u2014__u2587_/* $VF was: spr﻿—▇ */()) > 1) {
               for (int i1 = axxxxx = 1; i1 < axxxx; i1 = ++axxxxx) {
                  if (a + axxxxx < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size()) {
                     axxx.add(this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a + axxxxx));
                  }
               }
            }

            return axxx;
         }
      }

      return null;
   }

   public sprfgy spr_u2476__u2584_/* $VF was: spr⑶▄ */(sprfgy sprfgy) throws Exception {
      sprvrx a;
      if ((a = sprfgy.spr_u233E__u2586_/* $VF was: spr⌾▆ */()).size() <= 0) {
         return null;
      }

      this.spr_u00AC__u2585_/* $VF was: spr¬▅ */();
      int ax = 0;

      for (int j = ax; j < a.size(); j = ax) {
         sprppx axx = sprryx.spr_u2449__u2588_/* $VF was: spr⑉█ */((sprppx)a.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax), null, this.spr_u2023__u2585_/* $VF was: spr‣▅ */());
         ax++;
         this.spr_u2545__u2584_/* $VF was: spr╅▄ */(axx);
      }

      return this.spr_u25A9__u2584_/* $VF was: spr▩▄ */();
   }

   public sprvrx spr_u2503__u2585_/* $VF was: spr┃▅ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); j = ++a) {
         sprfgy ax;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()) {
            sprvrx.add(ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */());
         }
      }

      return sprvrx.size() > 0 ? sprvrx : null;
   }

   public sprwey spr_u233A__u2584_/* $VF was: spr⌺▄ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); k = ++a) {
         sprfgy ax;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()
            && ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */().spr_u252A__u2584_/* $VF was: spr┪▄ */() == i) {
            return ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */();
         }
      }

      return null;
   }

   @sprtea
   public sprtyx(sprwmx sprwmx, sprvrx sprvrx) {
      this(sprwmx);
      if (sprvrx != null) {
         this.spr_u2247__u2585_/* $VF was: spr≇▅ */(sprvrx);
      }
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); k = a) {
         sprfgy sprfgy = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         a++;
         i += sprfgy.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return i;
   }

   public int spr_u2153__u2584_/* $VF was: spr⅓▄ */(int i) {
      if (i >= 0 && i < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size()) {
         this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         return this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size();
      } else {
         return -1;
      }
   }

   @sprtea
   public sprtyx(sprwmx sprwmx) {
      this.spr_u2525__u2584_/* $VF was: spr┥▄ */(null);
      this.spr_u2031_ = 0;
      this.spr_u2519__u2584_/* $VF was: spr┙▄ */(sprwmx);
      this.spr_u2247__u2585_/* $VF was: spr≇▅ */(new sprvrx());
   }

   public sprvrx spr_u250A__u2584_/* $VF was: spr┊▄ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2557__u2584_/* $VF was: spr╗▄ */(long i) {
      int j = this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size();

      int a;
      for (int i1 = a = 0; i1 < j; i1 = ++a) {
         sprfgy ax;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()
            && ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */().spr_u252A__u2584_/* $VF was: spr┪▄ */() == i) {
            int l = 1;
            i1 = a;

            while (true) {
               if (i1 + l >= j) {
                  break;
               }

               if (((sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a + l)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()) {
                  break;
               }

               l++;
               i1 = a;
            }

            this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u2523__u2510_/* $VF was: spr┣┐ */(a, l);
            return true;
         }
      }

      return false;
   }

   @sprtea
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(this.spr_u2023__u2585_/* $VF was: spr‣▅ */().spr_u251F__u2556_/* $VF was: spr┟╖ */().size() == 0);

      int a;
      for (int j = a = 0; j < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); j = a) {
         Object object = this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         a++;
         ((sprfgy)object).spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }

   public sprfgy spr_u00AC__u2585_/* $VF was: spr¬▅ */() {
      if (this.spr_u201C_) {
         if (this.spr_u25A9__u2584_/* $VF was: spr▩▄ */() == null || !this.spr_u25A9__u2584_/* $VF was: spr▩▄ */().spr_u250A__u2013_/* $VF was: spr┊– */()) {
            this.spr_u2525__u2584_/* $VF was: spr┥▄ */(new sprfgy(this));
            this.spr_u250A__u2584_/* $VF was: spr┊▄ */().add(this.spr_u25A9__u2584_/* $VF was: spr▩▄ */());
            return this.spr_u25A9__u2584_/* $VF was: spr▩▄ */();
         }
      } else if (this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size() == 0) {
         this.spr_u2525__u2584_/* $VF was: spr┥▄ */(new sprfgy(this));
         this.spr_u250A__u2584_/* $VF was: spr┊▄ */().add(this.spr_u25A9__u2584_/* $VF was: spr▩▄ */());
      }

      return this.spr_u25A9__u2584_/* $VF was: spr▩▄ */();
   }

   public sprfgy spr_u25A9__u2584_/* $VF was: spr▩▄ */() {
      return this.spr_u2026_;
   }

   public int spr_u250C__u2585_/* $VF was: spr┌▅ */(int i, long j) {
      if (i < 1) {
         return 0;
      }

      int k = -1;
      int l = -1;
      int i1 = 0;
      int j1 = i;
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int l1 = a = 0; l1 < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); l1 = ++a) {
         sprfgy ax;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()) {
            if (++i1 == j1) {
               l = a;
            }

            if (ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */().spr_u25A1__u2541_/* $VF was: spr□╁ */() == j) {
               if (i1 == j1) {
                  return 0;
               }

               if (i1 < j1) {
                  j1++;
               }

               k = a;
               l1 = a;
               sprvrx.add(ax);

               while (l1 + 1 < this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size()) {
                  if (((sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(++a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()) {
                     break;
                  }

                  l1 = a;
                  sprvrx.add(ax);
               }
            }
         }

         if (k >= 0 && l >= 0) {
            if (k > l) {
               this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u2523__u2510_/* $VF was: spr┣┐ */(k, sprvrx.size());
               this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u2513__u2584_/* $VF was: spr┓▄ */(l, sprvrx);
               return i;
            }

            this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u2513__u2584_/* $VF was: spr┓▄ */(l, sprvrx);
            this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u2523__u2510_/* $VF was: spr┣┐ */(k, sprvrx.size());
            return i;
         }
      }

      return 0;
   }

   @sprtea
   public void spr_u2440__u2585_/* $VF was: spr⑀▅ */(sprujo sprujo, int i) throws Exception {
      int j = 0;
      int k;
      if (this.spr_u201C_) {
         k = j;
         this.spr_u250A__u2584_/* $VF was: spr┊▄ */().clear();
         this.spr_u2525__u2584_/* $VF was: spr┥▄ */(null);
      } else {
         this.spr_u25A9__u2584_/* $VF was: spr▩▄ */().spr_u322E__u20DE__u253B_/* $VF was: spr㈮⃞┻ */(true);
         k = j;
      }

      while (k + 4 < i) {
         sprery a;
         sprppx ax = sprryx.spr_u250B__u2587_/* $VF was: spr┋▇ */(a = new sprery(sprujo), null, this.spr_u2023__u2585_/* $VF was: spr‣▅ */(), sprujo);
         this.spr_u2545__u2584_/* $VF was: spr╅▄ */(ax);
         ax.spr_u232B__u2584_/* $VF was: spr⌫▄ */(sprujo, a);
         k = j += 8 + ax.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();
      }
   }

   public sprwey spr_u232E__u2584_/* $VF was: spr⌮▄ */() {
      return this.spr_u2020_;
   }

   public sprvrx spr_u2030__u2585_/* $VF was: spr‰▅ */(long i) {
      int j = this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size();

      int a;
      for (int j1 = a = 0; j1 < j; j1 = ++a) {
         sprfgy ax;
         if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()
            && ax.spr_u232E__u2586_/* $VF was: spr⌮▆ */().spr_u252A__u2584_/* $VF was: spr┪▄ */() == i) {
            sprvrx axx;
            (axx = new sprvrx()).add(ax);
            int axxx = a + 1;

            for (int i1 = axxx; i1 < j; i1 = axxx) {
               if ((ax = (sprfgy)this.spr_u250A__u2584_/* $VF was: spr┊▄ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(axxx)).spr_u25CD__u2586_/* $VF was: spr◍▆ */()) {
                  return axx;
               }

               axxx++;
               axx.add(ax);
            }

            return axx;
         }
      }

      return null;
   }

   public void spr_u2545__u2584_(com.spire.presentation.packages.sprppx arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprery recoveredValue0 = ((com.spire.presentation.packages.sprppx)(arg0)).spr_u2530__u2122_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprery)(recoveredValue0)).spr_u2583_();
      this.spr_u233E__u2584_((int)(recoveredValue1));
      com.spire.presentation.packages.sprfgy recoveredValue2 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u25A9__u2584_();
      if (recoveredValue2 == null) {
         com.spire.presentation.packages.sprfgy recoveredValue3 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u00AC__u2585_();
         com.spire.presentation.packages.sprfgy recoveredValue4 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u25A9__u2584_();
         com.spire.presentation.packages.sprada recoveredValue5 = (com.spire.presentation.packages.sprada)(arg0);
         ((com.spire.presentation.packages.sprfgy)(recoveredValue4)).spr_u2585__u2586_((com.spire.presentation.packages.sprada)(recoveredValue5));
         this.spr_u250E__u2585_((com.spire.presentation.packages.sprppx)(arg0));
         return;
      } else {
         com.spire.presentation.packages.sprfgy recoveredValue6 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u25A9__u2584_();
         com.spire.presentation.packages.sprery recoveredValue7 = ((com.spire.presentation.packages.sprppx)(arg0)).spr_u2530__u2122_();
         int recoveredValue8 = ((com.spire.presentation.packages.sprery)(recoveredValue7)).spr_u2583_();
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprfgy)(recoveredValue6)).spr_u2554__u2585_((int)(recoveredValue8));
         if ((recoveredValue9 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprfgy recoveredValue10 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u25A9__u2584_();
            com.spire.presentation.packages.sprada recoveredValue11 = (com.spire.presentation.packages.sprada)(arg0);
            ((com.spire.presentation.packages.sprfgy)(recoveredValue10)).spr_u2585__u2586_((com.spire.presentation.packages.sprada)(recoveredValue11));
            this.spr_u250E__u2585_((com.spire.presentation.packages.sprppx)(arg0));
            return;
         } else {
            com.spire.presentation.packages.sprfgy recoveredValue12 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u00AC__u2585_();
            com.spire.presentation.packages.sprfgy recoveredValue13 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u25A9__u2584_();
            com.spire.presentation.packages.sprada recoveredValue14 = (com.spire.presentation.packages.sprada)(arg0);
            ((com.spire.presentation.packages.sprfgy)(recoveredValue13)).spr_u2585__u2586_((com.spire.presentation.packages.sprada)(recoveredValue14));
            this.spr_u250E__u2585_((com.spire.presentation.packages.sprppx)(arg0));
            return;
         }
      }
   }

   @sprtea
   public sprwmx spr_u2023__u2585_/* $VF was: spr‣▅ */() {
      return this.spr_u201D_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u250A__u2584_/* $VF was: spr┊▄ */().size();
   }

   private void spr_u2525__u2584_(sprfgy value) {
      this.spr_u2026_ = value;
   }

   private void spr_u2247__u2585_(sprvrx value) {
      this.spr_u2018_ = value;
   }

   private void spr_u250E__u2585_(com.spire.presentation.packages.sprppx arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwey);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprlay);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprery recoveredValue2 = ((com.spire.presentation.packages.sprppx)(arg0)).spr_u2530__u2122_();
            short recoveredValue3 = this.spr_u2031_;
            int recoveredValue4 = (recoveredValue3 + 1);
            short recoveredValue5 = (short)(recoveredValue4);
            this.spr_u2031_ = recoveredValue5;
            ((com.spire.presentation.packages.sprery)(recoveredValue2)).spr_u244A__u2544_((short)(recoveredValue3));
            return;
         }
      } else {
         this.spr_u2031_ = (short)0;
         com.spire.presentation.packages.sprwey recoveredValue6 = (com.spire.presentation.packages.sprwey)(arg0);
         this.spr_u2020_ = recoveredValue6;
         boolean recoveredValue7 = (arg0 instanceof com.spire.presentation.packages.sprlay);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprery recoveredValue8 = ((com.spire.presentation.packages.sprppx)(arg0)).spr_u2530__u2122_();
            short recoveredValue9 = this.spr_u2031_;
            int recoveredValue10 = (recoveredValue9 + 1);
            short recoveredValue11 = (short)(recoveredValue10);
            this.spr_u2031_ = recoveredValue11;
            ((com.spire.presentation.packages.sprery)(recoveredValue8)).spr_u244A__u2544_((short)(recoveredValue9));
            return;
         }
      }
   }

   private void spr_u233E__u2584_(int arg0) throws java.lang.Exception {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_;
      switch (recoveredValue0) {
         case 0: {
         int recoveredValue1 = (int)(arg0);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               switch (recoveredValue1) {
                  case 3998: {
                  java.lang.Exception recoveredValue14 = new java.lang.Exception((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmuea.spr_u2156__u201C_((java.lang.String)(("6x\u0006n\u0013s\u0000b\u0006rCd\u0006u\fd\u00076Y"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprsmx.spr_u2243_((int)(((arg0 & 65535)))))))))).toString())));
                  throw recoveredValue14;
                  }
                  default: {
                  return;
                  }
               }
            }
         }
         }
         case 1: {
         switch (arg0) {
            case 1011: {
            java.lang.Exception recoveredValue25 = new java.lang.Exception((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdtaa.spr_u2156__u201C_((java.lang.String)(("$H\u0014^\u0001C\u0012R\u0014BQT\u0014E\u001eT\u0015\u0006K\u0006"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprsmx.spr_u2243_((int)(((arg0 & 65535)))))))))).toString())));
            throw recoveredValue25;
            }
            default: {
            return;
            }
         }
         }
         default: {
         return;
         }
      }
   }

   private void spr_u2519__u2584_(com.spire.presentation.packages.sprwmx arg0) {
      this.spr_u232D__u2584_((com.spire.presentation.packages.sprwmx)(arg0));
      com.spire.presentation.packages.sprwmx recoveredValue0 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u2023__u2585_();
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.spramy);
      if ((recoveredValue1 ? 1 : 0) != 0) {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprwmx recoveredValue2 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u2023__u2585_();
         com.spire.presentation.packages.sprery recoveredValue3 = ((com.spire.presentation.packages.sprwmx)(recoveredValue2)).spr_u2530__u2122_();
         int recoveredValue4 = ((com.spire.presentation.packages.sprery)(recoveredValue3)).spr_u2583_();
         switch (recoveredValue4) {
            case 4080: {
            com.spire.presentation.packages.sprtyx recoveredValue5 = (com.spire.presentation.packages.sprtyx)(this);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprtyx recoveredValue7 = (com.spire.presentation.packages.sprtyx)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 0;
                  ((com.spire.presentation.packages.sprtyx)(recoveredValue5)).spr_u201C_ = ((1 & 1) != 0);
                  return;
               }
            }
            }
            default: {
            ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 1;
            ((com.spire.presentation.packages.sprtyx)(this)).spr_u201C_ = ((0 & 1) != 0);
            return;
            }
         }
      } else {
         com.spire.presentation.packages.sprwmx recoveredValue8 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u2023__u2585_();
         boolean recoveredValue9 = ((java.lang.Object)(recoveredValue8) instanceof com.spire.presentation.packages.sprwfy);
         if ((recoveredValue9 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprwmx recoveredValue10 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u2023__u2585_();
            com.spire.presentation.packages.sprery recoveredValue11 = ((com.spire.presentation.packages.sprwmx)(recoveredValue10)).spr_u2530__u2122_();
            int recoveredValue12 = ((com.spire.presentation.packages.sprery)(recoveredValue11)).spr_u2583_();
            switch (recoveredValue12) {
               case 4080: {
               com.spire.presentation.packages.sprtyx recoveredValue13 = (com.spire.presentation.packages.sprtyx)(this);
               looprecoveredValue14: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprtyx recoveredValue15 = (com.spire.presentation.packages.sprtyx)(recoveredValue13);
                     recoveredValue13 = recoveredValue15;
                     continue looprecoveredValue14;
                  } else {
                     ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 0;
                     ((com.spire.presentation.packages.sprtyx)(recoveredValue13)).spr_u201C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               }
               default: {
               ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 1;
               ((com.spire.presentation.packages.sprtyx)(this)).spr_u201C_ = ((0 & 1) != 0);
               return;
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprwmx recoveredValue16 = ((com.spire.presentation.packages.sprtyx)(this)).spr_u2023__u2585_();
            com.spire.presentation.packages.sprery recoveredValue17 = ((com.spire.presentation.packages.sprwmx)(recoveredValue16)).spr_u2530__u2122_();
            int recoveredValue18 = ((com.spire.presentation.packages.sprery)(recoveredValue17)).spr_u2583_();
            switch (recoveredValue18) {
               case 4080: {
               com.spire.presentation.packages.sprtyx recoveredValue19 = (com.spire.presentation.packages.sprtyx)(this);
               looprecoveredValue20: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprtyx recoveredValue21 = (com.spire.presentation.packages.sprtyx)(recoveredValue19);
                     recoveredValue19 = recoveredValue21;
                     continue looprecoveredValue20;
                  } else {
                     ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 0;
                     ((com.spire.presentation.packages.sprtyx)(recoveredValue19)).spr_u201C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               }
               default: {
               ((com.spire.presentation.packages.sprtyx)(this)).spr_u203C_ = 1;
               ((com.spire.presentation.packages.sprtyx)(this)).spr_u201C_ = ((0 & 1) != 0);
               return;
               }
            }
         }
      }
   }

   private void spr_u232D__u2584_(com.spire.presentation.packages.sprwmx arg0) {
      ((com.spire.presentation.packages.sprtyx)(this)).spr_u201D_ = arg0;
      return;
   }
}
