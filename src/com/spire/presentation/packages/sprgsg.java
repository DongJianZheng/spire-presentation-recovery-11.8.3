package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprgsg extends InputStream {
   private final sprzu spr_u2021_;
   private final sprtpk spr_u2022_;
   private final int spr_u00AE_;
   private int spr_u00A9_;
   private final int spr_u2019_;
   private final byte[] spr_u00B6_;
   private final byte[] spr_u201C_;
   private long spr_u2018_;
   private final boolean spr_u2020_;
   private final byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private long spr_u201D_ = 0L;
   private final InputStream spr_u2031_;

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      int j = (int)Math.min(i, this.available());
      this.spr_u00A9_ += j;
      return j;
   }

   @Override
   public int available() throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      return this.spr_u203C_ == null ? -1 : this.spr_u203C_.length - this.spr_u00A9_;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      return this.spr_u203C_ == null ? -1 : this.spr_u203C_[this.spr_u00A9_++] & 0xFF;
   }

   public sprgsg(boolean i, InputStream inputstream, sprzu sprzu, sprtpk sprtpk, byte[] abyte, int j, int k, int l, byte[] abyte1) throws IOException {
      this.spr_u2018_ = 0L;
      this.spr_u2020_ = (boolean)i;
      this.spr_u2031_ = inputstream;
      this.spr_u2026_ = abyte;
      this.spr_u00AE_ = (int)sprlxg.spr_u00AE__u232B_/* $VF was: spr®⌫ */(l);
      this.spr_u2019_ = sprsgm.spr_u258E__u2500_/* $VF was: spr▎─ */(k);
      byte[] abyte2 = new byte[this.spr_u00AE_ + this.spr_u2019_ + this.spr_u2019_];
      boolean flag = true;
      this.spr_u00B6_ = abyte2;
      this.spr_u2021_ = sprzu;
      this.spr_u2022_ = sprtpk;
      this.spr_u201C_ = abyte1;
      sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, this.spr_u00B6_, 0, this.spr_u2019_ + this.spr_u2019_);
      this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
      this.spr_u00A9_ = 0;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      if (this.spr_u203C_ == null) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u203C_, this.spr_u00A9_, abyte, i, k);
      this.spr_u00A9_ += k;
      return k;
   }

   private byte[] spr_u2587__u2326_() throws java.io.IOException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2031_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
      int recoveredValue4 = (recoveredValue2 + recoveredValue3);
      int recoveredValue5 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00AE_;
      int recoveredValue6 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue0), (byte[])(recoveredValue1), (int)(recoveredValue4), (int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      if (!(recoveredValue6 != 0)) {
         return (byte[])(null);
      }
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
      if ((recoveredValue8 ? 1 : 0) == 0) {
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
         int recoveredValue10 = recoveredValue9.length;
         byte[] recoveredValue11 = new byte[recoveredValue10];
         byte[] recoveredValue12 = recoveredValue11;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
         int recoveredValue15 = recoveredValue14.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(recoveredValue12), (int)(0), (int)(recoveredValue15));
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
         if ((recoveredValue16 ? 1 : 0) == 0) {
            byte[] recoveredValue17 = new byte[recoveredValue7];
            byte[] recoveredValue18 = recoveredValue17;
            int recoveredValue53;
            tryExitrecoveredValue19: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue20 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               com.spire.presentation.packages.sprtxk recoveredValue26 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue20)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue26));
               com.spire.presentation.packages.sprzu recoveredValue27 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue28 = recoveredValue12.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue27)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue28));
               com.spire.presentation.packages.sprzu recoveredValue29 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               byte[] recoveredValue30 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
               int recoveredValue31 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
               int recoveredValue32 = (recoveredValue7 + recoveredValue31);
               int recoveredValue33 = ((com.spire.presentation.packages.sprzu)(recoveredValue29)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue30), (int)(0), (int)(recoveredValue32), (byte[])(recoveredValue18), (int)(0));
               int recoveredValue34 = recoveredValue33;
               com.spire.presentation.packages.sprzu recoveredValue35 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue36 = ((com.spire.presentation.packages.sprzu)(recoveredValue35)).spr_u257E_((byte[])(recoveredValue18), (int)(recoveredValue34));
               recoveredValue53 = (int)(recoveredValue34);
               break tryExitrecoveredValue19;
            } catch (com.spire.presentation.packages.sprull recoveredValue38) {
               java.io.IOException recoveredValue52 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhqba.spr_u2156__u201C_((java.lang.String)(("ZC\\^OOVTQ\u001bOIPXZHLRQ\\\u001fXWNQP\u001f"))))))))).append((long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue38)).getMessage())))))).toString())));
               throw recoveredValue52;
            }
            }
            long recoveredValue54 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
            int recoveredValue55 = recoveredValue18.length;
            long recoveredValue56 = (long)(recoveredValue55);
            long recoveredValue57 = (recoveredValue54 + recoveredValue56);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_ = recoveredValue57;
            long recoveredValue58 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            long recoveredValue59 = (recoveredValue58 + 1L);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_ = recoveredValue59;
            byte[] recoveredValue60 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue61 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue62 = (recoveredValue7 + recoveredValue61);
            byte[] recoveredValue63 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue64 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue60), (int)(recoveredValue62), (java.lang.Object)(recoveredValue63), (int)(0), (int)(recoveredValue64));
            int recoveredValue65 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00AE_;
            if (!(recoveredValue7 == recoveredValue65)) {
               boolean recoveredValue66 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
               if ((recoveredValue66 ? 1 : 0) == 0) {
                  byte[] recoveredValue67 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue68 = recoveredValue67.length;
                  int recoveredValue69 = (recoveredValue68 + 8);
                  byte[] recoveredValue70 = new byte[recoveredValue69];
                  byte[] recoveredValue71 = recoveredValue70;
                  byte[] recoveredValue72 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue73 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue74 = recoveredValue73.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue72), (int)(0), (java.lang.Object)(recoveredValue71), (int)(0), (int)(recoveredValue74));
                  long recoveredValue75 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                  byte[] recoveredValue76 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue75));
                  byte[] recoveredValue77 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue78 = recoveredValue77.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue76), (int)(0), (java.lang.Object)(recoveredValue71), (int)(recoveredValue78), (int)(8));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue79 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue85 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue79)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue85));
                     com.spire.presentation.packages.sprzu recoveredValue86 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue87 = recoveredValue71.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue86)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue71), (int)(0), (int)(recoveredValue87));
                     boolean recoveredValue88 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue88 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue89 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue90 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue91 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue92 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue93 = ((com.spire.presentation.packages.sprzu)(recoveredValue89)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue90), (int)(0), (int)(recoveredValue91), (byte[])(recoveredValue92), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue94 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue95 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue96 = ((com.spire.presentation.packages.sprzu)(recoveredValue94)).spr_u257E_((byte[])(recoveredValue95), (int)(0));
                        return (byte[])(recoveredValue18);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue97 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue98 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue99 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue98));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue97)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue99), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue100 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue101 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue102 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue103 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue104 = ((com.spire.presentation.packages.sprzu)(recoveredValue100)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue101), (int)(0), (int)(recoveredValue102), (byte[])(recoveredValue103), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue105 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue106 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue107 = ((com.spire.presentation.packages.sprzu)(recoveredValue105)).spr_u257E_((byte[])(recoveredValue106), (int)(0));
                        return (byte[])(recoveredValue18);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue108) {
                     java.io.IOException recoveredValue118 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue108)).getMessage())))))).toString())));
                     throw recoveredValue118;
                  }
               } else {
                  byte[] recoveredValue119 = new byte[13];
                  byte[] recoveredValue120 = recoveredValue119;
                  byte[] recoveredValue121 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue122 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue123 = recoveredValue122.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue121), (int)(0), (java.lang.Object)(recoveredValue120), (int)(0), (int)(recoveredValue123));
                  long recoveredValue124 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue120), (long)(recoveredValue124));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue125 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue131 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue125)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue131));
                     com.spire.presentation.packages.sprzu recoveredValue132 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue133 = recoveredValue120.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue132)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue120), (int)(0), (int)(recoveredValue133));
                     boolean recoveredValue134 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue134 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue135 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue136 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue137 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue138 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue139 = ((com.spire.presentation.packages.sprzu)(recoveredValue135)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue136), (int)(0), (int)(recoveredValue137), (byte[])(recoveredValue138), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue140 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue141 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue142 = ((com.spire.presentation.packages.sprzu)(recoveredValue140)).spr_u257E_((byte[])(recoveredValue141), (int)(0));
                        return (byte[])(recoveredValue18);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue143 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue144 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue145 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue144));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue143)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue145), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue146 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue147 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue148 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue149 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue150 = ((com.spire.presentation.packages.sprzu)(recoveredValue146)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue147), (int)(0), (int)(recoveredValue148), (byte[])(recoveredValue149), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue151 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue152 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue153 = ((com.spire.presentation.packages.sprzu)(recoveredValue151)).spr_u257E_((byte[])(recoveredValue152), (int)(0));
                        return (byte[])(recoveredValue18);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue154) {
                     java.io.IOException recoveredValue164 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue154)).getMessage())))))).toString())));
                     throw recoveredValue164;
                  }
               }
            }
            java.io.InputStream recoveredValue165 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2031_;
            byte[] recoveredValue166 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue167 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue168 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue169 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue165), (byte[])(recoveredValue166), (int)(recoveredValue167), (int)(recoveredValue168));
            return (byte[])(recoveredValue18);
         } else {
            long recoveredValue170 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue12), (long)(recoveredValue170));
            byte[] recoveredValue171 = new byte[recoveredValue7];
            byte[] recoveredValue172 = recoveredValue171;
            int recoveredValue207;
            tryExitrecoveredValue173: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue174 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               com.spire.presentation.packages.sprtxk recoveredValue180 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue174)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue180));
               com.spire.presentation.packages.sprzu recoveredValue181 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue182 = recoveredValue12.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue181)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue182));
               com.spire.presentation.packages.sprzu recoveredValue183 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               byte[] recoveredValue184 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
               int recoveredValue185 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
               int recoveredValue186 = (recoveredValue7 + recoveredValue185);
               int recoveredValue187 = ((com.spire.presentation.packages.sprzu)(recoveredValue183)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue184), (int)(0), (int)(recoveredValue186), (byte[])(recoveredValue172), (int)(0));
               int recoveredValue188 = recoveredValue187;
               com.spire.presentation.packages.sprzu recoveredValue189 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue190 = ((com.spire.presentation.packages.sprzu)(recoveredValue189)).spr_u257E_((byte[])(recoveredValue172), (int)(recoveredValue188));
               recoveredValue207 = (int)(recoveredValue188);
               break tryExitrecoveredValue173;
            } catch (com.spire.presentation.packages.sprull recoveredValue192) {
               java.io.IOException recoveredValue206 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhqba.spr_u2156__u201C_((java.lang.String)(("ZC\\^OOVTQ\u001bOIPXZHLRQ\\\u001fXWNQP\u001f"))))))))).append((long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue192)).getMessage())))))).toString())));
               throw recoveredValue206;
            }
            }
            long recoveredValue208 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
            int recoveredValue209 = recoveredValue172.length;
            long recoveredValue210 = (long)(recoveredValue209);
            long recoveredValue211 = (recoveredValue208 + recoveredValue210);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_ = recoveredValue211;
            long recoveredValue212 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            long recoveredValue213 = (recoveredValue212 + 1L);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_ = recoveredValue213;
            byte[] recoveredValue214 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue215 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue216 = (recoveredValue7 + recoveredValue215);
            byte[] recoveredValue217 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue218 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue214), (int)(recoveredValue216), (java.lang.Object)(recoveredValue217), (int)(0), (int)(recoveredValue218));
            int recoveredValue219 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00AE_;
            if (!(recoveredValue7 == recoveredValue219)) {
               boolean recoveredValue220 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
               if ((recoveredValue220 ? 1 : 0) == 0) {
                  byte[] recoveredValue221 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue222 = recoveredValue221.length;
                  int recoveredValue223 = (recoveredValue222 + 8);
                  byte[] recoveredValue224 = new byte[recoveredValue223];
                  byte[] recoveredValue225 = recoveredValue224;
                  byte[] recoveredValue226 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue227 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue228 = recoveredValue227.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue226), (int)(0), (java.lang.Object)(recoveredValue225), (int)(0), (int)(recoveredValue228));
                  long recoveredValue229 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                  byte[] recoveredValue230 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue229));
                  byte[] recoveredValue231 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue232 = recoveredValue231.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue230), (int)(0), (java.lang.Object)(recoveredValue225), (int)(recoveredValue232), (int)(8));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue233 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue239 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue233)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue239));
                     com.spire.presentation.packages.sprzu recoveredValue240 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue241 = recoveredValue225.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue240)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue225), (int)(0), (int)(recoveredValue241));
                     boolean recoveredValue242 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue242 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue243 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue244 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue245 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue246 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue247 = ((com.spire.presentation.packages.sprzu)(recoveredValue243)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue244), (int)(0), (int)(recoveredValue245), (byte[])(recoveredValue246), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue248 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue249 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue250 = ((com.spire.presentation.packages.sprzu)(recoveredValue248)).spr_u257E_((byte[])(recoveredValue249), (int)(0));
                        return (byte[])(recoveredValue172);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue251 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue252 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue253 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue252));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue251)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue253), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue254 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue255 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue256 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue257 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue258 = ((com.spire.presentation.packages.sprzu)(recoveredValue254)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue255), (int)(0), (int)(recoveredValue256), (byte[])(recoveredValue257), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue259 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue260 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue261 = ((com.spire.presentation.packages.sprzu)(recoveredValue259)).spr_u257E_((byte[])(recoveredValue260), (int)(0));
                        return (byte[])(recoveredValue172);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue262) {
                     java.io.IOException recoveredValue272 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue262)).getMessage())))))).toString())));
                     throw recoveredValue272;
                  }
               } else {
                  byte[] recoveredValue273 = new byte[13];
                  byte[] recoveredValue274 = recoveredValue273;
                  byte[] recoveredValue275 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue276 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue277 = recoveredValue276.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue275), (int)(0), (java.lang.Object)(recoveredValue274), (int)(0), (int)(recoveredValue277));
                  long recoveredValue278 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue274), (long)(recoveredValue278));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue279 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue285 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue279)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue285));
                     com.spire.presentation.packages.sprzu recoveredValue286 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue287 = recoveredValue274.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue286)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue274), (int)(0), (int)(recoveredValue287));
                     boolean recoveredValue288 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue288 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue289 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue290 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue291 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue292 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue293 = ((com.spire.presentation.packages.sprzu)(recoveredValue289)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue290), (int)(0), (int)(recoveredValue291), (byte[])(recoveredValue292), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue294 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue295 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue296 = ((com.spire.presentation.packages.sprzu)(recoveredValue294)).spr_u257E_((byte[])(recoveredValue295), (int)(0));
                        return (byte[])(recoveredValue172);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue297 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue298 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue299 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue298));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue297)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue299), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue300 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue301 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue302 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue303 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue304 = ((com.spire.presentation.packages.sprzu)(recoveredValue300)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue302), (byte[])(recoveredValue303), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue305 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue306 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue307 = ((com.spire.presentation.packages.sprzu)(recoveredValue305)).spr_u257E_((byte[])(recoveredValue306), (int)(0));
                        return (byte[])(recoveredValue172);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue308) {
                     java.io.IOException recoveredValue318 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue308)).getMessage())))))).toString())));
                     throw recoveredValue318;
                  }
               }
            }
            java.io.InputStream recoveredValue319 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2031_;
            byte[] recoveredValue320 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue321 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue322 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue323 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue319), (byte[])(recoveredValue320), (int)(recoveredValue321), (int)(recoveredValue322));
            return (byte[])(recoveredValue172);
         }
      } else {
         byte[] recoveredValue324 = new byte[13];
         byte[] recoveredValue325 = recoveredValue324;
         byte[] recoveredValue326 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
         byte[] recoveredValue327 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
         int recoveredValue328 = recoveredValue327.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue326), (int)(0), (java.lang.Object)(recoveredValue325), (int)(0), (int)(recoveredValue328));
         boolean recoveredValue329 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
         if ((recoveredValue329 ? 1 : 0) == 0) {
            byte[] recoveredValue330 = new byte[recoveredValue7];
            byte[] recoveredValue331 = recoveredValue330;
            int recoveredValue366;
            tryExitrecoveredValue332: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue333 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               com.spire.presentation.packages.sprtxk recoveredValue339 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue333)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue339));
               com.spire.presentation.packages.sprzu recoveredValue340 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue341 = recoveredValue325.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue340)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue325), (int)(0), (int)(recoveredValue341));
               com.spire.presentation.packages.sprzu recoveredValue342 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               byte[] recoveredValue343 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
               int recoveredValue344 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
               int recoveredValue345 = (recoveredValue7 + recoveredValue344);
               int recoveredValue346 = ((com.spire.presentation.packages.sprzu)(recoveredValue342)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue343), (int)(0), (int)(recoveredValue345), (byte[])(recoveredValue331), (int)(0));
               int recoveredValue347 = recoveredValue346;
               com.spire.presentation.packages.sprzu recoveredValue348 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue349 = ((com.spire.presentation.packages.sprzu)(recoveredValue348)).spr_u257E_((byte[])(recoveredValue331), (int)(recoveredValue347));
               recoveredValue366 = (int)(recoveredValue347);
               break tryExitrecoveredValue332;
            } catch (com.spire.presentation.packages.sprull recoveredValue351) {
               java.io.IOException recoveredValue365 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhqba.spr_u2156__u201C_((java.lang.String)(("ZC\\^OOVTQ\u001bOIPXZHLRQ\\\u001fXWNQP\u001f"))))))))).append((long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue351)).getMessage())))))).toString())));
               throw recoveredValue365;
            }
            }
            long recoveredValue367 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
            int recoveredValue368 = recoveredValue331.length;
            long recoveredValue369 = (long)(recoveredValue368);
            long recoveredValue370 = (recoveredValue367 + recoveredValue369);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_ = recoveredValue370;
            long recoveredValue371 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            long recoveredValue372 = (recoveredValue371 + 1L);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_ = recoveredValue372;
            byte[] recoveredValue373 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue374 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue375 = (recoveredValue7 + recoveredValue374);
            byte[] recoveredValue376 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue377 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue373), (int)(recoveredValue375), (java.lang.Object)(recoveredValue376), (int)(0), (int)(recoveredValue377));
            int recoveredValue378 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00AE_;
            if (!(recoveredValue7 == recoveredValue378)) {
               boolean recoveredValue379 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
               if ((recoveredValue379 ? 1 : 0) == 0) {
                  byte[] recoveredValue380 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue381 = recoveredValue380.length;
                  int recoveredValue382 = (recoveredValue381 + 8);
                  byte[] recoveredValue383 = new byte[recoveredValue382];
                  byte[] recoveredValue384 = recoveredValue383;
                  byte[] recoveredValue385 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue386 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue387 = recoveredValue386.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue385), (int)(0), (java.lang.Object)(recoveredValue384), (int)(0), (int)(recoveredValue387));
                  long recoveredValue388 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                  byte[] recoveredValue389 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue388));
                  byte[] recoveredValue390 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue391 = recoveredValue390.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue389), (int)(0), (java.lang.Object)(recoveredValue384), (int)(recoveredValue391), (int)(8));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue392 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue398 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue392)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue398));
                     com.spire.presentation.packages.sprzu recoveredValue399 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue400 = recoveredValue384.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue399)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue384), (int)(0), (int)(recoveredValue400));
                     boolean recoveredValue401 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue401 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue402 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue403 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue404 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue405 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue406 = ((com.spire.presentation.packages.sprzu)(recoveredValue402)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue403), (int)(0), (int)(recoveredValue404), (byte[])(recoveredValue405), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue407 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue408 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue409 = ((com.spire.presentation.packages.sprzu)(recoveredValue407)).spr_u257E_((byte[])(recoveredValue408), (int)(0));
                        return (byte[])(recoveredValue331);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue410 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue411 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue412 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue411));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue410)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue412), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue413 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue414 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue415 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue416 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue417 = ((com.spire.presentation.packages.sprzu)(recoveredValue413)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue414), (int)(0), (int)(recoveredValue415), (byte[])(recoveredValue416), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue418 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue419 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue420 = ((com.spire.presentation.packages.sprzu)(recoveredValue418)).spr_u257E_((byte[])(recoveredValue419), (int)(0));
                        return (byte[])(recoveredValue331);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue421) {
                     java.io.IOException recoveredValue431 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue421)).getMessage())))))).toString())));
                     throw recoveredValue431;
                  }
               } else {
                  byte[] recoveredValue432 = new byte[13];
                  byte[] recoveredValue433 = recoveredValue432;
                  byte[] recoveredValue434 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue435 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue436 = recoveredValue435.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue434), (int)(0), (java.lang.Object)(recoveredValue433), (int)(0), (int)(recoveredValue436));
                  long recoveredValue437 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue433), (long)(recoveredValue437));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue438 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue444 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue438)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue444));
                     com.spire.presentation.packages.sprzu recoveredValue445 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue446 = recoveredValue433.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue445)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue433), (int)(0), (int)(recoveredValue446));
                     boolean recoveredValue447 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue447 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue448 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue449 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue450 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue451 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue452 = ((com.spire.presentation.packages.sprzu)(recoveredValue448)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue449), (int)(0), (int)(recoveredValue450), (byte[])(recoveredValue451), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue453 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue454 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue455 = ((com.spire.presentation.packages.sprzu)(recoveredValue453)).spr_u257E_((byte[])(recoveredValue454), (int)(0));
                        return (byte[])(recoveredValue331);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue456 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue457 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue458 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue457));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue456)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue458), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue459 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue460 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue461 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue462 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue463 = ((com.spire.presentation.packages.sprzu)(recoveredValue459)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue460), (int)(0), (int)(recoveredValue461), (byte[])(recoveredValue462), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue464 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue465 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue466 = ((com.spire.presentation.packages.sprzu)(recoveredValue464)).spr_u257E_((byte[])(recoveredValue465), (int)(0));
                        return (byte[])(recoveredValue331);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue467) {
                     java.io.IOException recoveredValue477 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue467)).getMessage())))))).toString())));
                     throw recoveredValue477;
                  }
               }
            }
            java.io.InputStream recoveredValue478 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2031_;
            byte[] recoveredValue479 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue480 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue481 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue482 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue478), (byte[])(recoveredValue479), (int)(recoveredValue480), (int)(recoveredValue481));
            return (byte[])(recoveredValue331);
         } else {
            long recoveredValue483 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue325), (long)(recoveredValue483));
            byte[] recoveredValue484 = new byte[recoveredValue7];
            byte[] recoveredValue485 = recoveredValue484;
            int recoveredValue520;
            tryExitrecoveredValue486: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue487 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               com.spire.presentation.packages.sprtxk recoveredValue493 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue487)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue493));
               com.spire.presentation.packages.sprzu recoveredValue494 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue495 = recoveredValue325.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue494)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue325), (int)(0), (int)(recoveredValue495));
               com.spire.presentation.packages.sprzu recoveredValue496 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               byte[] recoveredValue497 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
               int recoveredValue498 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
               int recoveredValue499 = (recoveredValue7 + recoveredValue498);
               int recoveredValue500 = ((com.spire.presentation.packages.sprzu)(recoveredValue496)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue497), (int)(0), (int)(recoveredValue499), (byte[])(recoveredValue485), (int)(0));
               int recoveredValue501 = recoveredValue500;
               com.spire.presentation.packages.sprzu recoveredValue502 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
               int recoveredValue503 = ((com.spire.presentation.packages.sprzu)(recoveredValue502)).spr_u257E_((byte[])(recoveredValue485), (int)(recoveredValue501));
               recoveredValue520 = (int)(recoveredValue501);
               break tryExitrecoveredValue486;
            } catch (com.spire.presentation.packages.sprull recoveredValue505) {
               java.io.IOException recoveredValue519 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhqba.spr_u2156__u201C_((java.lang.String)(("ZC\\^OOVTQ\u001bOIPXZHLRQ\\\u001fXWNQP\u001f"))))))))).append((long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue505)).getMessage())))))).toString())));
               throw recoveredValue519;
            }
            }
            long recoveredValue521 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
            int recoveredValue522 = recoveredValue485.length;
            long recoveredValue523 = (long)(recoveredValue522);
            long recoveredValue524 = (recoveredValue521 + recoveredValue523);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_ = recoveredValue524;
            long recoveredValue525 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
            long recoveredValue526 = (recoveredValue525 + 1L);
            ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_ = recoveredValue526;
            byte[] recoveredValue527 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue528 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue529 = (recoveredValue7 + recoveredValue528);
            byte[] recoveredValue530 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue531 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue527), (int)(recoveredValue529), (java.lang.Object)(recoveredValue530), (int)(0), (int)(recoveredValue531));
            int recoveredValue532 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00AE_;
            if (!(recoveredValue7 == recoveredValue532)) {
               boolean recoveredValue533 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
               if ((recoveredValue533 ? 1 : 0) == 0) {
                  byte[] recoveredValue534 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue535 = recoveredValue534.length;
                  int recoveredValue536 = (recoveredValue535 + 8);
                  byte[] recoveredValue537 = new byte[recoveredValue536];
                  byte[] recoveredValue538 = recoveredValue537;
                  byte[] recoveredValue539 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue540 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue541 = recoveredValue540.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue539), (int)(0), (java.lang.Object)(recoveredValue538), (int)(0), (int)(recoveredValue541));
                  long recoveredValue542 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                  byte[] recoveredValue543 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue542));
                  byte[] recoveredValue544 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue545 = recoveredValue544.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue543), (int)(0), (java.lang.Object)(recoveredValue538), (int)(recoveredValue545), (int)(8));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue546 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue552 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue546)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue552));
                     com.spire.presentation.packages.sprzu recoveredValue553 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue554 = recoveredValue538.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue553)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue554));
                     boolean recoveredValue555 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue555 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue556 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue557 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue558 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue559 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue560 = ((com.spire.presentation.packages.sprzu)(recoveredValue556)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue557), (int)(0), (int)(recoveredValue558), (byte[])(recoveredValue559), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue561 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue562 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue563 = ((com.spire.presentation.packages.sprzu)(recoveredValue561)).spr_u257E_((byte[])(recoveredValue562), (int)(0));
                        return (byte[])(recoveredValue485);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue564 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue565 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue566 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue565));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue564)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue566), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue567 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue568 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue569 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue570 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue571 = ((com.spire.presentation.packages.sprzu)(recoveredValue567)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue568), (int)(0), (int)(recoveredValue569), (byte[])(recoveredValue570), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue572 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue573 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue574 = ((com.spire.presentation.packages.sprzu)(recoveredValue572)).spr_u257E_((byte[])(recoveredValue573), (int)(0));
                        return (byte[])(recoveredValue485);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue575) {
                     java.io.IOException recoveredValue585 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue575)).getMessage())))))).toString())));
                     throw recoveredValue585;
                  }
               } else {
                  byte[] recoveredValue586 = new byte[13];
                  byte[] recoveredValue587 = recoveredValue586;
                  byte[] recoveredValue588 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  byte[] recoveredValue589 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201C_;
                  int recoveredValue590 = recoveredValue589.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue588), (int)(0), (java.lang.Object)(recoveredValue587), (int)(0), (int)(recoveredValue590));
                  long recoveredValue591 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue587), (long)(recoveredValue591));
                  try {
                     com.spire.presentation.packages.sprzu recoveredValue592 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     com.spire.presentation.packages.sprtxk recoveredValue598 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.sprgsg)(this)).spr_u2022_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.sprgsg)(this)).spr_u2026_)), (long)((((com.spire.presentation.packages.sprgsg)(this)).spr_u201D_))))));
                     ((com.spire.presentation.packages.sprzu)(recoveredValue592)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue598));
                     com.spire.presentation.packages.sprzu recoveredValue599 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                     int recoveredValue600 = recoveredValue587.length;
                     ((com.spire.presentation.packages.sprzu)(recoveredValue599)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue587), (int)(0), (int)(recoveredValue600));
                     boolean recoveredValue601 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2020_;
                     if ((recoveredValue601 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzu recoveredValue602 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue603 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue604 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue605 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue606 = ((com.spire.presentation.packages.sprzu)(recoveredValue602)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue603), (int)(0), (int)(recoveredValue604), (byte[])(recoveredValue605), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue607 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue608 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue609 = ((com.spire.presentation.packages.sprzu)(recoveredValue607)).spr_u257E_((byte[])(recoveredValue608), (int)(0));
                        return (byte[])(recoveredValue485);
                     } else {
                        com.spire.presentation.packages.sprzu recoveredValue610 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        long recoveredValue611 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2018_;
                        byte[] recoveredValue612 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue611));
                        ((com.spire.presentation.packages.sprzu)(recoveredValue610)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue612), (int)(0), (int)(8));
                        com.spire.presentation.packages.sprzu recoveredValue613 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue614 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue615 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
                        byte[] recoveredValue616 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue617 = ((com.spire.presentation.packages.sprzu)(recoveredValue613)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue614), (int)(0), (int)(recoveredValue615), (byte[])(recoveredValue616), (int)(0));
                        com.spire.presentation.packages.sprzu recoveredValue618 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2021_;
                        byte[] recoveredValue619 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
                        int recoveredValue620 = ((com.spire.presentation.packages.sprzu)(recoveredValue618)).spr_u257E_((byte[])(recoveredValue619), (int)(0));
                        return (byte[])(recoveredValue485);
                     }
                  } catch (com.spire.presentation.packages.sprull recoveredValue621) {
                     java.io.IOException recoveredValue631 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsdn.spr_u2156__u201C_((java.lang.String)(("\u0012W\u0014J\u0007[\u001e@\u0019\u000f\u0007]\u0018L\u0012\\\u0004F\u0019HWI\u001eA\u0016CW[\u0016HM\u000f"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue621)).getMessage())))))).toString())));
                     throw recoveredValue631;
                  }
               }
            }
            java.io.InputStream recoveredValue632 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2031_;
            byte[] recoveredValue633 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u00B6_;
            int recoveredValue634 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue635 = ((com.spire.presentation.packages.sprgsg)(this)).spr_u2019_;
            int recoveredValue636 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue632), (byte[])(recoveredValue633), (int)(recoveredValue634), (int)(recoveredValue635));
            return (byte[])(recoveredValue485);
         }
      }
   }
}
