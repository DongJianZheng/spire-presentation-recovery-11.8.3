package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdua;
import com.spire.presentation.packages.sprekd;
import com.spire.presentation.packages.sprjgba;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprtsa;
import com.spire.presentation.packages.sprywc;
public class sprumd extends sprekd {
   private long spr_u203B_;
   private long spr_u2022_;
   private long spr_u00A9_;
   private long spr_u2019_;
   private long spr_u2018_;
   private int spr_u2020_;
   private long spr_u2026_;
   private long spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2122_ = this.spr_u203B_;
      this.spr_u00AE_ = this.spr_u2026_;
      this.spr_u203C_ = this.spr_u2018_;
      this.spr_u2021_ = this.spr_u00A9_;
      this.spr_u00B6_ = this.spr_u2031_;
      this.spr_u201C_ = this.spr_u2022_;
      this.spr_u00A7_ = this.spr_u201D_;
      this.spr_u2046_ = this.spr_u2019_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2122_, abyte, i, this.spr_u2020_);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u00AE_, abyte, i + 8, this.spr_u2020_ - 8);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u203C_, abyte, i + 16, this.spr_u2020_ - 16);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2021_, abyte, i + 24, this.spr_u2020_ - 24);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u00B6_, abyte, i + 32, this.spr_u2020_ - 32);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u201C_, abyte, i + 40, this.spr_u2020_ - 40);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u00A7_, abyte, i + 48, this.spr_u2020_ - 48);
      spr_u2476__u06E9_/* $VF was: spr⑶۩ */(this.spr_u2046_, abyte, i + 56, this.spr_u2020_ - 56);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2020_;
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprumd(this);
   }

   @Override
   public byte[] spr_u322D__u20DF__uFEFF__u2014_/* $VF was: spr㈭⃟﻿— */() {
      int i;
      byte[] abyte1 = new byte[(i = this.spr_u2502__u06E9_/* $VF was: spr│۩ */()) + 4];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2153__u06E9_/* $VF was: spr⅓۩ */(abyte1);
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_ * 8, abyte, i);
      return abyte;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2020_;
   }

   public sprumd(int i) {
      if (i >= 512) {
         throw new IllegalArgumentException(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001f`:q\u0018s\u0002|Vw\u0017z\u0018{\u00024\u0014qV*K4C%D"));
      }

      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("qtgQvsti{=}xvy`=gr3\u007fv=r=~h\u007fizm\u007fx3ru=+"));
      }

      if (i == 384) {
         throw new IllegalArgumentException(
            sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001f`:q\u0018s\u0002|Vw\u0017z\u0018{\u00024\u0014qV'N Va\u0005qVG>UE,B4\u001fz\u0005`\u0013u\u0012")
         );
      }

      this.spr_u2020_ = i / 8;
      this.spr_u257F__u06E9_/* $VF was: spr╿۩ */(this.spr_u2020_ * 8);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprumd sprumd = (sprumd)sprrj;
      if (this.spr_u2020_ != sprumd.spr_u2020_) {
         throw new sprdua(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("wttx`i_x}zgu3t}|cmarcoz|gx3t}=|i{xa"));
      }

      super.spr_u2512__u06E9_/* $VF was: spr┒۩ */(sprumd);
      this.spr_u203B_ = sprumd.spr_u203B_;
      this.spr_u2026_ = sprumd.spr_u2026_;
      this.spr_u2018_ = sprumd.spr_u2018_;
      this.spr_u00A9_ = sprumd.spr_u00A9_;
      this.spr_u2031_ = sprumd.spr_u2031_;
      this.spr_u2022_ = sprumd.spr_u2022_;
      this.spr_u201D_ = sprumd.spr_u201D_;
      this.spr_u2019_ = sprumd.spr_u2019_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G>U[!G&Y")).append(Integer.toString(this.spr_u2020_ * 8)).toString();
   }

   public sprumd(sprumd sprumd) {
      super(sprumd);
      this.spr_u2020_ = sprumd.spr_u2020_;
      this.spr_u2579_/* $VF was: spr╹ */(sprumd);
   }

   public sprumd(byte[] abyte) {
      this(spr_uFEFF__u2014__u21A1_/* $VF was: spr﻿—↡ */(abyte));
      this.spr_u258C__u06E9_/* $VF was: spr▌۩ */(abyte);
   }

   private static void spr_u2476__u06E9_(long arg0, byte[] arg1, int arg2, int arg3) {
      if (arg3 > 0) {
         spr_u25A9__u06E9_((int)(arg0 >>> 32), arg1, arg2, arg3);
         if (arg3 > 4) {
            spr_u25A9__u06E9_((int)(arg0 & 4294967295L), arg1, arg2 + 4, arg3 - 4);
         }
      }

   }

   private static /* synthetic */ void spr_u25A9__u06E9_(int arg0, byte[] arg1, int arg2, int arg3) {
        int n = Math.min(4, arg3);
        while (--n >= 0) {
            int n2 = 8 * (3 - n);
            arg1[arg2 + n] = (byte)(arg0 >>> n2);
        }
    }

   private static int spr_uFEFF__u2014__u21A1_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 4);
      int recoveredValue2 = com.spire.presentation.packages.sprtsa.spr_u246B__u201D_((byte[])(arg0), (int)(recoveredValue1));
      return (int)(recoveredValue2);
   }

   private void spr_u257F__u06E9_(int arg0) {
      ((com.spire.presentation.packages.sprekd)(this)).spr_u2122_ = -3482333909917012819L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u00AE_ = 2216346199247487646L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u203C_ = -7364697282686394994L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u2021_ = 65953792586715988L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u00B6_ = -816286391624063116L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u201C_ = 4512832404995164602L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u00A7_ = -5033199132376557362L;
      ((com.spire.presentation.packages.sprekd)(this)).spr_u2046_ = -124578254951840548L;
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(83)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(72)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(65)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(45)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(53)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(49)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(50)));
      ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)((byte)(47)));
      if (arg0 <= 100) {
         if (arg0 <= 10) {
            int recoveredValue0 = (arg0 + 48);
            byte recoveredValue1 = (byte)(recoveredValue0);
            ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue1));
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2547__uFE34_();
            long recoveredValue2 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u203B_ = recoveredValue2;
            long recoveredValue3 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00AE_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2026_ = recoveredValue3;
            long recoveredValue4 = ((com.spire.presentation.packages.sprekd)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2018_ = recoveredValue4;
            long recoveredValue5 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u00A9_ = recoveredValue5;
            long recoveredValue6 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2031_ = recoveredValue6;
            long recoveredValue7 = ((com.spire.presentation.packages.sprekd)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2022_ = recoveredValue7;
            long recoveredValue8 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u201D_ = recoveredValue8;
            long recoveredValue9 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2019_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = (arg0 / 10);
            int recoveredValue11 = (recoveredValue10 + 48);
            byte recoveredValue12 = (byte)(recoveredValue11);
            ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue12));
            int recoveredValue13 = (arg0 % 10);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue13 + 48);
            byte recoveredValue16 = (byte)(recoveredValue15);
            ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue16));
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2547__uFE34_();
            long recoveredValue17 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u203B_ = recoveredValue17;
            long recoveredValue18 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00AE_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2026_ = recoveredValue18;
            long recoveredValue19 = ((com.spire.presentation.packages.sprekd)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2018_ = recoveredValue19;
            long recoveredValue20 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u00A9_ = recoveredValue20;
            long recoveredValue21 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00B6_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2031_ = recoveredValue21;
            long recoveredValue22 = ((com.spire.presentation.packages.sprekd)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2022_ = recoveredValue22;
            long recoveredValue23 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00A7_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u201D_ = recoveredValue23;
            long recoveredValue24 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprumd)(this)).spr_u2019_ = recoveredValue24;
            return;
         }
      } else {
         int recoveredValue25 = (arg0 / 100);
         int recoveredValue26 = (recoveredValue25 + 48);
         byte recoveredValue27 = (byte)(recoveredValue26);
         ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue27));
         int recoveredValue28 = (arg0 % 100);
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = (recoveredValue28 / 10);
         int recoveredValue31 = (recoveredValue30 + 48);
         byte recoveredValue32 = (byte)(recoveredValue31);
         ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue32));
         int recoveredValue33 = (recoveredValue29 % 10);
         int recoveredValue34 = recoveredValue33;
         int recoveredValue35 = (recoveredValue33 + 48);
         byte recoveredValue36 = (byte)(recoveredValue35);
         ((com.spire.presentation.packages.sprumd)(this)).spr_u244A_((byte)(recoveredValue36));
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2547__uFE34_();
         long recoveredValue37 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2122_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u203B_ = recoveredValue37;
         long recoveredValue38 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00AE_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2026_ = recoveredValue38;
         long recoveredValue39 = ((com.spire.presentation.packages.sprekd)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2018_ = recoveredValue39;
         long recoveredValue40 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2021_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u00A9_ = recoveredValue40;
         long recoveredValue41 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2031_ = recoveredValue41;
         long recoveredValue42 = ((com.spire.presentation.packages.sprekd)(this)).spr_u201C_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2022_ = recoveredValue42;
         long recoveredValue43 = ((com.spire.presentation.packages.sprekd)(this)).spr_u00A7_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u201D_ = recoveredValue43;
         long recoveredValue44 = ((com.spire.presentation.packages.sprekd)(this)).spr_u2046_;
         ((com.spire.presentation.packages.sprumd)(this)).spr_u2019_ = recoveredValue44;
         return;
      }
   }
}
