package com.spire.presentation.packages;


import com.spire.presentation.packages.sprark;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.spresk;
import com.spire.presentation.packages.sprgxk;
import com.spire.presentation.packages.sprirk;
import com.spire.presentation.packages.sprjcz;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprluk;
import com.spire.presentation.packages.sprlxg;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprot;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqrk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprzu;
public class sprgbl implements sprzu {
   private byte[] spr_u2021_;
   private spresk spr_u2022_;
   private byte[] spr_u00AE_;
   private sprirk spr_u00A9_;
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private boolean spr_u201C_;
   private final int spr_u2018_;
   private sprmr spr_u2020_;
   private spresk spr_u2026_ = new spresk();
   private sprot spr_u203C_;
   private long[] spr_u201D_;
   private static final int spr_u2031_ = 64;

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      this.spr_u2022_.write(i);
      return 0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      sprtpk sprtpk;
      sprgbl sprgbl;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxk;
         byte[] abyte = (sprtxk = (sprtxk)sprbj).spr_u2587__u2013_/* $VF was: spr▇– */();
         int j = this.spr_u2021_.length - abyte.length;
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2021_, (byte)0);
         System.arraycopy(abyte, 0, this.spr_u2021_, j, abyte.length);
         this.spr_u2019_ = sprtxk.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int k;
         if ((k = sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 64 || k > this.spr_u2018_ << 3 || (k & 7) != 0) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?a\u0000n\u001af\u0012/\u0000n\u001az\u0013/\u0010`\u0004/;N5/\u0005f\fjL/"))
                  .append(k)
                  .toString()
            );
         }

         this.spr_u00B6_ = k >>> 3;
         sprtpk = sprtxk.spr_u2447_/* $VF was: spr⑇ */();
         if (this.spr_u2019_ != null) {
            this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2019_, 0, this.spr_u2019_.length);
         }

         sprgbl = this;
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("s.L!V)^`J!H!W%N%H`J!I3_$"));
         }

         sprkpk sprkpk;
         byte[] abyte1 = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         int l = this.spr_u2021_.length - abyte1.length;
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2021_, (byte)0);
         System.arraycopy(abyte1, 0, this.spr_u2021_, l, abyte1.length);
         this.spr_u2019_ = null;
         this.spr_u00B6_ = this.spr_u2018_;
         sprtpk = (sprtpk)sprkpk.spr_u25D1_/* $VF was: spr◑ */();
         sprgbl = this;
      }

      byte[] abyte2 = new byte[this.spr_u2018_];
      boolean flag = true;
      sprgbl.spr_u00AE_ = abyte2;
      boolean flag1 = true;
      this.spr_u00A9_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprkpk(sprtpk, this.spr_u2021_));
      this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) throws java.lang.IllegalStateException, com.spire.presentation.packages.sprull {
      com.spire.presentation.packages.spresk recoveredValue0 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
      int recoveredValue1 = ((com.spire.presentation.packages.spresk)(recoveredValue0)).size();
      int recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
      if ((recoveredValue3 ? 1 : 0) != 0) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2018_;
         byte[] recoveredValue5 = new byte[recoveredValue4];
         byte[] recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprmr recoveredValue7 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2020_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprmr)(recoveredValue7)).spr_u2543_((byte[])(recoveredValue6), (int)(0), (byte[])(recoveredValue6), (int)(0));
         int recoveredValue9 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2018_;
         int recoveredValue10 = (recoveredValue9 >>> 3);
         long[] recoveredValue11 = new long[recoveredValue10];
         long[] recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprpxe.spr_u2243__u2021_((byte[])(recoveredValue6), (int)(0), (long[])(recoveredValue12));
         com.spire.presentation.packages.sprot recoveredValue13 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprot)(recoveredValue13)).spr_u2157__u2013_((long[])(recoveredValue12));
         com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue6), (byte)((byte)(0)));
         com.spire.presentation.packages.sproze.spr_u257A__u201D_((long[])(recoveredValue12), (long)(0L));
         com.spire.presentation.packages.spresk recoveredValue14 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2026_;
         int recoveredValue15 = ((com.spire.presentation.packages.spresk)(recoveredValue14)).size();
         int recoveredValue16 = recoveredValue15;
         if (recoveredValue16 <= 0) {
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
            if ((recoveredValue17 ? 1 : 0) == 0) {
               int recoveredValue18 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue19 = (recoveredValue2 - recoveredValue18);
               int recoveredValue20 = recoveredValue19;
               int recoveredValue21 = arg0.length;
               int recoveredValue22 = (recoveredValue21 - arg1);
               if (!(recoveredValue22 >= recoveredValue20)) {
                  com.spire.presentation.packages.sprwjl recoveredValue26 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("@\u0003{\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"))))));
                  throw recoveredValue26;
               }
               com.spire.presentation.packages.spresk recoveredValue27 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue28 = ((com.spire.presentation.packages.spresk)(recoveredValue27)).spr_u2157__uFE3B_();
               this.spr_u2120__u2446_((byte[])(recoveredValue28), (int)(0), (int)(recoveredValue20), (int)(recoveredValue16));
               com.spire.presentation.packages.sprirk recoveredValue29 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue30 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue31 = ((com.spire.presentation.packages.spresk)(recoveredValue30)).spr_u2157__uFE3B_();
               int recoveredValue32 = ((com.spire.presentation.packages.sprirk)(recoveredValue29)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue31), (int)(0), (int)(recoveredValue20), (byte[])(arg0), (int)(arg1));
               int recoveredValue33 = recoveredValue32;
               com.spire.presentation.packages.sprirk recoveredValue34 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue35 = (arg1 + recoveredValue33);
               int recoveredValue36 = ((com.spire.presentation.packages.sprirk)(recoveredValue34)).spr_u257E_((byte[])(arg0), (int)(recoveredValue35));
               int recoveredValue37 = (recoveredValue32 + recoveredValue36);
               int recoveredValue38 = recoveredValue37;
               byte[] recoveredValue39 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue39 != null)) {
                  java.lang.IllegalStateException recoveredValue43 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue43;
               }
               boolean recoveredValue44 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue44 ? 1 : 0) == 0)) {
                  byte[] recoveredValue45 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue46 = (arg1 + recoveredValue38);
                  int recoveredValue47 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue45), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue46), (int)(recoveredValue47));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue48 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue49 = (recoveredValue38 + recoveredValue48);
                  return (int)(recoveredValue49);
               }
               int recoveredValue50 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue51 = new byte[recoveredValue50];
               byte[] recoveredValue52 = recoveredValue51;
               com.spire.presentation.packages.spresk recoveredValue53 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue54 = ((com.spire.presentation.packages.spresk)(recoveredValue53)).spr_u2157__uFE3B_();
               int recoveredValue55 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue56 = (recoveredValue2 - recoveredValue55);
               int recoveredValue57 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue54), (int)(recoveredValue56), (java.lang.Object)(recoveredValue52), (int)(0), (int)(recoveredValue57));
               int recoveredValue58 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue59 = new byte[recoveredValue58];
               byte[] recoveredValue60 = recoveredValue59;
               byte[] recoveredValue61 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue62 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue61), (int)(0), (java.lang.Object)(recoveredValue60), (int)(0), (int)(recoveredValue62));
               boolean recoveredValue63 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue52), (byte[])(recoveredValue60));
               if (!((recoveredValue63 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue67 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue67;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue38);
            } else {
               int recoveredValue68 = arg0.length;
               int recoveredValue69 = (recoveredValue68 - arg1);
               int recoveredValue70 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue71 = (recoveredValue69 - recoveredValue70);
               if (!(recoveredValue71 >= recoveredValue2)) {
                  com.spire.presentation.packages.sprwjl recoveredValue75 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("\u000fO4J5N`X5\\&_2\u001a4U/\u001a3R/H4"))))));
                  throw recoveredValue75;
               }
               com.spire.presentation.packages.sprirk recoveredValue76 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue77 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue78 = ((com.spire.presentation.packages.spresk)(recoveredValue77)).spr_u2157__uFE3B_();
               int recoveredValue79 = ((com.spire.presentation.packages.sprirk)(recoveredValue76)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue78), (int)(0), (int)(recoveredValue2), (byte[])(arg0), (int)(arg1));
               int recoveredValue80 = recoveredValue79;
               com.spire.presentation.packages.sprirk recoveredValue81 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue82 = (arg1 + recoveredValue80);
               int recoveredValue83 = ((com.spire.presentation.packages.sprirk)(recoveredValue81)).spr_u257E_((byte[])(arg0), (int)(recoveredValue82));
               int recoveredValue84 = (recoveredValue79 + recoveredValue83);
               int recoveredValue85 = recoveredValue84;
               this.spr_u2120__u2446_((byte[])(arg0), (int)(arg1), (int)(recoveredValue2), (int)(recoveredValue16));
               byte[] recoveredValue86 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue86 != null)) {
                  java.lang.IllegalStateException recoveredValue90 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue90;
               }
               boolean recoveredValue91 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue91 ? 1 : 0) == 0)) {
                  byte[] recoveredValue92 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue93 = (arg1 + recoveredValue85);
                  int recoveredValue94 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue92), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue93), (int)(recoveredValue94));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue95 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue96 = (recoveredValue85 + recoveredValue95);
                  return (int)(recoveredValue96);
               }
               int recoveredValue97 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue98 = new byte[recoveredValue97];
               byte[] recoveredValue99 = recoveredValue98;
               com.spire.presentation.packages.spresk recoveredValue100 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue101 = ((com.spire.presentation.packages.spresk)(recoveredValue100)).spr_u2157__uFE3B_();
               int recoveredValue102 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue103 = (recoveredValue2 - recoveredValue102);
               int recoveredValue104 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue101), (int)(recoveredValue103), (java.lang.Object)(recoveredValue99), (int)(0), (int)(recoveredValue104));
               int recoveredValue105 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue106 = new byte[recoveredValue105];
               byte[] recoveredValue107 = recoveredValue106;
               byte[] recoveredValue108 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue109 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue108), (int)(0), (java.lang.Object)(recoveredValue107), (int)(0), (int)(recoveredValue109));
               boolean recoveredValue110 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue99), (byte[])(recoveredValue107));
               if (!((recoveredValue110 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue114 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue114;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue85);
            }
         } else {
            com.spire.presentation.packages.spresk recoveredValue115 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2026_;
            byte[] recoveredValue116 = ((com.spire.presentation.packages.spresk)(recoveredValue115)).spr_u2157__uFE3B_();
            this.spr_u2159__u2446_((byte[])(recoveredValue116), (int)(0), (int)(recoveredValue16));
            boolean recoveredValue117 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
            if ((recoveredValue117 ? 1 : 0) == 0) {
               int recoveredValue118 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue119 = (recoveredValue2 - recoveredValue118);
               int recoveredValue120 = recoveredValue119;
               int recoveredValue121 = arg0.length;
               int recoveredValue122 = (recoveredValue121 - arg1);
               if (!(recoveredValue122 >= recoveredValue120)) {
                  com.spire.presentation.packages.sprwjl recoveredValue126 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("@\u0003{\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"))))));
                  throw recoveredValue126;
               }
               com.spire.presentation.packages.spresk recoveredValue127 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue128 = ((com.spire.presentation.packages.spresk)(recoveredValue127)).spr_u2157__uFE3B_();
               this.spr_u2120__u2446_((byte[])(recoveredValue128), (int)(0), (int)(recoveredValue120), (int)(recoveredValue16));
               com.spire.presentation.packages.sprirk recoveredValue129 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue130 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue131 = ((com.spire.presentation.packages.spresk)(recoveredValue130)).spr_u2157__uFE3B_();
               int recoveredValue132 = ((com.spire.presentation.packages.sprirk)(recoveredValue129)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue131), (int)(0), (int)(recoveredValue120), (byte[])(arg0), (int)(arg1));
               int recoveredValue133 = recoveredValue132;
               com.spire.presentation.packages.sprirk recoveredValue134 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue135 = (arg1 + recoveredValue133);
               int recoveredValue136 = ((com.spire.presentation.packages.sprirk)(recoveredValue134)).spr_u257E_((byte[])(arg0), (int)(recoveredValue135));
               int recoveredValue137 = (recoveredValue132 + recoveredValue136);
               int recoveredValue138 = recoveredValue137;
               byte[] recoveredValue139 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue139 != null)) {
                  java.lang.IllegalStateException recoveredValue143 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue143;
               }
               boolean recoveredValue144 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue144 ? 1 : 0) == 0)) {
                  byte[] recoveredValue145 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue146 = (arg1 + recoveredValue138);
                  int recoveredValue147 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue145), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue146), (int)(recoveredValue147));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue148 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue149 = (recoveredValue138 + recoveredValue148);
                  return (int)(recoveredValue149);
               }
               int recoveredValue150 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue151 = new byte[recoveredValue150];
               byte[] recoveredValue152 = recoveredValue151;
               com.spire.presentation.packages.spresk recoveredValue153 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue154 = ((com.spire.presentation.packages.spresk)(recoveredValue153)).spr_u2157__uFE3B_();
               int recoveredValue155 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue156 = (recoveredValue2 - recoveredValue155);
               int recoveredValue157 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue154), (int)(recoveredValue156), (java.lang.Object)(recoveredValue152), (int)(0), (int)(recoveredValue157));
               int recoveredValue158 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue159 = new byte[recoveredValue158];
               byte[] recoveredValue160 = recoveredValue159;
               byte[] recoveredValue161 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue162 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue161), (int)(0), (java.lang.Object)(recoveredValue160), (int)(0), (int)(recoveredValue162));
               boolean recoveredValue163 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue152), (byte[])(recoveredValue160));
               if (!((recoveredValue163 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue167 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue167;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue138);
            } else {
               int recoveredValue168 = arg0.length;
               int recoveredValue169 = (recoveredValue168 - arg1);
               int recoveredValue170 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue171 = (recoveredValue169 - recoveredValue170);
               if (!(recoveredValue171 >= recoveredValue2)) {
                  com.spire.presentation.packages.sprwjl recoveredValue175 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("\u000fO4J5N`X5\\&_2\u001a4U/\u001a3R/H4"))))));
                  throw recoveredValue175;
               }
               com.spire.presentation.packages.sprirk recoveredValue176 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue177 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue178 = ((com.spire.presentation.packages.spresk)(recoveredValue177)).spr_u2157__uFE3B_();
               int recoveredValue179 = ((com.spire.presentation.packages.sprirk)(recoveredValue176)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue178), (int)(0), (int)(recoveredValue2), (byte[])(arg0), (int)(arg1));
               int recoveredValue180 = recoveredValue179;
               com.spire.presentation.packages.sprirk recoveredValue181 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue182 = (arg1 + recoveredValue180);
               int recoveredValue183 = ((com.spire.presentation.packages.sprirk)(recoveredValue181)).spr_u257E_((byte[])(arg0), (int)(recoveredValue182));
               int recoveredValue184 = (recoveredValue179 + recoveredValue183);
               int recoveredValue185 = recoveredValue184;
               this.spr_u2120__u2446_((byte[])(arg0), (int)(arg1), (int)(recoveredValue2), (int)(recoveredValue16));
               byte[] recoveredValue186 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue186 != null)) {
                  java.lang.IllegalStateException recoveredValue190 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue190;
               }
               boolean recoveredValue191 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue191 ? 1 : 0) == 0)) {
                  byte[] recoveredValue192 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue193 = (arg1 + recoveredValue185);
                  int recoveredValue194 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue192), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue193), (int)(recoveredValue194));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue195 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue196 = (recoveredValue185 + recoveredValue195);
                  return (int)(recoveredValue196);
               }
               int recoveredValue197 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue198 = new byte[recoveredValue197];
               byte[] recoveredValue199 = recoveredValue198;
               com.spire.presentation.packages.spresk recoveredValue200 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue201 = ((com.spire.presentation.packages.spresk)(recoveredValue200)).spr_u2157__uFE3B_();
               int recoveredValue202 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue203 = (recoveredValue2 - recoveredValue202);
               int recoveredValue204 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue201), (int)(recoveredValue203), (java.lang.Object)(recoveredValue199), (int)(0), (int)(recoveredValue204));
               int recoveredValue205 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue206 = new byte[recoveredValue205];
               byte[] recoveredValue207 = recoveredValue206;
               byte[] recoveredValue208 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue209 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue208), (int)(0), (java.lang.Object)(recoveredValue207), (int)(0), (int)(recoveredValue209));
               boolean recoveredValue210 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue199), (byte[])(recoveredValue207));
               if (!((recoveredValue210 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue214 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue214;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue185);
            }
         }
      } else {
         int recoveredValue215 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
         if (!(recoveredValue2 >= recoveredValue215)) {
            com.spire.presentation.packages.sprull recoveredValue219 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("\u0012n\u0002nV{\u0019`V|\u001e`\u0004{"))))));
            throw recoveredValue219;
         }
         int recoveredValue220 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2018_;
         byte[] recoveredValue221 = new byte[recoveredValue220];
         byte[] recoveredValue222 = recoveredValue221;
         com.spire.presentation.packages.sprmr recoveredValue223 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2020_;
         int recoveredValue224 = ((com.spire.presentation.packages.sprmr)(recoveredValue223)).spr_u2543_((byte[])(recoveredValue222), (int)(0), (byte[])(recoveredValue222), (int)(0));
         int recoveredValue225 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2018_;
         int recoveredValue226 = (recoveredValue225 >>> 3);
         long[] recoveredValue227 = new long[recoveredValue226];
         long[] recoveredValue228 = recoveredValue227;
         com.spire.presentation.packages.sprpxe.spr_u2243__u2021_((byte[])(recoveredValue222), (int)(0), (long[])(recoveredValue228));
         com.spire.presentation.packages.sprot recoveredValue229 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprot)(recoveredValue229)).spr_u2157__u2013_((long[])(recoveredValue228));
         com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue222), (byte)((byte)(0)));
         com.spire.presentation.packages.sproze.spr_u257A__u201D_((long[])(recoveredValue228), (long)(0L));
         com.spire.presentation.packages.spresk recoveredValue230 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2026_;
         int recoveredValue231 = ((com.spire.presentation.packages.spresk)(recoveredValue230)).size();
         int recoveredValue232 = recoveredValue231;
         if (recoveredValue232 <= 0) {
            boolean recoveredValue233 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
            if ((recoveredValue233 ? 1 : 0) == 0) {
               int recoveredValue234 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue235 = (recoveredValue2 - recoveredValue234);
               int recoveredValue236 = recoveredValue235;
               int recoveredValue237 = arg0.length;
               int recoveredValue238 = (recoveredValue237 - arg1);
               if (!(recoveredValue238 >= recoveredValue236)) {
                  com.spire.presentation.packages.sprwjl recoveredValue242 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("@\u0003{\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"))))));
                  throw recoveredValue242;
               }
               com.spire.presentation.packages.spresk recoveredValue243 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue244 = ((com.spire.presentation.packages.spresk)(recoveredValue243)).spr_u2157__uFE3B_();
               this.spr_u2120__u2446_((byte[])(recoveredValue244), (int)(0), (int)(recoveredValue236), (int)(recoveredValue232));
               com.spire.presentation.packages.sprirk recoveredValue245 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue246 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue247 = ((com.spire.presentation.packages.spresk)(recoveredValue246)).spr_u2157__uFE3B_();
               int recoveredValue248 = ((com.spire.presentation.packages.sprirk)(recoveredValue245)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue247), (int)(0), (int)(recoveredValue236), (byte[])(arg0), (int)(arg1));
               int recoveredValue249 = recoveredValue248;
               com.spire.presentation.packages.sprirk recoveredValue250 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue251 = (arg1 + recoveredValue249);
               int recoveredValue252 = ((com.spire.presentation.packages.sprirk)(recoveredValue250)).spr_u257E_((byte[])(arg0), (int)(recoveredValue251));
               int recoveredValue253 = (recoveredValue248 + recoveredValue252);
               int recoveredValue254 = recoveredValue253;
               byte[] recoveredValue255 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue255 != null)) {
                  java.lang.IllegalStateException recoveredValue259 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue259;
               }
               boolean recoveredValue260 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue260 ? 1 : 0) == 0)) {
                  byte[] recoveredValue261 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue262 = (arg1 + recoveredValue254);
                  int recoveredValue263 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue261), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue262), (int)(recoveredValue263));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue264 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue265 = (recoveredValue254 + recoveredValue264);
                  return (int)(recoveredValue265);
               }
               int recoveredValue266 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue267 = new byte[recoveredValue266];
               byte[] recoveredValue268 = recoveredValue267;
               com.spire.presentation.packages.spresk recoveredValue269 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue270 = ((com.spire.presentation.packages.spresk)(recoveredValue269)).spr_u2157__uFE3B_();
               int recoveredValue271 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue272 = (recoveredValue2 - recoveredValue271);
               int recoveredValue273 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue270), (int)(recoveredValue272), (java.lang.Object)(recoveredValue268), (int)(0), (int)(recoveredValue273));
               int recoveredValue274 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue275 = new byte[recoveredValue274];
               byte[] recoveredValue276 = recoveredValue275;
               byte[] recoveredValue277 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue278 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue277), (int)(0), (java.lang.Object)(recoveredValue276), (int)(0), (int)(recoveredValue278));
               boolean recoveredValue279 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue268), (byte[])(recoveredValue276));
               if (!((recoveredValue279 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue283 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue283;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue254);
            } else {
               int recoveredValue284 = arg0.length;
               int recoveredValue285 = (recoveredValue284 - arg1);
               int recoveredValue286 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue287 = (recoveredValue285 - recoveredValue286);
               if (!(recoveredValue287 >= recoveredValue2)) {
                  com.spire.presentation.packages.sprwjl recoveredValue291 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("\u000fO4J5N`X5\\&_2\u001a4U/\u001a3R/H4"))))));
                  throw recoveredValue291;
               }
               com.spire.presentation.packages.sprirk recoveredValue292 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue293 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue294 = ((com.spire.presentation.packages.spresk)(recoveredValue293)).spr_u2157__uFE3B_();
               int recoveredValue295 = ((com.spire.presentation.packages.sprirk)(recoveredValue292)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue294), (int)(0), (int)(recoveredValue2), (byte[])(arg0), (int)(arg1));
               int recoveredValue296 = recoveredValue295;
               com.spire.presentation.packages.sprirk recoveredValue297 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue298 = (arg1 + recoveredValue296);
               int recoveredValue299 = ((com.spire.presentation.packages.sprirk)(recoveredValue297)).spr_u257E_((byte[])(arg0), (int)(recoveredValue298));
               int recoveredValue300 = (recoveredValue295 + recoveredValue299);
               int recoveredValue301 = recoveredValue300;
               this.spr_u2120__u2446_((byte[])(arg0), (int)(arg1), (int)(recoveredValue2), (int)(recoveredValue232));
               byte[] recoveredValue302 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue302 != null)) {
                  java.lang.IllegalStateException recoveredValue306 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue306;
               }
               boolean recoveredValue307 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue307 ? 1 : 0) == 0)) {
                  byte[] recoveredValue308 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue309 = (arg1 + recoveredValue301);
                  int recoveredValue310 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue308), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue309), (int)(recoveredValue310));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue311 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue312 = (recoveredValue301 + recoveredValue311);
                  return (int)(recoveredValue312);
               }
               int recoveredValue313 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue314 = new byte[recoveredValue313];
               byte[] recoveredValue315 = recoveredValue314;
               com.spire.presentation.packages.spresk recoveredValue316 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue317 = ((com.spire.presentation.packages.spresk)(recoveredValue316)).spr_u2157__uFE3B_();
               int recoveredValue318 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue319 = (recoveredValue2 - recoveredValue318);
               int recoveredValue320 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue317), (int)(recoveredValue319), (java.lang.Object)(recoveredValue315), (int)(0), (int)(recoveredValue320));
               int recoveredValue321 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue322 = new byte[recoveredValue321];
               byte[] recoveredValue323 = recoveredValue322;
               byte[] recoveredValue324 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue325 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue324), (int)(0), (java.lang.Object)(recoveredValue323), (int)(0), (int)(recoveredValue325));
               boolean recoveredValue326 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue315), (byte[])(recoveredValue323));
               if (!((recoveredValue326 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue330 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue330;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue301);
            }
         } else {
            com.spire.presentation.packages.spresk recoveredValue331 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2026_;
            byte[] recoveredValue332 = ((com.spire.presentation.packages.spresk)(recoveredValue331)).spr_u2157__uFE3B_();
            this.spr_u2159__u2446_((byte[])(recoveredValue332), (int)(0), (int)(recoveredValue232));
            boolean recoveredValue333 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
            if ((recoveredValue333 ? 1 : 0) == 0) {
               int recoveredValue334 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue335 = (recoveredValue2 - recoveredValue334);
               int recoveredValue336 = recoveredValue335;
               int recoveredValue337 = arg0.length;
               int recoveredValue338 = (recoveredValue337 - arg1);
               if (!(recoveredValue338 >= recoveredValue336)) {
                  com.spire.presentation.packages.sprwjl recoveredValue342 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("@\u0003{\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"))))));
                  throw recoveredValue342;
               }
               com.spire.presentation.packages.spresk recoveredValue343 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue344 = ((com.spire.presentation.packages.spresk)(recoveredValue343)).spr_u2157__uFE3B_();
               this.spr_u2120__u2446_((byte[])(recoveredValue344), (int)(0), (int)(recoveredValue336), (int)(recoveredValue232));
               com.spire.presentation.packages.sprirk recoveredValue345 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue346 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue347 = ((com.spire.presentation.packages.spresk)(recoveredValue346)).spr_u2157__uFE3B_();
               int recoveredValue348 = ((com.spire.presentation.packages.sprirk)(recoveredValue345)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue347), (int)(0), (int)(recoveredValue336), (byte[])(arg0), (int)(arg1));
               int recoveredValue349 = recoveredValue348;
               com.spire.presentation.packages.sprirk recoveredValue350 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue351 = (arg1 + recoveredValue349);
               int recoveredValue352 = ((com.spire.presentation.packages.sprirk)(recoveredValue350)).spr_u257E_((byte[])(arg0), (int)(recoveredValue351));
               int recoveredValue353 = (recoveredValue348 + recoveredValue352);
               int recoveredValue354 = recoveredValue353;
               byte[] recoveredValue355 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue355 != null)) {
                  java.lang.IllegalStateException recoveredValue359 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue359;
               }
               boolean recoveredValue360 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue360 ? 1 : 0) == 0)) {
                  byte[] recoveredValue361 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue362 = (arg1 + recoveredValue354);
                  int recoveredValue363 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue361), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue362), (int)(recoveredValue363));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue364 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue365 = (recoveredValue354 + recoveredValue364);
                  return (int)(recoveredValue365);
               }
               int recoveredValue366 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue367 = new byte[recoveredValue366];
               byte[] recoveredValue368 = recoveredValue367;
               com.spire.presentation.packages.spresk recoveredValue369 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue370 = ((com.spire.presentation.packages.spresk)(recoveredValue369)).spr_u2157__uFE3B_();
               int recoveredValue371 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue372 = (recoveredValue2 - recoveredValue371);
               int recoveredValue373 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue370), (int)(recoveredValue372), (java.lang.Object)(recoveredValue368), (int)(0), (int)(recoveredValue373));
               int recoveredValue374 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue375 = new byte[recoveredValue374];
               byte[] recoveredValue376 = recoveredValue375;
               byte[] recoveredValue377 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue378 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue377), (int)(0), (java.lang.Object)(recoveredValue376), (int)(0), (int)(recoveredValue378));
               boolean recoveredValue379 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue368), (byte[])(recoveredValue376));
               if (!((recoveredValue379 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue383 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue383;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue354);
            } else {
               int recoveredValue384 = arg0.length;
               int recoveredValue385 = (recoveredValue384 - arg1);
               int recoveredValue386 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue387 = (recoveredValue385 - recoveredValue386);
               if (!(recoveredValue387 >= recoveredValue2)) {
                  com.spire.presentation.packages.sprwjl recoveredValue391 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("\u000fO4J5N`X5\\&_2\u001a4U/\u001a3R/H4"))))));
                  throw recoveredValue391;
               }
               com.spire.presentation.packages.sprirk recoveredValue392 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               com.spire.presentation.packages.spresk recoveredValue393 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue394 = ((com.spire.presentation.packages.spresk)(recoveredValue393)).spr_u2157__uFE3B_();
               int recoveredValue395 = ((com.spire.presentation.packages.sprirk)(recoveredValue392)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue394), (int)(0), (int)(recoveredValue2), (byte[])(arg0), (int)(arg1));
               int recoveredValue396 = recoveredValue395;
               com.spire.presentation.packages.sprirk recoveredValue397 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00A9_;
               int recoveredValue398 = (arg1 + recoveredValue396);
               int recoveredValue399 = ((com.spire.presentation.packages.sprirk)(recoveredValue397)).spr_u257E_((byte[])(arg0), (int)(recoveredValue398));
               int recoveredValue400 = (recoveredValue395 + recoveredValue399);
               int recoveredValue401 = recoveredValue400;
               this.spr_u2120__u2446_((byte[])(arg0), (int)(arg1), (int)(recoveredValue2), (int)(recoveredValue232));
               byte[] recoveredValue402 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               if (!(recoveredValue402 != null)) {
                  java.lang.IllegalStateException recoveredValue406 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("-[#\u001a)I`T/N`Y!V#O,[4_$"))))));
                  throw recoveredValue406;
               }
               boolean recoveredValue407 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201C_;
               if (!((recoveredValue407 ? 1 : 0) == 0)) {
                  byte[] recoveredValue408 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
                  int recoveredValue409 = (arg1 + recoveredValue401);
                  int recoveredValue410 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue408), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue409), (int)(recoveredValue410));
                  ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
                  int recoveredValue411 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
                  int recoveredValue412 = (recoveredValue401 + recoveredValue411);
                  return (int)(recoveredValue412);
               }
               int recoveredValue413 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue414 = new byte[recoveredValue413];
               byte[] recoveredValue415 = recoveredValue414;
               com.spire.presentation.packages.spresk recoveredValue416 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2022_;
               byte[] recoveredValue417 = ((com.spire.presentation.packages.spresk)(recoveredValue416)).spr_u2157__uFE3B_();
               int recoveredValue418 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               int recoveredValue419 = (recoveredValue2 - recoveredValue418);
               int recoveredValue420 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue417), (int)(recoveredValue419), (java.lang.Object)(recoveredValue415), (int)(0), (int)(recoveredValue420));
               int recoveredValue421 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               byte[] recoveredValue422 = new byte[recoveredValue421];
               byte[] recoveredValue423 = recoveredValue422;
               byte[] recoveredValue424 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00AE_;
               int recoveredValue425 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u00B6_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue424), (int)(0), (java.lang.Object)(recoveredValue423), (int)(0), (int)(recoveredValue425));
               boolean recoveredValue426 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue415), (byte[])(recoveredValue423));
               if (!((recoveredValue426 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprull recoveredValue430 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprjcz.spr_u2156__u201C_((java.lang.String)(("b\u0017lVy\u0013}\u001fi\u001fl\u0017{\u001f`\u0018/\u0010n\u001fc\u0013k"))))));
                  throw recoveredValue430;
               }
               ((com.spire.presentation.packages.sprgbl)(this)).spr_u2504_();
               return (int)(recoveredValue401);
            }
         }
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u201D_, 0L);
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2022_.reset();
      this.spr_u2026_.reset();
      if (this.spr_u2019_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2019_, 0, this.spr_u2019_.length);
      }
   }

   public sprgbl(sprmr sprmr) {
      this.spr_u2022_ = new spresk();
      this.spr_u2020_ = sprmr;
      this.spr_u00A9_ = new sprirk(new sprgxk(this.spr_u2020_));
      this.spr_u00B6_ = -1;
      this.spr_u2018_ = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte1 = new byte[this.spr_u2018_];
      boolean flag2 = true;
      this.spr_u2019_ = abyte1;
      byte[] abyte = new byte[this.spr_u2018_];
      boolean flag = true;
      this.spr_u2021_ = abyte;
      this.spr_u203C_ = spr_u3027__u2447_/* $VF was: spr〧⑇ */(this.spr_u2018_);
      long[] along = new long[this.spr_u2018_ >>> 3];
      boolean flag1 = true;
      this.spr_u201D_ = along;
      this.spr_u00AE_ = null;
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2026_.write(i);
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (abyte.length < i + j) {
         throw new sprddl(sprjcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fa\u0006z\u0002/\u0014z\u0010i\u0013}V{\u0019`V|\u001e`\u0004{"));
      }

      this.spr_u2022_.write(abyte, i, j);
      return 0;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2022_.size();
      if (this.spr_u201C_) {
         return j + this.spr_u00B6_;
      } else {
         return j < this.spr_u00B6_ ? 0 : j - this.spr_u00B6_;
      }
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u00B6_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u00AE_, 0, abyte, 0, this.spr_u00B6_);
      return abyte;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("oq\u0007y\r")).toString();
   }

   private /* synthetic */ void spr_u2120__u2446_(byte[] arg0, int arg1, int arg2, int arg3) {
        int n = arg1;
        int n2 = arg1 + arg2;
        int n3 = n;
        while (n3 < n2) {
            sprgbl sprgbl2 = this;
            sprgbl.spr_u252D__u2447_(sprgbl2.spr_u201D_, arg0, n);
            sprgbl2.spr_u203C_.spr_u00B6__u00AC_(this.spr_u201D_);
            n3 = n + this.spr_u2018_;
        }
        long l = ((long)arg3 & 0xFFFFFFFFL) << 3;
        long l2 = ((long)arg2 & 0xFFFFFFFFL) << 3;
        sprgbl sprgbl3 = this;
        sprgbl3.spr_u201D_[0] = sprgbl3.spr_u201D_[0] ^ l;
        sprgbl sprgbl4 = this;
        long[] lArray = sprgbl3.spr_u201D_;
        int n4 = sprgbl4.spr_u2018_ >>> 4;
        lArray[n4] = lArray[n4] ^ l2;
        sprgbl3.spr_u00AE_ = sprpxe.spr_u2512__u201D_((long[])sprgbl4.spr_u201D_);
        sprgbl3.spr_u2020_.spr_u2543_(this.spr_u00AE_, 0, this.spr_u00AE_, 0);
    }

   private static void spr_u252D__u2447_(long[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg2);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = arg0.length;
         if (recoveredValue3 >= recoveredValue5) {
            return;
         } else {
            long recoveredValue6 = arg0[recoveredValue2];
            long recoveredValue7 = com.spire.presentation.packages.sprpxe.spr_u253E__u201D_((byte[])(arg1), (int)(recoveredValue1));
            long recoveredValue8 = (recoveredValue6 ^ recoveredValue7);
            int recoveredValue9 = recoveredValue1 + (8);
            arg0[recoveredValue2] = recoveredValue8;
            int recoveredValue10 = recoveredValue2 + (1);
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            recoveredValue3 = recoveredValue13;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2159__u2446_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (arg1 + arg2);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= recoveredValue2) {
            return;
         } else {
            long[] recoveredValue6 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201D_;
            com.spire.presentation.packages.sprgbl.spr_u252D__u2447_((long[])(recoveredValue6), (byte[])(arg0), (int)(recoveredValue3));
            com.spire.presentation.packages.sprot recoveredValue7 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u203C_;
            long[] recoveredValue8 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprot)(recoveredValue7)).spr_u00B6__u00AC_((long[])(recoveredValue8));
            int recoveredValue9 = ((com.spire.presentation.packages.sprgbl)(this)).spr_u2018_;
            int recoveredValue10 = (recoveredValue3 + recoveredValue9);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue12;
            recoveredValue4 = recoveredValue13;
            continue looprecoveredValue5;
         }
      }
   }

   private static com.spire.presentation.packages.sprot spr_u3027__u2447_(int arg0) {
      switch (arg0) {
         case 16: {
         com.spire.presentation.packages.sprluk recoveredValue1 = new com.spire.presentation.packages.sprluk();
         return (com.spire.presentation.packages.sprot)(recoveredValue1);
         }
         case 32: {
         com.spire.presentation.packages.sprqrk recoveredValue3 = new com.spire.presentation.packages.sprqrk();
         return (com.spire.presentation.packages.sprot)(recoveredValue3);
         }
         case 64: {
         com.spire.presentation.packages.sprark recoveredValue5 = new com.spire.presentation.packages.sprark();
         return (com.spire.presentation.packages.sprot)(recoveredValue5);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("\u000fT,C`\u000br\u0002l\u001ar\u000fv\u0016`[.^`\u000fq\b`\u0017\"S4\u001a\"V/Y+\u001a3S:_3\u001a3O0J/H4_$"))))));
         throw recoveredValue9;
         }
      }
   }
}
