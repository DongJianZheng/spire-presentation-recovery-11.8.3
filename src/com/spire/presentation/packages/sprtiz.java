package com.spire.presentation.packages;

import java.util.Locale;

public class sprtiz {
   public String spr_u2026_;
   public String spr_u203C_;
   public Float spr_u201D_;
   public String spr_u2031_;

   public sprtiz() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4;
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3;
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

   public void spr_u215C__u2590_/* $VF was: spr⅜▐ */(sprzmz sprzmz, String s, String s1) {
      if (!Double.isNaN(this.spr_u201D_.floatValue()) && !"".equals(this.spr_u203C_) && !"".equals(this.spr_u2026_)) {
         sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s3 = sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("UaSqU`SqUcS");
         Object[] aobject = new Object[3];
         boolean flag = true;
         Locale locale = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s4 = sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bj4Z\u0004Q\u0013G!\\\u0012A\u001e");
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         aobject[0] = String.format(locale, s4, aobject1);
         aobject[1] = this.spr_u203C_;
         aobject[2] = this.spr_u2026_;
         String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, s1, s2);
      }
   }

   public void spr_u2528__u2595_/* $VF was: spr┨▕ */(String s) {
      this.spr_u203C_ = s;
   }

   public void spr_u25A2__u2595_/* $VF was: spr▢▕ */(Float f) {
      this.spr_u201D_ = f;
   }

   public sprmqja spr_u2122__u2595_/* $VF was: spr™▕ */() {
      return spr_u2555__u2591_/* $VF was: spr╕░ */(this.spr_u2026_);
   }

   public void spr_u2031__u25A0_/* $VF was: spr‱■ */(sprmqja sprmqja) {
      this.spr_u2026_ = spr_u2156__u2590_/* $VF was: spr⅖▐ */(sprmqja);
   }

   public String spr_u2327__u2595_/* $VF was: spr⌧▕ */() {
      return this.spr_u203C_;
   }

   public double spr_u215C__u2595_/* $VF was: spr⅜▕ */() {
      return this.spr_u201D_.floatValue();
   }

   public void spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz sprzmz, String s, String s1) {
      sprtiz sprtiz;
      if (sprzmz != null) {
         sprtiz = this;
         this.spr_u2031_ = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(s, s1, sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e2Cq]>B8Jq\r7H7H7H"));
      } else {
         sprtiz = this;
         this.spr_u2031_ = "0.05cm solid #ffffff";
      }

      String[] a;
      String ax = sprruha.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(
         (a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(sprtiz.spr_u2031_, ' '))[0], sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("n(i\u0012\u001b*Q+"), ""
      );
      this.spr_u201D_ = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(ax, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      this.spr_u203C_ = a[1];
      this.spr_u2026_ = a[2];
   }

   public sprtiz(sprzmz sprzmz, String s, String s1) {
      if (sprzmz != null) {
         this.spr_u2030__u2591_/* $VF was: spr‰░ */(sprzmz, s, s1);
      }
   }

   private static com.spire.presentation.packages.sprmqja spr_u2555__u2591_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).indexOf((int)(35));
      if (recoveredValue0 == -1) {
         int recoveredValue1 = 0;
         int recoveredValue2 = 0;
         int recoveredValue3 = 0;
         int recoveredValue4 = ((java.lang.String)(arg0)).length();
         if (recoveredValue4 != 6) {
            int recoveredValue5 = ((java.lang.String)(arg0)).length();
            if (recoveredValue5 != 3) {
               com.spire.presentation.packages.sprmqja recoveredValue6 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue1), (int)(recoveredValue2), (int)(recoveredValue3));
               return (com.spire.presentation.packages.sprmqja)(recoveredValue6);
            } else {
               java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder();
               char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(0));
               java.lang.String recoveredValue10 = java.lang.Character.toString((char)(recoveredValue9));
               java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue8)).insert((int)(0), (java.lang.String)(recoveredValue10));
               char recoveredValue12 = ((java.lang.String)(arg0)).charAt((int)(0));
               java.lang.String recoveredValue13 = java.lang.Character.toString((char)(recoveredValue12));
               java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(recoveredValue13));
               java.lang.String recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue14)).toString();
               int recoveredValue16 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue15), (int)(512));
               int recoveredValue17 = recoveredValue16;
               java.lang.StringBuilder recoveredValue19 = new java.lang.StringBuilder();
               char recoveredValue20 = ((java.lang.String)(arg0)).charAt((int)(1));
               java.lang.String recoveredValue21 = java.lang.Character.toString((char)(recoveredValue20));
               java.lang.StringBuilder recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue19)).insert((int)(0), (java.lang.String)(recoveredValue21));
               char recoveredValue23 = ((java.lang.String)(arg0)).charAt((int)(1));
               java.lang.String recoveredValue24 = java.lang.Character.toString((char)(recoveredValue23));
               java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue22)).append((java.lang.String)(recoveredValue24));
               java.lang.String recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).toString();
               int recoveredValue27 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue26), (int)(512));
               int recoveredValue28 = recoveredValue27;
               java.lang.StringBuilder recoveredValue30 = new java.lang.StringBuilder();
               char recoveredValue31 = ((java.lang.String)(arg0)).charAt((int)(2));
               java.lang.String recoveredValue32 = java.lang.Character.toString((char)(recoveredValue31));
               java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue30)).insert((int)(0), (java.lang.String)(recoveredValue32));
               char recoveredValue34 = ((java.lang.String)(arg0)).charAt((int)(2));
               java.lang.String recoveredValue35 = java.lang.Character.toString((char)(recoveredValue34));
               java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.String)(recoveredValue35));
               java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
               int recoveredValue38 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue37), (int)(512));
               int recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprmqja recoveredValue40 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue17), (int)(recoveredValue28), (int)(recoveredValue39));
               return (com.spire.presentation.packages.sprmqja)(recoveredValue40);
            }
         } else {
            java.lang.String recoveredValue41 = ((java.lang.String)(arg0)).substring((int)(0), (int)(2));
            int recoveredValue42 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue41), (int)(512));
            int recoveredValue43 = recoveredValue42;
            java.lang.String recoveredValue44 = ((java.lang.String)(arg0)).substring((int)(2), (int)(4));
            int recoveredValue45 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue44), (int)(512));
            int recoveredValue46 = recoveredValue45;
            java.lang.String recoveredValue47 = ((java.lang.String)(arg0)).substring((int)(4), (int)(6));
            int recoveredValue48 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue47), (int)(512));
            int recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprmqja recoveredValue50 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue43), (int)(recoveredValue46), (int)(recoveredValue49));
            return (com.spire.presentation.packages.sprmqja)(recoveredValue50);
         }
      } else {
         java.lang.String recoveredValue51 = "#";
         java.lang.String recoveredValue52 = "";
         java.lang.String recoveredValue53 = ((java.lang.String)(arg0)).replace((java.lang.CharSequence)(recoveredValue51), (java.lang.CharSequence)(recoveredValue52));
         java.lang.String recoveredValue54 = recoveredValue53;
         int recoveredValue55 = 0;
         int recoveredValue56 = 0;
         int recoveredValue57 = 0;
         int recoveredValue58 = ((java.lang.String)(recoveredValue54)).length();
         if (recoveredValue58 != 6) {
            int recoveredValue59 = ((java.lang.String)(recoveredValue54)).length();
            if (recoveredValue59 != 3) {
               com.spire.presentation.packages.sprmqja recoveredValue60 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue55), (int)(recoveredValue56), (int)(recoveredValue57));
               return (com.spire.presentation.packages.sprmqja)(recoveredValue60);
            } else {
               java.lang.StringBuilder recoveredValue62 = new java.lang.StringBuilder();
               char recoveredValue63 = ((java.lang.String)(recoveredValue54)).charAt((int)(0));
               java.lang.String recoveredValue64 = java.lang.Character.toString((char)(recoveredValue63));
               java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue62)).insert((int)(0), (java.lang.String)(recoveredValue64));
               char recoveredValue66 = ((java.lang.String)(recoveredValue54)).charAt((int)(0));
               java.lang.String recoveredValue67 = java.lang.Character.toString((char)(recoveredValue66));
               java.lang.StringBuilder recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue65)).append((java.lang.String)(recoveredValue67));
               java.lang.String recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue68)).toString();
               int recoveredValue70 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue69), (int)(512));
               int recoveredValue71 = recoveredValue70;
               java.lang.StringBuilder recoveredValue73 = new java.lang.StringBuilder();
               char recoveredValue74 = ((java.lang.String)(recoveredValue54)).charAt((int)(1));
               java.lang.String recoveredValue75 = java.lang.Character.toString((char)(recoveredValue74));
               java.lang.StringBuilder recoveredValue76 = ((java.lang.StringBuilder)(recoveredValue73)).insert((int)(0), (java.lang.String)(recoveredValue75));
               char recoveredValue77 = ((java.lang.String)(recoveredValue54)).charAt((int)(1));
               java.lang.String recoveredValue78 = java.lang.Character.toString((char)(recoveredValue77));
               java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue76)).append((java.lang.String)(recoveredValue78));
               java.lang.String recoveredValue80 = ((java.lang.StringBuilder)(recoveredValue79)).toString();
               int recoveredValue81 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue80), (int)(512));
               int recoveredValue82 = recoveredValue81;
               java.lang.StringBuilder recoveredValue84 = new java.lang.StringBuilder();
               char recoveredValue85 = ((java.lang.String)(recoveredValue54)).charAt((int)(2));
               java.lang.String recoveredValue86 = java.lang.Character.toString((char)(recoveredValue85));
               java.lang.StringBuilder recoveredValue87 = ((java.lang.StringBuilder)(recoveredValue84)).insert((int)(0), (java.lang.String)(recoveredValue86));
               char recoveredValue88 = ((java.lang.String)(recoveredValue54)).charAt((int)(2));
               java.lang.String recoveredValue89 = java.lang.Character.toString((char)(recoveredValue88));
               java.lang.StringBuilder recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue87)).append((java.lang.String)(recoveredValue89));
               java.lang.String recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue90)).toString();
               int recoveredValue92 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue91), (int)(512));
               int recoveredValue93 = recoveredValue92;
               com.spire.presentation.packages.sprmqja recoveredValue94 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue71), (int)(recoveredValue82), (int)(recoveredValue93));
               return (com.spire.presentation.packages.sprmqja)(recoveredValue94);
            }
         } else {
            java.lang.String recoveredValue95 = ((java.lang.String)(recoveredValue54)).substring((int)(0), (int)(2));
            int recoveredValue96 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue95), (int)(512));
            int recoveredValue97 = recoveredValue96;
            java.lang.String recoveredValue98 = ((java.lang.String)(recoveredValue54)).substring((int)(2), (int)(4));
            int recoveredValue99 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue98), (int)(512));
            int recoveredValue100 = recoveredValue99;
            java.lang.String recoveredValue101 = ((java.lang.String)(recoveredValue54)).substring((int)(4), (int)(6));
            int recoveredValue102 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue101), (int)(512));
            int recoveredValue103 = recoveredValue102;
            com.spire.presentation.packages.sprmqja recoveredValue104 = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(recoveredValue97), (int)(recoveredValue100), (int)(recoveredValue103));
            return (com.spire.presentation.packages.sprmqja)(recoveredValue104);
         }
      }
   }

   private static java.lang.String spr_u2156__u2590_(com.spire.presentation.packages.sprmqja arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u201D__u233E__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u2156__u233C__uFEFF__u2014_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprmqja)(arg0)).spr_u2018__u233E__uFEFF__u2014_();
      int recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprpkja.spr_u2579__u21C7__uFEFF__u2014_((int)(recoveredValue1), (int)(16));
      java.lang.String recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprpkja.spr_u2579__u21C7__uFEFF__u2014_((int)(recoveredValue3), (int)(16));
      java.lang.String recoveredValue9 = recoveredValue8;
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprpkja.spr_u2579__u21C7__uFEFF__u2014_((int)(recoveredValue5), (int)(16));
      java.lang.String recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((java.lang.String)(recoveredValue7)).length();
      if (recoveredValue12 != 1) {
         int recoveredValue13 = ((java.lang.String)(recoveredValue9)).length();
         if (recoveredValue13 != 1) {
            int recoveredValue14 = ((java.lang.String)(recoveredValue11)).length();
            if (recoveredValue14 != 1) {
               java.lang.StringBuilder recoveredValue16 = new java.lang.StringBuilder();
               java.lang.String recoveredValue17 = "#";
               java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue16)).insert((int)(0), (java.lang.String)(recoveredValue17));
               java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.String)(recoveredValue7));
               java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).append((java.lang.String)(recoveredValue9));
               java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue20)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
               return (java.lang.String)(recoveredValue22);
            } else {
               java.lang.StringBuilder recoveredValue24 = new java.lang.StringBuilder();
               java.lang.String recoveredValue25 = "0";
               java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue24)).insert((int)(0), (java.lang.String)(recoveredValue25));
               java.lang.StringBuilder recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue26)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue27)).toString();
               java.lang.String recoveredValue29 = recoveredValue28;
               java.lang.StringBuilder recoveredValue31 = new java.lang.StringBuilder();
               java.lang.String recoveredValue32 = "#";
               java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue31)).insert((int)(0), (java.lang.String)(recoveredValue32));
               java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue33)).append((java.lang.String)(recoveredValue7));
               java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).append((java.lang.String)(recoveredValue9));
               java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue35)).append((java.lang.String)(recoveredValue29));
               java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
               return (java.lang.String)(recoveredValue37);
            }
         } else {
            java.lang.StringBuilder recoveredValue39 = new java.lang.StringBuilder();
            java.lang.String recoveredValue40 = "0";
            java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue39)).insert((int)(0), (java.lang.String)(recoveredValue40));
            java.lang.StringBuilder recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).append((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue42)).toString();
            java.lang.String recoveredValue44 = recoveredValue43;
            int recoveredValue45 = ((java.lang.String)(recoveredValue11)).length();
            if (recoveredValue45 != 1) {
               java.lang.StringBuilder recoveredValue47 = new java.lang.StringBuilder();
               java.lang.String recoveredValue48 = "#";
               java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue47)).insert((int)(0), (java.lang.String)(recoveredValue48));
               java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue49)).append((java.lang.String)(recoveredValue7));
               java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue50)).append((java.lang.String)(recoveredValue44));
               java.lang.StringBuilder recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue52)).toString();
               return (java.lang.String)(recoveredValue53);
            } else {
               java.lang.StringBuilder recoveredValue55 = new java.lang.StringBuilder();
               java.lang.String recoveredValue56 = "0";
               java.lang.StringBuilder recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue55)).insert((int)(0), (java.lang.String)(recoveredValue56));
               java.lang.StringBuilder recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue57)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue58)).toString();
               java.lang.String recoveredValue60 = recoveredValue59;
               java.lang.StringBuilder recoveredValue62 = new java.lang.StringBuilder();
               java.lang.String recoveredValue63 = "#";
               java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue62)).insert((int)(0), (java.lang.String)(recoveredValue63));
               java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue64)).append((java.lang.String)(recoveredValue7));
               java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue65)).append((java.lang.String)(recoveredValue44));
               java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue66)).append((java.lang.String)(recoveredValue60));
               java.lang.String recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue67)).toString();
               return (java.lang.String)(recoveredValue68);
            }
         }
      } else {
         java.lang.StringBuilder recoveredValue70 = new java.lang.StringBuilder();
         java.lang.String recoveredValue71 = "0";
         java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue70)).insert((int)(0), (java.lang.String)(recoveredValue71));
         java.lang.StringBuilder recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue72)).append((java.lang.String)(recoveredValue7));
         java.lang.String recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue73)).toString();
         java.lang.String recoveredValue75 = recoveredValue74;
         int recoveredValue76 = ((java.lang.String)(recoveredValue9)).length();
         if (recoveredValue76 != 1) {
            int recoveredValue77 = ((java.lang.String)(recoveredValue11)).length();
            if (recoveredValue77 != 1) {
               java.lang.StringBuilder recoveredValue79 = new java.lang.StringBuilder();
               java.lang.String recoveredValue80 = "#";
               java.lang.StringBuilder recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue79)).insert((int)(0), (java.lang.String)(recoveredValue80));
               java.lang.StringBuilder recoveredValue82 = ((java.lang.StringBuilder)(recoveredValue81)).append((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).append((java.lang.String)(recoveredValue9));
               java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue83)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).toString();
               return (java.lang.String)(recoveredValue85);
            } else {
               java.lang.StringBuilder recoveredValue87 = new java.lang.StringBuilder();
               java.lang.String recoveredValue88 = "0";
               java.lang.StringBuilder recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue87)).insert((int)(0), (java.lang.String)(recoveredValue88));
               java.lang.StringBuilder recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue89)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue90)).toString();
               java.lang.String recoveredValue92 = recoveredValue91;
               java.lang.StringBuilder recoveredValue94 = new java.lang.StringBuilder();
               java.lang.String recoveredValue95 = "#";
               java.lang.StringBuilder recoveredValue96 = ((java.lang.StringBuilder)(recoveredValue94)).insert((int)(0), (java.lang.String)(recoveredValue95));
               java.lang.StringBuilder recoveredValue97 = ((java.lang.StringBuilder)(recoveredValue96)).append((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue97)).append((java.lang.String)(recoveredValue9));
               java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue98)).append((java.lang.String)(recoveredValue92));
               java.lang.String recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue99)).toString();
               return (java.lang.String)(recoveredValue100);
            }
         } else {
            java.lang.StringBuilder recoveredValue102 = new java.lang.StringBuilder();
            java.lang.String recoveredValue103 = "0";
            java.lang.StringBuilder recoveredValue104 = ((java.lang.StringBuilder)(recoveredValue102)).insert((int)(0), (java.lang.String)(recoveredValue103));
            java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue104)).append((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue105)).toString();
            java.lang.String recoveredValue107 = recoveredValue106;
            int recoveredValue108 = ((java.lang.String)(recoveredValue11)).length();
            if (recoveredValue108 != 1) {
               java.lang.StringBuilder recoveredValue110 = new java.lang.StringBuilder();
               java.lang.String recoveredValue111 = "#";
               java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue110)).insert((int)(0), (java.lang.String)(recoveredValue111));
               java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue112)).append((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue114 = ((java.lang.StringBuilder)(recoveredValue113)).append((java.lang.String)(recoveredValue107));
               java.lang.StringBuilder recoveredValue115 = ((java.lang.StringBuilder)(recoveredValue114)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue116 = ((java.lang.StringBuilder)(recoveredValue115)).toString();
               return (java.lang.String)(recoveredValue116);
            } else {
               java.lang.StringBuilder recoveredValue118 = new java.lang.StringBuilder();
               java.lang.String recoveredValue119 = "0";
               java.lang.StringBuilder recoveredValue120 = ((java.lang.StringBuilder)(recoveredValue118)).insert((int)(0), (java.lang.String)(recoveredValue119));
               java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue120)).append((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).toString();
               java.lang.String recoveredValue123 = recoveredValue122;
               java.lang.StringBuilder recoveredValue125 = new java.lang.StringBuilder();
               java.lang.String recoveredValue126 = "#";
               java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue125)).insert((int)(0), (java.lang.String)(recoveredValue126));
               java.lang.StringBuilder recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).append((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue128)).append((java.lang.String)(recoveredValue107));
               java.lang.StringBuilder recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue129)).append((java.lang.String)(recoveredValue123));
               java.lang.String recoveredValue131 = ((java.lang.StringBuilder)(recoveredValue130)).toString();
               return (java.lang.String)(recoveredValue131);
            }
         }
      }
   }
}
