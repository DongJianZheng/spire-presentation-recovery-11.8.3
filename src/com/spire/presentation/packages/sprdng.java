package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhfg;
import com.spire.presentation.packages.sprjuf;
import com.spire.presentation.packages.sprlag;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.spruvf;
public class sprdng {
   private sprhfg spr_u00A9_;
   private int spr_u2019_;
   private sprlag spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   public final int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u201D__u2328_/* $VF was: spr”⌨ */(spruvf[] aspruvf, byte[] abyte, boolean i) {
      byte[] abyte2 = new byte[this.spr_u203C_ * this.spr_u00B6_.spr_u2031_ + 2];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int j;
      int k;
      for (int l1 = j = 0; l1 < this.spr_u2018_; l1 = ++j) {
         for (int i2 = k = 0; i2 < this.spr_u2018_; i2 = ++k) {
            sprdng sprdng;
            if (i) {
               sprdng = this;
               this.spr_u00B6_.spr_u257F__u2328_/* $VF was: spr╿⌨ */(abyte, (byte)j, (byte)k);
            } else {
               sprdng = this;
               this.spr_u00B6_.spr_u257F__u2328_/* $VF was: spr╿⌨ */(abyte, (byte)k, (byte)j);
            }

            sprdng.spr_u00B6_.spr_u252C__u2328_/* $VF was: spr┬⌨ */(abyte1, 0, this.spr_u00B6_.spr_u2031_ * this.spr_u203C_);
            int k1 = this.spr_u203C_ * this.spr_u00B6_.spr_u2031_;

            int i1;
            for (int j2 = i1 = spr_u2513__u2328_/* $VF was: spr┓⌨ */(aspruvf[j].spr_u215A__u2247_/* $VF was: spr⅚≇ */(k), 0, 256, abyte1, k1);
               j2 < 256;
               j2 = i1 += spr_u2513__u2328_/* $VF was: spr┓⌨ */(aspruvf[j].spr_u215A__u2247_/* $VF was: spr⅚≇ */(k), i1, 256 - i1, abyte1, k1)
            ) {
               int j1 = k1 % 3;

               int l;
               for (int k2 = l = 0; k2 < j1; k2 = l) {
                  int l2 = l;
                  b0 = abyte1[k1 - j1 + l];
                  l++;
                  abyte1[l2] = b0;
               }

               this.spr_u00B6_.spr_u252C__u2328_/* $VF was: spr┬⌨ */(abyte1, j1, this.spr_u00B6_.spr_u2031_ * 2);
               k1 = j1 + this.spr_u00B6_.spr_u2031_;
            }
         }
      }
   }

