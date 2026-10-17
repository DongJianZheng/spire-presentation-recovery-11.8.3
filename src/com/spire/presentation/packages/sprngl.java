package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprjjl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprkpl;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprpaf;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprngl implements spriw {
   private int[] spr_u00AE_;
   private byte[] spr_u00A9_;
   private byte[] spr_u2019_;
   private static final int spr_u00B6_ = 4;
   private boolean spr_u201C_;
   private int[] spr_u2018_;
   private int[] spr_u2020_;
   private boolean spr_u2026_ = false;
   private int[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprjjl spr_u2031_;

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return i;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00078!#.gqxx\u000b\u0005\u000b\u0004j)$)>`:!8!'%>%83j-?3>`#.),?$/`+.j\t\u001c"));
      }

      sprkpk sprkpk;
      byte[] abyte;
      if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()) == null || abyte.length != 12) {
         throw new IllegalArgumentException(sprpaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("vpPk_/\u00000\tCtCu\"Cg@wXpTq\u0011gIcRv]{\u00113\u0003\"S{EgB\"^d\u0011Kg"));
      }

      if (!(sprkpk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprtpk)) {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00078!#.gqxx\u000b\u0005\u000b\u0004j)$)>`:!8!'%>%83j-?3>`#.),?$/`+`!%3"));
      }

      byte[] abyte1;
      if ((abyte1 = ((sprtpk)sprkpk.spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */()).length != 16) {
         throw new IllegalArgumentException(sprpaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("vpPk_/\u00000\tCtCu\"ZgH\"\\wBv\u0011`T\"\u00000\t\"SkEq\u0011n^lV"));
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      byte[] abyte3 = new byte[16];
      boolean flag5 = true;
      this.spr_u00A9_ = abyte3;
      byte[] abyte2 = new byte[16];
      boolean flag4 = true;
      this.spr_u2019_ = abyte2;
      int[] aint3 = new int[4];
      boolean flag3 = true;
      this.spr_u00AE_ = aint3;
      int[] aint2 = new int[4];
      boolean flag2 = true;
      this.spr_u2020_ = aint2;
      int[] aint1 = new int[2];
      boolean flag1 = true;
      this.spr_u203C_ = aint1;
      int[] aint = new int[2];
      boolean flag = true;
      this.spr_u2018_ = aint;
      System.arraycopy(abyte, 0, this.spr_u00A9_, 0, abyte.length);
      System.arraycopy(abyte1, 0, this.spr_u2019_, 0, abyte1.length);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   public sprngl() {
      this.spr_u201C_ = false;
      this.spr_u2031_ = new sprjjl();
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + 8;
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      if (this.spr_u201C_) {
         throw new IllegalStateException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("+39/))+4/$j$+4+`'594j\"/`+$.%.`(%,/8%j0&!#.>%24e##0\"%84/8>"));
      }

      this.spr_u2031_.write(i);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, 1, abyte, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("vpPk_/\u00000\tCtCu");
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      if (!this.spr_u201C_) {
         this.spr_u2158__u2449_/* $VF was: spr⅘⑉ */(this.spr_u2031_.spr_u322B__u20E1__u232C_/* $VF was: spr㈫⃡⌬ */(), 0, this.spr_u2031_.size());
         this.spr_u201C_ = true;
      }

      this.spr_u2515__u244A_/* $VF was: spr┕⑊ */();
      this.spr_u201D_ = sprpxe.spr_u2551__u201D_/* $VF was: spr║” */(this.spr_u203C_);
      System.arraycopy(this.spr_u201D_, 0, abyte, i, this.spr_u201D_.length);
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return this.spr_u201D_.length;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) throws com.spire.presentation.packages.sprddl {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2026_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprngl)(this)).spr_u2589_())))))).append((java.lang.String)((com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(("`$/>`#.#4#!&)9%."))))))))).toString())));
         throw recoveredValue10;
      }
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprngl)(this)).spr_u201C_;
      if ((recoveredValue11 ? 1 : 0) != 0) {
         int recoveredValue12 = (arg1 + arg2);
         int recoveredValue13 = arg0.length;
         if (!(recoveredValue12 <= recoveredValue13)) {
            com.spire.presentation.packages.sprddl recoveredValue17 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprpaf.spr_u2156__u201C_((java.lang.String)(("k_rDv\u0011`DdWgC\"Em^\"Bj^pE"))))));
            throw recoveredValue17;
         }
         int recoveredValue18 = (arg4 + arg2);
         int recoveredValue19 = arg3.length;
         if (!(recoveredValue18 <= recoveredValue19)) {
            com.spire.presentation.packages.sprwjl recoveredValue23 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(("%5>0?4j\"?&,%8`>/%`9(%2>"))))));
            throw recoveredValue23;
         }
         byte[] recoveredValue24 = this.spr_u21AE__u244A_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(arg3), (int)(arg4));
         return (int)(arg2);
      } else {
         com.spire.presentation.packages.sprjjl recoveredValue25 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2031_;
         byte[] recoveredValue26 = ((com.spire.presentation.packages.sprjjl)(recoveredValue25)).spr_u322B__u20E1__u232C_();
         com.spire.presentation.packages.sprjjl recoveredValue27 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2031_;
         int recoveredValue28 = ((com.spire.presentation.packages.sprjjl)(recoveredValue27)).size();
         this.spr_u2158__u2449_((byte[])(recoveredValue26), (int)(0), (int)(recoveredValue28));
         ((com.spire.presentation.packages.sprngl)(this)).spr_u201C_ = ((1 & 1) != 0);
         int recoveredValue29 = (arg1 + arg2);
         int recoveredValue30 = arg0.length;
         if (!(recoveredValue29 <= recoveredValue30)) {
            com.spire.presentation.packages.sprddl recoveredValue34 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprpaf.spr_u2156__u201C_((java.lang.String)(("k_rDv\u0011`DdWgC\"Em^\"Bj^pE"))))));
            throw recoveredValue34;
         }
         int recoveredValue35 = (arg4 + arg2);
         int recoveredValue36 = arg3.length;
         if (!(recoveredValue35 <= recoveredValue36)) {
            com.spire.presentation.packages.sprwjl recoveredValue40 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(("%5>0?4j\"?&,%8`>/%`9(%2>"))))));
            throw recoveredValue40;
         }
         byte[] recoveredValue41 = this.spr_u21AE__u244A_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(arg3), (int)(arg4));
         return (int)(arg2);
      }
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (this.spr_u201C_) {
         throw new IllegalStateException(sprpaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("PqBmRkPvTf\u0011fPvP\"\\wBv\u0011`T\"PfUgU\"SgWmCg\u0011r]cXlEgIv\u001eaXrYgCvTzE"));
      }

      this.spr_u2031_.write(abyte, i, j);
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprjjl recoveredValue0 = this.spr_u2031_;
         ((com.spire.presentation.packages.sprjjl)(recoveredValue0)).reset();
         this.spr_u201C_ = ((0 & 1) != 0);
         byte[] recoveredValue1 = this.spr_u2019_;
         byte[] recoveredValue2 = this.spr_u00A9_;
         this.spr_u06E9__uFE3C_((byte[])(recoveredValue1), (byte[])(recoveredValue2));
         this.spr_u3028__u06E9_();
         return;
      } else {
         this.spr_u201D_ = null;
         com.spire.presentation.packages.sprjjl recoveredValue3 = this.spr_u2031_;
         ((com.spire.presentation.packages.sprjjl)(recoveredValue3)).reset();
         this.spr_u201C_ = ((0 & 1) != 0);
         byte[] recoveredValue4 = this.spr_u2019_;
         byte[] recoveredValue5 = this.spr_u00A9_;
         this.spr_u06E9__uFE3C_((byte[])(recoveredValue4), (byte[])(recoveredValue5));
         this.spr_u3028__u06E9_();
         return;
      }
   }

   private /* synthetic */ void spr_u2158__u2449_(byte[] arg0, int arg1, int arg2) {
        int n;
        int n2;
        int n3;
        byte[] byArray;
        if (arg2 < 128) {
            byte[] byArray2 = new byte[1 + arg2];
            byArray = byArray2;
            byArray2[0] = (byte)arg2;
            n3 = 0;
        } else {
            n3 = sprngl.spr_u25A4__u2449_(arg2);
            byArray = new byte[1 + n3 + arg2];
            byArray[0] = (byte)(0x80 | n3);
            n2 = arg2;
            int n4 = n = 0;
            while (n4 < n3) {
                int n5 = n2;
                byArray[1 + n] = (byte)n5;
                n2 = n5 >>> 8;
                n4 = ++n;
            }
        }
        int n6 = n2 = 0;
        while (n6 < arg2) {
            int n7 = 1 + n3 + n2;
            byte by = arg0[arg1 + n2];
            byArray[n7] = by;
            n6 = ++n2;
        }
        int n8 = n2 = 0;
        while (n8 < byArray.length) {
            int n9;
            n = byArray[n2];
            int n10 = n9 = 0;
            while (n10 < 8) {
                sprngl sprngl2 = this;
                sprngl sprngl3 = this;
                sprngl sprngl4 = this;
                this.spr_u2020_ = sprngl4.spr_u25A2__u06E9_(sprngl4.spr_u2020_, (this.spr_u232B__u21A1_() ^ this.spr_u00AE_[0]) & 1);
                sprngl3.spr_u00AE_ = sprngl4.spr_u25A2__u06E9_(sprngl4.spr_u00AE_, this.spr_u322D__u20DF__u06E9_() & 1);
                int n11 = -(n >> n9 & 1);
                sprngl2.spr_u203C_[0] = sprngl2.spr_u203C_[0] ^ this.spr_u2018_[0] & n11;
                sprngl3.spr_u203C_[1] = sprngl3.spr_u203C_[1] ^ this.spr_u2018_[1] & n11;
                sprngl2.spr_u2534__u244A_(sprngl2.spr_uFE3C__u21A1_());
                sprngl2.spr_u2020_ = sprngl2.spr_u25A2__u06E9_(sprngl2.spr_u2020_, (this.spr_u232B__u21A1_() ^ this.spr_u00AE_[0]) & 1);
                sprngl2.spr_u00AE_ = sprngl2.spr_u25A2__u06E9_(sprngl2.spr_u00AE_, this.spr_u322D__u20DF__u06E9_() & 1);
                n10 = ++n9;
            }
            n8 = ++n2;
        }
    }

   private /* synthetic */ int spr_u232B__u21A1_() {
        sprngl sprngl2 = this;
        int n = sprngl2.spr_u2020_[0];
        int n2 = sprngl2.spr_u2020_[0] >>> 3;
        int n3 = sprngl2.spr_u2020_[0] >>> 11;
        int n4 = sprngl2.spr_u2020_[0] >>> 13;
        int n5 = sprngl2.spr_u2020_[0] >>> 17;
        int n6 = sprngl2.spr_u2020_[0] >>> 18;
        int n7 = sprngl2.spr_u2020_[0] >>> 22;
        int n8 = sprngl2.spr_u2020_[0] >>> 24;
        int n9 = sprngl2.spr_u2020_[0] >>> 25;
        int n10 = sprngl2.spr_u2020_[0] >>> 26;
        int n11 = sprngl2.spr_u2020_[0] >>> 27;
        int n12 = sprngl2.spr_u2020_[1] >>> 8;
        int n13 = sprngl2.spr_u2020_[1] >>> 16;
        int n14 = sprngl2.spr_u2020_[1] >>> 24;
        int n15 = sprngl2.spr_u2020_[1] >>> 27;
        int n16 = sprngl2.spr_u2020_[1] >>> 29;
        int n17 = sprngl2.spr_u2020_[2] >>> 1;
        int n18 = sprngl2.spr_u2020_[2] >>> 3;
        int n19 = sprngl2.spr_u2020_[2] >>> 4;
        int n20 = sprngl2.spr_u2020_[2] >>> 6;
        int n21 = sprngl2.spr_u2020_[2] >>> 14;
        int n22 = sprngl2.spr_u2020_[2] >>> 18;
        int n23 = sprngl2.spr_u2020_[2] >>> 20;
        int n24 = sprngl2.spr_u2020_[2] >>> 24;
        int n25 = sprngl2.spr_u2020_[2] >>> 27;
        int n26 = sprngl2.spr_u2020_[2] >>> 28;
        int n27 = sprngl2.spr_u2020_[2] >>> 29;
        int n28 = sprngl2.spr_u2020_[2] >>> 31;
        int n29 = sprngl2.spr_u2020_[3];
        return (n ^ n10 ^ n14 ^ n25 ^ n29 ^ n2 & n18 ^ n3 & n4 ^ n5 & n6 ^ n11 & n15 ^ n12 & n13 ^ n16 & n17 ^ n19 & n23 ^ n7 & n8 & n9 ^ n20 & n21 & n22 ^ n24 & n26 & n27 & n28) & 1;
    }

   private /* synthetic */ int spr_u322D__u20DF__u06E9_() {
        sprngl sprngl2 = this;
        int n = sprngl2.spr_u00AE_[0];
        int n2 = sprngl2.spr_u00AE_[0] >>> 7;
        int n3 = sprngl2.spr_u00AE_[1] >>> 6;
        int n4 = sprngl2.spr_u00AE_[2] >>> 6;
        int n5 = sprngl2.spr_u00AE_[2] >>> 17;
        int n6 = sprngl2.spr_u00AE_[3];
        return (n ^ n2 ^ n3 ^ n4 ^ n5 ^ n6) & 1;
    }


   private void spr_u2515__u244A_() {
      int[] recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = recoveredValue0[0];
      int[] recoveredValue2 = this.spr_u2018_;
      int recoveredValue3 = recoveredValue2[0];
      int recoveredValue4 = (recoveredValue1 ^ recoveredValue3);
      recoveredValue0[0] = recoveredValue4;
      int[] recoveredValue6 = this.spr_u203C_;
      int recoveredValue7 = recoveredValue6[1];
      int[] recoveredValue8 = this.spr_u2018_;
      int recoveredValue9 = recoveredValue8[1];
      int recoveredValue10 = (recoveredValue7 ^ recoveredValue9);
      recoveredValue6[1] = recoveredValue10;
      return;
   }

   private int[] spr_u25A2__u06E9_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[0];
      int recoveredValue1 = (recoveredValue0 >>> 1);
      int recoveredValue2 = arg0[1];
      int recoveredValue3 = (recoveredValue2 << 31);
      int recoveredValue4 = (recoveredValue1 | recoveredValue3);
      arg0[0] = recoveredValue4;
      int recoveredValue6 = arg0[1];
      int recoveredValue7 = (recoveredValue6 >>> 1);
      int recoveredValue8 = arg0[2];
      int recoveredValue9 = (recoveredValue8 << 31);
      int recoveredValue10 = (recoveredValue7 | recoveredValue9);
      arg0[1] = recoveredValue10;
      int recoveredValue12 = arg0[2];
      int recoveredValue13 = (recoveredValue12 >>> 1);
      int recoveredValue14 = arg0[3];
      int recoveredValue15 = (recoveredValue14 << 31);
      int recoveredValue16 = (recoveredValue13 | recoveredValue15);
      arg0[2] = recoveredValue16;
      int recoveredValue18 = arg0[3];
      int recoveredValue19 = (recoveredValue18 >>> 1);
      int recoveredValue20 = (arg1 << 31);
      int recoveredValue21 = (recoveredValue19 | recoveredValue20);
      arg0[3] = recoveredValue21;
      return (int[])(arg0);
   }

   private int spr_uFE3C__u21A1_() {
      int[] recoveredValue0 = this.spr_u2020_;
      int recoveredValue1 = recoveredValue0[0];
      int recoveredValue2 = (recoveredValue1 >>> 2);
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = this.spr_u2020_;
      int recoveredValue5 = recoveredValue4[0];
      int recoveredValue6 = (recoveredValue5 >>> 12);
      int recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = this.spr_u2020_;
      int recoveredValue9 = recoveredValue8[0];
      int recoveredValue10 = (recoveredValue9 >>> 15);
      int recoveredValue11 = recoveredValue10;
      int[] recoveredValue12 = this.spr_u2020_;
      int recoveredValue13 = recoveredValue12[1];
      int recoveredValue14 = (recoveredValue13 >>> 4);
      int recoveredValue15 = recoveredValue14;
      int[] recoveredValue16 = this.spr_u2020_;
      int recoveredValue17 = recoveredValue16[1];
      int recoveredValue18 = (recoveredValue17 >>> 13);
      int recoveredValue19 = recoveredValue18;
      int[] recoveredValue20 = this.spr_u2020_;
      int recoveredValue21 = recoveredValue20[2];
      int recoveredValue22 = recoveredValue21;
      int[] recoveredValue23 = this.spr_u2020_;
      int recoveredValue24 = recoveredValue23[2];
      int recoveredValue25 = (recoveredValue24 >>> 9);
      int recoveredValue26 = recoveredValue25;
      int[] recoveredValue27 = this.spr_u2020_;
      int recoveredValue28 = recoveredValue27[2];
      int recoveredValue29 = (recoveredValue28 >>> 25);
      int recoveredValue30 = recoveredValue29;
      int[] recoveredValue31 = this.spr_u2020_;
      int recoveredValue32 = recoveredValue31[2];
      int recoveredValue33 = (recoveredValue32 >>> 31);
      int recoveredValue34 = recoveredValue33;
      int[] recoveredValue35 = this.spr_u00AE_;
      int recoveredValue36 = recoveredValue35[0];
      int recoveredValue37 = (recoveredValue36 >>> 8);
      int recoveredValue38 = recoveredValue37;
      int[] recoveredValue39 = this.spr_u00AE_;
      int recoveredValue40 = recoveredValue39[0];
      int recoveredValue41 = (recoveredValue40 >>> 13);
      int recoveredValue42 = recoveredValue41;
      int[] recoveredValue43 = this.spr_u00AE_;
      int recoveredValue44 = recoveredValue43[0];
      int recoveredValue45 = (recoveredValue44 >>> 20);
      int recoveredValue46 = recoveredValue45;
      int[] recoveredValue47 = this.spr_u00AE_;
      int recoveredValue48 = recoveredValue47[1];
      int recoveredValue49 = (recoveredValue48 >>> 10);
      int recoveredValue50 = recoveredValue49;
      int[] recoveredValue51 = this.spr_u00AE_;
      int recoveredValue52 = recoveredValue51[1];
      int recoveredValue53 = (recoveredValue52 >>> 28);
      int recoveredValue54 = recoveredValue53;
      int[] recoveredValue55 = this.spr_u00AE_;
      int recoveredValue56 = recoveredValue55[2];
      int recoveredValue57 = (recoveredValue56 >>> 15);
      int recoveredValue58 = recoveredValue57;
      int[] recoveredValue59 = this.spr_u00AE_;
      int recoveredValue60 = recoveredValue59[2];
      int recoveredValue61 = (recoveredValue60 >>> 29);
      int recoveredValue62 = recoveredValue61;
      int[] recoveredValue63 = this.spr_u00AE_;
      int recoveredValue64 = recoveredValue63[2];
      int recoveredValue65 = (recoveredValue64 >>> 30);
      int recoveredValue66 = recoveredValue65;
      int recoveredValue67 = (recoveredValue7 & recoveredValue38);
      int recoveredValue68 = (recoveredValue42 & recoveredValue46);
      int recoveredValue69 = (recoveredValue67 ^ recoveredValue68);
      int recoveredValue70 = (recoveredValue34 & recoveredValue50);
      int recoveredValue71 = (recoveredValue69 ^ recoveredValue70);
      int recoveredValue72 = (recoveredValue54 & recoveredValue58);
      int recoveredValue73 = (recoveredValue71 ^ recoveredValue72);
      int recoveredValue74 = (recoveredValue7 & recoveredValue34);
      int recoveredValue75 = (recoveredValue74 & recoveredValue66);
      int recoveredValue76 = (recoveredValue73 ^ recoveredValue75);
      int recoveredValue77 = (recoveredValue76 ^ recoveredValue62);
      int recoveredValue78 = (recoveredValue77 ^ recoveredValue3);
      int recoveredValue79 = (recoveredValue78 ^ recoveredValue11);
      int recoveredValue80 = (recoveredValue79 ^ recoveredValue15);
      int recoveredValue81 = (recoveredValue80 ^ recoveredValue19);
      int recoveredValue82 = (recoveredValue81 ^ recoveredValue22);
      int recoveredValue83 = (recoveredValue82 ^ recoveredValue26);
      int recoveredValue84 = (recoveredValue83 ^ recoveredValue30);
      int recoveredValue85 = (recoveredValue84 & 1);
      return (int)(recoveredValue85);
   }

   private void spr_u06E9__uFE3C_(byte[] arg0, byte[] arg1) {
      arg1[12] = (byte)-1;
      arg1[13] = (byte)-1;
      arg1[14] = (byte)-1;
      arg1[15] = (byte)127;
      this.spr_u2019_ = arg0;
      this.spr_u00A9_ = arg1;
      byte[] recoveredValue6 = this.spr_u2019_;
      int[] recoveredValue7 = this.spr_u2020_;
      com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue6), (int)(0), (int[])(recoveredValue7));
      byte[] recoveredValue9 = this.spr_u00A9_;
      int[] recoveredValue10 = this.spr_u00AE_;
      com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue9), (int)(0), (int[])(recoveredValue10));
      return;
   }

   private static int spr_u25A4__u2449_(int arg0) {
      int recoveredValue0 = (arg0 & 255);
      if (recoveredValue0 != arg0) {
         int recoveredValue1 = (arg0 & 65535);
         if (recoveredValue1 != arg0) {
            int recoveredValue2 = (arg0 & 16777215);
            if (recoveredValue2 != arg0) {
               return (int)(4);
            } else {
               return (int)(3);
            }
         } else {
            return (int)(2);
         }
      } else {
         return (int)(1);
      }
   }

   private void spr_u2534__u244A_(int arg0) {
      int[] recoveredValue0 = this.spr_u2018_;
      int[] recoveredValue1 = this.spr_u2018_;
      int recoveredValue2 = recoveredValue1[0];
      int recoveredValue3 = (recoveredValue2 >>> 1);
      int[] recoveredValue4 = this.spr_u2018_;
      int recoveredValue5 = recoveredValue4[1];
      int recoveredValue6 = (recoveredValue5 << 31);
      int recoveredValue7 = (recoveredValue3 | recoveredValue6);
      recoveredValue0[0] = recoveredValue7;
      int[] recoveredValue8 = this.spr_u2018_;
      int[] recoveredValue9 = this.spr_u2018_;
      int recoveredValue10 = recoveredValue9[1];
      int recoveredValue11 = (recoveredValue10 >>> 1);
      int recoveredValue12 = (arg0 << 31);
      int recoveredValue13 = (recoveredValue11 | recoveredValue12);
      recoveredValue8[1] = recoveredValue13;
      return;
   }

   private void spr_u3028__u06E9_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 320) {
            int recoveredValue4 = 0;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(0);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= 8) {
                  int recoveredValue8 = 0;
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(0);
                  looprecoveredValue11: while (true) {
                     if (recoveredValue10 >= 2) {
                        int recoveredValue12 = 0;
                        int recoveredValue13 = (int)(recoveredValue12);
                        int recoveredValue14 = (int)(0);
                        looprecoveredValue15: while (true) {
                           if (recoveredValue14 >= 2) {
                              ((com.spire.presentation.packages.sprngl)(this)).spr_u2026_ = ((1 & 1) != 0);
                              return;
                           } else {
                              int recoveredValue16 = 0;
                              int recoveredValue17 = (int)(recoveredValue16);
                              int recoveredValue18 = (int)(0);
                              looprecoveredValue19: while (true) {
                                 if (recoveredValue18 >= 32) {
                                    int recoveredValue20 = recoveredValue13 + (1);
                                    int recoveredValue21 = (int)(recoveredValue20);
                                    int recoveredValue22 = (int)(recoveredValue20);
                                    recoveredValue13 = recoveredValue21;
                                    recoveredValue14 = recoveredValue22;
                                    continue looprecoveredValue15;
                                 } else {
                                    int recoveredValue23 = this.spr_uFE3C__u21A1_();
                                    int recoveredValue24 = recoveredValue23;
                                    int[] recoveredValue25 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
                                    int recoveredValue26 = this.spr_u232B__u21A1_();
                                    int[] recoveredValue27 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                                    int recoveredValue28 = recoveredValue27[0];
                                    int recoveredValue29 = (recoveredValue26 ^ recoveredValue28);
                                    int recoveredValue30 = (recoveredValue29 & 1);
                                    int[] recoveredValue31 = this.spr_u25A2__u06E9_((int[])(recoveredValue25), (int)(recoveredValue30));
                                    ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue31;
                                    int[] recoveredValue32 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                                    int recoveredValue33 = this.spr_u322D__u20DF__u06E9_();
                                    int recoveredValue34 = (recoveredValue33 & 1);
                                    int[] recoveredValue35 = this.spr_u25A2__u06E9_((int[])(recoveredValue32), (int)(recoveredValue34));
                                    ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue35;
                                    int[] recoveredValue36 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2018_;
                                    int recoveredValue37 = recoveredValue36[recoveredValue13];
                                    int recoveredValue38 = (recoveredValue24 << recoveredValue17);
                                    int recoveredValue39 = (recoveredValue37 | recoveredValue38);
                                    int recoveredValue40 = recoveredValue17 + (1);
                                    recoveredValue36[recoveredValue13] = recoveredValue39;
                                    int recoveredValue41 = (int)(recoveredValue40);
                                    int recoveredValue42 = (int)(recoveredValue40);
                                    recoveredValue17 = recoveredValue41;
                                    recoveredValue18 = recoveredValue42;
                                    continue looprecoveredValue19;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue43 = 0;
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(0);
                        looprecoveredValue46: while (true) {
                           if (recoveredValue45 >= 32) {
                              int recoveredValue47 = recoveredValue9 + (1);
                              int recoveredValue48 = (int)(recoveredValue47);
                              int recoveredValue49 = (int)(recoveredValue47);
                              recoveredValue9 = recoveredValue48;
                              recoveredValue10 = recoveredValue49;
                              continue looprecoveredValue11;
                           } else {
                              int recoveredValue50 = this.spr_uFE3C__u21A1_();
                              int recoveredValue51 = recoveredValue50;
                              int[] recoveredValue52 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
                              int recoveredValue53 = this.spr_u232B__u21A1_();
                              int[] recoveredValue54 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                              int recoveredValue55 = recoveredValue54[0];
                              int recoveredValue56 = (recoveredValue53 ^ recoveredValue55);
                              int recoveredValue57 = (recoveredValue56 & 1);
                              int[] recoveredValue58 = this.spr_u25A2__u06E9_((int[])(recoveredValue52), (int)(recoveredValue57));
                              ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue58;
                              int[] recoveredValue59 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                              int recoveredValue60 = this.spr_u322D__u20DF__u06E9_();
                              int recoveredValue61 = (recoveredValue60 & 1);
                              int[] recoveredValue62 = this.spr_u25A2__u06E9_((int[])(recoveredValue59), (int)(recoveredValue61));
                              ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue62;
                              int[] recoveredValue63 = ((com.spire.presentation.packages.sprngl)(this)).spr_u203C_;
                              int recoveredValue64 = recoveredValue63[recoveredValue9];
                              int recoveredValue65 = (recoveredValue51 << recoveredValue44);
                              int recoveredValue66 = (recoveredValue64 | recoveredValue65);
                              int recoveredValue67 = recoveredValue44 + (1);
                              recoveredValue63[recoveredValue9] = recoveredValue66;
                              int recoveredValue68 = (int)(recoveredValue67);
                              int recoveredValue69 = (int)(recoveredValue67);
                              recoveredValue44 = recoveredValue68;
                              recoveredValue45 = recoveredValue69;
                              continue looprecoveredValue46;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue70 = 0;
                  int recoveredValue71 = (int)(recoveredValue70);
                  int recoveredValue72 = (int)(0);
                  looprecoveredValue73: while (true) {
                     if (recoveredValue72 >= 8) {
                        int recoveredValue74 = recoveredValue5 + (1);
                        int recoveredValue75 = (int)(recoveredValue74);
                        int recoveredValue76 = (int)(recoveredValue74);
                        recoveredValue5 = recoveredValue75;
                        recoveredValue6 = recoveredValue76;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue77 = this.spr_uFE3C__u21A1_();
                        int recoveredValue78 = recoveredValue77;
                        int[] recoveredValue79 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
                        int recoveredValue80 = this.spr_u232B__u21A1_();
                        int[] recoveredValue81 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                        int recoveredValue82 = recoveredValue81[0];
                        int recoveredValue83 = (recoveredValue80 ^ recoveredValue82);
                        int recoveredValue84 = (recoveredValue83 ^ recoveredValue78);
                        byte[] recoveredValue85 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2019_;
                        byte recoveredValue86 = recoveredValue85[recoveredValue5];
                        int recoveredValue87 = (recoveredValue86 >> recoveredValue71);
                        int recoveredValue88 = (recoveredValue84 ^ recoveredValue87);
                        int recoveredValue89 = (recoveredValue88 & 1);
                        int[] recoveredValue90 = this.spr_u25A2__u06E9_((int[])(recoveredValue79), (int)(recoveredValue89));
                        ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue90;
                        int[] recoveredValue91 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                        int recoveredValue92 = this.spr_u322D__u20DF__u06E9_();
                        int recoveredValue93 = (recoveredValue92 ^ recoveredValue78);
                        byte[] recoveredValue94 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2019_;
                        int recoveredValue95 = (recoveredValue5 + 8);
                        byte recoveredValue96 = recoveredValue94[recoveredValue95];
                        int recoveredValue97 = (recoveredValue96 >> recoveredValue71);
                        int recoveredValue98 = (recoveredValue93 ^ recoveredValue97);
                        int recoveredValue99 = recoveredValue71 + (1);
                        int recoveredValue100 = (recoveredValue98 & 1);
                        int[] recoveredValue101 = this.spr_u25A2__u06E9_((int[])(recoveredValue91), (int)(recoveredValue100));
                        ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue101;
                        int recoveredValue102 = (int)(recoveredValue99);
                        int recoveredValue103 = (int)(recoveredValue99);
                        recoveredValue71 = recoveredValue102;
                        recoveredValue72 = recoveredValue103;
                        continue looprecoveredValue73;
                     }
                  }
               }
            }
         } else {
            int recoveredValue104 = this.spr_uFE3C__u21A1_();
            int recoveredValue105 = recoveredValue104;
            int[] recoveredValue106 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
            int recoveredValue107 = this.spr_u232B__u21A1_();
            int[] recoveredValue108 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
            int recoveredValue109 = recoveredValue108[0];
            int recoveredValue110 = (recoveredValue107 ^ recoveredValue109);
            int recoveredValue111 = (recoveredValue110 ^ recoveredValue105);
            int recoveredValue112 = (recoveredValue111 & 1);
            int[] recoveredValue113 = this.spr_u25A2__u06E9_((int[])(recoveredValue106), (int)(recoveredValue112));
            ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue113;
            int[] recoveredValue114 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
            int recoveredValue115 = this.spr_u322D__u20DF__u06E9_();
            int recoveredValue116 = (recoveredValue115 ^ recoveredValue105);
            int recoveredValue117 = recoveredValue1 + (1);
            int recoveredValue118 = (recoveredValue116 & 1);
            int[] recoveredValue119 = this.spr_u25A2__u06E9_((int[])(recoveredValue114), (int)(recoveredValue118));
            ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue119;
            int recoveredValue120 = (int)(recoveredValue117);
            int recoveredValue121 = (int)(recoveredValue117);
            recoveredValue1 = recoveredValue120;
            recoveredValue2 = recoveredValue121;
            continue looprecoveredValue3;
         }
      }
   }

   private byte[] spr_u21AE__u244A_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return (byte[])(arg3);
         } else {
            int recoveredValue4 = 0;
            int recoveredValue5 = (arg1 + recoveredValue1);
            byte recoveredValue6 = arg0[recoveredValue5];
            byte recoveredValue7 = recoveredValue6;
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue4);
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= 8) {
                  int recoveredValue13 = (arg4 + recoveredValue1);
                  int recoveredValue14 = recoveredValue1 + (1);
                  arg3[recoveredValue13] = (byte)(recoveredValue9);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue1 = recoveredValue15;
                  recoveredValue2 = recoveredValue16;
                  continue looprecoveredValue3;
               } else {
                  int recoveredValue17 = this.spr_uFE3C__u21A1_();
                  int recoveredValue18 = recoveredValue17;
                  int[] recoveredValue19 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
                  int recoveredValue20 = this.spr_u232B__u21A1_();
                  int[] recoveredValue21 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                  int recoveredValue22 = recoveredValue21[0];
                  int recoveredValue23 = (recoveredValue20 ^ recoveredValue22);
                  int recoveredValue24 = (recoveredValue23 & 1);
                  int[] recoveredValue25 = this.spr_u25A2__u06E9_((int[])(recoveredValue19), (int)(recoveredValue24));
                  ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue25;
                  int[] recoveredValue26 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                  int recoveredValue27 = this.spr_u322D__u20DF__u06E9_();
                  int recoveredValue28 = (recoveredValue27 & 1);
                  int[] recoveredValue29 = this.spr_u25A2__u06E9_((int[])(recoveredValue26), (int)(recoveredValue28));
                  ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue29;
                  int recoveredValue30 = (recoveredValue7 >> recoveredValue10);
                  int recoveredValue31 = (recoveredValue30 & 1);
                  int recoveredValue32 = recoveredValue31;
                  int recoveredValue33 = (recoveredValue32 ^ recoveredValue18);
                  int recoveredValue34 = (recoveredValue33 << recoveredValue10);
                  int recoveredValue35 = (recoveredValue9 | recoveredValue34);
                  byte recoveredValue36 = (byte)(recoveredValue35);
                  byte recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = -(recoveredValue32);
                  int recoveredValue39 = recoveredValue38;
                  int[] recoveredValue40 = ((com.spire.presentation.packages.sprngl)(this)).spr_u203C_;
                  int recoveredValue41 = recoveredValue40[0];
                  int[] recoveredValue42 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2018_;
                  int recoveredValue43 = recoveredValue42[0];
                  int recoveredValue44 = (recoveredValue43 & recoveredValue39);
                  int recoveredValue45 = (recoveredValue41 ^ recoveredValue44);
                  recoveredValue40[0] = recoveredValue45;
                  int[] recoveredValue46 = ((com.spire.presentation.packages.sprngl)(this)).spr_u203C_;
                  int recoveredValue47 = recoveredValue46[1];
                  int[] recoveredValue48 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2018_;
                  int recoveredValue49 = recoveredValue48[1];
                  int recoveredValue50 = (recoveredValue49 & recoveredValue39);
                  int recoveredValue51 = (recoveredValue47 ^ recoveredValue50);
                  recoveredValue46[1] = recoveredValue51;
                  int recoveredValue52 = this.spr_uFE3C__u21A1_();
                  this.spr_u2534__u244A_((int)(recoveredValue52));
                  int[] recoveredValue53 = ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_;
                  int recoveredValue54 = this.spr_u232B__u21A1_();
                  int[] recoveredValue55 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                  int recoveredValue56 = recoveredValue55[0];
                  int recoveredValue57 = (recoveredValue54 ^ recoveredValue56);
                  int recoveredValue58 = (recoveredValue57 & 1);
                  int[] recoveredValue59 = this.spr_u25A2__u06E9_((int[])(recoveredValue53), (int)(recoveredValue58));
                  ((com.spire.presentation.packages.sprngl)(this)).spr_u2020_ = recoveredValue59;
                  int[] recoveredValue60 = ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_;
                  int recoveredValue61 = this.spr_u322D__u20DF__u06E9_();
                  int recoveredValue62 = recoveredValue10 + (1);
                  int recoveredValue63 = (recoveredValue61 & 1);
                  int[] recoveredValue64 = this.spr_u25A2__u06E9_((int[])(recoveredValue60), (int)(recoveredValue63));
                  ((com.spire.presentation.packages.sprngl)(this)).spr_u00AE_ = recoveredValue64;
                  int recoveredValue65 = (int)(recoveredValue37);
                  int recoveredValue66 = (int)(recoveredValue62);
                  int recoveredValue67 = (int)(recoveredValue62);
                  recoveredValue9 = recoveredValue65;
                  recoveredValue10 = recoveredValue66;
                  recoveredValue11 = recoveredValue67;
                  continue looprecoveredValue12;
               }
            }
         }
      }
   }
}
