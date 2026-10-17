package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class sprorp {
   public sprstp[] spr_u00B6_;
   private final List<sprstp> spr_u201C_ = new ArrayList<>();
   public int spr_u2018_;
   private int spr_u2020_;
   public int spr_u2026_;
   private final sprsia spr_u203C_;
   public int spr_u201D_;
   private int spr_u2031_;

   public int spr_u2120__u2535_/* $VF was: spr℠┵ */(int i, int j) throws IOException {
      int k;
      if ((k = i & j) < j) {
         return k;
      }

      int l = j;
      byte b0 = 0;

      int i1;
      while (((i1 = this.spr_u2501__u00A9_/* $VF was: spr━© */()) & 128) != 0) {
         int k1 = i1 & 127;
         byte b1 = b0;
         b0 += 7;
         l += k1 << b1;
      }

      int j1;
      return j1 = l + (i1 << b0);
   }

   public int spr_u2013__u2534_/* $VF was: spr–┴ */() {
      return this.spr_u2031_;
   }

   public void spr_u00AC__u2536_/* $VF was: spr¬┶ */() throws IOException {
      while (!this.spr_u203C_.spr_u2550__u00A9_/* $VF was: spr═© */()) {
         int i;
         if ((i = this.spr_u203C_.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) == 128) {
            throw new IOException(sprnkha.spr_u2156__u201C_/* $VF was: spr⅖“ */("1b<i ,e1x<"));
         }

         if ((i & 128) == 128) {
            this.spr_u251E__u2534_/* $VF was: spr┞┴ */(this.spr_u2120__u2535_/* $VF was: spr℠┵ */(i, 127) - 1);
         } else if (i == 64) {
            this.spr_u253F__u2535_/* $VF was: spr┿┵ */();
         } else if ((i & 64) == 64) {
            this.spr_u222B__u2534_/* $VF was: spr∫┴ */(this.spr_u2120__u2535_/* $VF was: spr℠┵ */(i, 63) - 1);
         } else if ((i & 32) == 32) {
            this.spr_u2031_ = this.spr_u2120__u2535_/* $VF was: spr℠┵ */(i, 31);
            if (this.spr_u2031_ < 0 || this.spr_u2031_ > this.spr_u2020_) {
               throw new IOException(
                  new StringBuilder()
                     .insert(
                        0,
                        spreno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           ".\n\u0011\u0005\u000b\r\u0003D\u0003\u001d\t\u0005\n\r\u0004D\u0013\u0005\u0005\b\u0002D\u0014\r\u001d\u0001G\u0011\u0017\u0000\u0006\u0010\u0002D"
                        )
                     )
                     .append(this.spr_u2031_)
                     .toString()
               );
            }

            this.spr_u2517__u2535_/* $VF was: spr┗┵ */();
         } else if (i != 16 && i != 0) {
            this.spr_u222D__u2534_/* $VF was: spr∭┴ */(this.spr_u2120__u2535_/* $VF was: spr℠┵ */(i, 15) - 1);
         } else {
            this.spr_u250D__u2534_/* $VF was: spr┍┴ */();
         }
      }
   }

   public void spr_u2122__u2534_/* $VF was: spr™┴ */(int i) {
      this.spr_u2020_ = i;
      this.spr_u2031_ = i;
      this.spr_u2517__u2535_/* $VF was: spr┗┵ */();
   }

   public sprorp(int i, sprrca sprrca) {
      sprstp[] asprstp = new sprstp[8];
      boolean flag = true;
      this.spr_u00B6_ = asprstp;
      this.spr_u2018_ = this.spr_u00B6_.length - 1;
      this.spr_u201D_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2020_ = i;
      this.spr_u2031_ = i;
      this.spr_u203C_ = sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprrca);
   }

   public List<sprstp> spr_u25A2__u2535_/* $VF was: spr▢┵ */() {
      ArrayList arraylist = new ArrayList<>(this.spr_u201C_);
      this.spr_u201C_.clear();
      return arraylist;
   }

   public sprvrp spr_u2554__u00AC_/* $VF was: spr╔¬ */() throws IOException {
      int i;
      boolean flag = ((i = this.spr_u2501__u00A9_/* $VF was: spr━© */()) & 128) == 128;
      int j = this.spr_u2120__u2535_/* $VF was: spr℠┵ */(i, 127);
      return flag
         ? sprvrp.spr_u2022__u2536_/* $VF was: spr•┶ */(spraup.spr_u2500_/* $VF was: spr─ */().spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(this.spr_u203C_.spr_u2529__u00A9_/* $VF was: spr┩© */(j)))
         : this.spr_u203C_.spr_u232E__u00A9_/* $VF was: spr⌮© */(j);
   }

   private int spr_u2501__u00A9_() throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = this.spr_u203C_;
      byte recoveredValue1 = ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2501__u00A9_();
      int recoveredValue2 = (recoveredValue1 & 255);
      return (int)(recoveredValue2);
   }

   private void spr_u2517__u2535_() {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = this.spr_u2026_;
      if (recoveredValue0 >= recoveredValue1) {
         return;
      } else {
         int recoveredValue2 = this.spr_u2031_;
         if (recoveredValue2 != 0) {
            int recoveredValue3 = this.spr_u2026_;
            int recoveredValue4 = this.spr_u2031_;
            int recoveredValue5 = (recoveredValue3 - recoveredValue4);
            int recoveredValue6 = this.spr_u2476__u2535_((int)(recoveredValue5));
            return;
         } else {
            this.spr_u2539__u2535_();
            return;
         }
      }
   }

   private void spr_u222D__u2534_(int arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprvrp recoveredValue0 = this.spr_u253E__u2019_((int)(arg0));
      com.spire.presentation.packages.sprvrp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvrp recoveredValue2 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue3 = recoveredValue2;
      java.util.List recoveredValue4 = this.spr_u201C_;
      com.spire.presentation.packages.sprstp recoveredValue6 = new com.spire.presentation.packages.sprstp((com.spire.presentation.packages.sprvrp)(recoveredValue1), (com.spire.presentation.packages.sprvrp)(recoveredValue3));
      boolean recoveredValue7 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue6));
      return;
   }

   private void spr_u2539__u2535_() {
      java.util.List recoveredValue0 = this.spr_u201C_;
      ((java.util.List)(recoveredValue0)).clear();
      com.spire.presentation.packages.sprstp[] recoveredValue1 = this.spr_u00B6_;
      java.util.Arrays.fill((java.lang.Object[])(recoveredValue1), (java.lang.Object)(null));
      com.spire.presentation.packages.sprstp[] recoveredValue2 = this.spr_u00B6_;
      int recoveredValue3 = recoveredValue2.length;
      int recoveredValue4 = (recoveredValue3 - 1);
      this.spr_u2018_ = recoveredValue4;
      this.spr_u201D_ = 0;
      this.spr_u2026_ = 0;
      return;
   }

   private void spr_u251E__u2534_(int arg0) throws java.io.IOException {
      boolean recoveredValue0 = this.spr_u2326__u2535_((int)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprstp[] recoveredValue1 = com.spire.presentation.packages.spretp.spr_u2584__u2022_();
         com.spire.presentation.packages.sprstp recoveredValue2 = recoveredValue1[arg0];
         com.spire.presentation.packages.sprstp recoveredValue3 = recoveredValue2;
         java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201C_;
         boolean recoveredValue5 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue3));
         return;
      }
      com.spire.presentation.packages.sprstp[] recoveredValue6 = com.spire.presentation.packages.spretp.spr_u2584__u2022_();
      int recoveredValue7 = recoveredValue6.length;
      int recoveredValue8 = (arg0 - recoveredValue7);
      int recoveredValue9 = this.spr_u215A__u2535_((int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      if (recoveredValue9 < 0) {
         java.io.IOException recoveredValue20 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreno.spr_u2156__u201C_((java.lang.String)((",\u0002\u0005\u0003\u0001\u0015D\u000e\n\u0003\u0001\u001fD\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D"))))))))).append((int)(((arg0 + 1))))))).toString())));
         throw recoveredValue20;
      } else {
         com.spire.presentation.packages.sprstp[] recoveredValue21 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
         int recoveredValue22 = recoveredValue21.length;
         int recoveredValue23 = (recoveredValue22 - 1);
         if (!(recoveredValue10 <= recoveredValue23)) {
            java.io.IOException recoveredValue33 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreno.spr_u2156__u201C_((java.lang.String)((",\u0002\u0005\u0003\u0001\u0015D\u000e\n\u0003\u0001\u001fD\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D"))))))))).append((int)(((arg0 + 1))))))).toString())));
            throw recoveredValue33;
         }
         java.util.List recoveredValue34 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201C_;
         com.spire.presentation.packages.sprstp[] recoveredValue35 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprstp recoveredValue36 = recoveredValue35[recoveredValue10];
         boolean recoveredValue37 = ((java.util.List)(recoveredValue34)).add((java.lang.Object)(recoveredValue36));
         return;
      }
   }

   private void spr_u253F__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.sprvrp recoveredValue0 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue1 = com.spire.presentation.packages.spretp.spr_u215C__u2535_((com.spire.presentation.packages.sprvrp)(recoveredValue0));
      com.spire.presentation.packages.sprvrp recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrp recoveredValue3 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprstp recoveredValue6 = new com.spire.presentation.packages.sprstp((com.spire.presentation.packages.sprvrp)(recoveredValue2), (com.spire.presentation.packages.sprvrp)(recoveredValue4));
      this.spr_u2503__u2535_((int)(-1), (com.spire.presentation.packages.sprstp)(recoveredValue6));
      return;
   }

   private void spr_u222B__u2534_(int arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprvrp recoveredValue0 = this.spr_u253E__u2019_((int)(arg0));
      com.spire.presentation.packages.sprvrp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvrp recoveredValue2 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprstp recoveredValue5 = new com.spire.presentation.packages.sprstp((com.spire.presentation.packages.sprvrp)(recoveredValue1), (com.spire.presentation.packages.sprvrp)(recoveredValue3));
      this.spr_u2503__u2535_((int)(-1), (com.spire.presentation.packages.sprstp)(recoveredValue5));
      return;
   }

   private void spr_u250D__u2534_() throws java.io.IOException {
      com.spire.presentation.packages.sprvrp recoveredValue0 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue1 = com.spire.presentation.packages.spretp.spr_u215C__u2535_((com.spire.presentation.packages.sprvrp)(recoveredValue0));
      com.spire.presentation.packages.sprvrp recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrp recoveredValue3 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2554__u00AC_();
      com.spire.presentation.packages.sprvrp recoveredValue4 = recoveredValue3;
      java.util.List recoveredValue5 = this.spr_u201C_;
      com.spire.presentation.packages.sprstp recoveredValue7 = new com.spire.presentation.packages.sprstp((com.spire.presentation.packages.sprvrp)(recoveredValue2), (com.spire.presentation.packages.sprvrp)(recoveredValue4));
      boolean recoveredValue8 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue7));
      return;
   }

   private boolean spr_u2326__u2535_(int arg0) {
      if (arg0 < 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprstp[] recoveredValue0 = com.spire.presentation.packages.spretp.spr_u2584__u2022_();
         int recoveredValue1 = recoveredValue0.length;
         int recoveredValue2 = (recoveredValue1 - 1);
         if (arg0 > recoveredValue2) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private int spr_u215A__u2535_(int arg0) {
      int recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = (recoveredValue1 + arg0);
      return (int)(recoveredValue2);
   }

   private void spr_u2503__u2535_(int arg0, com.spire.presentation.packages.sprstp arg1) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201C_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).add((java.lang.Object)(arg1));
      int recoveredValue2 = ((com.spire.presentation.packages.sprstp)(arg1)).spr_u203C_;
      int recoveredValue3 = recoveredValue2;
      if (arg0 == -1) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2031_;
         if (recoveredValue3 <= recoveredValue4) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
            int recoveredValue6 = (recoveredValue5 + recoveredValue3);
            int recoveredValue7 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2031_;
            int recoveredValue8 = (recoveredValue6 - recoveredValue7);
            int recoveredValue9 = this.spr_u2476__u2535_((int)(recoveredValue8));
            int recoveredValue10 = recoveredValue9;
            if (arg0 != -1) {
               int recoveredValue11 = this.spr_u215A__u2535_((int)(arg0));
               int recoveredValue12 = (recoveredValue11 + recoveredValue10);
               int recoveredValue13 = (arg0 + recoveredValue12);
               int recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprstp[] recoveredValue15 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               ((java.lang.Object[])(recoveredValue15))[recoveredValue14] = arg1;
               int recoveredValue16 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
               int recoveredValue17 = (recoveredValue16 + recoveredValue3);
               ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue17;
               return;
            } else {
               int recoveredValue18 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
               int recoveredValue19 = (recoveredValue18 + 1);
               com.spire.presentation.packages.sprstp[] recoveredValue20 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               int recoveredValue21 = recoveredValue20.length;
               if (recoveredValue19 <= recoveredValue21) {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue23 = (recoveredValue22 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue23;
                  int recoveredValue24 = recoveredValue22;
                  com.spire.presentation.packages.sprstp[] recoveredValue25 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  ((java.lang.Object[])(recoveredValue25))[recoveredValue24] = arg1;
                  int recoveredValue26 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  int recoveredValue27 = (recoveredValue26 + 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_ = recoveredValue27;
                  int recoveredValue28 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
                  int recoveredValue29 = (recoveredValue28 + recoveredValue3);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue29;
                  return;
               } else {
                  com.spire.presentation.packages.sprstp[] recoveredValue30 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue31 = recoveredValue30.length;
                  int recoveredValue32 = (recoveredValue31 * 2);
                  com.spire.presentation.packages.sprstp[] recoveredValue33 = new com.spire.presentation.packages.sprstp[recoveredValue32];
                  com.spire.presentation.packages.sprstp[] recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprstp[] recoveredValue35 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprstp[] recoveredValue36 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue37 = recoveredValue36.length;
                  com.spire.presentation.packages.sprstp[] recoveredValue38 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue39 = recoveredValue38.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue35), (int)(0), (java.lang.Object)(recoveredValue34), (int)(recoveredValue37), (int)(recoveredValue39));
                  com.spire.presentation.packages.sprstp[] recoveredValue40 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue41 = recoveredValue40.length;
                  int recoveredValue42 = (recoveredValue41 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue42;
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_ = recoveredValue34;
                  int recoveredValue43 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue44 = (recoveredValue43 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue44;
                  int recoveredValue45 = recoveredValue43;
                  com.spire.presentation.packages.sprstp[] recoveredValue46 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  ((java.lang.Object[])(recoveredValue46))[recoveredValue45] = arg1;
                  int recoveredValue47 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  int recoveredValue48 = (recoveredValue47 + 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_ = recoveredValue48;
                  int recoveredValue49 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
                  int recoveredValue50 = (recoveredValue49 + recoveredValue3);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue50;
                  return;
               }
            }
         } else {
            this.spr_u2539__u2535_();
            return;
         }
      } else {
         com.spire.presentation.packages.sprstp[] recoveredValue51 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
         int recoveredValue52 = this.spr_u215A__u2535_((int)(arg0));
         com.spire.presentation.packages.sprstp recoveredValue53 = recoveredValue51[recoveredValue52];
         int recoveredValue54 = ((com.spire.presentation.packages.sprstp)(recoveredValue53)).spr_u203C_;
         int recoveredValue55 = (recoveredValue3 - recoveredValue54);
         int recoveredValue56 = recoveredValue55;
         int recoveredValue57 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2031_;
         if (recoveredValue56 <= recoveredValue57) {
            int recoveredValue58 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
            int recoveredValue59 = (recoveredValue58 + recoveredValue56);
            int recoveredValue60 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2031_;
            int recoveredValue61 = (recoveredValue59 - recoveredValue60);
            int recoveredValue62 = this.spr_u2476__u2535_((int)(recoveredValue61));
            int recoveredValue63 = recoveredValue62;
            if (arg0 != -1) {
               int recoveredValue64 = this.spr_u215A__u2535_((int)(arg0));
               int recoveredValue65 = (recoveredValue64 + recoveredValue63);
               int recoveredValue66 = (arg0 + recoveredValue65);
               int recoveredValue67 = recoveredValue66;
               com.spire.presentation.packages.sprstp[] recoveredValue68 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               ((java.lang.Object[])(recoveredValue68))[recoveredValue67] = arg1;
               int recoveredValue69 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
               int recoveredValue70 = (recoveredValue69 + recoveredValue56);
               ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue70;
               return;
            } else {
               int recoveredValue71 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
               int recoveredValue72 = (recoveredValue71 + 1);
               com.spire.presentation.packages.sprstp[] recoveredValue73 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               int recoveredValue74 = recoveredValue73.length;
               if (recoveredValue72 <= recoveredValue74) {
                  int recoveredValue75 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue76 = (recoveredValue75 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue76;
                  int recoveredValue77 = recoveredValue75;
                  com.spire.presentation.packages.sprstp[] recoveredValue78 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  ((java.lang.Object[])(recoveredValue78))[recoveredValue77] = arg1;
                  int recoveredValue79 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  int recoveredValue80 = (recoveredValue79 + 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_ = recoveredValue80;
                  int recoveredValue81 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
                  int recoveredValue82 = (recoveredValue81 + recoveredValue56);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue82;
                  return;
               } else {
                  com.spire.presentation.packages.sprstp[] recoveredValue83 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue84 = recoveredValue83.length;
                  int recoveredValue85 = (recoveredValue84 * 2);
                  com.spire.presentation.packages.sprstp[] recoveredValue86 = new com.spire.presentation.packages.sprstp[recoveredValue85];
                  com.spire.presentation.packages.sprstp[] recoveredValue87 = recoveredValue86;
                  com.spire.presentation.packages.sprstp[] recoveredValue88 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprstp[] recoveredValue89 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue90 = recoveredValue89.length;
                  com.spire.presentation.packages.sprstp[] recoveredValue91 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue92 = recoveredValue91.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue88), (int)(0), (java.lang.Object)(recoveredValue87), (int)(recoveredValue90), (int)(recoveredValue92));
                  com.spire.presentation.packages.sprstp[] recoveredValue93 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue94 = recoveredValue93.length;
                  int recoveredValue95 = (recoveredValue94 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue95;
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_ = recoveredValue87;
                  int recoveredValue96 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue97 = (recoveredValue96 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue97;
                  int recoveredValue98 = recoveredValue96;
                  com.spire.presentation.packages.sprstp[] recoveredValue99 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  ((java.lang.Object[])(recoveredValue99))[recoveredValue98] = arg1;
                  int recoveredValue100 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  int recoveredValue101 = (recoveredValue100 + 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_ = recoveredValue101;
                  int recoveredValue102 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
                  int recoveredValue103 = (recoveredValue102 + recoveredValue56);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue103;
                  return;
               }
            }
         } else {
            this.spr_u2539__u2535_();
            return;
         }
      }
   }

   private com.spire.presentation.packages.sprvrp spr_u253E__u2019_(int arg0) {
      boolean recoveredValue0 = this.spr_u2326__u2535_((int)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprstp[] recoveredValue1 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprstp[] recoveredValue2 = com.spire.presentation.packages.spretp.spr_u2584__u2022_();
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = (arg0 - recoveredValue3);
         int recoveredValue5 = this.spr_u215A__u2535_((int)(recoveredValue4));
         com.spire.presentation.packages.sprstp recoveredValue6 = recoveredValue1[recoveredValue5];
         com.spire.presentation.packages.sprvrp recoveredValue7 = ((com.spire.presentation.packages.sprstp)(recoveredValue6)).spr_u00B6_;
         return (com.spire.presentation.packages.sprvrp)(recoveredValue7);
      } else {
         com.spire.presentation.packages.sprstp[] recoveredValue8 = com.spire.presentation.packages.spretp.spr_u2584__u2022_();
         com.spire.presentation.packages.sprstp recoveredValue9 = recoveredValue8[arg0];
         com.spire.presentation.packages.sprvrp recoveredValue10 = ((com.spire.presentation.packages.sprstp)(recoveredValue9)).spr_u00B6_;
         return (com.spire.presentation.packages.sprvrp)(recoveredValue10);
      }
   }

   private int spr_u2476__u2535_(int arg0) {
      int recoveredValue0 = 0;
      if (arg0 <= 0) {
         return (int)(recoveredValue0);
      } else {
         com.spire.presentation.packages.sprstp[] recoveredValue1 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
         int recoveredValue2 = recoveredValue1.length;
         int recoveredValue3 = (recoveredValue2 - 1);
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (int)(arg0);
         int recoveredValue6 = (int)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue4);
         int recoveredValue8 = (int)(recoveredValue3);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
            if (recoveredValue8 < recoveredValue10) {
               com.spire.presentation.packages.sprstp[] recoveredValue11 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
               int recoveredValue13 = (recoveredValue12 + 1);
               com.spire.presentation.packages.sprstp[] recoveredValue14 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
               int recoveredValue16 = (recoveredValue15 + 1);
               int recoveredValue17 = (recoveredValue16 + recoveredValue6);
               int recoveredValue18 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(recoveredValue13), (java.lang.Object)(recoveredValue14), (int)(recoveredValue17), (int)(recoveredValue18));
               int recoveredValue19 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
               int recoveredValue20 = (recoveredValue19 + recoveredValue6);
               ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue20;
               return (int)(recoveredValue6);
            } else {
               if (recoveredValue5 <= 0) {
                  com.spire.presentation.packages.sprstp[] recoveredValue21 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue23 = (recoveredValue22 + 1);
                  com.spire.presentation.packages.sprstp[] recoveredValue24 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  int recoveredValue25 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue26 = (recoveredValue25 + 1);
                  int recoveredValue27 = (recoveredValue26 + recoveredValue6);
                  int recoveredValue28 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue21), (int)(recoveredValue23), (java.lang.Object)(recoveredValue24), (int)(recoveredValue27), (int)(recoveredValue28));
                  int recoveredValue29 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_;
                  int recoveredValue30 = (recoveredValue29 + recoveredValue6);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2018_ = recoveredValue30;
                  return (int)(recoveredValue6);
               } else {
                  com.spire.presentation.packages.sprstp[] recoveredValue31 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprstp recoveredValue32 = recoveredValue31[recoveredValue7];
                  int recoveredValue33 = ((com.spire.presentation.packages.sprstp)(recoveredValue32)).spr_u203C_;
                  int recoveredValue34 = (recoveredValue5 - recoveredValue33);
                  int recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprstp[] recoveredValue37 = ((com.spire.presentation.packages.sprorp)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprstp recoveredValue38 = recoveredValue37[recoveredValue7];
                  int recoveredValue39 = ((com.spire.presentation.packages.sprstp)(recoveredValue38)).spr_u203C_;
                  int recoveredValue40 = (recoveredValue36 - recoveredValue39);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u2026_ = recoveredValue40;
                  int recoveredValue41 = ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_;
                  int recoveredValue42 = recoveredValue6 + (1);
                  int recoveredValue43 = (recoveredValue41 - 1);
                  ((com.spire.presentation.packages.sprorp)(this)).spr_u201D_ = recoveredValue43;
                  int recoveredValue44 = recoveredValue7 + (-1);
                  int recoveredValue45 = (int)(recoveredValue35);
                  int recoveredValue46 = (int)(recoveredValue42);
                  int recoveredValue47 = (int)(recoveredValue44);
                  int recoveredValue48 = (int)(recoveredValue44);
                  recoveredValue5 = recoveredValue45;
                  recoveredValue6 = recoveredValue46;
                  recoveredValue7 = recoveredValue47;
                  recoveredValue8 = recoveredValue48;
                  continue looprecoveredValue9;
               }
            }
         }
      }
   }
}