   public byte[] spr_u21C7__u2328_/* $VF was: spr⇇⌨ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      byte b0 = 0;
      spruvf spruvfxx = new spruvf(this.spr_u00A9_);
      spruvf spruvfx = new spruvf(this.spr_u00A9_);
      spruvf spruvfxx__local62_14 = new spruvf(this.spr_u00A9_);
      spruvf spruvfxxx = new spruvf(this.spr_u00A9_);
      spruvf[] aspruvf1 = new spruvf[this.spr_u00A9_.spr_u2528__u2247_/* $VF was: spr┨≇ */()];
      boolean flag = true;
      spruvf[] aspruvf = aspruvf1;
      sprjuf sprjufxxx = new sprjuf(this.spr_u00A9_);
      sprjuf sprjufx = new sprjuf(this.spr_u00A9_);
      sprjuf sprjufxx = new sprjuf(this.spr_u00A9_);
      byte[] abyte3 = this.spr_u233C__u2328_/* $VF was: spr⌼⌨ */(spruvfx, abyte1);
      int l = 0;
      sprjufxx.spr_u2541__u2328_/* $VF was: spr╁⌨ */(abyte);

      for (int i = 0; l < this.spr_u2018_; l = i) {
         int l1 = i;
         spruvf spruvfxxxx = new spruvf(this.spr_u00A9_);
         i++;
         aspruvf[l1] = spruvfxxxx;
      }

      this.spr_u201D__u2328_/* $VF was: spr”⌨ */(aspruvf, abyte3, true);

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2018_; i1 = j) {
         spruvfxx__local62_14.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j).spr_u2588__u2328_/* $VF was: spr█⌨ */(abyte2, b0);
         j++;
         b0++;
      }

      for (int j1 = j = 0; j1 < this.spr_u2018_; j1 = j) {
         spruvfxx__local62_14.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j).spr_u2578__u2328_/* $VF was: spr╸⌨ */(abyte2, b0);
         j++;
         b0++;
      }

      sprjufxxx.spr_u2578__u2328_/* $VF was: spr╸⌨ */(abyte2, b0);
      int k1 = 0;
      spruvfxx__local62_14.spr_u258B__u2328_/* $VF was: spr▋⌨ */();

      for (int k = 0; k1 < this.spr_u2018_; k1 = k) {
         sprjuf sprjufxxx__local101_17 = spruvfxxx.spr_u215A__u2247_/* $VF was: spr⅚≇ */(k);
         spruvf spruvfxxxx = aspruvf[k];
         k++;
         spruvf.spr_u21A0__u2328_/* $VF was: spr↠⌨ */(sprjufxxx__local101_17, spruvfxxxx, spruvfxx__local62_14, this.spr_u00A9_);
      }

      spruvf.spr_u21A0__u2328_/* $VF was: spr↠⌨ */(sprjufx, spruvfx, spruvfxx__local62_14, this.spr_u00A9_);
      spruvfxxx.spr_u2587__u2328_/* $VF was: spr▇⌨ */();
      sprjufx.spr_u252A__u2247_/* $VF was: spr┪≇ */();
      spruvfxxx.spr_u253D__u2247_/* $VF was: spr┽≇ */(spruvfxx__local62_14);
      sprjufx.spr_u251E__u2247_/* $VF was: spr┞≇ */(sprjufxxx);
      sprjufx.spr_u251E__u2247_/* $VF was: spr┞≇ */(sprjufxx);
      spruvfxxx.spr_u2520__u2247_/* $VF was: spr┠≇ */();
      sprjufx.spr_u253C__u2328_/* $VF was: spr┼⌨ */();
      return this.spr_u251D__u2247_/* $VF was: spr┝≇ */(spruvfxxx, sprjufx);
   }

   public byte[] spr_u2521_/* $VF was: spr┡ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte2 = new byte[sprhfg.spr_u2557__u2247_/* $VF was: spr╗≇ */()];
      boolean flag = true;
      spruvf spruvfx = new spruvf(this.spr_u00A9_);
      spruvf spruvfx__local122_14 = new spruvf(this.spr_u00A9_);
      sprjuf sprjufxx = new sprjuf(this.spr_u00A9_);
      sprjuf sprjufx;
      sprjuf sprjufxx__local125_14 = sprjufx = new sprjuf(this.spr_u00A9_);
      this.spr_u2550__u2328_/* $VF was: spr═⌨ */(spruvfx__local122_14, sprjufxx__local125_14, abyte);
      this.spr_u253F__u2328_/* $VF was: spr┿⌨ */(spruvfx__local122_14, abyte1);
      spruvfx__local122_14.spr_u258B__u2328_/* $VF was: spr▋⌨ */();
      spruvf.spr_u21A0__u2328_/* $VF was: spr↠⌨ */(sprjufx, spruvfx__local122_14, spruvfx__local122_14, this.spr_u00A9_);
      sprjufx.spr_u252A__u2247_/* $VF was: spr┪≇ */();
      sprjufx.spr_u25A4__u2247_/* $VF was: spr▤≇ */(sprjufxx__local125_14);
      sprjufxx__local125_14.spr_u253C__u2328_/* $VF was: spr┼⌨ */();
      return sprjufx.spr_u322B__u20E1__u2247_/* $VF was: spr㈫⃡≇ */();
   }

   public byte[] spr_u233C__u2328_/* $VF was: spr⌼⌨ */(spruvf spruvf, byte[] abyte) {
      byte[] abyte2 = new byte[32];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      spruvf.spr_u2524__u2328_/* $VF was: spr┤⌨ */(abyte);
      System.arraycopy(abyte, this.spr_u2026_, abyte1, 0, 32);
      return abyte1;
   }

   public byte[] spr_u2579__u2328_/* $VF was: spr╹⌨ */(spruvf spruvf, byte[] abyte) {
      byte[] abyte2 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(spruvf.spr_u2512__u2328_/* $VF was: spr┒⌨ */(), 0, abyte1, 0, this.spr_u2026_);
      System.arraycopy(abyte, 0, abyte1, this.spr_u2026_, 32);
      return abyte1;
   }

   public sprdng(sprhfg sprhfg) {
      this.spr_u00A9_ = sprhfg;
      this.spr_u2018_ = sprhfg.spr_u2528__u2247_/* $VF was: spr┨≇ */();
      this.spr_u2019_ = sprhfg.spr_u2533__u2247_/* $VF was: spr┳≇ */();
      this.spr_u2031_ = sprhfg.spr_u2536__u2247_/* $VF was: spr┶≇ */();
      this.spr_u2026_ = sprhfg.spr_u244A__u2328_/* $VF was: spr⑊⌨ */();
      this.spr_u201D_ = sprhfg.spr_u2157__u2247_/* $VF was: spr⅗≇ */();
      this.spr_u201C_ = sprhfg.spr_u2585__u2328_/* $VF was: spr▅⌨ */();
      this.spr_u2020_ = sprhfg.spr_u25A0__u2247_/* $VF was: spr■≇ */();
      this.spr_u00B6_ = sprhfg.spr_u322C__u20DD__u2247_/* $VF was: spr㈬⃝≇ */();
      this.spr_u203C_ = (472 + this.spr_u00B6_.spr_u2031_) / this.spr_u00B6_.spr_u2031_;
   }

   public byte[][] spr_u2503_/* $VF was: spr┃ */() {
      spruvf spruvfxxx = new spruvf(this.spr_u00A9_);
      spruvf spruvfx = new spruvf(this.spr_u00A9_);
      spruvf spruvfxx = new spruvf(this.spr_u00A9_);
      byte[] abyte6 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte6;
      this.spr_u00A9_.spr_u2590__u2328_/* $VF was: spr▐⌨ */(abyte);
      byte[] abyte5 = new byte[64];
      boolean flag2 = true;
      byte[] abyte1 = abyte5;
      this.spr_u00B6_.spr_u2476__u2243_/* $VF was: spr⑶≃ */(abyte1, abyte);
      byte[] abyte7 = new byte[32];
      boolean flag1 = true;
      byte[] abyte2 = abyte7;
      abyte7 = new byte[32];
      flag1 = true;
      byte[] abyte3 = abyte7;
      System.arraycopy(abyte1, 0, abyte2, 0, 32);
      System.arraycopy(abyte1, 32, abyte3, 0, 32);
      byte b0 = 0;
      spruvf[] aspruvf1 = new spruvf[this.spr_u2018_];
      flag = true;
      spruvf[] aspruvf = aspruvf1;

      int i;
      for (int k = i = 0; k < this.spr_u2018_; k = i) {
         int k1 = i;
         spruvf spruvfxxx__local195_17 = new spruvf(this.spr_u00A9_);
         i++;
         aspruvf[k1] = spruvfxxx__local195_17;
      }

      this.spr_u201D__u2328_/* $VF was: spr”⌨ */(aspruvf, abyte2, false);

      for (int l = i = 0; l < this.spr_u2018_; l = i) {
         spruvfxxx.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2588__u2328_/* $VF was: spr█⌨ */(abyte3, b0);
         i++;
         b0++;
      }

      for (int i1 = i = 0; i1 < this.spr_u2018_; i1 = i) {
         spruvfxx.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2588__u2328_/* $VF was: spr█⌨ */(abyte3, b0);
         i++;
         b0++;
      }

      spruvfxxx.spr_u258B__u2328_/* $VF was: spr▋⌨ */();
      int j1 = 0;
      spruvfxx.spr_u258B__u2328_/* $VF was: spr▋⌨ */();

      for (int j = 0; j1 < this.spr_u2018_; j1 = j) {
         int l1 = j;
         sprjuf sprjuf = spruvfx.spr_u215A__u2247_/* $VF was: spr⅚≇ */(j);
         spruvf spruvfxxx__local221_17 = aspruvf[j];
         j++;
         spruvf.spr_u21A0__u2328_/* $VF was: spr↠⌨ */(sprjuf, spruvfxxx__local221_17, spruvfxxx__local221_17, this.spr_u00A9_);
         spruvfx.spr_u215A__u2247_/* $VF was: spr⅚≇ */(l1).spr_u2327__u2328_/* $VF was: spr⌧⌨ */();
      }

      spruvfx.spr_u253D__u2247_/* $VF was: spr┽≇ */(spruvfxx);
      spruvfx.spr_u2520__u2247_/* $VF was: spr┠≇ */();
      byte[][] abyte4 = new byte[2][];
      flag = true;
      abyte4[0] = this.spr_u2579__u2328_/* $VF was: spr╹⌨ */(spruvfx, abyte2);
      abyte4[1] = this.spr_u257D__u2247_/* $VF was: spr╽≇ */(spruvfxxx);
      return abyte4;
   }

   public void spr_u253F__u2328_/* $VF was: spr┿⌨ */(spruvf spruvf, byte[] abyte) {
      spruvf.spr_u2524__u2328_/* $VF was: spr┤⌨ */(abyte);
   }

   public byte[] spr_u257D__u2247_/* $VF was: spr╽≇ */(spruvf spruvf) {
      return spruvf.spr_u2512__u2328_/* $VF was: spr┒⌨ */();
   }

   private static /* synthetic */ int spr_u2513__u2328_(sprjuf arg0, int arg1, int arg2, byte[] arg3, int arg4) {
        int n = 0;
        int n2 = 0;
        block0: while (true) {
            int n3 = n2;
            while (n3 < arg2 && n + 3 <= arg4) {
                short s = (short)(((short)(arg3[n] & 0xFF) >> 0 | (short)(arg3[n + 1] & 0xFF) << 8) & 0xFFF);
                short s2 = (short)(((short)(arg3[n + 1] & 0xFF) >> 4 | (short)(arg3[n + 2] & 0xFF) << 4) & 0xFFF);
                n += 3;
                if (s < 3329) {
                    arg0.spr_u2584__u2328_(arg1 + n2++, s);
                }
                if (n2 >= arg2 || s2 >= 3329) continue block0;
                arg0.spr_u2584__u2328_(arg1 + n2++, s2);
                n3 = n2;
            }
            break;
        }
        return n2;
    }

   private void spr_u2550__u2328_(com.spire.presentation.packages.spruvf arg0, com.spire.presentation.packages.sprjuf arg1, byte[] arg2) {
      com.spire.presentation.packages.sprhfg recoveredValue0 = this.spr_u00A9_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprhfg)(recoveredValue0)).spr_u2585__u2328_();
      byte[] recoveredValue2 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg2), (int)(0), (int)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.spruvf)(arg0)).spr_u2339__u2328_((byte[])(recoveredValue3));
      com.spire.presentation.packages.sprhfg recoveredValue5 = this.spr_u00A9_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprhfg)(recoveredValue5)).spr_u2585__u2328_();
      int recoveredValue7 = arg2.length;
      byte[] recoveredValue8 = com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(arg2), (int)(recoveredValue6), (int)(recoveredValue7));
      byte[] recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u2582__u2247_((byte[])(recoveredValue9));
      return;
   }

   private byte[] spr_u251D__u2247_(com.spire.presentation.packages.spruvf arg0, com.spire.presentation.packages.sprjuf arg1) {
      int recoveredValue0 = this.spr_u201D_;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.spruvf)(arg0)).spr_u2539__u2247_();
      int recoveredValue4 = this.spr_u201C_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue4));
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprjuf)(arg1)).spr_u252D__u2247_();
      int recoveredValue6 = this.spr_u201C_;
      int recoveredValue7 = this.spr_u2020_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(recoveredValue2), (int)(recoveredValue6), (int)(recoveredValue7));
      return (byte[])(recoveredValue2);
   }
}
