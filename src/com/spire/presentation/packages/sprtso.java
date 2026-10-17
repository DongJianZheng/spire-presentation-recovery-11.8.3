package com.spire.presentation.packages;

@sprtea
public class sprtso extends sprjto {
   private static String[] spr_u2020_;
   private static String[] spr_u2026_;
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   @Override
   public void spr_u2156__u2516_/* $VF was: spr⅖┖ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      boolean flag = spr_u2120__u2516_/* $VF was: spr℠┖ */((boolean)j1, j, (boolean)i1);
      this.spr_u2243__u2516_/* $VF was: spr≃┖ */(stringbuilder, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(i, (boolean)j1), flag);
   }

   @sprtea
   @Override
   public String spr_u2526__u251A_/* $VF was: spr┦┚ */() {
      return "a";
   }

   @sprtea
   @Override
   public String spr_u2502__u2516_/* $VF was: spr│┖ */(boolean i) {
      return i ? sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZGXS") : sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y4[5Ê");
   }

   @Override
   public String[] spr_u2327__u2516_/* $VF was: spr⌧┖ */() {
      return spr_u2026_;
   }

   @sprtea
   @Override
   public boolean spr_u258E__u2516_/* $VF was: spr▎┖ */(boolean i, int j, sprtvp sprtvp, int k) {
      if (!super.spr_u258E__u2516_/* $VF was: spr▎┖ */((boolean)i, j, sprtvp, k)) {
         return false;
      }

      if (i) {
         return j % 100 != 0;
      }

      switch (j % 100) {
         case 10:
         case 70:
         case 80:

            return false;
         default:
            return true;
      }
   }

   @sprtea
   @Override
   public String spr_u233A__u2516_/* $VF was: spr⌺┖ */(int i, boolean j, int k, sprtvp sprtvp) {
      switch (i) {
         case 1:

            if (!j) {
               return sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("@[GßWß");
            } else {
               switch (k) {
                  case 200:
                  case 300:
                  case 400:

                     return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5^2Ú\"R");
                  default:
                     int l = k % 100;
                     switch (k % 10) {
                        case 2:
                        case 3:
                        case 4:

                           if (l < 10 || l > 20) {
                              return sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("@[GßWW");
                           }
                     }

                     return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("C(D¬T");
               }
            }
         case 2:
            return sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("_]^]ÁZŝ");
         case 3:
            return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */(",^-^ E%V");
         default:
            throw new IllegalArgumentException(sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("bU@U_QFQ@\u0014\\U_Q\b\u0014F\\]AAU\\P{ZVQJ"));
      }
   }

   @Override
   public String[] spr_u2529__u251A_/* $VF was: spr┩┚ */() {
      return spr_u2031_;
   }

   static {
      String[] astring = new String[19];
      boolean flag = true;
      astring[0] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("]$S/V");
      astring[1] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("VBS");
      astring[2] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("CĘ^");
      astring[3] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŀ@Kŭ[");
      astring[4] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("GŚC");
      astring[5] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŕWGF");
      astring[6] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2R%Z");
      astring[7] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("]G_");
      astring[8] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("S$AŚC");
      astring[9] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("VQAQF");
      astring[10] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("+R%R/Ö\"C");
      astring[11] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("VBSZÓWF");
      astring[12] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("CĘ^/Ö\"C");
      astring[13] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŀ@@ZÓWF");
      astring[14] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("G C/Ö\"C");
      astring[15] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŕWGFZÓWF");
      astring[16] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2R%Z/Ö\"C");
      astring[17] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("]G_ZÓWF");
      astring[18] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R7V5R/Ö\"C");
      spr_u2031_ = astring;
      astring = new String[19];
      flag = true;
      astring[0] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("BFDZß");
      astring[1] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("S3B)Ê");
      astring[2] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("FŭW@ß");
      astring[3] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŌC7E5Ê");
      astring[4] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("DÓ@Ï");
      astring[5] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŗ$D5Ê");
      astring[6] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("AQVYÏ");
      astring[7] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */(".D,Ê");
      astring[8] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("PWBÓ@Ï");
      astring[9] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R2Ö5Ê");
      astring[10] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("XQVQ\\ÕQ@Ï");
      astring[11] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%A Y T5Ê");
      astring[12] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ū]\\ÕQ@Ï");
      astring[13] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŌC3Y T5Ê");
      astring[14] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("DS@\\ÕQ@Ï");
      astring[15] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŗ$D5Y T5Ê");
      astring[16] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("AQVY\\ÕQ@Ï");
      astring[17] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */(".D,Y T5Ê");
      astring[18] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("VQDUFQ\\ÕQ@Ï");
      spr_u2020_ = astring;
      astring = new String[9];
      flag = true;
      astring[0] = "";
      astring[1] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%A.B");
      astring[2] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fŭß");
      astring[3] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŌC8Ů");
      astring[4] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dĩ@[");
      astring[5] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŗ$D5^");
      astring[6] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("AQVY[");
      astring[7] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */(".D,^");
      astring[8] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("PWBß@[");
      spr_u201D_ = astring;
      astring = new String[8];
      flag = true;
      astring[0] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%A T$C");
      astring[1] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("@ū]QQF");
      astring[2] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ŌC8Ů(T$C");
      astring[3] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("BUVQAÕF");
      astring[4] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ŗ$S$D C");
      astring[5] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("AQVYVQAÕF");
      astring[6] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */(".D,S$D C");
      astring[7] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("VQDUVQAÕF");
      spr_u2026_ = astring;
      astring = new String[8];
      flag = true;
      astring[0] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("S7V\"Ö5Ê");
      astring[1] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fŭ[WÓ@Ï");
      astring[2] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ĺ5NĘ^\"Ö5Ê");
      astring[3] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("DSPWGÓ@Ï");
      astring[4] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("ĠR%R2Ö5Ê");
      astring[5] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("GWP_PWGÓ@Ï");
      astring[6] = sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("X2Z%R2Ö5Ê");
      astring[7] = sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("PWBSPWGÓ@Ï");
      spr_u203C_ = astring;
   }

   @Override
   public String spr_u250E__u2516_/* $VF was: spr┎┖ */() {
      return "";
   }

   @Override
   public String[] spr_u2543__u2516_/* $VF was: spr╃┖ */() {
      return spr_u203C_;
   }

   @sprtea
   @Override
   public void spr_u2122__u2516_(java.lang.StringBuilder arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, com.spire.presentation.packages.sprtvp arg7, int arg8) {
      if (arg1 != 1) {
         java.lang.String recoveredValue0 = this.spr_u2523__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
         ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue0), (boolean)(((1 & 1) != 0)));
         if ((arg6 ? 1 : 0) == 0) {
            if (arg1 != 1) {
               int recoveredValue1 = 0;
               java.lang.String recoveredValue2 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
               ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue2), (boolean)(((recoveredValue1 & 1) != 0)));
               return;
            } else {
               int recoveredValue3 = 1;
               java.lang.String recoveredValue4 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
               ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue4), (boolean)(((recoveredValue3 & 1) != 0)));
               return;
            }
         } else {
            if ((arg5 ? 1 : 0) != 0) {
               int recoveredValue5 = 0;
               java.lang.String recoveredValue6 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
               ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue6), (boolean)(((recoveredValue5 & 1) != 0)));
               return;
            } else {
               int recoveredValue7 = 1;
               java.lang.String recoveredValue8 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
               ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue8), (boolean)(((recoveredValue7 & 1) != 0)));
               return;
            }
         }
      } else {
         if ((arg6 ? 1 : 0) == 0) {
            if ((arg6 ? 1 : 0) == 0) {
               if (arg1 != 1) {
                  int recoveredValue9 = 0;
                  java.lang.String recoveredValue10 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                  ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue10), (boolean)(((recoveredValue9 & 1) != 0)));
                  return;
               } else {
                  int recoveredValue11 = 1;
                  java.lang.String recoveredValue12 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                  ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue12), (boolean)(((recoveredValue11 & 1) != 0)));
                  return;
               }
            } else {
               if ((arg5 ? 1 : 0) != 0) {
                  int recoveredValue13 = 0;
                  java.lang.String recoveredValue14 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                  ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue14), (boolean)(((recoveredValue13 & 1) != 0)));
                  return;
               } else {
                  int recoveredValue15 = 1;
                  java.lang.String recoveredValue16 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                  ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue16), (boolean)(((recoveredValue15 & 1) != 0)));
                  return;
               }
            }
         } else {
            if ((arg5 ? 1 : 0) == 0) {
               if ((arg6 ? 1 : 0) == 0) {
                  if (arg1 != 1) {
                     int recoveredValue17 = 0;
                     java.lang.String recoveredValue18 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue18), (boolean)(((recoveredValue17 & 1) != 0)));
                     return;
                  } else {
                     int recoveredValue19 = 1;
                     java.lang.String recoveredValue20 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue20), (boolean)(((recoveredValue19 & 1) != 0)));
                     return;
                  }
               } else {
                  if ((arg5 ? 1 : 0) != 0) {
                     int recoveredValue21 = 0;
                     java.lang.String recoveredValue22 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue22), (boolean)(((recoveredValue21 & 1) != 0)));
                     return;
                  } else {
                     int recoveredValue23 = 1;
                     java.lang.String recoveredValue24 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue24), (boolean)(((recoveredValue23 & 1) != 0)));
                     return;
                  }
               }
            } else {
               java.lang.String recoveredValue25 = this.spr_u2523__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
               ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue25), (boolean)(((1 & 1) != 0)));
               if ((arg6 ? 1 : 0) == 0) {
                  if (arg1 != 1) {
                     int recoveredValue26 = 0;
                     java.lang.String recoveredValue27 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue27), (boolean)(((recoveredValue26 & 1) != 0)));
                     return;
                  } else {
                     int recoveredValue28 = 1;
                     java.lang.String recoveredValue29 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue29), (boolean)(((recoveredValue28 & 1) != 0)));
                     return;
                  }
               } else {
                  if ((arg5 ? 1 : 0) != 0) {
                     int recoveredValue30 = 0;
                     java.lang.String recoveredValue31 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue31), (boolean)(((recoveredValue30 & 1) != 0)));
                     return;
                  } else {
                     int recoveredValue32 = 1;
                     java.lang.String recoveredValue33 = com.spire.presentation.packages.sprtso.spr_u2328__u251A_((int)(arg1), (boolean)(arg6), (boolean)(arg5));
                     ((com.spire.presentation.packages.sprtso)(this)).spr_u2243__u2516_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue33), (boolean)(((recoveredValue32 & 1) != 0)));
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public String[] spr_u224C__u251A_/* $VF was: spr≌┚ */() {
      return spr_u2020_;
   }

   @sprtea
   @Override
   public boolean spr_u2517__u251A_/* $VF was: spr┗┚ */() {
      return false;
   }

   @Override
   public void spr_uFE34__u251A_/* $VF was: spr︴┚ */(StringBuilder stringbuilder, int i, int j, boolean k, boolean l, boolean i1, boolean j1, sprtvp sprtvp, int k1) {
      boolean flag = spr_u2120__u2516_/* $VF was: spr℠┖ */((boolean)j1, j, (boolean)i1);
      String s = this.spr_u222F__u251A_/* $VF was: spr∯┚ */(i, (boolean)j1);
      spr_u2511__u251A_/* $VF was: spr┑┚ */(stringbuilder, s, true, flag ? this.spr_u2528__u2026_/* $VF was: spr┨… */() : "");
   }

   @Override
   public String spr_u2535__u251A_/* $VF was: spr┵┚ */() {
      return " ";
   }

   @Override
   public void spr_u2121__u2516_/* $VF was: spr℡┖ */(StringBuilder stringbuilder, int i, int j, int k, boolean l, boolean i1, boolean j1, boolean k1, sprtvp sprtvp, int l1) {
      boolean flag = spr_u2120__u2516_/* $VF was: spr℠┖ */((boolean)k1, k, (boolean)j1);
      String s = !k1 && j1 && (i == 7 || i == 8) ? "" : this.spr_u2528__u2026_/* $VF was: spr┨… */();
      String s1 = new StringBuilder()
         .insert(0, this.spr_u2021__u251A_/* $VF was: spr‡┚ */(i, (boolean)k1))
         .append(s)
         .append(this.spr_u222F__u251A_/* $VF was: spr∯┚ */(j, (boolean)k1))
         .toString();
      spr_u2511__u251A_/* $VF was: spr┑┚ */(stringbuilder, s1, true, flag ? this.spr_u2528__u2026_/* $VF was: spr┨… */() : "");
   }

   private static boolean spr_u2120__u2516_(boolean arg0, int arg1, boolean arg2) {
      return !arg0 || arg1 == 0 || !arg2;
   }

   private java.lang.String spr_u2523__u251A_(int arg0, boolean arg1, boolean arg2) {
      if (!((arg1 ? 1 : 0) != 0)) {
         java.lang.String[] recoveredValue0 = com.spire.presentation.packages.sprtso.spr_u201D_;
         int recoveredValue1 = (arg0 - 1);
         java.lang.String recoveredValue2 = recoveredValue0[recoveredValue1];
         return (java.lang.String)(recoveredValue2);
      }
      if ((arg2 ? 1 : 0) != 0) {
         java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprtso)(this)).spr_u222F__u251A_((int)(arg0), (boolean)(((1 & 1) != 0)));
         return (java.lang.String)(recoveredValue3);
      } else {
         if (!(arg0 != 2)) {
            java.lang.String recoveredValue4 = "VB\u0129";
            java.lang.String recoveredValue5 = com.spire.presentation.packages.sprqmk.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
            return (java.lang.String)(recoveredValue5);
         }
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprtso)(this)).spr_u222F__u251A_((int)(arg0), (boolean)(((1 & 1) != 0)));
         return (java.lang.String)(recoveredValue6);
      }
   }

   private static java.lang.String spr_u2328__u251A_(int arg0, boolean arg1, boolean arg2) {
      if ((arg1 ? 1 : 0) == 0) {
         java.lang.String recoveredValue0 = "D5\u00ca";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         return (java.lang.String)(recoveredValue1);
      } else {
         if (!((arg2 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue2 = "D5X";
            java.lang.String recoveredValue3 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
            return (java.lang.String)(recoveredValue3);
         }
         switch (arg0) {
            case 1: {
            java.lang.String recoveredValue4 = "A@]";
            java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue4);
            looprecoveredValue6: while (true) {
               if (!(0 != 0)) {
                  java.lang.String recoveredValue7 = com.spire.presentation.packages.sprqmk.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
                  return (java.lang.String)(recoveredValue7);
               }
               java.lang.String recoveredValue8 = (java.lang.String)(recoveredValue5);
               recoveredValue5 = recoveredValue8;
               continue looprecoveredValue6;
            }
            }
            case 2: {
            java.lang.String recoveredValue9 = "D5\u012c";
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
            return (java.lang.String)(recoveredValue10);
            }
            case 3: case 4: {
            java.lang.String recoveredValue11 = "A@S";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprqmk.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            return (java.lang.String)(recoveredValue12);
            }
            default: {
            java.lang.String recoveredValue13 = "set";
            return (java.lang.String)(recoveredValue13);
            }
         }
      }
   }
}
