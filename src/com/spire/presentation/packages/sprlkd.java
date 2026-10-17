package com.spire.presentation.packages;


import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnica;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprwlb;
public class sprlkd implements sprff {
   private int[] spr_u2020_;
   private boolean spr_u2026_ = false;
   private static final int spr_u203C_ = 64;
   private static final int[] spr_u201D_;
   private static final int spr_u2031_ = 32;

   public void spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int[] aint1 = new int[8];
      int j1 = 1;
      int[] aint = aint1;
      int i1 = 0;
      this.spr_u2503__uFE3C_/* $VF was: spr┃︼ */(abyte, aint, i, 0);

      for (int k = 0; i1 < 64; i1 = k) {
         int l = ((aint[4] >>> 6 | aint[4] << -6) ^ (aint[4] >>> 11 | aint[4] << -11) ^ (aint[4] >>> 25 | aint[4] << -25))
            + (aint[4] & aint[5] ^ ~aint[4] & aint[6])
            + aint[7]
            + spr_u201D_[k]
            + this.spr_u2020_[k];
         aint[7] = aint[6];
         aint[6] = aint[5];
         aint[5] = aint[4];
         aint[4] = aint[3] + l;
         aint[3] = aint[2];
         aint[2] = aint[1];
         aint[1] = aint[0];
         j1 = l
            + ((aint[0] >>> 2 | aint[0] << -2) ^ (aint[0] >>> 13 | aint[0] << -13) ^ (aint[0] >>> 22 | aint[0] << -22))
            + (aint[0] & aint[2] ^ aint[0] & aint[3] ^ aint[2] & aint[3]);
         k++;
         aint[0] = j1;
      }

      this.spr_u3180__uFE3C_/* $VF was: sprㆀ︼ */(aint, abyte1, j);
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      if (this.spr_u2020_ == null) {
         throw new IllegalStateException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aT(_(P{\u001c'S=\u001c R H ]%U:Y-"));
      }

      if (i + 32 > abyte.length) {
         throw new sprjkd(sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0013R\bV]@\bD\u001bG\u000f\u0002\tM\u0012\u0002\u000eJ\u0012P\t"));
      }

      if (j + 32 > abyte1.length) {
         throw new spreid(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("&I=L<Hi^<Z/Y;\u001c=S&\u001c:T&N="));
      }

      if (this.spr_u2026_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 32;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 32;
   }

   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte.length != 0 && abyte.length <= 64 && abyte.length >= 16 && abyte.length % 8 == 0) {
         this.spr_u2503__uFE3C_/* $VF was: spr┃︼ */(abyte, this.spr_u2020_, 0, 0);

         int i;
         for (int j = i = 16; j < 64; j = i) {
            int l = this.spr_u2020_[i - 2] >>> 17;
            int k = i;
            l = ((l | this.spr_u2020_[i - 2] << -17) ^ (this.spr_u2020_[i - 2] >>> 19 | this.spr_u2020_[i - 2] << -19) ^ this.spr_u2020_[i - 2] >>> 10)
               + this.spr_u2020_[i - 7]
               + ((this.spr_u2020_[i - 15] >>> 7 | this.spr_u2020_[i - 15] << -7) ^ (this.spr_u2020_[i - 15] >>> 18 | this.spr_u2020_[i - 15] << -18) ^ this.spr_u2020_[i - 15] >>> 3)
               + this.spr_u2020_[i - 16];
            i++;
            this.spr_u2020_[k] = l;
         }
      } else {
         throw new IllegalArgumentException(
            sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".J\u001cA\u001cNO\u000f\u0016G\u0004\u0002\u0010W\u000eV]@\u0018\u0002L\u0014]\u000f]\u0014I\u0002\u001f[\tG\u000e\u0002\u001cL\u0019\u0002\u0010W\u0011V\u0014R\u0011G]M\u001b\u0002E"
            )
         );
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aT(_(P{");
   }

   public sprlkd() {
      this.spr_u2020_ = null;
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
      spr_u201D_ = aint;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(
            sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0013N\u0004\u0002\u000eK\u0010R\u0011G]i\u0018[-C\u000fC\u0010G\tG\u000f\u0002\u0018Z\rG\u001eV\u0018FS")
         );
      }

      this.spr_u2026_ = (boolean)i;
      int[] aint = new int[64];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2501__u2022_/* $VF was: spr━• */(((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public void spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int[] aint1 = new int[8];
      int j1 = 1;
      int[] aint = aint1;
      int i1 = 63;
      this.spr_u2503__uFE3C_/* $VF was: spr┃︼ */(abyte, aint, i, 0);

      for (int k = 63; i1 > -1; i1 = k) {
         int l = aint[0]
            - ((aint[1] >>> 2 | aint[1] << -2) ^ (aint[1] >>> 13 | aint[1] << -13) ^ (aint[1] >>> 22 | aint[1] << -22))
            - (aint[1] & aint[2] ^ aint[1] & aint[3] ^ aint[2] & aint[3]);
         aint[0] = aint[1];
         aint[1] = aint[2];
         aint[2] = aint[3];
         aint[3] = aint[4] - l;
         aint[4] = aint[5];
         aint[5] = aint[6];
         aint[6] = aint[7];
         j1 = l
            - spr_u201D_[k]
            - this.spr_u2020_[k]
            - ((aint[4] >>> 6 | aint[4] << -6) ^ (aint[4] >>> 11 | aint[4] << -11) ^ (aint[4] >>> 25 | aint[4] << -25))
            - (aint[4] & aint[5] ^ ~aint[4] & aint[6]);
         k--;
         aint[7] = j1;
      }

      this.spr_u3180__uFE3C_/* $VF was: sprㆀ︼ */(aint, abyte1, j);
   }

   private void spr_u2503__uFE3C_(byte[] arg0, int[] arg1, int arg2, int arg3) {
      int var5;
      for(int var10000 = var5 = arg3; var10000 < arg0.length / 4; var10000 = var5) {
         int var10001 = var5;
         int var10002 = arg0[arg2] & 255;
         ++arg2;
         var10002 <<= 24;
         int var10003 = arg0[arg2] & 255;
         ++arg2;
         var10002 |= var10003 << 16;
         var10003 = arg0[arg2] & 255;
         ++arg2;
         var10002 |= var10003 << 8;
         var10003 = arg0[arg2] & 255;
         ++arg2;
         var10002 |= var10003;
         ++var5;
         arg1[var10001] = var10002;
      }

   }

   private /* synthetic */ void spr_u3180__uFE3C_(int[] arg0, byte[] arg1, int arg2) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length) {
            byte[] byArray = arg1;
            byte[] byArray2 = arg1;
            byArray[arg2++] = (byte)(arg0[n] >>> 24);
            byArray2[arg2++] = (byte)(arg0[n] >>> 16);
            byArray[arg2++] = (byte)(arg0[n] >>> 8);
            int n3 = arg2++;
            byte by = (byte)arg0[n];
            byArray2[n3] = by;
            n2 = ++n;
        }
    }
}
