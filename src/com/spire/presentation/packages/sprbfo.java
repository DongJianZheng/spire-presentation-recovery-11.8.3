package com.spire.presentation.packages;

@sprtea
public class sprbfo {
   private sprhio spr_u201D_;
   private sprggo spr_u2031_;

   public sprxln spr_u322F__u20E0__u2514_/* $VF was: spr㈯⃠└ */() {
      int i;
      sprsuja[] asprsuja1 = new sprsuja[i = this.spr_u201D_.spr_u232C__u2503_/* $VF was: spr⌬┃ */()];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprsuja sprsuja = this.spr_u201D_.spr_u2533__u2518_/* $VF was: spr┳┘ */();
         j++;
         asprsuja[l] = sprsuja;
      }

      sprxln sprxln = new sprxln();
      sprlsn sprlsn = com.spire.presentation.packages.sprlsn.spr_u257E__u2509_/* $VF was: spr╾┉ */(asprsuja, false, true);
      sprxln.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprlsn);
      return sprxln;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = 4 << 3 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public com.spire.presentation.packages.sprsuja[] spr_u2026__u2518_(int arg0, boolean arg1, boolean arg2) {
      if ((arg1 ? 1 : 0) == 0) {
         if ((arg2 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprsuja[] recoveredValue0 = ((com.spire.presentation.packages.sprbfo)(this)).spr_u2026__u2514_((int)(arg0));
            return (com.spire.presentation.packages.sprsuja[])(recoveredValue0);
         } else {
            com.spire.presentation.packages.sprsuja[] recoveredValue1 = ((com.spire.presentation.packages.sprbfo)(this)).spr_u253A__u2514_((int)(arg0));
            return (com.spire.presentation.packages.sprsuja[])(recoveredValue1);
         }
      } else {
         com.spire.presentation.packages.sprsuja[] recoveredValue2 = this.spr_u250E__u2514_((int)(arg0));
         return (com.spire.presentation.packages.sprsuja[])(recoveredValue2);
      }
   }

   public sprbfo(sprggo sprggo) {
      this(sprggo.spr_u2447__u2514_/* $VF was: spr⑇└ */(), sprggo);
   }

   public sprbfo(sprhio sprhio, sprggo sprggo) {
      this.spr_u201D_ = sprhio;
      this.spr_u2031_ = sprggo;
   }

   public sprsuja[] spr_u2026__u2514_/* $VF was: spr…└ */(int i) {
      sprsuja[] asprsuja1 = new sprsuja[i];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprsuja sprsuja = this.spr_u201D_.spr_u2533__u2518_/* $VF was: spr┳┘ */();
         j++;
         asprsuja[l] = sprsuja;
      }

      return asprsuja;
   }

   @sprtea
   public static int spr_u224B__u2514_/* $VF was: spr≋└ */(sprhio sprhio) {
      int i;
      if (((i = sprhio.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) & 128) == 0) {
         int k;
         if ((k = (sprhio.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) + (i << 8)) > 16383) {
            k = 16383 - k;
         }

         return k;
      } else {
         int j;
         if ((j = i & 127) > 63) {
            j = 63 - j;
         }

         return j;
      }
   }

   public sprsuja[] spr_u253A__u2514_/* $VF was: spr┺└ */(int i) {
      sprsuja[] asprsuja1 = new sprsuja[i];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprsuja sprsuja = new sprsuja(this.spr_u201D_.spr_u2592__u2503_/* $VF was: spr▒┃ */(), this.spr_u201D_.spr_u2592__u2503_/* $VF was: spr▒┃ */());
         j++;
         asprsuja[l] = sprsuja;
      }

      return asprsuja;
   }

   public com.spire.presentation.packages.sprxln spr_u2587__u2514_() {
      com.spire.presentation.packages.sprxln recoveredValue1 = new com.spire.presentation.packages.sprxln();
      com.spire.presentation.packages.sprxln recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhio recoveredValue3 = this.spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprhio)(recoveredValue3)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprhio recoveredValue5 = this.spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u232C__u2503_();
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue7 > 1) {
         com.spire.presentation.packages.sprcpo recoveredValue9 = new com.spire.presentation.packages.sprcpo();
         com.spire.presentation.packages.sprcpo recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprhio recoveredValue11 = this.spr_u201D_;
         ((com.spire.presentation.packages.sprcpo)(recoveredValue9)).spr_u322D__u20DF__u2514_((com.spire.presentation.packages.sprhio)(recoveredValue11));
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprcpo)(recoveredValue9)).spr_u21C7__u2514_();
         if ((recoveredValue12 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhio recoveredValue13 = this.spr_u201D_;
            short recoveredValue14 = ((com.spire.presentation.packages.sprhio)(recoveredValue13)).spr_u2592__u2503_();
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprcpo)(recoveredValue10)).spr_u258E__u2514_();
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprcpo)(recoveredValue10)).spr_u250D__u2502_();
            com.spire.presentation.packages.sprsuja[] recoveredValue17 = ((com.spire.presentation.packages.sprbfo)(this)).spr_u2026__u2518_((int)(recoveredValue7), (boolean)(recoveredValue15), (boolean)(recoveredValue16));
            com.spire.presentation.packages.sprsuja[] recoveredValue18 = recoveredValue17;
            int[] recoveredValue19 = new int[recoveredValue7];
            int[] recoveredValue20 = recoveredValue19;
            int[] recoveredValue21 = new int[recoveredValue7];
            int[] recoveredValue22 = recoveredValue21;
            this.spr_u2122__u2518_((com.spire.presentation.packages.sprcpo)(recoveredValue10), (int[])(recoveredValue20), (int[])(recoveredValue22));
            com.spire.presentation.packages.sprhio recoveredValue23 = this.spr_u201D_;
            com.spire.presentation.packages.spreen recoveredValue24 = ((com.spire.presentation.packages.sprhio)(recoveredValue23)).spr_u251A__u250B_();
            long recoveredValue25 = ((com.spire.presentation.packages.spreen)(recoveredValue24)).spr_u25A6_();
            long recoveredValue26 = (recoveredValue25 % 4L);
            int recoveredValue27 = (recoveredValue26 > 0L ? 1 : recoveredValue26 == 0L ? 0 : -1);
            if (recoveredValue27 == 0) {
               com.spire.presentation.packages.sprbfo.spr_u2590__u2514_((com.spire.presentation.packages.sprxln)(recoveredValue2), (com.spire.presentation.packages.sprsuja[])(recoveredValue18), (int[])(recoveredValue20), (int[])(recoveredValue22));
               return (com.spire.presentation.packages.sprxln)(recoveredValue2);
            } else {
               com.spire.presentation.packages.sprhio recoveredValue28 = this.spr_u201D_;
               com.spire.presentation.packages.spreen recoveredValue29 = ((com.spire.presentation.packages.sprhio)(recoveredValue28)).spr_u251A__u250B_();
               com.spire.presentation.packages.sprhio recoveredValue30 = this.spr_u201D_;
               com.spire.presentation.packages.spreen recoveredValue31 = ((com.spire.presentation.packages.sprhio)(recoveredValue30)).spr_u251A__u250B_();
               long recoveredValue32 = ((com.spire.presentation.packages.spreen)(recoveredValue31)).spr_u25A6_();
               com.spire.presentation.packages.sprhio recoveredValue33 = this.spr_u201D_;
               com.spire.presentation.packages.spreen recoveredValue34 = ((com.spire.presentation.packages.sprhio)(recoveredValue33)).spr_u251A__u250B_();
               long recoveredValue35 = ((com.spire.presentation.packages.spreen)(recoveredValue34)).spr_u25A6_();
               long recoveredValue36 = (recoveredValue35 % 4L);
               long recoveredValue37 = (4L - recoveredValue36);
               long recoveredValue38 = (recoveredValue32 + recoveredValue37);
               ((com.spire.presentation.packages.spreen)(recoveredValue29)).spr_u25CF__u2501_((long)(recoveredValue38));
               com.spire.presentation.packages.sprbfo.spr_u2590__u2514_((com.spire.presentation.packages.sprxln)(recoveredValue2), (com.spire.presentation.packages.sprsuja[])(recoveredValue18), (int[])(recoveredValue20), (int[])(recoveredValue22));
               return (com.spire.presentation.packages.sprxln)(recoveredValue2);
            }
         } else {
            this.spr_u3181__u2514_();
            return (com.spire.presentation.packages.sprxln)(recoveredValue2);
         }
      } else {
         return (com.spire.presentation.packages.sprxln)(recoveredValue2);
      }
   }


    private static  void spr_u2590__u2514_(sprxln arg0, sprsuja[] arg1, int[] arg2, int[] arg3) {
        sprsuja sprsuja2 = arg1[0];
        sprsuja sprsuja3 = arg1[0];
        int n = 0;
        sprlsn sprlsn2 = new sprlsn();
        arg0.spr_u3181__u2509_(sprlsn2);
        int n2 = 1;
        int n3 = n2;
        while (n3 < arg1.length) {
            sprsuja[] sprsujaArray;
            block9: {
                switch (arg2[n2]) {
                    case 0: {
                        if ((arg3[n2 - 1] & 8) != 0) {
                            sprlsn2.spr_u2476__u2509_(true);
                        }
                        sprlsn2 = new sprlsn();
                        sprsujaArray = arg1;
                        arg0.spr_u3181__u2509_(sprlsn2);
                        break block9;
                    }
                    case 1: {
                        sprlsn2.spr_u2157__u2508_(sprsuja2, arg1[n2]);
                        sprsujaArray = arg1;
                        break block9;
                    }
                    case 3: {
                        if (n == 0) {
                            sprsuja3 = sprsuja2;
                        }
                        if (++n != 3) break;
                        sprsujaArray = arg1;
                        sprlsn2.spr_u3181__u2509_(new sprxnn(sprsuja3, arg1[n2 - 2], arg1[n2 - 1], arg1[n2]));
                        n = 0;
                        break block9;
                    }
                    default: {
                        throw new IllegalArgumentException();
                    }
                }
                sprsujaArray = arg1;
            }
            sprsuja2 = sprsujaArray[n2++];
            n3 = n2;
        }
        if ((arg3[arg1.length - 1] & 8) != 0) {
            sprlsn2.spr_u2476__u2509_(true);
        }
    }

   private void spr_u3181__u2514_() {
      com.spire.presentation.packages.sprggo recoveredValue0 = ((com.spire.presentation.packages.sprbfo)(this)).spr_u2031_;
      java.lang.String recoveredValue1 = "\u0005\t\u0012e4*:5% $6>*9e>6w+81w6\"5'*%12!y";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprkto.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprggo)(recoveredValue0)).spr_u2504__u2514_((java.lang.String)(recoveredValue2));
      return;
   }

   private com.spire.presentation.packages.sprsuja[] spr_u250E__u2514_(int arg0) {
      com.spire.presentation.packages.sprsuja[] recoveredValue0 = new com.spire.presentation.packages.sprsuja[arg0];
      com.spire.presentation.packages.sprsuja[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprsuja recoveredValue2 = com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_();
      com.spire.presentation.packages.sprsuja recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= arg0) {
            return (com.spire.presentation.packages.sprsuja[])(recoveredValue1);
         } else {
            com.spire.presentation.packages.sprphja recoveredValue8 = this.spr_u2444__u2514_();
            com.spire.presentation.packages.sprphja recoveredValue9 = recoveredValue8;
            float recoveredValue10 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2546__uFEFF__u2014_();
            float recoveredValue11 = ((com.spire.presentation.packages.sprphja)(recoveredValue9)).spr_u222B__u00AC_();
            float recoveredValue12 = (recoveredValue10 + recoveredValue11);
            ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u25A0__u253F_((float)(recoveredValue12));
            float recoveredValue13 = ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u3181_();
            float recoveredValue14 = ((com.spire.presentation.packages.sprphja)(recoveredValue9)).spr_u2525__uFEFF__u2014_();
            float recoveredValue15 = (recoveredValue13 + recoveredValue14);
            ((com.spire.presentation.packages.sprsuja)(recoveredValue3)).spr_u2514__u253F_((float)(recoveredValue15));
            int recoveredValue16 = recoveredValue5 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue5] = recoveredValue3;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue5 = recoveredValue17;
            recoveredValue6 = recoveredValue18;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u2122__u2518_(com.spire.presentation.packages.sprcpo arg0, int[] arg1, int[] arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprcpo)(arg0)).spr_u21C7__u2514_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = arg1.length;
            if (recoveredValue3 >= recoveredValue5) {
               return;
            } else {
               com.spire.presentation.packages.sprhio recoveredValue6 = ((com.spire.presentation.packages.sprbfo)(this)).spr_u201D_;
               byte recoveredValue7 = ((com.spire.presentation.packages.sprhio)(recoveredValue6)).spr_u2501__u00A9_();
               byte recoveredValue8 = recoveredValue7;
               int recoveredValue9 = (recoveredValue8 & 255);
               int recoveredValue10 = (recoveredValue9 & 240);
               int recoveredValue11 = (recoveredValue10 >> 4);
               arg2[recoveredValue2] = recoveredValue11;
               int recoveredValue12 = (recoveredValue8 & 255);
               int recoveredValue13 = (recoveredValue12 & 15);
               int recoveredValue14 = recoveredValue2 + (1);
               arg1[recoveredValue2] = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue14);
               recoveredValue2 = recoveredValue15;
               recoveredValue3 = recoveredValue16;
               continue looprecoveredValue4;
            }
         }
      } else {
         this.spr_u3181__u2514_();
         return;
      }
   }

   private com.spire.presentation.packages.sprphja spr_u2444__u2514_() {
      com.spire.presentation.packages.sprphja recoveredValue7 = new com.spire.presentation.packages.sprphja((float)(((float)((com.spire.presentation.packages.sprbfo.spr_u224B__u2514_((com.spire.presentation.packages.sprhio)((((com.spire.presentation.packages.sprbfo)(this)).spr_u201D_))))))), (float)(((float)((com.spire.presentation.packages.sprbfo.spr_u224B__u2514_((com.spire.presentation.packages.sprhio)((((com.spire.presentation.packages.sprbfo)(this)).spr_u201D_))))))));
      return (com.spire.presentation.packages.sprphja)(recoveredValue7);
   }
}
