package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdv;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprkro;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprquo;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprwj;
import com.spire.presentation.packages.sprymk;
import java.util.Hashtable;

public class sprmmk implements sprdv {
   private static final Hashtable spr_u00AE_ = new Hashtable();
   private static final long spr_u00A9_ = 140737488355328L;
   private sprwj spr_u2019_;
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private static final int spr_u2018_ = 262144;
   private byte[] spr_u2020_;
   private long spr_u2026_;
   private int spr_u203C_;
   private sprgf spr_u201D_;
   private static final byte[] spr_u2031_ = new byte[]{1};

   static {
      spr_u00AE_.put("SHA-1", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(440));
      spr_u00AE_.put("SHA-224", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(440));
      spr_u00AE_.put("SHA-256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(440));
      spr_u00AE_.put("SHA-512/256", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(440));
      spr_u00AE_.put(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|ln\t\u001a\u0015\u001d\u000b\u001d\u0016\u001b"), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(440));
      spr_u00AE_.put("SHA-384", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(888));
      spr_u00AE_.put("SHA-512", spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(888));
   }

   @Override
   public int spr_u2554_(byte[] arg0, byte[] arg1, boolean arg2) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 * 8);
      int recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 <= 262144)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkro.spr_u2156__u201C_((java.lang.String)(("nVMAEQ\u0000LF\u0003BJTP\u0000SEQ\u0000QERUFSW\u0000OINIWEG\u0000WO\u0003\u0012\u0015\u0012\u0012\u0014\u0017"))))));
         throw recoveredValue6;
      }
      long recoveredValue7 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
      int recoveredValue8 = (recoveredValue7 > 140737488355328L ? 1 : recoveredValue7 == 140737488355328L ? 0 : -1);
      if (!(recoveredValue8 <= 0)) {
         return (int)(-1);
      }
      if ((arg2 ? 1 : 0) == 0) {
         if (arg1 == null) {
            byte[] recoveredValue9 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue10 = this.spr_u252A__uFE3B_((byte[])(recoveredValue9), (int)(recoveredValue2));
            byte[] recoveredValue11 = recoveredValue10;
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue13 = recoveredValue12.length;
            int recoveredValue14 = (recoveredValue13 + 1);
            byte[] recoveredValue15 = new byte[recoveredValue14];
            byte[] recoveredValue16 = recoveredValue15;
            byte[] recoveredValue17 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue19 = recoveredValue18.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue17), (int)(0), (java.lang.Object)(recoveredValue16), (int)(1), (int)(recoveredValue19));
            recoveredValue16[0] = (byte)(3);
            byte[] recoveredValue20 = this.spr_u2502__uFE3B_((byte[])(recoveredValue16));
            byte[] recoveredValue21 = recoveredValue20;
            byte[] recoveredValue22 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue22), (byte[])(recoveredValue21));
            byte[] recoveredValue23 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue24 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u00B6_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue23), (byte[])(recoveredValue24));
            byte[] recoveredValue25 = new byte[4];
            byte[] recoveredValue26 = recoveredValue25;
            long recoveredValue27 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue28 = (recoveredValue27 >> 24);
            int recoveredValue29 = (int)(recoveredValue28);
            byte recoveredValue30 = (byte)(recoveredValue29);
            recoveredValue26[0] = recoveredValue30;
            long recoveredValue31 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue32 = (recoveredValue31 >> 16);
            int recoveredValue33 = (int)(recoveredValue32);
            byte recoveredValue34 = (byte)(recoveredValue33);
            recoveredValue26[1] = recoveredValue34;
            long recoveredValue35 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue36 = (recoveredValue35 >> 8);
            int recoveredValue37 = (int)(recoveredValue36);
            byte recoveredValue38 = (byte)(recoveredValue37);
            recoveredValue26[2] = recoveredValue38;
            long recoveredValue39 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            int recoveredValue40 = (int)(recoveredValue39);
            byte recoveredValue41 = (byte)(recoveredValue40);
            recoveredValue26[3] = recoveredValue41;
            byte[] recoveredValue42 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue42), (byte[])(recoveredValue26));
            long recoveredValue43 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue44 = (recoveredValue43 + 1L);
            ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_ = recoveredValue44;
            int recoveredValue45 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue45));
            return (int)(recoveredValue2);
         } else {
            byte[] recoveredValue46 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue47 = recoveredValue46.length;
            int recoveredValue48 = (1 + recoveredValue47);
            int recoveredValue49 = arg1.length;
            int recoveredValue50 = (recoveredValue48 + recoveredValue49);
            byte[] recoveredValue51 = new byte[recoveredValue50];
            byte[] recoveredValue52 = recoveredValue51;
            recoveredValue52[0] = (byte)(2);
            byte[] recoveredValue53 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue54 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue55 = recoveredValue54.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue53), (int)(0), (java.lang.Object)(recoveredValue52), (int)(1), (int)(recoveredValue55));
            byte[] recoveredValue56 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue57 = recoveredValue56.length;
            int recoveredValue58 = (1 + recoveredValue57);
            int recoveredValue59 = arg1.length;
            java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue52), (int)(recoveredValue58), (int)(recoveredValue59));
            byte[] recoveredValue60 = this.spr_u2502__uFE3B_((byte[])(recoveredValue52));
            byte[] recoveredValue61 = recoveredValue60;
            byte[] recoveredValue62 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue62), (byte[])(recoveredValue61));
            byte[] recoveredValue63 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue64 = this.spr_u252A__uFE3B_((byte[])(recoveredValue63), (int)(recoveredValue2));
            byte[] recoveredValue65 = recoveredValue64;
            byte[] recoveredValue66 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue67 = recoveredValue66.length;
            int recoveredValue68 = (recoveredValue67 + 1);
            byte[] recoveredValue69 = new byte[recoveredValue68];
            byte[] recoveredValue70 = recoveredValue69;
            byte[] recoveredValue71 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue72 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue73 = recoveredValue72.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue71), (int)(0), (java.lang.Object)(recoveredValue70), (int)(1), (int)(recoveredValue73));
            recoveredValue70[0] = (byte)(3);
            byte[] recoveredValue74 = this.spr_u2502__uFE3B_((byte[])(recoveredValue70));
            byte[] recoveredValue75 = recoveredValue74;
            byte[] recoveredValue76 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue76), (byte[])(recoveredValue75));
            byte[] recoveredValue77 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue78 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u00B6_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue77), (byte[])(recoveredValue78));
            byte[] recoveredValue79 = new byte[4];
            byte[] recoveredValue80 = recoveredValue79;
            long recoveredValue81 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue82 = (recoveredValue81 >> 24);
            int recoveredValue83 = (int)(recoveredValue82);
            byte recoveredValue84 = (byte)(recoveredValue83);
            recoveredValue80[0] = recoveredValue84;
            long recoveredValue85 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue86 = (recoveredValue85 >> 16);
            int recoveredValue87 = (int)(recoveredValue86);
            byte recoveredValue88 = (byte)(recoveredValue87);
            recoveredValue80[1] = recoveredValue88;
            long recoveredValue89 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue90 = (recoveredValue89 >> 8);
            int recoveredValue91 = (int)(recoveredValue90);
            byte recoveredValue92 = (byte)(recoveredValue91);
            recoveredValue80[2] = recoveredValue92;
            long recoveredValue93 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            int recoveredValue94 = (int)(recoveredValue93);
            byte recoveredValue95 = (byte)(recoveredValue94);
            recoveredValue80[3] = recoveredValue95;
            byte[] recoveredValue96 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue96), (byte[])(recoveredValue80));
            long recoveredValue97 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue98 = (recoveredValue97 + 1L);
            ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_ = recoveredValue98;
            int recoveredValue99 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue65), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue99));
            return (int)(recoveredValue2);
         }
      } else {
         ((com.spire.presentation.packages.sprmmk)(this)).spr_u233C__uFEFF__u2014_((byte[])(arg1));
         java.lang.Object recoveredValue100 = null;
         if (recoveredValue100 == null) {
            byte[] recoveredValue101 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue102 = this.spr_u252A__uFE3B_((byte[])(recoveredValue101), (int)(recoveredValue2));
            byte[] recoveredValue103 = recoveredValue102;
            byte[] recoveredValue104 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue105 = recoveredValue104.length;
            int recoveredValue106 = (recoveredValue105 + 1);
            byte[] recoveredValue107 = new byte[recoveredValue106];
            byte[] recoveredValue108 = recoveredValue107;
            byte[] recoveredValue109 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue110 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue111 = recoveredValue110.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue109), (int)(0), (java.lang.Object)(recoveredValue108), (int)(1), (int)(recoveredValue111));
            recoveredValue108[0] = (byte)(3);
            byte[] recoveredValue112 = this.spr_u2502__uFE3B_((byte[])(recoveredValue108));
            byte[] recoveredValue113 = recoveredValue112;
            byte[] recoveredValue114 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue114), (byte[])(recoveredValue113));
            byte[] recoveredValue115 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue116 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u00B6_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue115), (byte[])(recoveredValue116));
            byte[] recoveredValue117 = new byte[4];
            byte[] recoveredValue118 = recoveredValue117;
            long recoveredValue119 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue120 = (recoveredValue119 >> 24);
            int recoveredValue121 = (int)(recoveredValue120);
            byte recoveredValue122 = (byte)(recoveredValue121);
            recoveredValue118[0] = recoveredValue122;
            long recoveredValue123 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue124 = (recoveredValue123 >> 16);
            int recoveredValue125 = (int)(recoveredValue124);
            byte recoveredValue126 = (byte)(recoveredValue125);
            recoveredValue118[1] = recoveredValue126;
            long recoveredValue127 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue128 = (recoveredValue127 >> 8);
            int recoveredValue129 = (int)(recoveredValue128);
            byte recoveredValue130 = (byte)(recoveredValue129);
            recoveredValue118[2] = recoveredValue130;
            long recoveredValue131 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            int recoveredValue132 = (int)(recoveredValue131);
            byte recoveredValue133 = (byte)(recoveredValue132);
            recoveredValue118[3] = recoveredValue133;
            byte[] recoveredValue134 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue134), (byte[])(recoveredValue118));
            long recoveredValue135 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue136 = (recoveredValue135 + 1L);
            ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_ = recoveredValue136;
            int recoveredValue137 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue103), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue137));
            return (int)(recoveredValue2);
         } else {
            byte[] recoveredValue138 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue139 = recoveredValue138.length;
            int recoveredValue140 = (1 + recoveredValue139);
            int recoveredValue141 = ((java.lang.Object[])(recoveredValue100)).length;
            int recoveredValue142 = (recoveredValue140 + recoveredValue141);
            byte[] recoveredValue143 = new byte[recoveredValue142];
            byte[] recoveredValue144 = recoveredValue143;
            recoveredValue144[0] = (byte)(2);
            byte[] recoveredValue145 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue146 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue147 = recoveredValue146.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue145), (int)(0), (java.lang.Object)(recoveredValue144), (int)(1), (int)(recoveredValue147));
            byte[] recoveredValue148 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue149 = recoveredValue148.length;
            int recoveredValue150 = (1 + recoveredValue149);
            int recoveredValue151 = ((java.lang.Object[])(recoveredValue100)).length;
            java.lang.System.arraycopy((java.lang.Object)((java.lang.Object)(recoveredValue100)), (int)(0), (java.lang.Object)(recoveredValue144), (int)(recoveredValue150), (int)(recoveredValue151));
            byte[] recoveredValue152 = this.spr_u2502__uFE3B_((byte[])(recoveredValue144));
            byte[] recoveredValue153 = recoveredValue152;
            byte[] recoveredValue154 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue154), (byte[])(recoveredValue153));
            byte[] recoveredValue155 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue156 = this.spr_u252A__uFE3B_((byte[])(recoveredValue155), (int)(recoveredValue2));
            byte[] recoveredValue157 = recoveredValue156;
            byte[] recoveredValue158 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue159 = recoveredValue158.length;
            int recoveredValue160 = (recoveredValue159 + 1);
            byte[] recoveredValue161 = new byte[recoveredValue160];
            byte[] recoveredValue162 = recoveredValue161;
            byte[] recoveredValue163 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue164 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            int recoveredValue165 = recoveredValue164.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue163), (int)(0), (java.lang.Object)(recoveredValue162), (int)(1), (int)(recoveredValue165));
            recoveredValue162[0] = (byte)(3);
            byte[] recoveredValue166 = this.spr_u2502__uFE3B_((byte[])(recoveredValue162));
            byte[] recoveredValue167 = recoveredValue166;
            byte[] recoveredValue168 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue168), (byte[])(recoveredValue167));
            byte[] recoveredValue169 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            byte[] recoveredValue170 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u00B6_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue169), (byte[])(recoveredValue170));
            byte[] recoveredValue171 = new byte[4];
            byte[] recoveredValue172 = recoveredValue171;
            long recoveredValue173 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue174 = (recoveredValue173 >> 24);
            int recoveredValue175 = (int)(recoveredValue174);
            byte recoveredValue176 = (byte)(recoveredValue175);
            recoveredValue172[0] = recoveredValue176;
            long recoveredValue177 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue178 = (recoveredValue177 >> 16);
            int recoveredValue179 = (int)(recoveredValue178);
            byte recoveredValue180 = (byte)(recoveredValue179);
            recoveredValue172[1] = recoveredValue180;
            long recoveredValue181 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue182 = (recoveredValue181 >> 8);
            int recoveredValue183 = (int)(recoveredValue182);
            byte recoveredValue184 = (byte)(recoveredValue183);
            recoveredValue172[2] = recoveredValue184;
            long recoveredValue185 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            int recoveredValue186 = (int)(recoveredValue185);
            byte recoveredValue187 = (byte)(recoveredValue186);
            recoveredValue172[3] = recoveredValue187;
            byte[] recoveredValue188 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2020_;
            this.spr_u2444__uFE34_((byte[])(recoveredValue188), (byte[])(recoveredValue172));
            long recoveredValue189 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_;
            long recoveredValue190 = (recoveredValue189 + 1L);
            ((com.spire.presentation.packages.sprmmk)(this)).spr_u2026_ = recoveredValue190;
            int recoveredValue191 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue157), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue191));
            return (int)(recoveredValue2);
         }
      }
   }

   @Override
   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      byte[] abyte1 = this.spr_u2557_/* $VF was: spr╗ */();
      byte[] abyte2 = sproze.spr_u2510__u2021_/* $VF was: spr┐‡ */(spr_u2031_, this.spr_u2020_, abyte1, abyte);
      this.spr_u2020_ = sprymk.spr_u2120__u2444_/* $VF was: spr℠⑄ */(this.spr_u201D_, abyte2, this.spr_u201C_);
      byte[] abyte4 = new byte[this.spr_u2020_.length + 1];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      abyte3[0] = 0;
      System.arraycopy(this.spr_u2020_, 0, abyte3, 1, this.spr_u2020_.length);
      this.spr_u00B6_ = sprymk.spr_u2120__u2444_/* $VF was: spr℠⑄ */(this.spr_u201D_, abyte3, this.spr_u201C_);
      this.spr_u2026_ = 1L;
   }

   public sprmmk(sprgf sprgf, int i, sprwj sprwj, byte[] abyte, byte[] abyte1) {
      if (i > sprymk.spr_u2013__u2446_/* $VF was: spr–⑆ */(sprgf)) {
         throw new IllegalArgumentException(
            sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "}A^QJW[AK\u0004\\ALQ]M[]\u000fW[VJJHPG\u0004FW\u000fJ@P\u000fWZT_K]PJ@\u000fFV\u0004[LJ\u0004KA]MYE[M@J\u000fBZJLPFKA"
            )
         );
      }

      if (sprwj.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() < i) {
         throw new IllegalArgumentException(sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("mOW\u0000FNLUDH\u0003EMTQOSY\u0003FLR\u0003SFCVRJTZ\u0000PTQEMGWH\u0003RFQVIQEG"));
      }

      this.spr_u201D_ = sprgf;
      this.spr_u2019_ = sprwj;
      this.spr_u203C_ = i;
      this.spr_u201C_ = (Integer)spr_u00AE_.get(sprgf.spr_u2589_/* $VF was: spr▉ */());
      byte[] abyte2 = sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u2557_/* $VF was: spr╗ */(), abyte1, abyte);
      this.spr_u2020_ = sprymk.spr_u2120__u2444_/* $VF was: spr℠⑄ */(this.spr_u201D_, abyte2, this.spr_u201C_);
      byte[] abyte4 = new byte[this.spr_u2020_.length + 1];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(this.spr_u2020_, 0, abyte3, 1, this.spr_u2020_.length);
      this.spr_u00B6_ = sprymk.spr_u2120__u2444_/* $VF was: spr℠⑄ */(this.spr_u201D_, abyte3, this.spr_u201C_);
      this.spr_u2026_ = 1L;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8;
   }

   private void spr_u2444__uFE34_(byte[] arg0, byte[] arg1) {
      int var3 = 0;

      int var4;
      for(int var10000 = var4 = 1; var10000 <= arg1.length; var10000 = var4) {
         int var5;
         var3 = (var5 = (arg0[arg0.length - var4] & 255) + (arg1[arg1.length - var4] & 255) + var3) > 255 ? 1 : 0;
         int var10001 = arg0.length - var4;
         byte var10002 = (byte)var5;
         ++var4;
         arg0[var10001] = var10002;
      }

      for(int var8 = var4 = arg1.length + 1; var8 <= arg0.length; var8 = var4) {
         int var7;
         var3 = (var7 = (arg0[arg0.length - var4] & 255) + var3) > 255 ? 1 : 0;
         int var9 = arg0.length - var4;
         byte var10 = (byte)var7;
         ++var4;
         arg0[var9] = var10;
      }

   }

   private /* synthetic */ byte[] spr_u2502__uFE3B_(byte[] arg0) {
        sprmmk sprmmk2 = this;
        byte[] byArray = new byte[sprmmk2.spr_u201D_.spr_u2522__uFEFF__u2014_()];
        sprmmk2.spr_u2476__uFE3B_(arg0, byArray);
        return byArray;
    }

   private /* synthetic */ byte[] spr_u2557_() {
        byte[] byArray = this.spr_u2019_.spr_u2557_();
        if (byArray.length < (this.spr_u203C_ + 7) / 8) {
            throw new IllegalStateException(sprquo.spr_u2156__u201C_((String)"fJ\\QIBFGFAAP\u000fAAP]K_]\u000fT]KYMKAK\u0004M]\u000fAAP]K_]\u000fW@Q]GJ"));
        }
        return byArray;
    }

   private void spr_u2476__uFE3B_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprgf recoveredValue0 = this.spr_u201D_;
      int recoveredValue1 = arg0.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue1));
      com.spire.presentation.packages.sprgf recoveredValue3 = this.spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprgf)(recoveredValue3)).spr_u257E_((byte[])(arg1), (int)(0));
      return;
   }

   private byte[] spr_u252A__uFE3B_(byte[] arg0, int arg1) {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg1 / 8);
      int recoveredValue4 = (recoveredValue3 / recoveredValue2);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = arg0.length;
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue9));
      int recoveredValue10 = (arg1 / 8);
      byte[] recoveredValue11 = new byte[recoveredValue10];
      byte[] recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprgf recoveredValue13 = ((com.spire.presentation.packages.sprmmk)(this)).spr_u201D_;
      int recoveredValue14 = ((com.spire.presentation.packages.sprgf)(recoveredValue13)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue15 = new byte[recoveredValue14];
      byte[] recoveredValue16 = recoveredValue15;
      int recoveredValue17 = 0;
      int recoveredValue18 = (int)(recoveredValue17);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         if (recoveredValue19 > recoveredValue5) {
            return (byte[])(recoveredValue12);
         } else {
            this.spr_u2476__uFE3B_((byte[])(recoveredValue8), (byte[])(recoveredValue16));
            int recoveredValue21 = recoveredValue12.length;
            int recoveredValue22 = recoveredValue16.length;
            int recoveredValue23 = (recoveredValue18 * recoveredValue22);
            int recoveredValue24 = (recoveredValue21 - recoveredValue23);
            int recoveredValue25 = recoveredValue16.length;
            if (recoveredValue24 <= recoveredValue25) {
               int recoveredValue26 = recoveredValue12.length;
               int recoveredValue27 = recoveredValue16.length;
               int recoveredValue28 = (recoveredValue18 * recoveredValue27);
               int recoveredValue29 = (recoveredValue26 - recoveredValue28);
               int recoveredValue30 = recoveredValue29;
               int recoveredValue31 = recoveredValue16.length;
               int recoveredValue32 = (recoveredValue18 * recoveredValue31);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue12), (int)(recoveredValue32), (int)(recoveredValue30));
               int recoveredValue33 = recoveredValue18 + (1);
               byte[] recoveredValue34 = com.spire.presentation.packages.sprmmk.spr_u2031_;
               this.spr_u2444__uFE34_((byte[])(recoveredValue8), (byte[])(recoveredValue34));
               int recoveredValue35 = (int)(recoveredValue33);
               int recoveredValue36 = (int)(recoveredValue33);
               recoveredValue18 = recoveredValue35;
               recoveredValue19 = recoveredValue36;
               continue looprecoveredValue20;
            } else {
               int recoveredValue37 = recoveredValue16.length;
               int recoveredValue38 = recoveredValue37;
               int recoveredValue39 = recoveredValue16.length;
               int recoveredValue40 = (recoveredValue18 * recoveredValue39);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue12), (int)(recoveredValue40), (int)(recoveredValue38));
               int recoveredValue41 = recoveredValue18 + (1);
               byte[] recoveredValue42 = com.spire.presentation.packages.sprmmk.spr_u2031_;
               this.spr_u2444__uFE34_((byte[])(recoveredValue8), (byte[])(recoveredValue42));
               int recoveredValue43 = (int)(recoveredValue41);
               int recoveredValue44 = (int)(recoveredValue41);
               recoveredValue18 = recoveredValue43;
               recoveredValue19 = recoveredValue44;
               continue looprecoveredValue20;
            }
         }
      }
   }
}
