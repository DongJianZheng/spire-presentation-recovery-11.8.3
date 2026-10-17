package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spruyg extends OutputStream {
   private final int spr_u2022_;
   private final byte[] spr_u00AE_;
   private final sprtpk spr_u00A9_;
   private final int spr_u2019_;
   private final sprzu spr_u00B6_;
   private final byte[] spr_u201C_;
   private long spr_u2018_ = 0L;
   private final boolean spr_u2020_;
   private final OutputStream spr_u2026_;
   private long spr_u203C_ = 0L;
   private int spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public void close() throws java.io.IOException {
      this.spr_u2547__uFE34_();
      return;
   }

   public spruyg(boolean i, OutputStream outputstream, sprzu sprzu, sprtpk sprtpk, byte[] abyte, int j, int k, int l) {
      this.spr_u2020_ = (boolean)i;
      this.spr_u2026_ = outputstream;
      this.spr_u2031_ = abyte;
      this.spr_u2019_ = (int)sprlxg.spr_u00AE__u232B_/* $VF was: spr®⌫ */(l);
      this.spr_u2022_ = sprsgm.spr_u258E__u2500_/* $VF was: spr▎─ */(k);
      byte[] abyte1 = new byte[this.spr_u2019_];
      boolean flag = true;
      this.spr_u201C_ = abyte1;
      this.spr_u00B6_ = sprzu;
      this.spr_u00A9_ = sprtpk;
      this.spr_u00AE_ = this.spr_u2542__u2326_/* $VF was: spr╂⌦ */((boolean)i, j, k, l);
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_u201D_ == this.spr_u201C_.length) {
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
      }

      this.spr_u201C_[this.spr_u201D_++] = (byte)i;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u201D_ == this.spr_u201C_.length) {
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
      }

      if (j < this.spr_u201C_.length - this.spr_u201D_) {
         System.arraycopy(abyte, i, this.spr_u201C_, this.spr_u201D_, j);
         this.spr_u201D_ += j;
      } else {
         int k = this.spr_u201C_.length - this.spr_u201D_;
         System.arraycopy(abyte, i, this.spr_u201C_, this.spr_u201D_, k);
         this.spr_u201D_ += k;
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
         j -= k;
         i += k;

         for (int l = j; l >= this.spr_u201C_.length; l = j) {
            System.arraycopy(abyte, i, this.spr_u201C_, 0, this.spr_u201C_.length);
            this.spr_u201D_ = this.spr_u201C_.length;
            this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
            j -= this.spr_u201C_.length;
            i += this.spr_u201C_.length;
         }

         if (j > 0) {
            System.arraycopy(abyte, i, this.spr_u201C_, 0, j);
            this.spr_u201D_ = j;
         }
      }
   }

   private void spr_u2533__u2326_() throws IOException {
      boolean var1;
      byte[] var10000;
      if (var1 = this.spr_u2020_) {
         var10000 = new byte[13];
         boolean var10002 = true;
      } else {
         var10000 = new byte[this.spr_u00AE_.length];
         boolean var6 = true;
      }

      byte[] var2 = var10000;
      System.arraycopy(this.spr_u00AE_, 0, var2, 0, this.spr_u00AE_.length);
      if (var1) {
         sprlxg.spr_u2515__u232B_(var2, this.spr_u2018_);
      }

      try {
         boolean var10005 = true;
         this.spr_u00B6_.spr_u25A8__uFEFF__u2014_(true, new sprtxk(this.spr_u00A9_, 128, sprlxg.spr_uFE34__u232B_(this.spr_u2031_, this.spr_u2018_)));
         this.spr_u00B6_.spr_u233B__uFEFF__u2014_(var2, 0, var2.length);
         int var3 = this.spr_u00B6_.spr_u257E__uFEFF__u2014_(this.spr_u201C_, 0, this.spr_u201D_, this.spr_u201C_, 0);
         this.spr_u2026_.write(this.spr_u201C_, 0, var3);
         var3 = this.spr_u00B6_.spr_u257E_(this.spr_u201C_, 0);
         this.spr_u2026_.write(this.spr_u201C_, 0, var3);
      } catch (sprull var4) {
         throw new IOException((new StringBuilder()).insert(0, spruci.spr_u2156__u201C_("c.e3v\"o9hvv$i5c%u?h1&5n#h=&")).append(this.spr_u2018_).append(": ").append(var4.getMessage()).toString());
      }

      this.spr_u203C_ += (long)this.spr_u201D_;
      ++this.spr_u2018_;
      this.spr_u201D_ = 0;
   }

   private byte[] spr_u2542__u2326_(boolean arg0, int arg1, int arg2, int arg3) {
      if ((arg0 ? 1 : 0) == 0) {
         byte[] recoveredValue0 = com.spire.presentation.packages.sproam.spr_u2522__u2476_((int)(2), (int)(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue0);
      } else {
         byte[] recoveredValue1 = com.spire.presentation.packages.sprojm.spr_u2522__u2476_((int)(1), (int)(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue1);
      }
   }

   private void spr_u2547__uFE34_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201D_;
      if (recoveredValue0 <= 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2020_;
         boolean recoveredValue2 = recoveredValue1;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            byte[] recoveredValue3 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue4 = recoveredValue3.length;
            int recoveredValue5 = (recoveredValue4 + 8);
            byte[] recoveredValue6 = new byte[recoveredValue5];
            byte[] recoveredValue7 = recoveredValue6;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            byte[] recoveredValue9 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue10 = recoveredValue9.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue7), (int)(0), (int)(recoveredValue10));
            long recoveredValue11 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
            byte[] recoveredValue12 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue11));
            byte[] recoveredValue13 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue14 = recoveredValue13.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue14), (int)(8));
            tryExitrecoveredValue15: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue16 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprtxk recoveredValue22 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.spruyg)(this)).spr_u00A9_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.spruyg)(this)).spr_u2031_)), (long)((((com.spire.presentation.packages.spruyg)(this)).spr_u2018_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue16)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue22));
               com.spire.presentation.packages.sprzu recoveredValue23 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               int recoveredValue24 = recoveredValue7.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue23)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue24));
               if ((recoveredValue2 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzu recoveredValue25 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue26 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue27 = ((com.spire.presentation.packages.sprzu)(recoveredValue25)).spr_u257E_((byte[])(recoveredValue26), (int)(0));
                  java.io.OutputStream recoveredValue28 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue29 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue30 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue28)).write((byte[])(recoveredValue29), (int)(0), (int)(recoveredValue30));
                  
                  break tryExitrecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprzu recoveredValue32 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  long recoveredValue33 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
                  byte[] recoveredValue34 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue33));
                  ((com.spire.presentation.packages.sprzu)(recoveredValue32)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue34), (int)(0), (int)(8));
                  com.spire.presentation.packages.sprzu recoveredValue35 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue36 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprzu)(recoveredValue35)).spr_u257E_((byte[])(recoveredValue36), (int)(0));
                  java.io.OutputStream recoveredValue38 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue39 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue40 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue38)).write((byte[])(recoveredValue39), (int)(0), (int)(recoveredValue40));
                  
                  break tryExitrecoveredValue15;
               }
            } catch (com.spire.presentation.packages.sprull recoveredValue42) {
               java.io.IOException recoveredValue52 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgda.spr_u2156__u201C_((java.lang.String)(("n=h {1b*ee{7d&n6x,e\"+#b+j)+1j\"1e"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue42)).getMessage())))))).toString())));
               throw recoveredValue52;
            }
            }
            java.io.OutputStream recoveredValue53 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
            ((java.io.OutputStream)(recoveredValue53)).close();
            return;
         } else {
            byte[] recoveredValue54 = new byte[13];
            byte[] recoveredValue55 = recoveredValue54;
            byte[] recoveredValue56 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            byte[] recoveredValue57 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue58 = recoveredValue57.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue56), (int)(0), (java.lang.Object)(recoveredValue55), (int)(0), (int)(recoveredValue58));
            long recoveredValue59 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue55), (long)(recoveredValue59));
            tryExitrecoveredValue60: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue61 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprtxk recoveredValue67 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.spruyg)(this)).spr_u00A9_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.spruyg)(this)).spr_u2031_)), (long)((((com.spire.presentation.packages.spruyg)(this)).spr_u2018_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue61)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue67));
               com.spire.presentation.packages.sprzu recoveredValue68 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               int recoveredValue69 = recoveredValue55.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue68)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue55), (int)(0), (int)(recoveredValue69));
               if ((recoveredValue2 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzu recoveredValue70 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue71 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue72 = ((com.spire.presentation.packages.sprzu)(recoveredValue70)).spr_u257E_((byte[])(recoveredValue71), (int)(0));
                  java.io.OutputStream recoveredValue73 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue74 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue75 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue73)).write((byte[])(recoveredValue74), (int)(0), (int)(recoveredValue75));
                  
                  break tryExitrecoveredValue60;
               } else {
                  com.spire.presentation.packages.sprzu recoveredValue77 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  long recoveredValue78 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
                  byte[] recoveredValue79 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue78));
                  ((com.spire.presentation.packages.sprzu)(recoveredValue77)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue79), (int)(0), (int)(8));
                  com.spire.presentation.packages.sprzu recoveredValue80 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue81 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue82 = ((com.spire.presentation.packages.sprzu)(recoveredValue80)).spr_u257E_((byte[])(recoveredValue81), (int)(0));
                  java.io.OutputStream recoveredValue83 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue84 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue85 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue83)).write((byte[])(recoveredValue84), (int)(0), (int)(recoveredValue85));
                  
                  break tryExitrecoveredValue60;
               }
            } catch (com.spire.presentation.packages.sprull recoveredValue87) {
               java.io.IOException recoveredValue97 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgda.spr_u2156__u201C_((java.lang.String)(("n=h {1b*ee{7d&n6x,e\"+#b+j)+1j\"1e"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue87)).getMessage())))))).toString())));
               throw recoveredValue97;
            }
            }
            java.io.OutputStream recoveredValue98 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
            ((java.io.OutputStream)(recoveredValue98)).close();
            return;
         }
      } else {
         this.spr_u2533__u2326_();
         boolean recoveredValue99 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2020_;
         boolean recoveredValue100 = recoveredValue99;
         if ((recoveredValue99 ? 1 : 0) == 0) {
            byte[] recoveredValue101 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue102 = recoveredValue101.length;
            int recoveredValue103 = (recoveredValue102 + 8);
            byte[] recoveredValue104 = new byte[recoveredValue103];
            byte[] recoveredValue105 = recoveredValue104;
            byte[] recoveredValue106 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            byte[] recoveredValue107 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue108 = recoveredValue107.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue106), (int)(0), (java.lang.Object)(recoveredValue105), (int)(0), (int)(recoveredValue108));
            long recoveredValue109 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
            byte[] recoveredValue110 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue109));
            byte[] recoveredValue111 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue112 = recoveredValue111.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue110), (int)(0), (java.lang.Object)(recoveredValue105), (int)(recoveredValue112), (int)(8));
            tryExitrecoveredValue113: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue114 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprtxk recoveredValue120 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.spruyg)(this)).spr_u00A9_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.spruyg)(this)).spr_u2031_)), (long)((((com.spire.presentation.packages.spruyg)(this)).spr_u2018_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue114)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue120));
               com.spire.presentation.packages.sprzu recoveredValue121 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               int recoveredValue122 = recoveredValue105.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue121)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue105), (int)(0), (int)(recoveredValue122));
               if ((recoveredValue100 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzu recoveredValue123 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue124 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue125 = ((com.spire.presentation.packages.sprzu)(recoveredValue123)).spr_u257E_((byte[])(recoveredValue124), (int)(0));
                  java.io.OutputStream recoveredValue126 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue127 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue128 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue126)).write((byte[])(recoveredValue127), (int)(0), (int)(recoveredValue128));
                  
                  break tryExitrecoveredValue113;
               } else {
                  com.spire.presentation.packages.sprzu recoveredValue130 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  long recoveredValue131 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
                  byte[] recoveredValue132 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue131));
                  ((com.spire.presentation.packages.sprzu)(recoveredValue130)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue132), (int)(0), (int)(8));
                  com.spire.presentation.packages.sprzu recoveredValue133 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue134 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue135 = ((com.spire.presentation.packages.sprzu)(recoveredValue133)).spr_u257E_((byte[])(recoveredValue134), (int)(0));
                  java.io.OutputStream recoveredValue136 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue137 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue138 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue136)).write((byte[])(recoveredValue137), (int)(0), (int)(recoveredValue138));
                  
                  break tryExitrecoveredValue113;
               }
            } catch (com.spire.presentation.packages.sprull recoveredValue140) {
               java.io.IOException recoveredValue150 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgda.spr_u2156__u201C_((java.lang.String)(("n=h {1b*ee{7d&n6x,e\"+#b+j)+1j\"1e"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue140)).getMessage())))))).toString())));
               throw recoveredValue150;
            }
            }
            java.io.OutputStream recoveredValue151 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
            ((java.io.OutputStream)(recoveredValue151)).close();
            return;
         } else {
            byte[] recoveredValue152 = new byte[13];
            byte[] recoveredValue153 = recoveredValue152;
            byte[] recoveredValue154 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            byte[] recoveredValue155 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00AE_;
            int recoveredValue156 = recoveredValue155.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue154), (int)(0), (java.lang.Object)(recoveredValue153), (int)(0), (int)(recoveredValue156));
            long recoveredValue157 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlxg.spr_u2515__u232B_((byte[])(recoveredValue153), (long)(recoveredValue157));
            tryExitrecoveredValue158: {
      try {
               com.spire.presentation.packages.sprzu recoveredValue159 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprtxk recoveredValue165 = new com.spire.presentation.packages.sprtxk((com.spire.presentation.packages.sprtpk)((((com.spire.presentation.packages.spruyg)(this)).spr_u00A9_)), (int)(128), (byte[])((com.spire.presentation.packages.sprlxg.spr_uFE34__u232B_((byte[])((((com.spire.presentation.packages.spruyg)(this)).spr_u2031_)), (long)((((com.spire.presentation.packages.spruyg)(this)).spr_u2018_))))));
               ((com.spire.presentation.packages.sprzu)(recoveredValue159)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue165));
               com.spire.presentation.packages.sprzu recoveredValue166 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
               int recoveredValue167 = recoveredValue153.length;
               ((com.spire.presentation.packages.sprzu)(recoveredValue166)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue153), (int)(0), (int)(recoveredValue167));
               if ((recoveredValue100 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzu recoveredValue168 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue169 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue170 = ((com.spire.presentation.packages.sprzu)(recoveredValue168)).spr_u257E_((byte[])(recoveredValue169), (int)(0));
                  java.io.OutputStream recoveredValue171 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue172 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue173 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue171)).write((byte[])(recoveredValue172), (int)(0), (int)(recoveredValue173));
                  
                  break tryExitrecoveredValue158;
               } else {
                  com.spire.presentation.packages.sprzu recoveredValue175 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  long recoveredValue176 = ((com.spire.presentation.packages.spruyg)(this)).spr_u203C_;
                  byte[] recoveredValue177 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue176));
                  ((com.spire.presentation.packages.sprzu)(recoveredValue175)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue177), (int)(0), (int)(8));
                  com.spire.presentation.packages.sprzu recoveredValue178 = ((com.spire.presentation.packages.spruyg)(this)).spr_u00B6_;
                  byte[] recoveredValue179 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue180 = ((com.spire.presentation.packages.sprzu)(recoveredValue178)).spr_u257E_((byte[])(recoveredValue179), (int)(0));
                  java.io.OutputStream recoveredValue181 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
                  byte[] recoveredValue182 = ((com.spire.presentation.packages.spruyg)(this)).spr_u201C_;
                  int recoveredValue183 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2022_;
                  ((java.io.OutputStream)(recoveredValue181)).write((byte[])(recoveredValue182), (int)(0), (int)(recoveredValue183));
                  
                  break tryExitrecoveredValue158;
               }
            } catch (com.spire.presentation.packages.sprull recoveredValue185) {
               java.io.IOException recoveredValue195 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrgda.spr_u2156__u201C_((java.lang.String)(("n=h {1b*ee{7d&n6x,e\"+#b+j)+1j\"1e"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue185)).getMessage())))))).toString())));
               throw recoveredValue195;
            }
            }
            java.io.OutputStream recoveredValue196 = ((com.spire.presentation.packages.spruyg)(this)).spr_u2026_;
            ((java.io.OutputStream)(recoveredValue196)).close();
            return;
         }
      }
   }
}
