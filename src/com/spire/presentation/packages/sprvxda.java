package com.spire.presentation.packages;

public class sprvxda extends sprevda {
   private sprosda spr_u2021_;
   private byte[] spr_u2022_;
   private int spr_u00AE_;
   private boolean spr_u00A9_;
   private static final sprusca spr_u2019_;
   private spraxda spr_u00B6_;
   private sprpbea spr_u201C_;
   private byte[] spr_u2018_;
   private sprgtja spr_u2020_ = new sprgtja();
   private sprpyda spr_u2026_;
   private boolean spr_u203C_;
   private String spr_u201D_;
   private sprpbea spr_u2031_;

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2022_ == null ? null : (byte[])this.spr_u2022_.clone();
   }

   public int spr_u2522__u2500_/* $VF was: spr┢─ */() {
      if (this.spr_u00AE_ == -1) {
         this.spr_u2019__u2013_/* $VF was: spr’– */();
      }

      return this.spr_u00AE_;
   }

   public sprpyda spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2026_;
   }

   public void spr_u2327__u2505_/* $VF was: spr⌧┅ */(String s) {
      this.spr_u2504_/* $VF was: spr┄ */();

      try {
         this.spr_u25A6__u215D_/* $VF was: spr▦⅝ */(s);
      } catch (SecurityException securityexception) {
         throw securityexception;
      } catch (sprcqq sprcqq) {
         this.spr_u00AE_ = 1;
      }
   }

   public boolean spr_u2019__u2013_/* $VF was: spr’– */() {
      if (this.spr_u2022_ == null) {
         this.spr_u00AE_ = 1;
         return false;
      }

      if (this.spr_u00B6_ == null) {
         this.spr_u00AE_ = 7;
         return false;
      }

      if (this.spr_u2031_.spr_u2531__u2042_/* $VF was: spr┱⁂ */() != null && this.spr_u203C_) {
         if (!sprgtja.spr_u215E__u233E__uFEFF__u2014_/* $VF was: spr⅞⌾﻿— */(this.spr_u2020_, sprgtja.spr_u2042_)) {
            if (this.spr_u201C_.spr_u2531__u2042_/* $VF was: spr┱⁂ */() == null || !this.spr_u00A9_) {
               this.spr_u00AE_ = 6;
               return false;
            }

            if (!this.spr_u00B6_.spr_u2595__u215D_/* $VF was: spr▕⅝ */(this.spr_u3027__u2504_/* $VF was: spr〧┄ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
               this.spr_u00AE_ = 4;
               return false;
            }
         } else if (!this.spr_u00B6_.spr_u2243__u215D_/* $VF was: spr≃⅝ */()) {
            this.spr_u00AE_ = 8;
            return false;
         }

         if (this.spr_u00AE_ == -1) {
            this.spr_u00AE_ = 0;
         }

         return true;
      } else {
         this.spr_u00AE_ = 6;
         return false;
      }
   }

   public byte[] spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() {
      return this.spr_u2021_ == null ? null : (byte[])this.spr_u2021_.spr_u2540_/* $VF was: spr╀ */().clone();
   }

   public sprvxda() {
      this.spr_u00AE_ = -1;
      this.spr_u2031_ = new sprpbea();
      this.spr_u201C_ = new sprpbea();
   }

   public sprvxda(String s) {
      this();
      this.spr_u2327__u2505_/* $VF was: spr⌧┅ */(s);
   }

   public sprgtja spr_u3027__u2504_/* $VF was: spr〧┄ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "1.2.840.113549.1.9.3";
      astring[1] = "1.2.840.113549.1.9.4";
      astring[2] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("r'p'u'r'w'r'p8r'q'r'r8");
      astring[3] = sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("YW[W^WYW\\WYW[HYWZWYWYK");
      astring[4] = "1.2.840.113549.1.9.5";
      spr_u2019_ = new sprusca(astring);
   }

   public spraxda spr_u233E__u222C_/* $VF was: spr⌾∬ */() {
      return this.spr_u00B6_;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u201D_;
   }

   private void spr_u2504_() {
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u201D_ = null;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2022_ = null;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2018_ = null;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2021_ = null;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u00B6_ = null;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_ = -1;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_ = ((0 & 1) != 0);
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprpbea recoveredValue0 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprpbea)(recoveredValue0)).spr_u2504_();
      com.spire.presentation.packages.sprpbea recoveredValue1 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
      ((com.spire.presentation.packages.sprpbea)(recoveredValue1)).spr_u2504_();
      com.spire.presentation.packages.sprgtja recoveredValue2 = com.spire.presentation.packages.sprgtja.spr_u2042_;
      com.spire.presentation.packages.sprgtja recoveredValue3 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2020_;
      ((com.spire.presentation.packages.sprgtja)(recoveredValue2)).spr_u2328__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue3));
      return;
   }

   private boolean spr_u25A6__u215D_(java.lang.String arg0) {
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u201D_ = arg0;
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2444__u2504_((java.lang.String)(recoveredValue0));
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u250B__u215D_();
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2022_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2022_;
      if (!(recoveredValue2 != null)) {
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_ = 1;
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprbrda recoveredValue5 = new com.spire.presentation.packages.sprbrda((byte[])((((com.spire.presentation.packages.sprvxda)(this)).spr_u2022_)));
      com.spire.presentation.packages.sprbrda recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprbrda)(recoveredValue5)).spr_u322C__u20DD__uFEFF__u2014_();
      java.lang.String recoveredValue8 = "1.2.840.113549.1.7.2";
      boolean recoveredValue9 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
      if (!((recoveredValue9 ? 1 : 0) != 0)) {
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprkwda recoveredValue12 = new com.spire.presentation.packages.sprkwda((com.spire.presentation.packages.sprosda)((((com.spire.presentation.packages.sprbrda)(recoveredValue6)).spr_uFE34__uFEFF__u2014_())));
      com.spire.presentation.packages.sprkwda recoveredValue13 = recoveredValue12;
      java.lang.String recoveredValue14 = "1.3.6.1.4.1.311.2.1.4";
      com.spire.presentation.packages.sprbrda recoveredValue15 = ((com.spire.presentation.packages.sprkwda)(recoveredValue13)).spr_u2583__u21A0_();
      java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprbrda)(recoveredValue15)).spr_u322C__u20DD__uFEFF__u2014_();
      boolean recoveredValue17 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
      if (!((recoveredValue17 ? 1 : 0) != 0)) {
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprpyda recoveredValue18 = ((com.spire.presentation.packages.sprkwda)(recoveredValue13)).spr_u233B__u2021_();
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_ = recoveredValue18;
      com.spire.presentation.packages.sprbrda recoveredValue19 = ((com.spire.presentation.packages.sprkwda)(recoveredValue13)).spr_u2583__u21A0_();
      com.spire.presentation.packages.sprosda recoveredValue20 = ((com.spire.presentation.packages.sprbrda)(recoveredValue19)).spr_uFE34__uFEFF__u2014_();
      com.spire.presentation.packages.sprosda recoveredValue21 = recoveredValue20;
      com.spire.presentation.packages.sprosda recoveredValue22 = ((com.spire.presentation.packages.sprosda)(recoveredValue20)).spr_u232C__u00A9_((int)(0));
      com.spire.presentation.packages.sprosda recoveredValue23 = ((com.spire.presentation.packages.sprosda)(recoveredValue22)).spr_u232C__u00A9_((int)(1));
      com.spire.presentation.packages.sprosda recoveredValue24 = ((com.spire.presentation.packages.sprosda)(recoveredValue23)).spr_u232C__u00A9_((int)(1));
      ((com.spire.presentation.packages.sprvxda)(this)).spr_u2021_ = recoveredValue24;
      java.lang.Object recoveredValue25 = null;
      com.spire.presentation.packages.sprosda recoveredValue26 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2021_;
      int recoveredValue27 = ((com.spire.presentation.packages.sprosda)(recoveredValue26)).spr_u2031__u2013_();
      switch (recoveredValue27) {
         case 16: {
         java.lang.String recoveredValue28 = "MD5";
         java.lang.Object recoveredValue29 = (java.lang.Object)((java.lang.Object)(recoveredValue25));
         java.lang.String recoveredValue30 = (java.lang.String)(recoveredValue28);
         looprecoveredValue31: while (true) {
            if (0 != 0) {
               java.lang.Object recoveredValue32 = (java.lang.Object)((java.lang.Object)(recoveredValue29));
               java.lang.String recoveredValue33 = (java.lang.String)(recoveredValue30);
               recoveredValue29 = recoveredValue32;
               recoveredValue30 = recoveredValue33;
               continue looprecoveredValue31;
            } else {
               com.spire.presentation.packages.spryhda recoveredValue34 = com.spire.presentation.packages.spryhda.spr_u252D__u215B_((java.lang.String)(recoveredValue30));
               com.spire.presentation.packages.spryhda recoveredValue35 = recoveredValue34;
               byte[] recoveredValue36 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u253E__u215D_((com.spire.presentation.packages.spryhda)(recoveredValue35));
               ((com.spire.presentation.packages.sprvxda)(this)).spr_u2018_ = recoveredValue36;
               ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
               com.spire.presentation.packages.sprosda recoveredValue37 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2021_;
               byte[] recoveredValue38 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2018_;
               boolean recoveredValue39 = ((com.spire.presentation.packages.sprosda)(recoveredValue37)).spr_u2518__u215F_((byte[])(recoveredValue38));
               if ((recoveredValue39 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprosda recoveredValue40 = ((com.spire.presentation.packages.sprosda)(recoveredValue21)).spr_u232C__u00A9_((int)(0));
                  byte[] recoveredValue41 = ((com.spire.presentation.packages.sprosda)(recoveredValue40)).spr_u2540_();
                  ((com.spire.presentation.packages.spryhda)(recoveredValue35)).spr_u250A__u2018_();
                  byte[] recoveredValue42 = ((com.spire.presentation.packages.spryhda)(recoveredValue35)).spr_u2518__u215C_((byte[])(recoveredValue41));
                  byte[] recoveredValue43 = recoveredValue42;
                  boolean recoveredValue44 = this.spr_u215F__u215C_((com.spire.presentation.packages.sprkwda)(recoveredValue13), (byte[])(recoveredValue43), (com.spire.presentation.packages.spryhda)(recoveredValue35));
                  if ((recoveredValue44 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue45 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_;
                     if (!(recoveredValue45 != 0)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_ = 2;
                  com.spire.presentation.packages.sprosda recoveredValue46 = ((com.spire.presentation.packages.sprosda)(recoveredValue21)).spr_u232C__u00A9_((int)(0));
                  byte[] recoveredValue47 = ((com.spire.presentation.packages.sprosda)(recoveredValue46)).spr_u2540_();
                  ((com.spire.presentation.packages.spryhda)(recoveredValue35)).spr_u250A__u2018_();
                  byte[] recoveredValue48 = ((com.spire.presentation.packages.spryhda)(recoveredValue35)).spr_u2518__u215C_((byte[])(recoveredValue47));
                  byte[] recoveredValue49 = recoveredValue48;
                  boolean recoveredValue50 = this.spr_u215F__u215C_((com.spire.presentation.packages.sprkwda)(recoveredValue13), (byte[])(recoveredValue49), (com.spire.presentation.packages.spryhda)(recoveredValue35));
                  if ((recoveredValue50 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue51 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_;
                     if (!(recoveredValue51 != 0)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
         }
         case 20: {
         java.lang.String recoveredValue52 = "SHA1";
         com.spire.presentation.packages.spryhda recoveredValue53 = com.spire.presentation.packages.spryhda.spr_u252D__u215B_((java.lang.String)(recoveredValue52));
         com.spire.presentation.packages.spryhda recoveredValue54 = recoveredValue53;
         byte[] recoveredValue55 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u253E__u215D_((com.spire.presentation.packages.spryhda)(recoveredValue54));
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u2018_ = recoveredValue55;
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
         com.spire.presentation.packages.sprosda recoveredValue56 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2021_;
         byte[] recoveredValue57 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2018_;
         boolean recoveredValue58 = ((com.spire.presentation.packages.sprosda)(recoveredValue56)).spr_u2518__u215F_((byte[])(recoveredValue57));
         if ((recoveredValue58 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprosda recoveredValue59 = ((com.spire.presentation.packages.sprosda)(recoveredValue21)).spr_u232C__u00A9_((int)(0));
            byte[] recoveredValue60 = ((com.spire.presentation.packages.sprosda)(recoveredValue59)).spr_u2540_();
            ((com.spire.presentation.packages.spryhda)(recoveredValue54)).spr_u250A__u2018_();
            byte[] recoveredValue61 = ((com.spire.presentation.packages.spryhda)(recoveredValue54)).spr_u2518__u215C_((byte[])(recoveredValue60));
            byte[] recoveredValue62 = recoveredValue61;
            boolean recoveredValue63 = this.spr_u215F__u215C_((com.spire.presentation.packages.sprkwda)(recoveredValue13), (byte[])(recoveredValue62), (com.spire.presentation.packages.spryhda)(recoveredValue54));
            if ((recoveredValue63 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue64 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_;
               if (!(recoveredValue64 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         } else {
            ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_ = 2;
            com.spire.presentation.packages.sprosda recoveredValue65 = ((com.spire.presentation.packages.sprosda)(recoveredValue21)).spr_u232C__u00A9_((int)(0));
            byte[] recoveredValue66 = ((com.spire.presentation.packages.sprosda)(recoveredValue65)).spr_u2540_();
            ((com.spire.presentation.packages.spryhda)(recoveredValue54)).spr_u250A__u2018_();
            byte[] recoveredValue67 = ((com.spire.presentation.packages.spryhda)(recoveredValue54)).spr_u2518__u215C_((byte[])(recoveredValue66));
            byte[] recoveredValue68 = recoveredValue67;
            boolean recoveredValue69 = this.spr_u215F__u215C_((com.spire.presentation.packages.sprkwda)(recoveredValue13), (byte[])(recoveredValue68), (com.spire.presentation.packages.spryhda)(recoveredValue54));
            if ((recoveredValue69 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue70 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_;
               if (!(recoveredValue70 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
         }
         default: {
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u00AE_ = 5;
         ((com.spire.presentation.packages.sprvxda)(this)).spr_u222C__uFEFF__u2014_();
         return ((0 & 1) != 0);
         }
      }
   }

   private boolean spr_u215F__u215C_(com.spire.presentation.packages.sprkwda arg0, byte[] arg1, com.spire.presentation.packages.spryhda arg2) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      int recoveredValue2 = 0;
      java.lang.String recoveredValue3 = (java.lang.String)((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprosda recoveredValue4 = (com.spire.presentation.packages.sprosda)((com.spire.presentation.packages.sprosda)(recoveredValue1));
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         com.spire.presentation.packages.sprfaea recoveredValue8 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
         com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprfaea)(recoveredValue8)).spr_u252D__u21C6_();
         int recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).size();
         if (recoveredValue6 >= recoveredValue10) {
            java.lang.String recoveredValue11 = "1.3.6.1.4.1.311.2.1.4";
            boolean recoveredValue12 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue3));
            if (!((recoveredValue12 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            if (!(recoveredValue4 != null)) {
               return ((0 & 1) != 0);
            }
            boolean recoveredValue13 = ((com.spire.presentation.packages.sprosda)(recoveredValue4)).spr_u2518__u215F_((byte[])(arg1));
            if (!((recoveredValue13 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            java.lang.String recoveredValue14 = ((com.spire.presentation.packages.spryhda)(arg2)).toString();
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprheia.spr_u2546__u222D__uFEFF__u2014_((java.lang.String)(recoveredValue14));
            java.lang.String recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprosda recoveredValue18 = new com.spire.presentation.packages.sprosda((byte)((byte)(49)));
            com.spire.presentation.packages.sprosda recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprfaea recoveredValue20 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
            com.spire.presentation.packages.sprwvn recoveredValue21 = ((com.spire.presentation.packages.sprfaea)(recoveredValue20)).spr_u252D__u21C6_();
            java.lang.Object[] recoveredValue22 = ((com.spire.presentation.packages.sprwvn)(recoveredValue21)).toArray();
            java.lang.Object[] recoveredValue23 = recoveredValue22;
            int recoveredValue24 = recoveredValue22.length;
            int recoveredValue25 = recoveredValue24;
            int recoveredValue26 = 0;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               if (recoveredValue28 >= recoveredValue25) {
                  ((com.spire.presentation.packages.spryhda)(arg2)).spr_u250A__u2018_();
                  byte[] recoveredValue30 = ((com.spire.presentation.packages.sprosda)(recoveredValue19)).spr_u00A7__u00AC_();
                  byte[] recoveredValue31 = ((com.spire.presentation.packages.spryhda)(arg2)).spr_u2518__u215C_((byte[])(recoveredValue30));
                  byte[] recoveredValue32 = recoveredValue31;
                  com.spire.presentation.packages.sprfaea recoveredValue33 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                  byte[] recoveredValue34 = ((com.spire.presentation.packages.sprfaea)(recoveredValue33)).spr_u2046_();
                  byte[] recoveredValue35 = recoveredValue34;
                  com.spire.presentation.packages.sprfaea recoveredValue36 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                  java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprfaea)(recoveredValue36)).spr_u2121__u21AE_();
                  java.lang.String recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sprfaea recoveredValue39 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                  byte[] recoveredValue40 = ((com.spire.presentation.packages.sprfaea)(recoveredValue39)).spr_u00AC_();
                  byte[] recoveredValue41 = recoveredValue40;
                  com.spire.presentation.packages.sprpyda recoveredValue42 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                  java.util.Iterator recoveredValue43 = ((java.lang.Iterable)(recoveredValue42)).iterator();
                  java.util.Iterator recoveredValue44 = recoveredValue43;
                  looprecoveredValue45: while (true) {
                     boolean recoveredValue46 = ((java.util.Iterator)(recoveredValue44)).hasNext();
                     if ((recoveredValue46 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprfaea recoveredValue47 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                        com.spire.presentation.packages.sprwvn recoveredValue48 = ((com.spire.presentation.packages.sprfaea)(recoveredValue47)).spr_u2529__u21C7_();
                        int recoveredValue49 = ((com.spire.presentation.packages.sprwvn)(recoveredValue48)).size();
                        if (recoveredValue49 != 0) {
                           int recoveredValue50 = 0;
                           int recoveredValue51 = (int)(recoveredValue50);
                           int recoveredValue52 = (int)(0);
                           looprecoveredValue53: while (true) {
                              com.spire.presentation.packages.sprfaea recoveredValue54 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                              com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.sprfaea)(recoveredValue54)).spr_u2529__u21C7_();
                              int recoveredValue56 = ((com.spire.presentation.packages.sprwvn)(recoveredValue55)).size();
                              if (recoveredValue52 >= recoveredValue56) {
                                 boolean recoveredValue57 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_;
                                 if ((recoveredValue57 ? 1 : 0) == 0) {
                                    return ((0 & 1) != 0);
                                 } else {
                                    boolean recoveredValue58 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_;
                                    if (!((recoveredValue58 ? 1 : 0) == 0)) {
                                       return ((1 & 1) != 0);
                                    }
                                    return ((0 & 1) != 0);
                                 }
                              } else {
                                 com.spire.presentation.packages.sprfaea recoveredValue59 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                                 com.spire.presentation.packages.sprwvn recoveredValue60 = ((com.spire.presentation.packages.sprfaea)(recoveredValue59)).spr_u2529__u21C7_();
                                 java.lang.Object recoveredValue61 = ((com.spire.presentation.packages.sprwvn)(recoveredValue60)).spr_u232C__u00A9_((int)(recoveredValue51));
                                 com.spire.presentation.packages.sprosda recoveredValue62 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue61));
                                 com.spire.presentation.packages.sprosda recoveredValue63 = recoveredValue62;
                                 com.spire.presentation.packages.sprosda recoveredValue64 = ((com.spire.presentation.packages.sprosda)(recoveredValue62)).spr_u232C__u00A9_((int)(0));
                                 java.lang.String recoveredValue65 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue64));
                                 java.lang.String recoveredValue66 = recoveredValue65;
                                 java.lang.String recoveredValue67 = "1.2.840.113549.1.9.6";
                                 boolean recoveredValue68 = ((java.lang.String)(recoveredValue65)).equals((java.lang.Object)(recoveredValue67));
                                 joinrecoveredValue69: {
                           if ((recoveredValue68 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue69;
                                 } else {
                                    com.spire.presentation.packages.sprfaea recoveredValue73 = new com.spire.presentation.packages.sprfaea((com.spire.presentation.packages.sprosda)((((com.spire.presentation.packages.sprosda)(recoveredValue63)).spr_u232C__u00A9_((int)(1)))));
                                    com.spire.presentation.packages.sprfaea recoveredValue74 = recoveredValue73;
                                    boolean recoveredValue75 = this.spr_u2153__u215C_((com.spire.presentation.packages.sprfaea)(recoveredValue74), (byte[])(recoveredValue35));
                                    ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_ = recoveredValue75;
                                    
                                    break joinrecoveredValue69;
                                 }
                                 }
                                 int recoveredValue77 = recoveredValue51 + (1);
                                 int recoveredValue78 = (int)(recoveredValue77);
                                 int recoveredValue79 = (int)(recoveredValue77);
                                 recoveredValue51 = recoveredValue78;
                                 recoveredValue52 = recoveredValue79;
                                 continue looprecoveredValue53;
                              }
                           }
                        } else {
                           ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_ = ((1 & 1) != 0);
                           boolean recoveredValue80 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_;
                           if ((recoveredValue80 ? 1 : 0) == 0) {
                              return ((0 & 1) != 0);
                           } else {
                              boolean recoveredValue81 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_;
                              if (!((recoveredValue81 ? 1 : 0) == 0)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue82 = ((java.util.Iterator)(recoveredValue44)).next();
                        com.spire.presentation.packages.spraxda recoveredValue83 = (com.spire.presentation.packages.spraxda)((java.lang.Object)(recoveredValue82));
                        com.spire.presentation.packages.spraxda recoveredValue84 = recoveredValue83;
                        boolean recoveredValue85 = this.spr_u2591__u215D_((java.lang.String)(recoveredValue38), (byte[])(recoveredValue41), (com.spire.presentation.packages.spraxda)(recoveredValue84));
                        if ((recoveredValue85 ? 1 : 0) == 0) {
                           continue looprecoveredValue45;
                        } else {
                           byte[] recoveredValue86 = ((com.spire.presentation.packages.spraxda)(recoveredValue84)).spr_u2157_();
                           int recoveredValue87 = recoveredValue86.length;
                           int recoveredValue88 = recoveredValue35.length;
                           int recoveredValue89 = (recoveredValue88 >> 3);
                           if (recoveredValue87 <= recoveredValue89) {
                              continue looprecoveredValue45;
                           } else {
                              ((com.spire.presentation.packages.sprvxda)(this)).spr_u00B6_ = recoveredValue84;
                              com.spire.presentation.packages.sprrtda recoveredValue90 = ((com.spire.presentation.packages.spraxda)(recoveredValue84)).spr_u244A__u215F_();
                              com.spire.presentation.packages.sprpsha recoveredValue91 = (com.spire.presentation.packages.sprpsha)((java.lang.Object)(recoveredValue90));
                              com.spire.presentation.packages.sprpsha recoveredValue92 = recoveredValue91;
                              boolean recoveredValue93 = ((com.spire.presentation.packages.sprpsha)(recoveredValue91)).spr_u2501__u222D__uFEFF__u2014_((byte[])(recoveredValue32), (java.lang.String)(recoveredValue16), (byte[])(recoveredValue35));
                              if ((recoveredValue93 ? 1 : 0) == 0) {
                                 continue looprecoveredValue45;
                              } else {
                                 com.spire.presentation.packages.sprpbea recoveredValue94 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2031_;
                                 com.spire.presentation.packages.sprpyda recoveredValue95 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                                 ((com.spire.presentation.packages.sprpbea)(recoveredValue94)).spr_u222E__u215D_((com.spire.presentation.packages.sprpyda)(recoveredValue95));
                                 com.spire.presentation.packages.sprpbea recoveredValue96 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2031_;
                                 boolean recoveredValue97 = ((com.spire.presentation.packages.sprpbea)(recoveredValue96)).spr_u00B6__u215E_((com.spire.presentation.packages.spraxda)(recoveredValue84));
                                 ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_ = recoveredValue97;
                                 com.spire.presentation.packages.sprfaea recoveredValue98 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                                 com.spire.presentation.packages.sprwvn recoveredValue99 = ((com.spire.presentation.packages.sprfaea)(recoveredValue98)).spr_u2529__u21C7_();
                                 int recoveredValue100 = ((com.spire.presentation.packages.sprwvn)(recoveredValue99)).size();
                                 if (recoveredValue100 != 0) {
                                    int recoveredValue101 = 0;
                                    int recoveredValue102 = (int)(recoveredValue101);
                                    int recoveredValue103 = (int)(0);
                                    looprecoveredValue104: while (true) {
                                       com.spire.presentation.packages.sprfaea recoveredValue105 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                                       com.spire.presentation.packages.sprwvn recoveredValue106 = ((com.spire.presentation.packages.sprfaea)(recoveredValue105)).spr_u2529__u21C7_();
                                       int recoveredValue107 = ((com.spire.presentation.packages.sprwvn)(recoveredValue106)).size();
                                       if (recoveredValue103 >= recoveredValue107) {
                                          boolean recoveredValue108 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_;
                                          if ((recoveredValue108 ? 1 : 0) == 0) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             boolean recoveredValue109 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_;
                                             if (!((recoveredValue109 ? 1 : 0) == 0)) {
                                                return ((1 & 1) != 0);
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprfaea recoveredValue110 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
                                          com.spire.presentation.packages.sprwvn recoveredValue111 = ((com.spire.presentation.packages.sprfaea)(recoveredValue110)).spr_u2529__u21C7_();
                                          java.lang.Object recoveredValue112 = ((com.spire.presentation.packages.sprwvn)(recoveredValue111)).spr_u232C__u00A9_((int)(recoveredValue102));
                                          com.spire.presentation.packages.sprosda recoveredValue113 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue112));
                                          com.spire.presentation.packages.sprosda recoveredValue114 = recoveredValue113;
                                          com.spire.presentation.packages.sprosda recoveredValue115 = ((com.spire.presentation.packages.sprosda)(recoveredValue113)).spr_u232C__u00A9_((int)(0));
                                          java.lang.String recoveredValue116 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue115));
                                          java.lang.String recoveredValue117 = recoveredValue116;
                                          java.lang.String recoveredValue118 = "1.2.840.113549.1.9.6";
                                          boolean recoveredValue119 = ((java.lang.String)(recoveredValue116)).equals((java.lang.Object)(recoveredValue118));
                                          joinrecoveredValue120: {
                                    if ((recoveredValue119 ? 1 : 0) == 0) {
                                             
                                             break joinrecoveredValue120;
                                          } else {
                                             com.spire.presentation.packages.sprfaea recoveredValue124 = new com.spire.presentation.packages.sprfaea((com.spire.presentation.packages.sprosda)((((com.spire.presentation.packages.sprosda)(recoveredValue114)).spr_u232C__u00A9_((int)(1)))));
                                             com.spire.presentation.packages.sprfaea recoveredValue125 = recoveredValue124;
                                             boolean recoveredValue126 = this.spr_u2153__u215C_((com.spire.presentation.packages.sprfaea)(recoveredValue125), (byte[])(recoveredValue35));
                                             ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_ = recoveredValue126;
                                             
                                             break joinrecoveredValue120;
                                          }
                                          }
                                          int recoveredValue128 = recoveredValue102 + (1);
                                          int recoveredValue129 = (int)(recoveredValue128);
                                          int recoveredValue130 = (int)(recoveredValue128);
                                          recoveredValue102 = recoveredValue129;
                                          recoveredValue103 = recoveredValue130;
                                          continue looprecoveredValue104;
                                       }
                                    }
                                 } else {
                                    ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_ = ((1 & 1) != 0);
                                    boolean recoveredValue131 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u203C_;
                                    if ((recoveredValue131 ? 1 : 0) == 0) {
                                       return ((0 & 1) != 0);
                                    } else {
                                       boolean recoveredValue132 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u00A9_;
                                       if (!((recoveredValue132 ? 1 : 0) == 0)) {
                                          return ((1 & 1) != 0);
                                       }
                                       return ((0 & 1) != 0);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue133 = recoveredValue23[recoveredValue27];
                  java.lang.Object recoveredValue134 = recoveredValue133;
                  int recoveredValue135 = recoveredValue27 + (1);
                  com.spire.presentation.packages.sprosda recoveredValue136 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue134));
                  com.spire.presentation.packages.sprosda recoveredValue137 = ((com.spire.presentation.packages.sprosda)(recoveredValue19)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue136));
                  int recoveredValue138 = (int)(recoveredValue135);
                  int recoveredValue139 = (int)(recoveredValue135);
                  recoveredValue27 = recoveredValue138;
                  recoveredValue28 = recoveredValue139;
                  continue looprecoveredValue29;
               }
            }
         } else {
            com.spire.presentation.packages.sprfaea recoveredValue140 = ((com.spire.presentation.packages.sprkwda)(arg0)).spr_u224B__u215E_();
            com.spire.presentation.packages.sprwvn recoveredValue141 = ((com.spire.presentation.packages.sprfaea)(recoveredValue140)).spr_u252D__u21C6_();
            java.lang.Object recoveredValue142 = ((com.spire.presentation.packages.sprwvn)(recoveredValue141)).spr_u232C__u00A9_((int)(recoveredValue5));
            com.spire.presentation.packages.sprosda recoveredValue143 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue142));
            com.spire.presentation.packages.sprosda recoveredValue144 = recoveredValue143;
            com.spire.presentation.packages.sprosda recoveredValue145 = ((com.spire.presentation.packages.sprosda)(recoveredValue143)).spr_u232C__u00A9_((int)(0));
            java.lang.String recoveredValue146 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue145));
            java.lang.String recoveredValue147 = recoveredValue146;
            com.spire.presentation.packages.sprusca recoveredValue148 = com.spire.presentation.packages.sprvxda.spr_u2019_;
            int recoveredValue149 = ((com.spire.presentation.packages.sprusca)(recoveredValue148)).spr_u2327__u2157_((java.lang.String)(recoveredValue147));
            switch (recoveredValue149) {
               case 0: {
               java.lang.String recoveredValue150 = (java.lang.String)(recoveredValue3);
               com.spire.presentation.packages.sprosda recoveredValue151 = (com.spire.presentation.packages.sprosda)(recoveredValue4);
               com.spire.presentation.packages.sprosda recoveredValue152 = (com.spire.presentation.packages.sprosda)(recoveredValue144);
               looprecoveredValue153: while (true) {
                  if (0 != 0) {
                     java.lang.String recoveredValue154 = (java.lang.String)(recoveredValue150);
                     com.spire.presentation.packages.sprosda recoveredValue155 = (com.spire.presentation.packages.sprosda)(recoveredValue151);
                     com.spire.presentation.packages.sprosda recoveredValue156 = (com.spire.presentation.packages.sprosda)(recoveredValue152);
                     recoveredValue150 = recoveredValue154;
                     recoveredValue151 = recoveredValue155;
                     recoveredValue152 = recoveredValue156;
                     continue looprecoveredValue153;
                  } else {
                     com.spire.presentation.packages.sprosda recoveredValue157 = ((com.spire.presentation.packages.sprosda)(recoveredValue152)).spr_u232C__u00A9_((int)(1));
                     com.spire.presentation.packages.sprosda recoveredValue158 = ((com.spire.presentation.packages.sprosda)(recoveredValue157)).spr_u232C__u00A9_((int)(0));
                     java.lang.String recoveredValue159 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue158));
                     java.lang.String recoveredValue160 = recoveredValue159;
                     int recoveredValue161 = recoveredValue5 + (1);
                     java.lang.String recoveredValue162 = (java.lang.String)(recoveredValue160);
                     com.spire.presentation.packages.sprosda recoveredValue163 = (com.spire.presentation.packages.sprosda)(recoveredValue151);
                     int recoveredValue164 = (int)(recoveredValue161);
                     int recoveredValue165 = (int)(recoveredValue161);
                     recoveredValue3 = recoveredValue162;
                     recoveredValue4 = recoveredValue163;
                     recoveredValue5 = recoveredValue164;
                     recoveredValue6 = recoveredValue165;
                     continue looprecoveredValue7;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprosda recoveredValue166 = ((com.spire.presentation.packages.sprosda)(recoveredValue144)).spr_u232C__u00A9_((int)(1));
               com.spire.presentation.packages.sprosda recoveredValue167 = ((com.spire.presentation.packages.sprosda)(recoveredValue166)).spr_u232C__u00A9_((int)(0));
               com.spire.presentation.packages.sprosda recoveredValue168 = recoveredValue167;
               int recoveredValue169 = recoveredValue5 + (1);
               java.lang.String recoveredValue170 = (java.lang.String)(recoveredValue3);
               com.spire.presentation.packages.sprosda recoveredValue171 = (com.spire.presentation.packages.sprosda)(recoveredValue168);
               int recoveredValue172 = (int)(recoveredValue169);
               int recoveredValue173 = (int)(recoveredValue169);
               recoveredValue3 = recoveredValue170;
               recoveredValue4 = recoveredValue171;
               recoveredValue5 = recoveredValue172;
               recoveredValue6 = recoveredValue173;
               continue looprecoveredValue7;
               }
               case 2: {
               int recoveredValue174 = recoveredValue5 + (1);
               java.lang.String recoveredValue175 = (java.lang.String)(recoveredValue3);
               com.spire.presentation.packages.sprosda recoveredValue176 = (com.spire.presentation.packages.sprosda)(recoveredValue4);
               int recoveredValue177 = (int)(recoveredValue174);
               int recoveredValue178 = (int)(recoveredValue174);
               recoveredValue3 = recoveredValue175;
               recoveredValue4 = recoveredValue176;
               recoveredValue5 = recoveredValue177;
               recoveredValue6 = recoveredValue178;
               continue looprecoveredValue7;
               }
               case 3: {
               int recoveredValue179 = recoveredValue5 + (1);
               java.lang.String recoveredValue180 = (java.lang.String)(recoveredValue3);
               com.spire.presentation.packages.sprosda recoveredValue181 = (com.spire.presentation.packages.sprosda)(recoveredValue4);
               int recoveredValue182 = (int)(recoveredValue179);
               int recoveredValue183 = (int)(recoveredValue179);
               recoveredValue3 = recoveredValue180;
               recoveredValue4 = recoveredValue181;
               recoveredValue5 = recoveredValue182;
               recoveredValue6 = recoveredValue183;
               continue looprecoveredValue7;
               }
               default: {
               int recoveredValue184 = recoveredValue5 + (1);
               java.lang.String recoveredValue185 = (java.lang.String)(recoveredValue3);
               com.spire.presentation.packages.sprosda recoveredValue186 = (com.spire.presentation.packages.sprosda)(recoveredValue4);
               int recoveredValue187 = (int)(recoveredValue184);
               int recoveredValue188 = (int)(recoveredValue184);
               recoveredValue3 = recoveredValue185;
               recoveredValue4 = recoveredValue186;
               recoveredValue5 = recoveredValue187;
               recoveredValue6 = recoveredValue188;
               continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private boolean spr_u2591__u215D_(java.lang.String arg0, byte[] arg1, com.spire.presentation.packages.spraxda arg2) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spraxda)(arg2)).spr_u2594__u215E_();
      boolean recoveredValue1 = ((java.lang.String)(arg0)).equals((java.lang.Object)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue2 = arg1.length;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.spraxda)(arg2)).spr_u00AC_();
      int recoveredValue4 = recoveredValue3.length;
      if (!(recoveredValue2 == recoveredValue4)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue5 = arg1.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = arg1.length;
         if (recoveredValue10 >= recoveredValue12) {
            return ((1 & 1) != 0);
         } else {
            byte recoveredValue13 = arg1[recoveredValue9];
            int recoveredValue14 = recoveredValue8 + (-1);
            int recoveredValue15 = (recoveredValue13 & 255);
            byte[] recoveredValue16 = ((com.spire.presentation.packages.spraxda)(arg2)).spr_u00AC_();
            byte recoveredValue17 = recoveredValue16[recoveredValue14];
            int recoveredValue18 = (recoveredValue17 & 255);
            if (!(recoveredValue15 == recoveredValue18)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue19 = recoveredValue9 + (1);
            int recoveredValue20 = (int)(recoveredValue14);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue19);
            recoveredValue8 = recoveredValue20;
            recoveredValue9 = recoveredValue21;
            recoveredValue10 = recoveredValue22;
            continue looprecoveredValue11;
         }
      }
   }

   private boolean spr_u2153__u215C_(com.spire.presentation.packages.sprfaea arg0, byte[] arg1) {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u201D_();
      if (!(recoveredValue0 == 1)) {
         return ((0 & 1) != 0);
      }
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      int recoveredValue3 = 0;
      java.lang.String recoveredValue4 = (java.lang.String)((java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprosda recoveredValue5 = (com.spire.presentation.packages.sprosda)((com.spire.presentation.packages.sprosda)(recoveredValue2));
      int recoveredValue6 = (int)(recoveredValue3);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u252D__u21C6_();
         int recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).size();
         if (recoveredValue7 >= recoveredValue10) {
            java.lang.String recoveredValue11 = "1.2.840.113549.1.7.1";
            boolean recoveredValue12 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue11));
            if (!((recoveredValue12 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            if (!(recoveredValue5 != null)) {
               return ((0 & 1) != 0);
            }
            java.lang.Object recoveredValue13 = null;
            int recoveredValue14 = ((com.spire.presentation.packages.sprosda)(recoveredValue5)).spr_u2031__u2013_();
            switch ((int)(recoveredValue14)) {
               case 16: {
               java.lang.String recoveredValue15 = "MD5";
               java.lang.Object recoveredValue16 = (java.lang.Object)((java.lang.Object)(recoveredValue13));
               java.lang.String recoveredValue17 = (java.lang.String)(recoveredValue15);
               looprecoveredValue18: while (true) {
                  if (0 != 0) {
                     java.lang.Object recoveredValue19 = (java.lang.Object)((java.lang.Object)(recoveredValue16));
                     java.lang.String recoveredValue20 = (java.lang.String)(recoveredValue17);
                     recoveredValue16 = recoveredValue19;
                     recoveredValue17 = recoveredValue20;
                     continue looprecoveredValue18;
                  } else {
                     java.lang.String recoveredValue21 = recoveredValue17;
                     com.spire.presentation.packages.spryhda recoveredValue22 = com.spire.presentation.packages.spryhda.spr_u252D__u215B_((java.lang.String)(recoveredValue17));
                     com.spire.presentation.packages.spryhda recoveredValue23 = recoveredValue22;
                     byte[] recoveredValue24 = ((com.spire.presentation.packages.spryhda)(recoveredValue23)).spr_u2518__u215C_((byte[])(arg1));
                     boolean recoveredValue25 = ((com.spire.presentation.packages.sprosda)(recoveredValue5)).spr_u2518__u215F_((byte[])(recoveredValue24));
                     if (!((recoveredValue25 ? 1 : 0) != 0)) {
                        return ((0 & 1) != 0);
                     }
                     byte[] recoveredValue26 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2046_();
                     byte[] recoveredValue27 = recoveredValue26;
                     com.spire.presentation.packages.sprosda recoveredValue29 = new com.spire.presentation.packages.sprosda((byte)((byte)(49)));
                     com.spire.presentation.packages.sprosda recoveredValue30 = recoveredValue29;
                     com.spire.presentation.packages.sprwvn recoveredValue31 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u252D__u21C6_();
                     java.lang.Object[] recoveredValue32 = ((com.spire.presentation.packages.sprwvn)(recoveredValue31)).toArray();
                     java.lang.Object[] recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = recoveredValue32.length;
                     int recoveredValue35 = recoveredValue34;
                     int recoveredValue36 = 0;
                     int recoveredValue37 = (int)(recoveredValue36);
                     int recoveredValue38 = (int)(0);
                     looprecoveredValue39: while (true) {
                        if (recoveredValue38 >= recoveredValue35) {
                           byte[] recoveredValue40 = ((com.spire.presentation.packages.sprosda)(recoveredValue30)).spr_u00A7__u00AC_();
                           byte[] recoveredValue41 = ((com.spire.presentation.packages.spryhda)(recoveredValue23)).spr_u2518__u215C_((byte[])(recoveredValue40));
                           byte[] recoveredValue42 = recoveredValue41;
                           java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2121__u21AE_();
                           java.lang.String recoveredValue44 = recoveredValue43;
                           byte[] recoveredValue45 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u00AC_();
                           byte[] recoveredValue46 = recoveredValue45;
                           com.spire.presentation.packages.sprpyda recoveredValue47 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                           java.util.Iterator recoveredValue48 = ((java.lang.Iterable)(recoveredValue47)).iterator();
                           java.util.Iterator recoveredValue49 = recoveredValue48;
                           looprecoveredValue50: while (true) {
                              boolean recoveredValue51 = ((java.util.Iterator)(recoveredValue49)).hasNext();
                              if ((recoveredValue51 ? 1 : 0) == 0) {
                                 return ((0 & 1) != 0);
                              } else {
                                 java.lang.Object recoveredValue52 = ((java.util.Iterator)(recoveredValue49)).next();
                                 com.spire.presentation.packages.spraxda recoveredValue53 = (com.spire.presentation.packages.spraxda)((java.lang.Object)(recoveredValue52));
                                 com.spire.presentation.packages.spraxda recoveredValue54 = recoveredValue53;
                                 boolean recoveredValue55 = this.spr_u2591__u215D_((java.lang.String)(recoveredValue44), (byte[])(recoveredValue46), (com.spire.presentation.packages.spraxda)(recoveredValue54));
                                 if ((recoveredValue55 ? 1 : 0) == 0) {
                                    continue looprecoveredValue50;
                                 } else {
                                    byte[] recoveredValue56 = ((com.spire.presentation.packages.spraxda)(recoveredValue54)).spr_u2157_();
                                    int recoveredValue57 = recoveredValue56.length;
                                    int recoveredValue58 = recoveredValue27.length;
                                    if (recoveredValue57 <= recoveredValue58) {
                                       continue looprecoveredValue50;
                                    } else {
                                       com.spire.presentation.packages.sprrtda recoveredValue59 = ((com.spire.presentation.packages.spraxda)(recoveredValue54)).spr_u244A__u215F_();
                                       com.spire.presentation.packages.sprpsha recoveredValue60 = (com.spire.presentation.packages.sprpsha)((java.lang.Object)(recoveredValue59));
                                       com.spire.presentation.packages.sprpsha recoveredValue61 = recoveredValue60;
                                       com.spire.presentation.packages.sprkvda recoveredValue63 = new com.spire.presentation.packages.sprkvda();
                                       com.spire.presentation.packages.sprkvda recoveredValue64 = recoveredValue63;
                                       com.spire.presentation.packages.sprftha recoveredValue65 = ((com.spire.presentation.packages.sprpsha)(recoveredValue61)).spr_u2593__u215E_((boolean)(((0 & 1) != 0)));
                                       com.spire.presentation.packages.sprftha recoveredValue66 = ((com.spire.presentation.packages.sprftha)(recoveredValue65)).spr_u215C__u2530_();
                                       ((com.spire.presentation.packages.sprkvda)(recoveredValue64)).spr_u2158__u215E_((com.spire.presentation.packages.sprftha)(recoveredValue66));
                                       boolean recoveredValue67 = com.spire.presentation.packages.sproaea.spr_u2247__u215F_((com.spire.presentation.packages.sprrtda)(recoveredValue64), (com.spire.presentation.packages.spryhda)(recoveredValue23), (byte[])(recoveredValue42), (byte[])(recoveredValue27), (boolean)(((1 & 1) != 0)));
                                       if ((recoveredValue67 ? 1 : 0) == 0) {
                                          continue looprecoveredValue50;
                                       } else {
                                          com.spire.presentation.packages.sprpbea recoveredValue68 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                          com.spire.presentation.packages.sprpyda recoveredValue69 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                                          ((com.spire.presentation.packages.sprpbea)(recoveredValue68)).spr_u222E__u215D_((com.spire.presentation.packages.sprpyda)(recoveredValue69));
                                          com.spire.presentation.packages.sprpbea recoveredValue70 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                          boolean recoveredValue71 = ((com.spire.presentation.packages.sprpbea)(recoveredValue70)).spr_u00B6__u215E_((com.spire.presentation.packages.spraxda)(recoveredValue54));
                                          return recoveredValue71;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue72 = recoveredValue33[recoveredValue37];
                           java.lang.Object recoveredValue73 = recoveredValue72;
                           int recoveredValue74 = recoveredValue37 + (1);
                           com.spire.presentation.packages.sprosda recoveredValue75 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue73));
                           com.spire.presentation.packages.sprosda recoveredValue76 = ((com.spire.presentation.packages.sprosda)(recoveredValue30)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue75));
                           int recoveredValue77 = (int)(recoveredValue74);
                           int recoveredValue78 = (int)(recoveredValue74);
                           recoveredValue37 = recoveredValue77;
                           recoveredValue38 = recoveredValue78;
                           continue looprecoveredValue39;
                        }
                     }
                  }
               }
               }
               case 20: {
               java.lang.String recoveredValue79 = "SHA1";
               java.lang.String recoveredValue80 = recoveredValue79;
               com.spire.presentation.packages.spryhda recoveredValue81 = com.spire.presentation.packages.spryhda.spr_u252D__u215B_((java.lang.String)(recoveredValue80));
               com.spire.presentation.packages.spryhda recoveredValue82 = recoveredValue81;
               byte[] recoveredValue83 = ((com.spire.presentation.packages.spryhda)(recoveredValue82)).spr_u2518__u215C_((byte[])(arg1));
               boolean recoveredValue84 = ((com.spire.presentation.packages.sprosda)(recoveredValue5)).spr_u2518__u215F_((byte[])(recoveredValue83));
               if (!((recoveredValue84 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               byte[] recoveredValue85 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2046_();
               byte[] recoveredValue86 = recoveredValue85;
               com.spire.presentation.packages.sprosda recoveredValue88 = new com.spire.presentation.packages.sprosda((byte)((byte)(49)));
               com.spire.presentation.packages.sprosda recoveredValue89 = recoveredValue88;
               com.spire.presentation.packages.sprwvn recoveredValue90 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u252D__u21C6_();
               java.lang.Object[] recoveredValue91 = ((com.spire.presentation.packages.sprwvn)(recoveredValue90)).toArray();
               java.lang.Object[] recoveredValue92 = recoveredValue91;
               int recoveredValue93 = recoveredValue91.length;
               int recoveredValue94 = recoveredValue93;
               int recoveredValue95 = 0;
               int recoveredValue96 = (int)(recoveredValue95);
               int recoveredValue97 = (int)(0);
               looprecoveredValue98: while (true) {
                  if (recoveredValue97 >= recoveredValue94) {
                     byte[] recoveredValue99 = ((com.spire.presentation.packages.sprosda)(recoveredValue89)).spr_u00A7__u00AC_();
                     byte[] recoveredValue100 = ((com.spire.presentation.packages.spryhda)(recoveredValue82)).spr_u2518__u215C_((byte[])(recoveredValue99));
                     byte[] recoveredValue101 = recoveredValue100;
                     java.lang.String recoveredValue102 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2121__u21AE_();
                     java.lang.String recoveredValue103 = recoveredValue102;
                     byte[] recoveredValue104 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u00AC_();
                     byte[] recoveredValue105 = recoveredValue104;
                     com.spire.presentation.packages.sprpyda recoveredValue106 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                     java.util.Iterator recoveredValue107 = ((java.lang.Iterable)(recoveredValue106)).iterator();
                     java.util.Iterator recoveredValue108 = recoveredValue107;
                     looprecoveredValue109: while (true) {
                        boolean recoveredValue110 = ((java.util.Iterator)(recoveredValue108)).hasNext();
                        if ((recoveredValue110 ? 1 : 0) == 0) {
                           return ((0 & 1) != 0);
                        } else {
                           java.lang.Object recoveredValue111 = ((java.util.Iterator)(recoveredValue108)).next();
                           com.spire.presentation.packages.spraxda recoveredValue112 = (com.spire.presentation.packages.spraxda)((java.lang.Object)(recoveredValue111));
                           com.spire.presentation.packages.spraxda recoveredValue113 = recoveredValue112;
                           boolean recoveredValue114 = this.spr_u2591__u215D_((java.lang.String)(recoveredValue103), (byte[])(recoveredValue105), (com.spire.presentation.packages.spraxda)(recoveredValue113));
                           if ((recoveredValue114 ? 1 : 0) == 0) {
                              continue looprecoveredValue109;
                           } else {
                              byte[] recoveredValue115 = ((com.spire.presentation.packages.spraxda)(recoveredValue113)).spr_u2157_();
                              int recoveredValue116 = recoveredValue115.length;
                              int recoveredValue117 = recoveredValue86.length;
                              if (recoveredValue116 <= recoveredValue117) {
                                 continue looprecoveredValue109;
                              } else {
                                 com.spire.presentation.packages.sprrtda recoveredValue118 = ((com.spire.presentation.packages.spraxda)(recoveredValue113)).spr_u244A__u215F_();
                                 com.spire.presentation.packages.sprpsha recoveredValue119 = (com.spire.presentation.packages.sprpsha)((java.lang.Object)(recoveredValue118));
                                 com.spire.presentation.packages.sprpsha recoveredValue120 = recoveredValue119;
                                 com.spire.presentation.packages.sprkvda recoveredValue122 = new com.spire.presentation.packages.sprkvda();
                                 com.spire.presentation.packages.sprkvda recoveredValue123 = recoveredValue122;
                                 com.spire.presentation.packages.sprftha recoveredValue124 = ((com.spire.presentation.packages.sprpsha)(recoveredValue120)).spr_u2593__u215E_((boolean)(((0 & 1) != 0)));
                                 com.spire.presentation.packages.sprftha recoveredValue125 = ((com.spire.presentation.packages.sprftha)(recoveredValue124)).spr_u215C__u2530_();
                                 ((com.spire.presentation.packages.sprkvda)(recoveredValue123)).spr_u2158__u215E_((com.spire.presentation.packages.sprftha)(recoveredValue125));
                                 boolean recoveredValue126 = com.spire.presentation.packages.sproaea.spr_u2247__u215F_((com.spire.presentation.packages.sprrtda)(recoveredValue123), (com.spire.presentation.packages.spryhda)(recoveredValue82), (byte[])(recoveredValue101), (byte[])(recoveredValue86), (boolean)(((1 & 1) != 0)));
                                 if ((recoveredValue126 ? 1 : 0) == 0) {
                                    continue looprecoveredValue109;
                                 } else {
                                    com.spire.presentation.packages.sprpbea recoveredValue127 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                    com.spire.presentation.packages.sprpyda recoveredValue128 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                                    ((com.spire.presentation.packages.sprpbea)(recoveredValue127)).spr_u222E__u215D_((com.spire.presentation.packages.sprpyda)(recoveredValue128));
                                    com.spire.presentation.packages.sprpbea recoveredValue129 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                    boolean recoveredValue130 = ((com.spire.presentation.packages.sprpbea)(recoveredValue129)).spr_u00B6__u215E_((com.spire.presentation.packages.spraxda)(recoveredValue113));
                                    return recoveredValue130;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue131 = recoveredValue92[recoveredValue96];
                     java.lang.Object recoveredValue132 = recoveredValue131;
                     int recoveredValue133 = recoveredValue96 + (1);
                     com.spire.presentation.packages.sprosda recoveredValue134 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue132));
                     com.spire.presentation.packages.sprosda recoveredValue135 = ((com.spire.presentation.packages.sprosda)(recoveredValue89)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue134));
                     int recoveredValue136 = (int)(recoveredValue133);
                     int recoveredValue137 = (int)(recoveredValue133);
                     recoveredValue96 = recoveredValue136;
                     recoveredValue97 = recoveredValue137;
                     continue looprecoveredValue98;
                  }
               }
               }
               default: {
               com.spire.presentation.packages.spryhda recoveredValue138 = com.spire.presentation.packages.spryhda.spr_u252D__u215B_((java.lang.String)((java.lang.String)(recoveredValue13)));
               com.spire.presentation.packages.spryhda recoveredValue139 = recoveredValue138;
               byte[] recoveredValue140 = ((com.spire.presentation.packages.spryhda)(recoveredValue139)).spr_u2518__u215C_((byte[])(arg1));
               boolean recoveredValue141 = ((com.spire.presentation.packages.sprosda)(recoveredValue5)).spr_u2518__u215F_((byte[])(recoveredValue140));
               if (!((recoveredValue141 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               byte[] recoveredValue142 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2046_();
               byte[] recoveredValue143 = recoveredValue142;
               com.spire.presentation.packages.sprosda recoveredValue145 = new com.spire.presentation.packages.sprosda((byte)((byte)(49)));
               com.spire.presentation.packages.sprosda recoveredValue146 = recoveredValue145;
               com.spire.presentation.packages.sprwvn recoveredValue147 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u252D__u21C6_();
               java.lang.Object[] recoveredValue148 = ((com.spire.presentation.packages.sprwvn)(recoveredValue147)).toArray();
               java.lang.Object[] recoveredValue149 = recoveredValue148;
               int recoveredValue150 = recoveredValue148.length;
               int recoveredValue151 = recoveredValue150;
               int recoveredValue152 = 0;
               int recoveredValue153 = (int)(recoveredValue152);
               int recoveredValue154 = (int)(0);
               looprecoveredValue155: while (true) {
                  if (recoveredValue154 >= recoveredValue151) {
                     byte[] recoveredValue156 = ((com.spire.presentation.packages.sprosda)(recoveredValue146)).spr_u00A7__u00AC_();
                     byte[] recoveredValue157 = ((com.spire.presentation.packages.spryhda)(recoveredValue139)).spr_u2518__u215C_((byte[])(recoveredValue156));
                     byte[] recoveredValue158 = recoveredValue157;
                     java.lang.String recoveredValue159 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u2121__u21AE_();
                     java.lang.String recoveredValue160 = recoveredValue159;
                     byte[] recoveredValue161 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u00AC_();
                     byte[] recoveredValue162 = recoveredValue161;
                     com.spire.presentation.packages.sprpyda recoveredValue163 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                     java.util.Iterator recoveredValue164 = ((java.lang.Iterable)(recoveredValue163)).iterator();
                     java.util.Iterator recoveredValue165 = recoveredValue164;
                     looprecoveredValue166: while (true) {
                        boolean recoveredValue167 = ((java.util.Iterator)(recoveredValue165)).hasNext();
                        if ((recoveredValue167 ? 1 : 0) == 0) {
                           return ((0 & 1) != 0);
                        } else {
                           java.lang.Object recoveredValue168 = ((java.util.Iterator)(recoveredValue165)).next();
                           com.spire.presentation.packages.spraxda recoveredValue169 = (com.spire.presentation.packages.spraxda)((java.lang.Object)(recoveredValue168));
                           com.spire.presentation.packages.spraxda recoveredValue170 = recoveredValue169;
                           boolean recoveredValue171 = this.spr_u2591__u215D_((java.lang.String)(recoveredValue160), (byte[])(recoveredValue162), (com.spire.presentation.packages.spraxda)(recoveredValue170));
                           if ((recoveredValue171 ? 1 : 0) == 0) {
                              continue looprecoveredValue166;
                           } else {
                              byte[] recoveredValue172 = ((com.spire.presentation.packages.spraxda)(recoveredValue170)).spr_u2157_();
                              int recoveredValue173 = recoveredValue172.length;
                              int recoveredValue174 = recoveredValue143.length;
                              if (recoveredValue173 <= recoveredValue174) {
                                 continue looprecoveredValue166;
                              } else {
                                 com.spire.presentation.packages.sprrtda recoveredValue175 = ((com.spire.presentation.packages.spraxda)(recoveredValue170)).spr_u244A__u215F_();
                                 com.spire.presentation.packages.sprpsha recoveredValue176 = (com.spire.presentation.packages.sprpsha)((java.lang.Object)(recoveredValue175));
                                 com.spire.presentation.packages.sprpsha recoveredValue177 = recoveredValue176;
                                 com.spire.presentation.packages.sprkvda recoveredValue179 = new com.spire.presentation.packages.sprkvda();
                                 com.spire.presentation.packages.sprkvda recoveredValue180 = recoveredValue179;
                                 com.spire.presentation.packages.sprftha recoveredValue181 = ((com.spire.presentation.packages.sprpsha)(recoveredValue177)).spr_u2593__u215E_((boolean)(((0 & 1) != 0)));
                                 com.spire.presentation.packages.sprftha recoveredValue182 = ((com.spire.presentation.packages.sprftha)(recoveredValue181)).spr_u215C__u2530_();
                                 ((com.spire.presentation.packages.sprkvda)(recoveredValue180)).spr_u2158__u215E_((com.spire.presentation.packages.sprftha)(recoveredValue182));
                                 boolean recoveredValue183 = com.spire.presentation.packages.sproaea.spr_u2247__u215F_((com.spire.presentation.packages.sprrtda)(recoveredValue180), (com.spire.presentation.packages.spryhda)(recoveredValue139), (byte[])(recoveredValue158), (byte[])(recoveredValue143), (boolean)(((1 & 1) != 0)));
                                 if ((recoveredValue183 ? 1 : 0) == 0) {
                                    continue looprecoveredValue166;
                                 } else {
                                    com.spire.presentation.packages.sprpbea recoveredValue184 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                    com.spire.presentation.packages.sprpyda recoveredValue185 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u2026_;
                                    ((com.spire.presentation.packages.sprpbea)(recoveredValue184)).spr_u222E__u215D_((com.spire.presentation.packages.sprpyda)(recoveredValue185));
                                    com.spire.presentation.packages.sprpbea recoveredValue186 = ((com.spire.presentation.packages.sprvxda)(this)).spr_u201C_;
                                    boolean recoveredValue187 = ((com.spire.presentation.packages.sprpbea)(recoveredValue186)).spr_u00B6__u215E_((com.spire.presentation.packages.spraxda)(recoveredValue170));
                                    return recoveredValue187;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue188 = recoveredValue149[recoveredValue153];
                     java.lang.Object recoveredValue189 = recoveredValue188;
                     int recoveredValue190 = recoveredValue153 + (1);
                     com.spire.presentation.packages.sprosda recoveredValue191 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue189));
                     com.spire.presentation.packages.sprosda recoveredValue192 = ((com.spire.presentation.packages.sprosda)(recoveredValue146)).spr_uFE3C__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue191));
                     int recoveredValue193 = (int)(recoveredValue190);
                     int recoveredValue194 = (int)(recoveredValue190);
                     recoveredValue153 = recoveredValue193;
                     recoveredValue154 = recoveredValue194;
                     continue looprecoveredValue155;
                  }
               }
               }
            }
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue195 = ((com.spire.presentation.packages.sprfaea)(arg0)).spr_u252D__u21C6_();
            java.lang.Object recoveredValue196 = ((com.spire.presentation.packages.sprwvn)(recoveredValue195)).spr_u232C__u00A9_((int)(recoveredValue6));
            com.spire.presentation.packages.sprosda recoveredValue197 = (com.spire.presentation.packages.sprosda)((java.lang.Object)(recoveredValue196));
            com.spire.presentation.packages.sprosda recoveredValue198 = recoveredValue197;
            com.spire.presentation.packages.sprosda recoveredValue199 = ((com.spire.presentation.packages.sprosda)(recoveredValue197)).spr_u232C__u00A9_((int)(0));
            java.lang.String recoveredValue200 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue199));
            java.lang.String recoveredValue201 = recoveredValue200;
            com.spire.presentation.packages.sprusca recoveredValue202 = com.spire.presentation.packages.sprvxda.spr_u2019_;
            int recoveredValue203 = ((com.spire.presentation.packages.sprusca)(recoveredValue202)).spr_u2327__u2157_((java.lang.String)(recoveredValue201));
            switch ((int)(recoveredValue203)) {
               case 0: {
               java.lang.String recoveredValue204 = (java.lang.String)(recoveredValue4);
               com.spire.presentation.packages.sprosda recoveredValue205 = (com.spire.presentation.packages.sprosda)(recoveredValue5);
               com.spire.presentation.packages.sprosda recoveredValue206 = (com.spire.presentation.packages.sprosda)(recoveredValue198);
               looprecoveredValue207: while (true) {
                  if (0 != 0) {
                     java.lang.String recoveredValue208 = (java.lang.String)(recoveredValue204);
                     com.spire.presentation.packages.sprosda recoveredValue209 = (com.spire.presentation.packages.sprosda)(recoveredValue205);
                     com.spire.presentation.packages.sprosda recoveredValue210 = (com.spire.presentation.packages.sprosda)(recoveredValue206);
                     recoveredValue204 = recoveredValue208;
                     recoveredValue205 = recoveredValue209;
                     recoveredValue206 = recoveredValue210;
                     continue looprecoveredValue207;
                  } else {
                     com.spire.presentation.packages.sprosda recoveredValue211 = ((com.spire.presentation.packages.sprosda)(recoveredValue206)).spr_u232C__u00A9_((int)(1));
                     com.spire.presentation.packages.sprosda recoveredValue212 = ((com.spire.presentation.packages.sprosda)(recoveredValue211)).spr_u232C__u00A9_((int)(0));
                     java.lang.String recoveredValue213 = com.spire.presentation.packages.sprvuda.spr_u00B6__u215F_((com.spire.presentation.packages.sprosda)(recoveredValue212));
                     java.lang.String recoveredValue214 = recoveredValue213;
                     int recoveredValue215 = recoveredValue6 + (1);
                     java.lang.String recoveredValue216 = (java.lang.String)(recoveredValue214);
                     com.spire.presentation.packages.sprosda recoveredValue217 = (com.spire.presentation.packages.sprosda)(recoveredValue205);
                     int recoveredValue218 = (int)(recoveredValue215);
                     int recoveredValue219 = (int)(recoveredValue215);
                     recoveredValue4 = recoveredValue216;
                     recoveredValue5 = recoveredValue217;
                     recoveredValue6 = recoveredValue218;
                     recoveredValue7 = recoveredValue219;
                     continue looprecoveredValue8;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprosda recoveredValue220 = ((com.spire.presentation.packages.sprosda)(recoveredValue198)).spr_u232C__u00A9_((int)(1));
               com.spire.presentation.packages.sprosda recoveredValue221 = ((com.spire.presentation.packages.sprosda)(recoveredValue220)).spr_u232C__u00A9_((int)(0));
               com.spire.presentation.packages.sprosda recoveredValue222 = recoveredValue221;
               int recoveredValue223 = recoveredValue6 + (1);
               java.lang.String recoveredValue224 = (java.lang.String)(recoveredValue4);
               com.spire.presentation.packages.sprosda recoveredValue225 = (com.spire.presentation.packages.sprosda)(recoveredValue222);
               int recoveredValue226 = (int)(recoveredValue223);
               int recoveredValue227 = (int)(recoveredValue223);
               recoveredValue4 = recoveredValue224;
               recoveredValue5 = recoveredValue225;
               recoveredValue6 = recoveredValue226;
               recoveredValue7 = recoveredValue227;
               continue looprecoveredValue8;
               }
               case 2: case 3: default: {
               int recoveredValue228 = recoveredValue6 + (1);
               java.lang.String recoveredValue229 = (java.lang.String)(recoveredValue4);
               com.spire.presentation.packages.sprosda recoveredValue230 = (com.spire.presentation.packages.sprosda)(recoveredValue5);
               int recoveredValue231 = (int)(recoveredValue228);
               int recoveredValue232 = (int)(recoveredValue228);
               recoveredValue4 = recoveredValue229;
               recoveredValue5 = recoveredValue230;
               recoveredValue6 = recoveredValue231;
               recoveredValue7 = recoveredValue232;
               continue looprecoveredValue8;
               }
               case 4: {
               com.spire.presentation.packages.sprosda recoveredValue233 = ((com.spire.presentation.packages.sprosda)(recoveredValue198)).spr_u232C__u00A9_((int)(1));
               com.spire.presentation.packages.sprosda recoveredValue234 = ((com.spire.presentation.packages.sprosda)(recoveredValue233)).spr_u232C__u00A9_((int)(0));
               com.spire.presentation.packages.sprgtja recoveredValue235 = com.spire.presentation.packages.sprvuda.spr_u2511__u215E_((com.spire.presentation.packages.sprosda)(recoveredValue234));
               ((com.spire.presentation.packages.sprvxda)(this)).spr_u2020_ = recoveredValue235;
               int recoveredValue236 = recoveredValue6 + (1);
               java.lang.String recoveredValue237 = (java.lang.String)(recoveredValue4);
               com.spire.presentation.packages.sprosda recoveredValue238 = (com.spire.presentation.packages.sprosda)(recoveredValue5);
               int recoveredValue239 = (int)(recoveredValue236);
               int recoveredValue240 = (int)(recoveredValue236);
               recoveredValue4 = recoveredValue237;
               recoveredValue5 = recoveredValue238;
               recoveredValue6 = recoveredValue239;
               recoveredValue7 = recoveredValue240;
               continue looprecoveredValue8;
               }
            }
         }
      }
   }
}
