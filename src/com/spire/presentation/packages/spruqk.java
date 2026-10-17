package com.spire.presentation.packages;

public abstract class spruqk implements sprmr {
   public int[] spr_u2018_;
   public static final int spr_u2020_ = -1640531527;
   public static final int spr_u2026_ = 16;
   public boolean spr_u203C_;
   public static final int spr_u201D_ = 32;
   public int spr_u2031_;

   public final void spr_u2580__u2449_/* $VF was: spr▀⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = j ^ l;
      int j1 = i ^ j & i1;
      int k1 = i1 ^ j1;
      aint[3] = k ^ k1;
      int l1 = j ^ i1 & j1;
      int i2 = aint[3] | l1;
      aint[1] = j1 ^ i2;
      int j2 = ~aint[1];
      int k2 = aint[3] ^ l1;
      aint[0] = j2 ^ k2;
      aint[2] = k1 ^ (j2 | k2);
   }

   public final void spr_u258D__u2449_/* $VF was: spr▍⑉ */(int[] aint) {
      int i = spr_u2550__u201D_/* $VF was: spr═” */(aint[2], 22) ^ aint[3] ^ aint[1] << 7;
      int j = spr_u2550__u201D_/* $VF was: spr═” */(aint[0], 5) ^ aint[1] ^ aint[3];
      int k = spr_u2550__u201D_/* $VF was: spr═” */(aint[3], 7);
      int l = spr_u2550__u201D_/* $VF was: spr═” */(aint[1], 1);
      aint[3] = k ^ i ^ j << 3;
      aint[1] = l ^ j ^ i;
      aint[2] = spr_u2550__u201D_/* $VF was: spr═” */(i, 3);
      aint[0] = spr_u2550__u201D_/* $VF was: spr═” */(j, 13);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         ((com.spire.presentation.packages.spruqk)(this)).spr_u203C_ = arg0;
         com.spire.presentation.packages.sprtpk recoveredValue1 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprtpk)(recoveredValue1)).spr_u2447_();
         byte[] recoveredValue3 = recoveredValue2;
         int[] recoveredValue4 = ((com.spire.presentation.packages.spruqk)(this)).spr_u2592__uFE3C_((byte[])(recoveredValue3));
         ((com.spire.presentation.packages.spruqk)(this)).spr_u2018_ = recoveredValue4;
         com.spire.presentation.packages.sprfdl recoveredValue10 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.spruqk)(this)).spr_u2589_())), (int)((((recoveredValue3.length) * 8))), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((this.spr_u233B__u2013_())));
         com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue10));
         return;
      }
      java.lang.IllegalArgumentException recoveredValue26 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("4Z+U1]9\u0014-U/U0Q)Q/\u0014-U.G8P}@2\u0014"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spruqk)(this)).spr_u2589_())))))).append((java.lang.String)((com.spire.presentation.packages.sprfto.spr_u2156__u201C_((java.lang.String)(("$8j8pq)q"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
      throw recoveredValue26;
   }

   public final void spr_u2529__u2449_/* $VF was: spr┩⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = k | l;
      int j1 = i & i1;
      int k1 = j ^ j1;
      int l1 = i & k1;
      int i2 = k ^ l1;
      aint[1] = l ^ i2;
      int j2 = ~i;
      int k2 = i2 & aint[1];
      aint[3] = k1 ^ k2;
      int l2 = aint[1] | j2;
      int i3 = l ^ l2;
      aint[0] = aint[3] ^ i3;
      aint[2] = k1 & i3 ^ aint[1] ^ j2;
   }

   @Override
   public final int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u2018_ == null) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Z2@}]3])]<X4G8P")).toString()
         );
      }

      if (i + 16 > abyte.length) {
         throw new sprddl(sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("m?t$pqf$b7a#$%k>$\"l>v%"));
      }

      if (j + 16 > abyte1.length) {
         throw new sprwjl(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[(@-A)\u0014?A;R8F}@2[}G5[/@"));
      }

      if (this.spr_u203C_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprfto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002a#t4j%");
   }

   public final void spr_u251B__u2449_/* $VF was: spr┛⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1;
      int j1 = ~(i1 = j ^ l);
      int k1 = i ^ k;
      int l1 = k ^ i1;
      int i2 = j & l1;
      aint[0] = k1 ^ i2;
      int j2 = i | j1;
      int k2 = l ^ j2;
      int l2 = k1 | k2;
      aint[3] = i1 ^ l2;
      int i3 = ~l1;
      int j3 = aint[0] | aint[3];
      aint[1] = i3 ^ j3;
      aint[2] = l & i3 ^ k1 ^ j3;
   }

   public abstract int[] spr_u2592__uFE3C_/* $VF was: spr▒︼ */(byte[] abyte);

   public abstract void spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j);

   public abstract void spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j);

   public final void spr_u2507__u244A_/* $VF was: spr┇⑊ */(int[] aint, int i, int j, int k, int l) {
      int i1 = j ^ ~i;
      int j1 = k ^ (i | i1);
      aint[2] = l ^ j1;
      int k1 = j ^ (l | i1);
      int l1 = i1 ^ aint[2];
      aint[3] = l1 ^ j1 & k1;
      int i2 = j1 ^ k1;
      aint[1] = aint[3] ^ i2;
      aint[0] = j1 ^ l1 & i2;
   }

   public final void spr_u2554__u2449_/* $VF was: spr╔⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = i | j;
      int j1 = j ^ k;
      int k1 = j & j1;
      int l1 = i ^ k1;
      int i2 = k ^ l1;
      int j2 = l | l1;
      aint[0] = j1 ^ j2;
      int k2 = j1 | j2;
      int l2 = l ^ k2;
      aint[2] = i2 ^ l2;
      int i3 = i1 ^ l2;
      int j3 = aint[0] & i3;
      aint[3] = l1 ^ j3;
      aint[1] = aint[3] ^ aint[0] ^ i3;
   }

   public final void spr_u257B__u2449_/* $VF was: spr╻⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = j ^ k;
      int j1 = k & i1;
      int k1 = l ^ j1;
      int l1 = i ^ k1;
      int i2 = l | i1;
      int j2 = l1 & i2;
      aint[1] = j ^ j2;
      int k2 = k1 | aint[1];
      int l2 = i & l1;
      aint[3] = i1 ^ l2;
      int i3 = l1 ^ k2;
      int j3 = aint[3] & i3;
      aint[2] = k1 ^ j3;
      aint[0] = ~i3 ^ aint[3] & aint[2];
   }

   public static int spr_u2550__u201D_/* $VF was: spr═” */(int i, int j) {
      return i >>> j | i << -j;
   }

   public final void spr_u2444__u244A_/* $VF was: spr⑄⑊ */(int[] aint, int i, int j, int k, int l) {
      int i1 = i ^ l;
      int j1 = k ^ i1;
      int k1 = j ^ j1;
      aint[3] = i & l ^ k1;
      int l1 = i ^ j & i1;
      aint[2] = k1 ^ (k | l1);
      int i2 = aint[3] & (j1 ^ l1);
      aint[1] = ~j1 ^ i2;
      aint[0] = i2 ^ ~l1;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   public final void spr_u2540__u2449_/* $VF was: spr╀⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = i ^ j;
      int j1 = i & k;
      int k1 = i | l;
      int l1 = k ^ l;
      int i2 = i1 & k1;
      int j2 = j1 | i2;
      aint[2] = l1 ^ j2;
      int k2 = j ^ k1;
      int l2 = j2 ^ k2;
      int i3 = l1 & l2;
      aint[0] = i1 ^ i3;
      int j3 = aint[2] & aint[0];
      aint[1] = l2 ^ j3;
      aint[3] = (j | l) ^ l1 ^ j3;
   }

   public final void spr_u2593__u2449_/* $VF was: spr▓⑉ */(int[] aint) {
      int i = spr_u00AE__u2021_/* $VF was: spr®‡ */(aint[0], 13);
      int j = spr_u00AE__u2021_/* $VF was: spr®‡ */(aint[2], 3);
      int k = aint[1] ^ i ^ j;
      int l = aint[3] ^ j ^ i << 3;
      aint[1] = spr_u00AE__u2021_/* $VF was: spr®‡ */(k, 1);
      aint[3] = spr_u00AE__u2021_/* $VF was: spr®‡ */(l, 7);
      aint[0] = spr_u00AE__u2021_/* $VF was: spr®‡ */(i ^ aint[1] ^ aint[3], 5);
      aint[2] = spr_u00AE__u2021_/* $VF was: spr®‡ */(j ^ aint[3] ^ aint[1] << 7, 22);
   }

   public final void spr_u2589__u2449_/* $VF was: spr▉⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~i;
      int j1 = i ^ j;
      int k1 = k ^ j1;
      int l1 = k | i1;
      int i2 = l ^ l1;
      aint[1] = k1 ^ i2;
      int j2 = k1 & i2;
      int k2 = j1 ^ j2;
      int l2 = j | k2;
      aint[3] = i2 ^ l2;
      int i3 = j | aint[3];
      aint[0] = k2 ^ i3;
      aint[2] = l & i1 ^ k1 ^ i3;
   }

   public final void spr_u252B__u2449_/* $VF was: spr┫⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~i;
      int j1 = i ^ j;
      int k1 = l ^ (i1 | j1);
      int l1 = k ^ k1;
      aint[2] = j1 ^ l1;
      int i2 = i1 ^ l & j1;
      aint[1] = k1 ^ aint[2] & i2;
      aint[3] = i & k1 ^ (l1 | aint[1]);
      aint[0] = aint[3] ^ l1 ^ i2;
   }

   public final void spr_u3027__u2449_/* $VF was: spr〧⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~i;
      int j1 = j ^ l;
      int k1 = k & i1;
      aint[0] = j1 ^ k1;
      int l1 = k ^ i1;
      int i2 = k ^ aint[0];
      int j2 = j & i2;
      aint[3] = l1 ^ j2;
      aint[2] = i ^ (l | j2) & (aint[0] | l1);
      aint[1] = j1 ^ aint[3] ^ aint[2] ^ (l | i1);
   }

   public static int spr_u00AE__u2021_/* $VF was: spr®‡ */(int i, int j) {
      return i << j | i >>> -j;
   }

   public final void spr_u2505__u2449_/* $VF was: spr┅⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~i;
      int j1 = i ^ j;
      int k1 = i ^ l;
      int l1 = k ^ i1;
      int i2 = j1 | k1;
      aint[0] = l1 ^ i2;
      int j2 = l & aint[0];
      int k2 = j1 ^ aint[0];
      aint[1] = j2 ^ k2;
      int l2 = i1 | aint[0];
      int i3 = j1 | j2;
      int j3 = k1 ^ l2;
      aint[2] = i3 ^ j3;
      aint[3] = j ^ j2 ^ aint[1] & j3;
   }

   public final void spr_u25A5__u2449_/* $VF was: spr▥⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = i ^ l;
      int j1 = l & i1;
      int k1 = k ^ j1;
      int l1 = j | k1;
      aint[3] = i1 ^ l1;
      int i2 = ~j;
      int j2 = i1 | i2;
      aint[0] = k1 ^ j2;
      int k2 = i & aint[0];
      int l2 = i1 ^ i2;
      int i3 = l1 & l2;
      aint[2] = k2 ^ i3;
      aint[1] = i ^ k1 ^ l2 & aint[2];
   }

   public final void spr_u2513__u244A_/* $VF was: spr┓⑊ */(int[] aint, int i, int j, int k, int l) {
      int i1 = k | i & j;
      int j1 = l & (i | j);
      aint[3] = i1 ^ j1;
      int k1 = ~l;
      int l1;
      int i2 = (l1 = j ^ j1) | aint[3] ^ k1;
      aint[1] = i ^ i2;
      aint[0] = k ^ l1 ^ (l | aint[1]);
      aint[2] = i1 ^ aint[1] ^ aint[0] ^ i & aint[3];
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public spruqk() {
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 256));
   }

   public final void spr_u2243__u2449_/* $VF was: spr≃⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~i;
      int j1 = i ^ l;
      int k1 = j ^ j1;
      int l1 = i1 | j1;
      int i2 = k ^ l1;
      aint[1] = j ^ i2;
      int j2 = j1 | aint[1];
      int k2 = l ^ j2;
      int l2 = i2 & k2;
      aint[2] = k1 ^ l2;
      int i3 = i2 ^ k2;
      aint[0] = aint[2] ^ i3;
      aint[3] = ~i2 ^ k1 & i3;
   }

   public final void spr_u2588__u2449_/* $VF was: spr█⑉ */(int[] aint, int i, int j, int k, int l) {
      int i1 = ~k;
      int j1 = j & i1;
      int k1 = l ^ j1;
      int l1 = i & k1;
      int i2 = j ^ i1;
      aint[3] = l1 ^ i2;
      int j2 = j | aint[3];
      int k2 = i & j2;
      aint[1] = k1 ^ k2;
      int l2 = i | l;
      int i3 = i1 ^ j2;
      aint[0] = l2 ^ i3;
      aint[2] = j & l2 ^ (l1 | i ^ k);
   }

   private com.spire.presentation.packages.spriil spr_u233B__u2013_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spruqk)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.spruqk)(this)).spr_u203C_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spriil recoveredValue2 = com.spire.presentation.packages.spriil.spr_u2019_;
            return (com.spire.presentation.packages.spriil)(recoveredValue2);
         } else {
            com.spire.presentation.packages.spriil recoveredValue3 = com.spire.presentation.packages.spriil.spr_u201D_;
            return (com.spire.presentation.packages.spriil)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spriil recoveredValue4 = com.spire.presentation.packages.spriil.spr_u2020_;
         return (com.spire.presentation.packages.spriil)(recoveredValue4);
      }
   }
}
