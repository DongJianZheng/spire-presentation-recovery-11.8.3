package com.spire.presentation.packages;

public class sprwfl extends sprruk {
   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, spralz.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0015C>J\u001c")).append(this.spr_u201C_).toString();
   }

   @Override
   public void spr_u2030__uFE3C_/* $VF was: spr‰︼ */() {
      if (this.spr_u203C_[12] == 0 && this.spr_u203C_[13] == 0) {
         throw new IllegalStateException(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("v+c:z/c\u007fc07-r;b<r\u007ft0b1c:e\u007fg>d+7%r-xq"));
      }

      if (--this.spr_u203C_[12] == -1) {
         this.spr_u203C_[13]--;
      }
   }

   @Override
   public void spr_u2018__uFE3C_/* $VF was: spr‘︼ */() {
      if (++this.spr_u203C_[12] == 0) {
         this.spr_u203C_[13]++;
      }
   }

   @Override
   public void spr_u222C__u244A_/* $VF was: spr∬⑊ */(long i) {
      int j = (int)(i >>> 32);
      int k = (int)i;
      sprwfl sprwfl;
      if (j != 0) {
         if ((this.spr_u203C_[13] & 4294967295L) < (j & 4294967295L)) {
            throw new IllegalStateException(
               spralz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\tV\u0018O\rV]V\u0012\u0002\u000fG\u0019W\u001eG]A\u0012W\u0013V\u0018P]R\u001cQ\t\u0002\u0007G\u000fMS")
            );
         }

         sprwfl = this;
         this.spr_u203C_[13] = this.spr_u203C_[13] - j;
      } else {
         sprwfl = this;
      }

      if ((sprwfl.spr_u203C_[12] & 4294967295L) >= (k & 4294967295L)) {
         this.spr_u203C_[12] = this.spr_u203C_[12] - k;
      } else if (this.spr_u203C_[13] != 0) {
         this.spr_u203C_[13]--;
         this.spr_u203C_[12] = this.spr_u203C_[12] - k;
      } else {
         throw new IllegalStateException(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("v+c:z/c\u007fc07-r;b<r\u007ft0b1c:e\u007fg>d+7%r-xq"));
      }
   }

   public sprwfl() {
   }

   @Override
   public void spr_u2522__u244A_/* $VF was: spr┢⑊ */(long i) {
      int j = (int)(i >>> 32);
      int k = (int)i;
      if (j > 0) {
         this.spr_u203C_[13] = this.spr_u203C_[13] + j;
      }

      int l = this.spr_u203C_[12];
      this.spr_u203C_[12] = this.spr_u203C_[12] + k;
      if (l != 0 && this.spr_u203C_[12] < l) {
         this.spr_u203C_[13]++;
      }
   }

   @Override
   public void spr_u246B__uFE3C_/* $VF was: spr⑫︼ */() {
      this.spr_u203C_[12] = this.spr_u203C_[13] = 0;
   }

   public sprwfl(int i) {
      super(i);
   }

   @Override
   public long spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */() {
      return (long)this.spr_u203C_[13] << 32 | this.spr_u203C_[12] & 4294967295L;
   }

   public static void spr_u2031__u06E9_/* $VF was: spr‱۩ */(int i, int[] aint, int[] aint1) {
      if (aint.length != 16) {
         throw new IllegalArgumentException();
      }

      if (aint1.length != 16) {
         throw new IllegalArgumentException();
      }

      if (i % 2 != 0) {
         throw new IllegalArgumentException(
            spralz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3W\u0010@\u0018P]M\u001b\u0002\u000fM\bL\u0019Q]O\bQ\t\u0002\u001fG]G\u000bG\u0013")
         );
      }

      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];
      int j2 = aint[8];
      int k2 = aint[9];
      int l2 = aint[10];
      int i3 = aint[11];
      int j3 = aint[12];
      int k3 = aint[13];
      int l3 = aint[14];
      int i4 = aint[15];

      int j4;
      for (int k13 = j4 = i; k13 > 0; k13 = j4) {
         int k4 = j + j1;
         int k10 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j3 ^ k4, 16);
         int k7 = j2 + k10;
         j1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j1 ^ k7, 12);
         int l4 = k4 + j1;
         int l10 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k10 ^ l4, 8);
         int l7 = k7 + l10;
         j1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j1 ^ l7, 7);
         int j5 = k + k1;
         int j11 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k3 ^ j5, 16);
         int j8 = k2 + j11;
         k1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k1 ^ j8, 12);
         int k5 = j5 + k1;
         int k11 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j11 ^ k5, 8);
         int k8 = j8 + k11;
         k1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k1 ^ k8, 7);
         int i6 = l + l1;
         int i12 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l3 ^ i6, 16);
         int i9 = l2 + i12;
         l1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l1 ^ i9, 12);
         int j6 = i6 + l1;
         int j12 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i12 ^ j6, 8);
         int j9 = i9 + j12;
         l1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l1 ^ j9, 7);
         int l6 = i1 + i2;
         int l12 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i4 ^ l6, 16);
         int l9 = i3 + l12;
         i2 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i2 ^ l9, 12);
         int i7 = l6 + i2;
         int i13 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l12 ^ i7, 8);
         int i10 = l9 + i13;
         i2 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i2 ^ i10, 7);
         int i5 = l4 + k1;
         int j13 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i13 ^ i5, 16);
         int k9 = j9 + j13;
         k1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k1 ^ k9, 12);
         j = i5 + k1;
         i4 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j13 ^ j, 8);
         l2 = k9 + i4;
         k1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k1 ^ l2, 7);
         int l5 = k5 + l1;
         int i11 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l10 ^ l5, 16);
         int j10 = i10 + i11;
         l1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l1 ^ j10, 12);
         k = l5 + l1;
         j3 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i11 ^ k, 8);
         i3 = j10 + j3;
         l1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l1 ^ i3, 7);
         int k6 = j6 + i2;
         int l11 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k11 ^ k6, 16);
         int i8 = l7 + l11;
         i2 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i2 ^ i8, 12);
         l = k6 + i2;
         k3 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(l11 ^ l, 8);
         j2 = i8 + k3;
         i2 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(i2 ^ j2, 7);
         int j7 = i7 + j1;
         int k12 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j12 ^ j7, 16);
         int l8 = k8 + k12;
         j1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(j1 ^ l8, 12);
         i1 = j7 + j1;
         l3 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k12 ^ i1, 8);
         k2 = l8 + l3;
         k13 = j1 ^ k2;
         j4 -= 2;
         j1 = spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(k13, 7);
      }

      aint1[0] = j + aint[0];
      aint1[1] = k + aint[1];
      aint1[2] = l + aint[2];
      aint1[3] = i1 + aint[3];
      aint1[4] = j1 + aint[4];
      aint1[5] = k1 + aint[5];
      aint1[6] = l1 + aint[6];
      aint1[7] = i2 + aint[7];
      aint1[8] = j2 + aint[8];
      aint1[9] = k2 + aint[9];
      aint1[10] = l2 + aint[10];
      aint1[11] = i3 + aint[11];
      aint1[12] = j3 + aint[12];
      aint1[13] = k3 + aint[13];
      aint1[14] = l3 + aint[14];
      aint1[15] = i4 + aint[15];
   }

   @Override
   public void spr_u2507__uFE3C_/* $VF was: spr┇︼ */(byte[] abyte) {
      spr_u2031__u06E9_/* $VF was: spr‱۩ */(this.spr_u201C_, this.spr_u203C_, this.spr_u2019_);
      sprpxe.spr_u2440__u201D_/* $VF was: spr⑀” */(this.spr_u2019_, abyte, 0);
   }

   @Override
   public void spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null) {
         if (abyte.length != 16 && abyte.length != 32) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
                  .append(sprwcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-r.b6e:d\u007f&m/\u007fu6c\u007fx-7m\"i7=~+74r&"))
                  .toString()
            );
         }

         this.spr_u252C__u2449_/* $VF was: spr┬⑉ */(abyte.length, this.spr_u203C_, 0);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, this.spr_u203C_, 4, 4);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, abyte.length - 16, this.spr_u203C_, 8, 4);
      }

      sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte1, 0, this.spr_u203C_, 14, 2);
   }
}
