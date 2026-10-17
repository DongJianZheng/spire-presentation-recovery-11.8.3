package com.spire.presentation.packages;

public class spraal implements sprmr {
   private static final int spr_u2020_ = 64;
   private int[] spr_u2026_;
   private static final int spr_u203C_ = 32;
   private boolean spr_u201D_ = false;
   private static final int[] spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("4S7D{N2P+Q>\u001d\u0010X\"m:O:P>I>O{X#M>^/X?\u0013"));
      }

      this.spr_u201D_ = (boolean)i;
      int[] aint = new int[64];
      int k = 1;
      this.spr_u2026_ = aint;
      byte[] abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
      this.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      int j = abyte.length * 8;
      sprfdl sprfdl;
      String s = this.spr_u2589_/* $VF was: spr▉ */();
      sprbj sprbjx;
      if (j < 256) {
         k = j;
         sprbjx = sprbj;
      } else {
         k = 256;
         sprbjx = sprbj;
      }

      sprfdl = new sprfdl(s, k, sprbjx, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */(this.spr_u201D_));
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprfdl);
   }

   static {
      int[] aint = new int[64];
      boolean flag = true;
      aint[0] = 1116352408;
      aint[1] = 1899447441;
      aint[2] = -1245643825;
      aint[3] = -373957723;
      aint[4] = 961987163;
      aint[5] = 1508970993;
      aint[6] = -1841331548;
      aint[7] = -1424204075;
      aint[8] = -670586216;
      aint[9] = 310598401;
      aint[10] = 607225278;
      aint[11] = 1426881987;
      aint[12] = 1925078388;
      aint[13] = -2132889090;
      aint[14] = -1680079193;
      aint[15] = -1046744716;
      aint[16] = -459576895;
      aint[17] = -272742522;
      aint[18] = 264347078;
      aint[19] = 604807628;
      aint[20] = 770255983;
      aint[21] = 1249150122;
      aint[22] = 1555081692;
      aint[23] = 1996064986;
      aint[24] = -1740746414;
      aint[25] = -1473132947;
      aint[26] = -1341970488;
      aint[27] = -1084653625;
      aint[28] = -958395405;
      aint[29] = -710438585;
      aint[30] = 113926993;
      aint[31] = 338241895;
      aint[32] = 666307205;
      aint[33] = 773529912;
      aint[34] = 1294757372;
      aint[35] = 1396182291;
      aint[36] = 1695183700;
      aint[37] = 1986661051;
      aint[38] = -2117940946;
      aint[39] = -1838011259;
      aint[40] = -1564481375;
      aint[41] = -1474664885;
      aint[42] = -1035236496;
      aint[43] = -949202525;
      aint[44] = -778901479;
      aint[45] = -694614492;
      aint[46] = -200395387;
      aint[47] = 275423344;
      aint[48] = 430227734;
      aint[49] = 506948616;
      aint[50] = 659060556;
      aint[51] = 883997877;
      aint[52] = 958139571;
      aint[53] = 1322822218;
      aint[54] = 1537002063;
      aint[55] = 1747873779;
      aint[56] = 1955562222;
      aint[57] = 2024104815;
      aint[58] = -2067236844;
      aint[59] = -1933114872;
      aint[60] = -1866530822;
      aint[61] = -1538233109;
      aint[62] = -1090935817;
      aint[63] = -965641998;
      spr_u2031_ = aint;
   }

   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte.length != 0 && abyte.length <= 64 && abyte.length >= 16 && abyte.length % 8 == 0) {
         this.spr_u2503__uFE3C_/* $VF was: spr┃︼ */(abyte, this.spr_u2026_, 0, 0);

         int i;
         for (int j = i = 16; j < 64; j = i) {
            int l = this.spr_u2026_[i - 2] >>> 17;
            int k = i;
            l = ((l | this.spr_u2026_[i - 2] << -17) ^ (this.spr_u2026_[i - 2] >>> 19 | this.spr_u2026_[i - 2] << -19) ^ this.spr_u2026_[i - 2] >>> 10)
               + this.spr_u2026_[i - 7]
               + ((this.spr_u2026_[i - 15] >>> 7 | this.spr_u2026_[i - 15] << -7) ^ (this.spr_u2026_[i - 15] >>> 18 | this.spr_u2026_[i - 15] << -18) ^ this.spr_u2026_[i - 15] >>> 3)
               + this.spr_u2026_[i - 16];
            i++;
            this.spr_u2026_[k] = l;
         }
      } else {
         throw new IllegalArgumentException(
            sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1p\u0003{\u0003tP5\t}\u001b8\u000fm\u0011lBz\u00078S.B5B.V8\u0000a\u0016}\u00118\u0003v\u00068\u000fm\u000el\u000bh\u000e}Bw\u00048Z"
            )
         );
      }
   }

   public spraal() {
      this.spr_u2026_ = null;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 32;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("n3\\8\\7\u000f{S4I{T5T/T:Q2N>Y"));
      }

      if (i + 32 > abyte.length) {
         throw new sprddl(sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\fh\u0017lBz\u0017~\u0004}\u00108\u0016w\r8\u0011p\rj\u0016"));
      }

      if (j + 32 > abyte1.length) {
         throw new sprwjl(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("R.I+H/\u001d9H=[>O{I4R{N3R)I"));
      }

      if (this.spr_u201D_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 32;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u0003{\u0003tP");
   }

   private void spr_u3180__uFE3C_(int[] state, byte[] output, int outputOffset) {
      for (int i = 0; i < state.length; i++) {
         output[outputOffset++] = (byte)(state[i] >>> 24);
         output[outputOffset++] = (byte)(state[i] >>> 16);
         output[outputOffset++] = (byte)(state[i] >>> 8);
         output[outputOffset++] = (byte)state[i];
      }
   }

   private void spr_u2503__uFE3C_(byte[] input, int[] words, int inputOffset, int wordIndex) {
      while (wordIndex < input.length / 4) {
         int b0 = input[inputOffset] & 0xFF;
         int b1 = input[++inputOffset] & 0xFF;
         int b2 = input[++inputOffset] & 0xFF;
         int b3 = input[++inputOffset] & 0xFF;
         ++inputOffset;
         words[wordIndex++] = b0 << 24 | b1 << 16 | b2 << 8 | b3;
      }
   }

   private void spr_u2046__u244A_(byte[] input, int[] state, int inputOffset, int stateIndex) {
      while (stateIndex < 8) {
         int b0 = input[inputOffset] & 0xFF;
         int b1 = input[++inputOffset] & 0xFF;
         int b2 = input[++inputOffset] & 0xFF;
         int b3 = input[++inputOffset] & 0xFF;
         ++inputOffset;
         state[stateIndex++] = b0 << 24 | b1 << 16 | b2 << 8 | b3;
      }
   }

   private void spr_u2501__uFE3C_(byte[] input, int inputOffset, byte[] output, int outputOffset) {
      int[] state = new int[8];
      this.spr_u2046__u244A_(input, state, inputOffset, 0);
      for (int round = 0; round < 64; round++) {
         int t1 = (state[4] >>> 6 | state[4] << -6) ^ (state[4] >>> 11 | state[4] << -11) ^ (state[4] >>> 25 | state[4] << -25);
         t1 += state[4] & state[5] ^ ~state[4] & state[6];
         t1 += state[7] + spr_u2031_[round] + this.spr_u2026_[round];
         state[7] = state[6];
         state[6] = state[5];
         state[5] = state[4];
         state[4] = state[3] + t1;
         state[3] = state[2];
         state[2] = state[1];
         state[1] = state[0];
         state[0] = t1 + ((state[0] >>> 2 | state[0] << -2) ^ (state[0] >>> 13 | state[0] << -13) ^ (state[0] >>> 22 | state[0] << -22))
            + (state[0] & state[2] ^ state[0] & state[3] ^ state[2] & state[3]);
      }
      this.spr_u3180__uFE3C_(state, output, outputOffset);
   }

   private void spr_u2103__uFE3C_(byte[] input, int inputOffset, byte[] output, int outputOffset) {
      int[] state = new int[8];
      this.spr_u2046__u244A_(input, state, inputOffset, 0);
      for (int round = 63; round > -1; round--) {
         int t1 = state[0] - ((state[1] >>> 2 | state[1] << -2) ^ (state[1] >>> 13 | state[1] << -13) ^ (state[1] >>> 22 | state[1] << -22))
            - (state[1] & state[2] ^ state[1] & state[3] ^ state[2] & state[3]);
         state[0] = state[1];
         state[1] = state[2];
         state[2] = state[3];
         state[3] = state[4] - t1;
         state[4] = state[5];
         state[5] = state[6];
         state[6] = state[7];
         state[7] = t1 - spr_u2031_[round] - this.spr_u2026_[round]
            - ((state[4] >>> 6 | state[4] << -6) ^ (state[4] >>> 11 | state[4] << -11) ^ (state[4] >>> 25 | state[4] << -25))
            - (state[4] & state[5] ^ ~state[4] & state[6]);
      }
      this.spr_u3180__uFE3C_(state, output, outputOffset);
   }
}
