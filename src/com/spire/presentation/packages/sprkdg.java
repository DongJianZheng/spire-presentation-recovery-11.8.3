package com.spire.presentation.packages;

public class sprkdg extends sprkzf {
   public short[][][] spr_u201C_;
   public short[][][] spr_u2018_;
   public byte[] spr_u2020_;
   public short[][][] spr_u2026_;
   public short[][][] spr_u203C_;
   public short[][][] spr_u201D_;
   public short[][][] spr_u2031_;

   public sprkdg(sprivf sprivf, byte[] abyte) {
      super(false, sprivf);
      int i = sprivf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */();
      int j = sprivf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      if (this.spr_u25D1_/* $VF was: spr◑ */().spr_u201D_/* $VF was: spr” */() == sprrvf.spr_u2031_) {
         this.spr_u2018_ = new short[i][j][j];
         int k = 0;

         int l;
         int i1;
         for (int j2 = l = 0; j2 < j; j2 = ++l) {
            int j1;
            for (int l1 = i1 = 0; l1 < j; l1 = ++i1) {
               for (int i2 = j1 = 0; i2 < i; i2 = ++j1) {
                  if (l > i1) {
                     this.spr_u2018_[j1][l][i1] = 0;
                  } else {
                     short[] ashort = this.spr_u2018_[j1][l];
                     short short1 = (short)(abyte[k] & 0xFF);
                     k++;
                     ashort[i1] = short1;
                  }
               }
            }
         }
      } else {
         this.spr_u2020_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, sprivf.spr_u2553__u2242_/* $VF was: spr╓≂ */());
         this.spr_u2031_ = new short[sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u2588__u203B_/* $VF was: spr█※ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()];
         this.spr_u2026_ = new short[sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()];
         this.spr_u201C_ = new short[sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()];
         this.spr_u203C_ = new short[sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()];
         this.spr_u201D_ = new short[sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()][sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */()];
         int k1 = sprivf.spr_u2553__u2242_/* $VF was: spr╓≂ */();
         k1 += sprluf.spr_u233C__u2242_/* $VF was: spr⌼≂ */(this.spr_u2031_, abyte, k1, false);
         k1 += sprluf.spr_u233C__u2242_/* $VF was: spr⌼≂ */(this.spr_u2026_, abyte, k1, true);
         k1 += sprluf.spr_u233C__u2242_/* $VF was: spr⌼≂ */(this.spr_u201C_, abyte, k1, false);
         k1 += sprluf.spr_u233C__u2242_/* $VF was: spr⌼≂ */(this.spr_u203C_, abyte, k1, true);
         if (k1 + sprluf.spr_u233C__u2242_/* $VF was: spr⌼≂ */(this.spr_u201D_, abyte, k1, true) != abyte.length) {
            throw new IllegalArgumentException(sprmqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("J(O'M5Z\"\u001f\"^2^fV(\u001f-Z?\u001f#Q%P\"V(X"));
         }
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[] abyte;
      return this.spr_u25D1_/* $VF was: spr◑ */().spr_u201D_/* $VF was: spr” */() != sprrvf.spr_u2031_
         ? sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
            sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
               sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
                  sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(
                     sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte = this.spr_u2020_, sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u2031_, false)),
                     sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u2026_, true)
                  ),
                  sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u201C_, false)
               ),
               sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u203C_, true)
            ),
            sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u201D_, true)
         )
         : sprluf.spr_u2506__u2243_/* $VF was: spr┆≃ */(this.spr_u2018_, true);
   }

   public sprkdg(sprivf sprivf, byte[] abyte, short[][][] ashort, short[][][] ashort1, short[][][] ashort2, short[][][] ashort3, short[][][] ashort4) {
      super(false, sprivf);
      this.spr_u2020_ = (byte[])abyte.clone();
      this.spr_u2031_ = sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(ashort);
      this.spr_u2026_ = sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(ashort1);
      this.spr_u201C_ = sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(ashort2);
      this.spr_u203C_ = sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(ashort3);
      this.spr_u201D_ = sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(ashort4);
   }

   public short[][][] spr_u257B__uFE3C_/* $VF was: spr╻︼ */() {
      return sprluf.spr_u232D__u2243_/* $VF was: spr⌭≃ */(this.spr_u2018_);
   }

   public sprkdg(
      sprivf sprivf,
      short[][][] ashort,
      short[][][] ashort1,
      short[][][] ashort2,
      short[][][] ashort3,
      short[][][] ashort4,
      short[][][] ashort5,
      short[][][] ashort6,
      short[][][] ashort7,
      short[][][] ashort8,
      short[][][] ashort9,
      short[][][] ashort10,
      short[][][] ashort11
   ) {
      super(false, sprivf);
      int i = sprivf.spr_u2588__u203B_/* $VF was: spr█※ */();
      int j = sprivf.spr_u2476__u2242_/* $VF was: spr⑶≂ */();
      int k = sprivf.spr_u224B__u2243_/* $VF was: spr≋≃ */();
      this.spr_u2018_ = new short[sprivf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()][sprivf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()][sprivf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];

      int l;
      for (int j3 = l = 0; j3 < j; j3 = ++l) {
         int i1;
         for (int k1 = i1 = 0; k1 < i; k1 = i1) {
            System.arraycopy(ashort[l][i1], 0, this.spr_u2018_[l][i1], 0, i);
            System.arraycopy(ashort1[l][i1], 0, this.spr_u2018_[l][i1], i, j);
            short[] ashort12 = ashort2[l][i1];
            short[] ashort23 = this.spr_u2018_[l][i1];
            i1++;
            System.arraycopy(ashort12, 0, ashort23, i + j, k);
         }

         for (int l1 = i1 = 0; l1 < j; l1 = i1) {
            System.arraycopy(ashort3[l][i1], 0, this.spr_u2018_[l][i1 + i], i, j);
            short[] ashort13 = ashort4[l][i1];
            short[] ashort18 = this.spr_u2018_[l][i1 + i];
            i1++;
            System.arraycopy(ashort13, 0, ashort18, i + j, k);
         }

         for (int i2 = i1 = 0; i2 < k; i2 = i1) {
            short[] ashort14 = ashort5[l][i1];
            short[] ashort19 = this.spr_u2018_[l][i1 + i + j];
            i1++;
            System.arraycopy(ashort14, 0, ashort19, i + j, k);
         }
      }

      for (int j2 = l = 0; j2 < k; j2 = ++l) {
         int j1;
         for (int k2 = j1 = 0; k2 < i; k2 = j1) {
            System.arraycopy(ashort6[l][j1], 0, this.spr_u2018_[l + j][j1], 0, i);
            System.arraycopy(ashort7[l][j1], 0, this.spr_u2018_[l + j][j1], i, j);
            short[] ashort15 = ashort8[l][j1];
            short[] ashort20 = this.spr_u2018_[l + j][j1];
            j1++;
            System.arraycopy(ashort15, 0, ashort20, i + j, k);
         }

         for (int l2 = j1 = 0; l2 < j; l2 = j1) {
            System.arraycopy(ashort9[l][j1], 0, this.spr_u2018_[l + j][j1 + i], i, j);
            short[] ashort16 = ashort10[l][j1];
            short[] ashort21 = this.spr_u2018_[l + j][j1 + i];
            j1++;
            System.arraycopy(ashort16, 0, ashort21, i + j, k);
         }

         for (int i3 = j1 = 0; i3 < k; i3 = j1) {
            short[] ashort17 = ashort11[l][j1];
            short[] ashort22 = this.spr_u2018_[l + j][j1 + i + j];
            j1++;
            System.arraycopy(ashort17, 0, ashort22, i + j, k);
         }
      }
   }
}
